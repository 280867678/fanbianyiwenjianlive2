package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;

/* renamed from: com.amap.api.a.a.gd */
/* loaded from: classes.dex */
public class CoordinatorSoDownloader extends SDKCoordinatorDownload {

    /* renamed from: g */
    private boolean f9901g = false;

    public CoordinatorSoDownloader(Context context, String str, String str2, String str3) {
        super(context, str, str2, str3);
    }

    @Override // com.amap.api.p213a.p214a.SDKCoordinatorDownload
    /* renamed from: a */
    public void mo14917a() {
        if (this.f9947a != null && !TextUtils.isEmpty(this.f9947a.getURL()) && this.f9947a.getURL().endsWith("png") && this.f9947a.getURL().contains(C2109gm.m14888a(this.f9952f))) {
            if ((this.f9901g || !C2109gm.m14876b(this.f9952f)) && !new File(this.f9950d).exists()) {
                start();
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.SDKCoordinatorDownload, com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onFinish() {
        try {
            if (this.f9948b != null) {
                this.f9948b.close();
            }
            String a = MD5.m14934a(this.f9949c);
            if (a == null || !a.equalsIgnoreCase(this.f9951e)) {
                m14915b();
                return;
            }
            File file = new File(this.f9950d);
            if (file.exists()) {
                m14915b();
                return;
            }
            File file2 = new File(this.f9949c);
            if (file2.exists()) {
                m15014a(file2, file);
                m14915b();
            }
        } catch (Throwable th) {
            m14915b();
            File file3 = new File(this.f9950d);
            if (file3.exists()) {
                file3.delete();
            }
            BasicLogHandler.m14831a(th, "sdl", "ofs");
        }
    }

    /* renamed from: a */
    private void m15014a(File file, File file2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(new byte[32]);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            byte[] bArr = new byte[1024];
            int i = 0;
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    if (read == 1024) {
                        randomAccessFile.seek(i);
                        randomAccessFile.write(bArr);
                    } else {
                        byte[] bArr2 = new byte[read];
                        System.arraycopy(bArr, 0, bArr2, 0, read);
                        randomAccessFile.seek(i);
                        randomAccessFile.write(bArr2);
                    }
                    i += read;
                } else {
                    fileInputStream.close();
                    randomAccessFile.close();
                    file.delete();
                    return;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
