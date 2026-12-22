package jp.sblo.pandora.aGrep;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;

/** File access permission, which works differently on Android 5, 6-10 and 11+. */
final class StorageAccess {

    private static final int ANDROID_11 = 30;
    private static final int REQUEST_CODE_STORAGE = 0x2001;

    private StorageAccess() {}

    static boolean isGranted(Context context)
    {
        if ( Build.VERSION.SDK_INT >= ANDROID_11 ){
            return Environment.isExternalStorageManager();
        }
        if ( Build.VERSION.SDK_INT >= 23 ){
            return context.checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    static void showRequestDialog(final Activity activity)
    {
        new AlertDialog.Builder(activity)
        .setTitle(R.string.label_need_storage_title)
        .setMessage(R.string.label_need_storage_message)
        .setPositiveButton(R.string.label_OK, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int whichButton) {
                request(activity);
            }
        })
        .setNegativeButton(R.string.label_CANCEL, null)
        .show();
    }

    private static void request(Activity activity)
    {
        if ( Build.VERSION.SDK_INT >= ANDROID_11 ){
            try {
                activity.startActivity(new Intent(
                        "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION",
                        Uri.parse("package:" + activity.getPackageName())));
            } catch (ActivityNotFoundException e) {
                // Some devices only have the list of all apps
                activity.startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
            }
        } else if ( Build.VERSION.SDK_INT >= 23 ){
            activity.requestPermissions(
                    new String[]{ Manifest.permission.READ_EXTERNAL_STORAGE }, REQUEST_CODE_STORAGE);
        }
    }

    /**
     * Sub-directories of an unreadable directory that lead to a storage volume
     * (internal storage, SD card), or null if there are none.
     */
    static File[] listTowardsVolumes(Context context, String dir)
    {
        final String prefix = dir.endsWith("/") ? dir : dir + "/";
        final Set<File> result = new LinkedHashSet<File>();
        for( File appDir : context.getExternalFilesDirs(null) ){
            if ( appDir == null ){
                continue;   // volume not mounted
            }
            final String path = appDir.getAbsolutePath();
            final int end = path.indexOf("/Android/data/");
            if ( end > 0 && path.substring(0, end).startsWith(prefix) ){
                final String rest = path.substring(prefix.length(), end);
                final int slash = rest.indexOf('/');
                result.add(new File(prefix + (slash < 0 ? rest : rest.substring(0, slash))));
            }
        }
        return result.isEmpty() ? null : result.toArray(new File[result.size()]);
    }
}
