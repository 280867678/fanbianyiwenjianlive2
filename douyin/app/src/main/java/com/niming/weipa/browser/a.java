package com.niming.weipa.browser;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import com.blankj.utilcode.util.LogUtils;
import java.io.File;

/* compiled from: DownloadTask.java */
/* loaded from: classes2.dex */
public class a extends AsyncTask<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private String f8386a;

    /* renamed from: b  reason: collision with root package name */
    private String f8387b;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Void doInBackground(java.lang.String... r9) {
        /*
            r8 = this;
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r2 = "doInBackground. url:{}, dest:{}"
            r0[r1] = r2
            r2 = r9[r1]
            r3 = 1
            r0[r3] = r2
            r2 = r9[r3]
            r4 = 2
            r0[r4] = r2
            com.blankj.utilcode.util.LogUtils.b(r0)
            r0 = r9[r1]
            r8.f8386a = r0
            r0 = r9[r3]
            r8.f8387b = r0
            r0 = 0
            java.net.URL r2 = new java.net.URL     // Catch: all -> 0x0069, IOException -> 0x006c
            r4 = r9[r1]     // Catch: all -> 0x0069, IOException -> 0x006c
            r2.<init>(r4)     // Catch: all -> 0x0069, IOException -> 0x006c
            java.net.URLConnection r2 = r2.openConnection()     // Catch: all -> 0x0069, IOException -> 0x006c
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: all -> 0x0069, IOException -> 0x006c
            r4 = 15000(0x3a98, float:2.102E-41)
            r2.setConnectTimeout(r4)     // Catch: all -> 0x0064, IOException -> 0x0066
            r2.setReadTimeout(r4)     // Catch: all -> 0x0064, IOException -> 0x0066
            java.io.InputStream r4 = r2.getInputStream()     // Catch: all -> 0x0064, IOException -> 0x0066
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: all -> 0x0064, IOException -> 0x0066
            r9 = r9[r3]     // Catch: all -> 0x0064, IOException -> 0x0066
            r5.<init>(r9)     // Catch: all -> 0x0064, IOException -> 0x0066
            r9 = 10240(0x2800, float:1.4349E-41)
            byte[] r9 = new byte[r9]     // Catch: IOException -> 0x0062, all -> 0x008a
        L_0x0042:
            int r6 = r4.read(r9)     // Catch: IOException -> 0x0062, all -> 0x008a
            r7 = -1
            if (r6 == r7) goto L_0x004d
            r5.write(r9, r1, r6)     // Catch: IOException -> 0x0062, all -> 0x008a
            goto L_0x0042
        L_0x004d:
            r4.close()     // Catch: IOException -> 0x0062, all -> 0x008a
            if (r2 == 0) goto L_0x0055
            r2.disconnect()
        L_0x0055:
            r5.close()     // Catch: IOException -> 0x0059
            goto L_0x0089
        L_0x0059:
            r9 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r1] = r9
            com.blankj.utilcode.util.LogUtils.b(r2)
            goto L_0x0089
        L_0x0062:
            r9 = move-exception
            goto L_0x006f
        L_0x0064:
            r9 = move-exception
            goto L_0x008c
        L_0x0066:
            r9 = move-exception
            r5 = r0
            goto L_0x006f
        L_0x0069:
            r9 = move-exception
            r2 = r0
            goto L_0x008c
        L_0x006c:
            r9 = move-exception
            r2 = r0
            r5 = r2
        L_0x006f:
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: all -> 0x008a
            r4[r1] = r9     // Catch: all -> 0x008a
            com.blankj.utilcode.util.LogUtils.b(r4)     // Catch: all -> 0x008a
            if (r2 == 0) goto L_0x007b
            r2.disconnect()
        L_0x007b:
            if (r5 == 0) goto L_0x0089
            r5.close()     // Catch: IOException -> 0x0081
            goto L_0x0089
        L_0x0081:
            r9 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r1] = r9
            com.blankj.utilcode.util.LogUtils.b(r2)
        L_0x0089:
            return r0
        L_0x008a:
            r9 = move-exception
            r0 = r5
        L_0x008c:
            if (r2 == 0) goto L_0x0091
            r2.disconnect()
        L_0x0091:
            if (r0 == 0) goto L_0x009f
            r0.close()     // Catch: IOException -> 0x0097
            goto L_0x009f
        L_0x0097:
            r0 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r1] = r0
            com.blankj.utilcode.util.LogUtils.b(r2)
        L_0x009f:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.browser.a.doInBackground(java.lang.String[]):java.lang.Void");
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        LogUtils.b("开始下载");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(Void r7) {
        LogUtils.b("完成下载");
        Intent intent = new Intent("android.intent.action.VIEW");
        String a2 = a(this.f8386a);
        Uri fromFile = Uri.fromFile(new File(this.f8387b));
        LogUtils.b("mimiType:{}, uri:{}", a2, fromFile);
        intent.setDataAndType(fromFile, a2);
        com.blankj.utilcode.util.a.b(intent);
    }

    private String a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        LogUtils.b("extension:{}", fileExtensionFromUrl);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }
}
