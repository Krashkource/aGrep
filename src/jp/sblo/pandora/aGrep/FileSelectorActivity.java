package jp.sblo.pandora.aGrep;

import android.os.Bundle;
import android.app.ActionBar;
import android.app.ListActivity;
import android.os.Environment;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Toast;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ArrayAdapter;

import java.io.File;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;


public class FileSelectorActivity extends ListActivity {
    final public static String INTENT_EXTENSION = "ext";
    final public static String INTENT_FILENAME = "filename";
    final public static String INTENT_FILEPATH = "filepath";

    private String m_strDirPath;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fileselector);

        // Default result when the user cancels
        setResult(RESULT_CANCELED);

//		Bundle extras = getIntent().getExtras();
//		// Get the extensions
//		if (extras != null) {
//			extension = (String[]) extras.get(INTENT_EXTENSION);
//		}
        ActionBar actionBar = getActionBar();
        actionBar.setHomeButtonEnabled(true);
        actionBar.setDisplayHomeAsUpEnabled (true);

        if ( ! Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState())){
            Toast.makeText(FileSelectorActivity.this, R.string.label_unable_access, Toast.LENGTH_SHORT).show();
            finish();
        }
        else{
            // Start in the external storage directory and build the list
            m_strDirPath = Environment.getExternalStorageDirectory().getAbsolutePath();
            fillList();
            Toast.makeText(FileSelectorActivity.this, R.string.label_long_press , Toast.LENGTH_LONG).show();

            ListView lv = getListView();
            lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {

                @Override
                public boolean onItemLongClick(AdapterView<?> adapter, View view, int position, long id)
                {
                    // Get the selected file or directory name from the list adapter
                    String strItem = (String) getListAdapter().getItem(position);

                    if (strItem.equals("..")) {
                        // Go up one directory level
                        if (m_strDirPath.lastIndexOf("/") <= 0) {
                            // One level below the root
                            m_strDirPath = m_strDirPath.substring(0, m_strDirPath
                                    .lastIndexOf("/") + 1);
                        } else {
                            // Two or more levels below the root
                            m_strDirPath = m_strDirPath.substring(0, m_strDirPath
                                    .lastIndexOf("/"));
                        }
                        fillList();
                    } else  {
                        // Set the result
                        setResult(RESULT_OK, getIntent().putExtra(INTENT_FILENAME, strItem)
                                .putExtra(INTENT_FILEPATH, m_strDirPath + "/" + strItem));
                        // Close the activity
                        finish();
                    }
                    return true;
                }

            });

        }

    }



    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        // Get the selected file or directory name from the list adapter
        String strItem = (String) getListAdapter().getItem(position);

        if (strItem.equals("..")) {
            // Go up one directory level
            if (m_strDirPath.lastIndexOf("/") <= 0) {
                // One level below the root
                m_strDirPath = m_strDirPath.substring(0, m_strDirPath
                        .lastIndexOf("/") + 1);
            } else {
                // Two or more levels below the root
                m_strDirPath = m_strDirPath.substring(0, m_strDirPath
                        .lastIndexOf("/"));
            }
            fillList();
        } else if (strItem.substring(strItem.length() - 1).equals("/")) {
            // Enter a directory
            if (m_strDirPath.equals("/")) {
                // At the root
                m_strDirPath += strItem;
            } else {
                // One or more levels below the root
                m_strDirPath = m_strDirPath + "/" + strItem;
            }
            m_strDirPath = m_strDirPath.substring(0, m_strDirPath.length() - 1);
            fillList();
        } else {
//			// For a file, set it as the result
//			setResult(RESULT_OK, getIntent().putExtra(INTENT_FILENAME, strItem)
//					.putExtra(INTENT_FILEPATH, m_strDirPath + "/" + strItem));
//			// Close the activity
//			finish();
        }
    }


    // Build the file list
    private void fillList() {
        File[] files = new File(m_strDirPath).listFiles();
        if (files == null) {
            // Android hides /storage and its parents: offer the way to each volume instead
            files = StorageAccess.listTowardsVolumes(this, m_strDirPath);
        }
        if (files == null) {
            Toast.makeText(FileSelectorActivity.this, R.string.label_unable_access, Toast.LENGTH_SHORT).show();
            return;
        }

        // Sort directories first, then by name ignoring case
        Arrays.sort(files, new Comparator<File>() {
            @Override
            public int compare(File object1, File object2) {
                final boolean isdir1 = object1.isDirectory();
                final boolean isdir2 = object2.isDirectory();

                if (isdir1 ^ isdir2) {
                    if (isdir1) {
                        return -1;
                    } else {
                        return 1;
                    }
                }
                return object1.getName().compareToIgnoreCase(object2.getName());
            }
        });

        // Show the current directory name in the TextView
        TextView txtDirName = (TextView) findViewById(R.id.txtDirName);
        txtDirName.setText(m_strDirPath);

        ArrayList<String> items = new ArrayList<String>();

        // Unless at the root, put ".." first in the ArrayList so the user can go up
        if (!m_strDirPath.equals("/")) {
            items.add("..");
        }

        // Add only directories to the ArrayList
        for (File file : files) {
            if (file.isDirectory()) {
                items.add(file.getName() + "/");
            }
        }

        // Set the ArrayList on the ListActivity
        ArrayAdapter<String> fileList = new ArrayAdapter<String>(this,
                R.layout.file_row, items);
        setListAdapter(fileList);
    }

    @Override
    public boolean onMenuItemSelected(int featureId, MenuItem item) {
        int id = item.getItemId();
        switch (id) {
            case android.R.id.home:
                finish();
                return true;
        }
        return super.onMenuItemSelected(featureId, item);
    }

}
