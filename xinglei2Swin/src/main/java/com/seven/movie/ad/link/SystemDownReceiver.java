package com.seven.movie.ad.link;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;

public class SystemDownReceiver extends BroadcastReceiver {
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.DOWNLOAD_COMPLETE")) {
            installApk(context, intent.getLongExtra("extra_download_id", -1));
        }
    }

    public void installApk(Context context, long j) {
        DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
        Intent intent = new Intent("android.intent.action.VIEW");
        j = downloadManager.getUriForDownloadedFile(j);
        try {
            intent.setFlags(268435456);
            if (j != null) {
                String str = "application/vnd.android.package-archive";
                if (VERSION.SDK_INT >= 24) {
                    File file = new File(getDataColumn(context, j, null, null));
                    if (file.exists() != null) {
                        j = new StringBuilder();
                        j.append(context.getPackageName());
                        j.append(".fileprovider");
                        j = FileProvider.getUriForFile(context, j.toString(), file);
                        intent.addFlags(1);
                        intent.setDataAndType(j, str);
                        context.startActivity(intent);
                        return;
                    }
                    return;
                }
                intent.setDataAndType(j, str);
                context.startActivity(intent);
                return;
            }
            Log.e("DownloadManager", "download error");
        } catch (Context context2) {
            context2.printStackTrace();
        }
    }

    public void installApk(Context context, File file) {
        try {
            if (file.exists()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(268435456);
                if (VERSION.SDK_INT >= 24) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(context.getPackageName());
                    stringBuilder.append(".fileprovider");
                    file = FileProvider.getUriForFile(context, stringBuilder.toString(), file);
                    intent.addFlags(1);
                } else {
                    file = Uri.fromFile(file);
                }
                intent.setDataAndType(file, "application/vnd.android.package-archive");
                context.startActivity(intent);
            }
        } catch (Context context2) {
            context2.printStackTrace();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getDataColumn(android.content.Context r9, android.net.Uri r10, java.lang.String r11, java.lang.String[] r12) {
        /*
        r8 = this;
        r0 = "_data";
        r3 = new java.lang.String[]{r0};
        r7 = 0;
        r1 = r9.getContentResolver();	 Catch:{ Exception -> 0x0031, all -> 0x002e }
        r6 = 0;
        r2 = r10;
        r4 = r11;
        r5 = r12;
        r9 = r1.query(r2, r3, r4, r5, r6);	 Catch:{ Exception -> 0x0031, all -> 0x002e }
        if (r9 == 0) goto L_0x002b;
    L_0x0015:
        r10 = r9.moveToFirst();	 Catch:{ Exception -> 0x0029 }
        if (r10 == 0) goto L_0x002b;
    L_0x001b:
        r10 = r9.getColumnIndexOrThrow(r0);	 Catch:{ Exception -> 0x0029 }
        r10 = r9.getString(r10);	 Catch:{ Exception -> 0x0029 }
        if (r9 == 0) goto L_0x0028;
    L_0x0025:
        r9.close();
    L_0x0028:
        return r10;
    L_0x0029:
        r10 = move-exception;
        goto L_0x0033;
    L_0x002b:
        if (r9 == 0) goto L_0x003b;
    L_0x002d:
        goto L_0x0038;
    L_0x002e:
        r10 = move-exception;
        r9 = r7;
        goto L_0x003d;
    L_0x0031:
        r10 = move-exception;
        r9 = r7;
    L_0x0033:
        r10.printStackTrace();	 Catch:{ all -> 0x003c }
        if (r9 == 0) goto L_0x003b;
    L_0x0038:
        r9.close();
    L_0x003b:
        return r7;
    L_0x003c:
        r10 = move-exception;
    L_0x003d:
        if (r9 == 0) goto L_0x0042;
    L_0x003f:
        r9.close();
    L_0x0042:
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.ad.link.SystemDownReceiver.getDataColumn(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }
}
