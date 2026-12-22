package jp.sblo.pandora.aGrep;

import java.io.File;
import java.io.FileNotFoundException;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.OpenableColumns;

/**
 * Serves a single file to the viewer the user picked. Not exported: another app can
 * only open the exact address it was granted by the intent that launched it.
 */
public class TextFileProvider extends ContentProvider {

    static Uri uriFor(Context context, String path)
    {
        return new Uri.Builder()
                .scheme("content")
                .authority(context.getPackageName() + ".files")
                .path(path)
                .build();
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        return ParcelFileDescriptor.open(new File(uri.getPath()), ParcelFileDescriptor.parseMode(mode));
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        final File file = new File(uri.getPath());
        final String[] columns = projection != null ? projection
                : new String[]{ OpenableColumns.DISPLAY_NAME, OpenableColumns.SIZE };
        final Object[] row = new Object[columns.length];
        for( int i=0;i<columns.length;i++ ){
            if ( OpenableColumns.DISPLAY_NAME.equals(columns[i]) ){
                row[i] = file.getName();
            }else if ( OpenableColumns.SIZE.equals(columns[i]) ){
                row[i] = file.length();
            }
        }
        final MatrixCursor cursor = new MatrixCursor(columns, 1);
        cursor.addRow(row);
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        return "text/plain";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException();
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException();
    }
}
