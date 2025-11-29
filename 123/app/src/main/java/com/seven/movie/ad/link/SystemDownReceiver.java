package com.seven.movie.ad.link;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;

/* loaded from: classes8.dex */
public class SystemDownReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE")) {
            installApk(context, intent.getLongExtra("extra_download_id", -1L));
        }
    }

    public void installApk(Context context, long j) {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri uriForDownloadedFile = ((DownloadManager) context.getSystemService("download")).getUriForDownloadedFile(j);
        try {
            intent.setFlags(268435456);
            if (uriForDownloadedFile == null) {
                Log.e("DownloadManager", "download error");
            } else if (Build.VERSION.SDK_INT >= 24) {
                File file = new File(getDataColumn(context, uriForDownloadedFile, null, null));
                if (file.exists()) {
                    Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
                    intent.addFlags(1);
                    intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
                    context.startActivity(intent);
                }
            } else {
                intent.setDataAndType(uriForDownloadedFile, "application/vnd.android.package-archive");
                context.startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void installApk(Context context, File file) {
        Uri uri;
        try {
            if (file.exists()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(268435456);
                if (Build.VERSION.SDK_INT >= 24) {
                    uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
                    intent.addFlags(1);
                } else {
                    uri = Uri.fromFile(file);
                }
                intent.setDataAndType(uri, "application/vnd.android.package-archive");
                context.startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r9 != null) goto L_0x0038;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
        if (r9 == null) goto L_0x003b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getDataColumn(android.content.Context r9, android.net.Uri r10, java.lang.String r11, java.lang.String[] r12) {
        /*
            r8 = this;
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r9.getContentResolver()     // Catch: all -> 0x002e, Exception -> 0x0031
            r6 = 0
            r2 = r10
            r4 = r11
            r5 = r12
            android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x002e, Exception -> 0x0031
            if (r9 == 0) goto L_0x002b
            boolean r10 = r9.moveToFirst()     // Catch: Exception -> 0x0029, all -> 0x003c
            if (r10 == 0) goto L_0x002b
            int r10 = r9.getColumnIndexOrThrow(r0)     // Catch: Exception -> 0x0029, all -> 0x003c
            java.lang.String r10 = r9.getString(r10)     // Catch: Exception -> 0x0029, all -> 0x003c
            if (r9 == 0) goto L_0x0028
            r9.close()
        L_0x0028:
            return r10
        L_0x0029:
            r10 = move-exception
            goto L_0x0033
        L_0x002b:
            if (r9 == 0) goto L_0x003b
            goto L_0x0038
        L_0x002e:
            r10 = move-exception
            r9 = r7
            goto L_0x003d
        L_0x0031:
            r10 = move-exception
            r9 = r7
        L_0x0033:
            r10.printStackTrace()     // Catch: all -> 0x003c
            if (r9 == 0) goto L_0x003b
        L_0x0038:
            r9.close()
        L_0x003b:
            return r7
        L_0x003c:
            r10 = move-exception
        L_0x003d:
            if (r9 == 0) goto L_0x0042
            r9.close()
        L_0x0042:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.ad.link.SystemDownReceiver.getDataColumn(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }
}
