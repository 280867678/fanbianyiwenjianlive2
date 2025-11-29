package com.huawei.hms.update.p347a;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.huawei.hms.p331i.AbstractC3413b;
import com.huawei.hms.p331i.C3416f;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p347a.p348a.IOtaUpdate;
import com.huawei.hms.update.p347a.p348a.IUpdateCallback;
import com.huawei.hms.update.p347a.p348a.UpdateInfo;
import com.huawei.hms.update.p349b.CanceledException;
import com.huawei.hms.update.p349b.HttpRequestHelper;
import com.huawei.hms.update.p349b.IHttpRequestHelper;
import com.huawei.hms.update.provider.UpdateProvider;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.huawei.hms.update.a.d */
/* loaded from: classes.dex */
public class UpdateDownload implements IOtaUpdate {

    /* renamed from: a */
    private final Context f16323a;

    /* renamed from: b */
    private final IHttpRequestHelper f16324b = new HttpRequestHelper();

    /* renamed from: c */
    private final DownloadRecord f16325c = new DownloadRecord();

    /* renamed from: d */
    private IUpdateCallback f16326d;

    /* renamed from: e */
    private File f16327e;

    public UpdateDownload(Context context) {
        this.f16323a = context.getApplicationContext();
    }

    /* renamed from: a */
    private synchronized void m7942a(IUpdateCallback bVar) {
        this.f16326d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m7943a(int i, int i2, int i3) {
        if (this.f16326d != null) {
            this.f16326d.mo7837a(i, i2, i3, this.f16327e);
        }
    }

    /* renamed from: b */
    public Context m7936b() {
        return this.f16323a;
    }

    @Override // com.huawei.hms.update.p347a.p348a.IOtaUpdate
    /* renamed from: a */
    public void mo7944a() {
        HMSLog.m7977b("UpdateDownload", "Enter cancel.");
        m7942a((IUpdateCallback) null);
        this.f16324b.mo7929b();
    }

    @Override // com.huawei.hms.update.p347a.p348a.IOtaUpdate
    /* renamed from: a */
    public void mo7941a(IUpdateCallback bVar, UpdateInfo cVar) {
        Checker.m8318a(bVar, "callback must not be null.");
        HMSLog.m7977b("UpdateDownload", "Enter downloadPackage.");
        m7942a(bVar);
        if (cVar == null || !cVar.m7950a()) {
            HMSLog.m7975d("UpdateDownload", "In downloadPackage, Invalid update info.");
            m7943a(2201, 0, 0);
        } else if (!"mounted".equals(Environment.getExternalStorageState())) {
            HMSLog.m7975d("UpdateDownload", "In downloadPackage, Invalid external storage for downloading file.");
            m7943a(2204, 0, 0);
        } else {
            String str = cVar.f16304b;
            if (TextUtils.isEmpty(str)) {
                HMSLog.m7975d("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package,  packageName is null: ");
                m7943a(2201, 0, 0);
                return;
            }
            Context context = this.f16323a;
            this.f16327e = UpdateProvider.m7816a(context, str + ".apk");
            File file = this.f16327e;
            if (file == null) {
                HMSLog.m7975d("UpdateDownload", "In downloadPackage, Failed to get local file for downloading.");
                m7943a(2204, 0, 0);
                return;
            }
            File parentFile = file.getParentFile();
            if (parentFile == null || (!parentFile.mkdirs() && !parentFile.isDirectory())) {
                HMSLog.m7975d("UpdateDownload", "In downloadPackage, Failed to create directory for downloading file.");
                m7943a(2201, 0, 0);
            } else if (parentFile.getUsableSpace() < cVar.f16306d * 3) {
                HMSLog.m7975d("UpdateDownload", "In downloadPackage, No space for downloading file.");
                m7943a(2203, 0, 0);
            } else {
                try {
                    m7940a(cVar);
                } catch (CanceledException unused) {
                    HMSLog.m7976c("UpdateDownload", "In downloadPackage, Canceled to download the update file.");
                    m7943a(2101, 0, 0);
                }
            }
        }
    }

    /* renamed from: a */
    void m7940a(UpdateInfo cVar) throws CanceledException {
        String str;
        HMSLog.m7977b("UpdateDownload", "Enter downloadPackage.");
        RandomFileOutputStream bVar = null;
        try {
            try {
                str = cVar.f16304b;
            } catch (IOException e) {
                HMSLog.m7975d("UpdateDownload", "In DownloadHelper.downloadPackage, Failed to download." + e.getMessage());
                m7943a(2201, 0, 0);
            }
            if (TextUtils.isEmpty(str)) {
                HMSLog.m7975d("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package,  packageName is null: ");
                m7943a(2201, 0, 0);
                return;
            }
            this.f16325c.m7955a(m7936b(), str);
            if (!this.f16325c.m7951b(cVar.f16305c, cVar.f16306d, cVar.f16307e)) {
                this.f16325c.m7954a(cVar.f16305c, cVar.f16306d, cVar.f16307e);
                bVar = m7937a(this.f16327e, cVar.f16306d, str);
            } else if (this.f16325c.m7953b() != this.f16325c.m7957a()) {
                bVar = m7937a(this.f16327e, cVar.f16306d, str);
                bVar.m7948a(this.f16325c.m7953b());
            } else if (AbstractC3413b.m8300a(cVar.f16307e, this.f16327e)) {
                m7943a(2000, 0, 0);
                return;
            } else {
                this.f16325c.m7954a(cVar.f16305c, cVar.f16306d, cVar.f16307e);
                bVar = m7937a(this.f16327e, cVar.f16306d, str);
            }
            int a = this.f16324b.mo7930a(cVar.f16305c, bVar, this.f16325c.m7953b(), this.f16325c.m7957a(), this.f16323a);
            if (a != 200 && a != 206) {
                HMSLog.m7975d("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package, HTTP code: " + a);
                m7943a(2201, 0, 0);
            } else if (!AbstractC3413b.m8300a(cVar.f16307e, this.f16327e)) {
                m7943a(2202, 0, 0);
            } else {
                m7943a(2000, 0, 0);
            }
        } finally {
            this.f16324b.mo7931a();
            C3416f.m8269a((OutputStream) null);
        }
    }

    /* renamed from: a */
    private RandomFileOutputStream m7937a(File file, final int i, final String str) throws IOException {
        return new RandomFileOutputStream(file, i) { // from class: com.huawei.hms.update.a.d.1

            /* renamed from: d */
            private long f16331d = 0;

            /* renamed from: e */
            private int f16332e;

            {
                this.f16332e = UpdateDownload.this.f16325c.m7953b();
            }

            @Override // com.huawei.hms.update.p347a.RandomFileOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i2, int i3) throws IOException {
                super.write(bArr, i2, i3);
                this.f16332e += i3;
                if (this.f16332e <= 209715200) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (Math.abs(currentTimeMillis - this.f16331d) > 1000) {
                        this.f16331d = currentTimeMillis;
                        m7935a(this.f16332e);
                    }
                    int i4 = this.f16332e;
                    if (i4 == i) {
                        m7935a(i4);
                    }
                }
            }

            /* renamed from: a */
            private void m7935a(int i2) {
                UpdateDownload.this.f16325c.m7956a(UpdateDownload.this.m7936b(), i2, str);
                UpdateDownload.this.m7943a(2100, i2, i);
            }
        };
    }
}
