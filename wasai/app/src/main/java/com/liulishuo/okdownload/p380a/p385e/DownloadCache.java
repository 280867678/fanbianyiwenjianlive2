package com.liulishuo.okdownload.p380a.p385e;

import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p386f.FileBusyAfterRunException;
import com.liulishuo.okdownload.p380a.p386f.InterruptException;
import com.liulishuo.okdownload.p380a.p386f.PreAllocateException;
import com.liulishuo.okdownload.p380a.p386f.ResumeFailedException;
import com.liulishuo.okdownload.p380a.p386f.ServerCanceledException;
import com.liulishuo.okdownload.p380a.p387g.MultiPointOutputStream;
import java.io.IOException;
import java.net.SocketException;

/* renamed from: com.liulishuo.okdownload.a.e.d */
/* loaded from: classes.dex */
public class DownloadCache {

    /* renamed from: a */
    private String f16820a;

    /* renamed from: b */
    private final MultiPointOutputStream f16821b;

    /* renamed from: c */
    private volatile boolean f16822c;

    /* renamed from: d */
    private volatile boolean f16823d;

    /* renamed from: e */
    private volatile boolean f16824e;

    /* renamed from: f */
    private volatile boolean f16825f;

    /* renamed from: g */
    private volatile boolean f16826g;

    /* renamed from: h */
    private volatile boolean f16827h;

    /* renamed from: i */
    private volatile IOException f16828i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadCache(MultiPointOutputStream dVar) {
        this.f16821b = dVar;
    }

    private DownloadCache() {
        this.f16821b = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public MultiPointOutputStream m7186a() {
        MultiPointOutputStream dVar = this.f16821b;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7184a(String str) {
        this.f16820a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public String m7183b() {
        return this.f16820a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m7181c() {
        return this.f16822c;
    }

    /* renamed from: d */
    public boolean m7179d() {
        return this.f16823d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m7177e() {
        return this.f16824e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m7175f() {
        return this.f16825f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m7174g() {
        return this.f16826g;
    }

    /* renamed from: h */
    public boolean m7173h() {
        return this.f16827h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public IOException m7172i() {
        return this.f16828i;
    }

    /* renamed from: j */
    public boolean m7171j() {
        return this.f16822c || this.f16823d || this.f16824e || this.f16825f || this.f16826g || this.f16827h;
    }

    /* renamed from: a */
    public void m7185a(IOException iOException) {
        this.f16822c = true;
        this.f16828i = iOException;
    }

    /* renamed from: k */
    public void m7170k() {
        this.f16826g = true;
    }

    /* renamed from: b */
    public void m7182b(IOException iOException) {
        this.f16824e = true;
        this.f16828i = iOException;
    }

    /* renamed from: c */
    public void m7180c(IOException iOException) {
        this.f16825f = true;
        this.f16828i = iOException;
    }

    /* renamed from: d */
    public void m7178d(IOException iOException) {
        this.f16827h = true;
        this.f16828i = iOException;
    }

    /* renamed from: e */
    public void m7176e(IOException iOException) {
        if (!m7179d()) {
            if (iOException instanceof ResumeFailedException) {
                m7185a(iOException);
            } else if (iOException instanceof ServerCanceledException) {
                m7182b(iOException);
            } else if (iOException == FileBusyAfterRunException.f16864a) {
                m7170k();
            } else if (iOException instanceof PreAllocateException) {
                m7178d(iOException);
            } else if (iOException != InterruptException.f16865a) {
                m7180c(iOException);
                if (!(iOException instanceof SocketException)) {
                    C3609c.m7258b("DownloadCache", "catch unknown error " + iOException);
                }
            }
        }
    }

    /* compiled from: DownloadCache.java */
    /* renamed from: com.liulishuo.okdownload.a.e.d$a */
    /* loaded from: classes.dex */
    static class C3630a extends DownloadCache {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C3630a(IOException iOException) {
            super(null);
            m7180c(iOException);
        }
    }
}
