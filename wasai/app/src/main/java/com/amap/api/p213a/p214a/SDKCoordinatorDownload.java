package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.DownloadManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;

@Deprecated
/* renamed from: com.amap.api.a.a.gk */
/* loaded from: classes.dex */
public class SDKCoordinatorDownload extends Thread implements DownloadManager.AbstractC2152a {

    /* renamed from: h */
    private static String f9945h = "sodownload";

    /* renamed from: i */
    private static String f9946i = "sofail";

    /* renamed from: a */
    protected C2106a f9947a;

    /* renamed from: b */
    protected RandomAccessFile f9948b;

    /* renamed from: c */
    protected String f9949c;

    /* renamed from: d */
    protected String f9950d;

    /* renamed from: e */
    protected String f9951e;

    /* renamed from: f */
    protected Context f9952f;

    /* renamed from: g */
    private DownloadManager f9953g;

    public SDKCoordinatorDownload(Context context, String str, String str2, String str3) {
        this.f9952f = context;
        this.f9951e = str3;
        this.f9949c = m14916a(context, str + "temp.so");
        this.f9950d = m14916a(context, "libwgs2gcj.so");
        this.f9947a = new C2106a(str2);
        this.f9953g = new DownloadManager(this.f9947a);
    }

    /* renamed from: a */
    public static String m14916a(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "libso" + File.separator + str;
    }

    /* renamed from: b */
    private static String m14914b(Context context, String str) {
        return m14916a(context, str);
    }

    /* renamed from: a */
    public void mo14917a() {
        C2106a aVar = this.f9947a;
        if (aVar != null && !TextUtils.isEmpty(aVar.getURL()) && this.f9947a.getURL().contains("libJni_wgs2gcj.so") && this.f9947a.getURL().contains(C2109gm.m14888a(this.f9952f)) && !new File(this.f9950d).exists()) {
            start();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            File file = new File(m14914b(this.f9952f, "tempfile"));
            if (file.exists()) {
                file.delete();
            }
            this.f9953g.m14416a(this);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "sdl", "run");
            m14915b();
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onDownload(byte[] bArr, long j) {
        try {
            if (this.f9948b == null) {
                File file = new File(this.f9949c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                try {
                    this.f9948b = new RandomAccessFile(file, "rw");
                } catch (FileNotFoundException e) {
                    SDKLogHandler.m14807c(e, "sdl", "oDd");
                    m14915b();
                }
            }
            if (this.f9948b != null) {
                try {
                    this.f9948b.seek(j);
                    this.f9948b.write(bArr);
                } catch (IOException e2) {
                    m14915b();
                    SDKLogHandler.m14807c(e2, "sdl", "oDd");
                }
            }
        } catch (Throwable th) {
            m14915b();
            SDKLogHandler.m14807c(th, "sdl", "oDd");
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onStop() {
        m14915b();
    }

    public void onFinish() {
        try {
            if (this.f9948b != null) {
                this.f9948b.close();
            }
            String a = MD5.m14934a(this.f9949c);
            if (a == null || !a.equalsIgnoreCase(this.f9951e)) {
                m14915b();
            } else if (new File(this.f9950d).exists()) {
                m14915b();
            } else {
                new File(this.f9949c).renameTo(new File(this.f9950d));
            }
        } catch (Throwable th) {
            m14915b();
            File file = new File(this.f9950d);
            if (file.exists()) {
                file.delete();
            }
            SDKLogHandler.m14807c(th, "sdl", "ofs");
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onException(Throwable th) {
        try {
            if (this.f9948b != null) {
                this.f9948b.close();
            }
            m14915b();
            File file = new File(m14914b(this.f9952f, "tempfile"));
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdir();
                }
                file.createNewFile();
            }
        } catch (Throwable th2) {
            SDKLogHandler.m14807c(th2, "sdl", "oe");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m14915b() {
        File file = new File(this.f9949c);
        if (file.exists()) {
            file.delete();
        }
    }

    /* compiled from: SDKCoordinatorDownload.java */
    /* renamed from: com.amap.api.a.a.gk$a */
    /* loaded from: classes.dex */
    public static class C2106a extends AbstractC2158ja {

        /* renamed from: d */
        private String f9954d;

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getParams() {
            return null;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getRequestHead() {
            return null;
        }

        C2106a(String str) {
            this.f9954d = str;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public String getURL() {
            return this.f9954d;
        }
    }
}
