package com.niming.weipa.browser;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import androidx.work.Data;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.LogUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: DownloadTask.java */
/* renamed from: com.niming.weipa.browser.a */
/* loaded from: classes2.dex */
public class AsyncTaskC5217a extends AsyncTask<String, Void, Void> {

    /* renamed from: a */
    private String f29136a;

    /* renamed from: b */
    private String f29137b;

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        LogUtils.m31413b("开始下载");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0088: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:35:0x0088 */
    /* renamed from: a */
    public Void doInBackground(String... strArr) {
        Throwable th;
        Object[] objArr;
        IOException e;
        FileOutputStream fileOutputStream;
        HttpURLConnection httpURLConnection = strArr[1];
        LogUtils.m31413b("doInBackground. url:{}, dest:{}", strArr[0], httpURLConnection);
        this.f29136a = strArr[0];
        this.f29137b = strArr[1];
        OutputStream outputStream = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(strArr[0]).openConnection();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            httpURLConnection = 0;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = 0;
        }
        try {
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(15000);
            InputStream inputStream = httpURLConnection.getInputStream();
            fileOutputStream = new FileOutputStream(strArr[1]);
            try {
                byte[] bArr = new byte[Data.f9484b];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                inputStream.close();
                if (httpURLConnection != 0) {
                    httpURLConnection.disconnect();
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    objArr = new Object[]{e3};
                    LogUtils.m31413b(objArr);
                    return null;
                }
            } catch (IOException e4) {
                e = e4;
                LogUtils.m31413b(e);
                if (httpURLConnection != 0) {
                    httpURLConnection.disconnect();
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        objArr = new Object[]{e5};
                        LogUtils.m31413b(objArr);
                        return null;
                    }
                }
                return null;
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            if (httpURLConnection != 0) {
                httpURLConnection.disconnect();
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e7) {
                    LogUtils.m31413b(e7);
                }
            }
            throw th;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(Void r7) {
        LogUtils.m31413b("完成下载");
        Intent intent = new Intent("android.intent.action.VIEW");
        String a = m11463a(this.f29136a);
        Uri fromFile = Uri.fromFile(new File(this.f29137b));
        LogUtils.m31413b("mimiType:{}, uri:{}", a, fromFile);
        intent.setDataAndType(fromFile, a);
        ActivityUtils.m31069a(intent);
    }

    /* renamed from: a */
    private String m11463a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        LogUtils.m31413b("extension:{}", fileExtensionFromUrl);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }
}
