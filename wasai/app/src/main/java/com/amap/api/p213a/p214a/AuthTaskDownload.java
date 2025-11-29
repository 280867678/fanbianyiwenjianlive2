package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.p213a.p214a.DownloadManager;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Map;

/* renamed from: com.amap.api.a.a.jk */
/* loaded from: classes.dex */
public class AuthTaskDownload implements DownloadManager.AbstractC2152a {

    /* renamed from: a */
    C2164a f10344a;

    /* renamed from: b */
    private final Context f10345b;

    /* renamed from: c */
    private RandomAccessFile f10346c;

    /* renamed from: d */
    private TimeoutDownloadManager f10347d;

    /* renamed from: e */
    private String f10348e;

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onStop() {
    }

    public AuthTaskDownload(Context context, C2164a aVar, SDKInfo glVar) {
        this.f10345b = context.getApplicationContext();
        if (aVar != null) {
            this.f10344a = aVar;
            this.f10347d = new TimeoutDownloadManager(new C2165b(aVar));
            this.f10348e = aVar.m14357c();
        }
    }

    /* renamed from: a */
    public void m14362a() {
        try {
            if (m14361b() && this.f10347d != null) {
                this.f10347d.m14416a(this);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AuthTaskDownload", "startDownload()");
        }
    }

    /* renamed from: b */
    private boolean m14361b() {
        C2166c e = this.f10344a.m14355e();
        return e == null || !e.m14352c() || !PreferenceTools.m15482a(this.f10345b, e.m14354a(), e.m14353b(), "").equalsIgnoreCase(this.f10344a.m14358b());
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onDownload(byte[] bArr, long j) {
        try {
            if (this.f10346c == null) {
                File file = new File(this.f10348e);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.f10346c = new RandomAccessFile(file, "rw");
            }
            this.f10346c.seek(j);
            this.f10346c.write(bArr);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AuthTaskDownload", "onDownload()");
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onFinish() {
        try {
            if (this.f10346c != null) {
                this.f10346c.close();
                String b = this.f10344a.m14358b();
                String a = MD5.m14934a(this.f10348e);
                if (a == null || !b.equalsIgnoreCase(a)) {
                    new File(this.f10348e).delete();
                    return;
                }
                String d = this.f10344a.m14356d();
                FileCopy ayVar = new FileCopy();
                File file = new File(this.f10348e);
                ayVar.m16027a(file, new File(d), -1L, Utility.m15976a(file), null);
                C2166c e = this.f10344a.m14355e();
                if (e != null && e.m14352c()) {
                    PreferenceTools.m15483a(this.f10345b, e.m14354a(), e.m14353b(), (Object) a);
                }
                new File(this.f10348e).delete();
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AuthTaskDownload", "onFinish()");
        }
    }

    @Override // com.amap.api.p213a.p214a.DownloadManager.AbstractC2152a
    public void onException(Throwable th) {
        try {
            if (this.f10346c != null) {
                this.f10346c.close();
            }
        } catch (Throwable th2) {
            SDKLogHandler.m14807c(th2, "AuthTaskDownload", "onException()");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthTaskDownload.java */
    /* renamed from: com.amap.api.a.a.jk$c */
    /* loaded from: classes.dex */
    public static class C2166c {

        /* renamed from: a */
        protected String f10355a;

        /* renamed from: b */
        protected String f10356b;

        public C2166c(String str, String str2) {
            this.f10355a = str;
            this.f10356b = str2;
        }

        /* renamed from: a */
        public String m14354a() {
            return this.f10355a;
        }

        /* renamed from: b */
        public String m14353b() {
            return this.f10356b;
        }

        /* renamed from: c */
        public boolean m14352c() {
            return !TextUtils.isEmpty(this.f10355a) && !TextUtils.isEmpty(this.f10356b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthTaskDownload.java */
    /* renamed from: com.amap.api.a.a.jk$a */
    /* loaded from: classes.dex */
    public static class C2164a {

        /* renamed from: a */
        protected String f10349a;

        /* renamed from: b */
        protected String f10350b;

        /* renamed from: c */
        protected String f10351c;

        /* renamed from: d */
        protected String f10352d;

        /* renamed from: e */
        protected C2166c f10353e;

        public C2164a(String str, String str2, String str3) {
            this.f10349a = str;
            this.f10350b = str2;
            this.f10351c = str3 + ".tmp";
            this.f10352d = str3;
        }

        /* renamed from: a */
        public String m14360a() {
            return this.f10349a;
        }

        /* renamed from: b */
        public String m14358b() {
            return this.f10350b;
        }

        /* renamed from: c */
        public String m14357c() {
            return this.f10351c;
        }

        /* renamed from: d */
        public String m14356d() {
            return this.f10352d;
        }

        /* renamed from: a */
        public void m14359a(C2166c cVar) {
            this.f10353e = cVar;
        }

        /* renamed from: e */
        public C2166c m14355e() {
            return this.f10353e;
        }
    }

    /* compiled from: AuthTaskDownload.java */
    /* renamed from: com.amap.api.a.a.jk$d */
    /* loaded from: classes.dex */
    static class C2167d extends C2164a {
        public C2167d(String str, String str2, String str3) {
            super(str, str2, str3);
        }

        /* renamed from: a */
        public void m14351a(String str, String str2) {
            m14359a(new C2166c(str, str2));
        }
    }

    /* compiled from: AuthTaskDownload.java */
    /* renamed from: com.amap.api.a.a.jk$b */
    /* loaded from: classes.dex */
    static class C2165b extends AbstractAMapRequest {

        /* renamed from: d */
        private final C2164a f10354d;

        @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getParams() {
            return null;
        }

        @Override // com.amap.api.p213a.p214a.AbstractAMapRequest, com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getRequestHead() {
            return null;
        }

        C2165b(C2164a aVar) {
            this.f10354d = aVar;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public String getURL() {
            C2164a aVar = this.f10354d;
            if (aVar != null) {
                return aVar.m14360a();
            }
            return null;
        }
    }
}
