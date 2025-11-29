package android.support.p016h.p017a.p018a;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.view.inputmethod.InputContentInfo;

/* renamed from: android.support.h.a.a.c */
/* loaded from: classes3.dex */
public final class C0506c {

    /* renamed from: a */
    private final AbstractC0509c f2291a;

    /* renamed from: android.support.h.a.a.c$c */
    /* loaded from: classes3.dex */
    private interface AbstractC0509c {
        @AbstractC0208af
        /* renamed from: a */
        Uri mo70926a();

        @AbstractC0208af
        /* renamed from: b */
        ClipDescription mo70925b();

        @AbstractC0209ag
        /* renamed from: c */
        Uri mo70924c();

        @AbstractC0209ag
        /* renamed from: d */
        Object mo70923d();

        /* renamed from: e */
        void mo70922e();

        /* renamed from: f */
        void mo70921f();
    }

    /* renamed from: android.support.h.a.a.c$b */
    /* loaded from: classes3.dex */
    private static final class C0508b implements AbstractC0509c {
        @AbstractC0208af

        /* renamed from: a */
        private final Uri f2293a;
        @AbstractC0208af

        /* renamed from: b */
        private final ClipDescription f2294b;
        @AbstractC0209ag

        /* renamed from: c */
        private final Uri f2295c;

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0209ag
        /* renamed from: d */
        public Object mo70923d() {
            return null;
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        /* renamed from: e */
        public void mo70922e() {
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        /* renamed from: f */
        public void mo70921f() {
        }

        C0508b(@AbstractC0208af Uri uri, @AbstractC0208af ClipDescription clipDescription, @AbstractC0209ag Uri uri2) {
            this.f2293a = uri;
            this.f2294b = clipDescription;
            this.f2295c = uri2;
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0208af
        /* renamed from: a */
        public Uri mo70926a() {
            return this.f2293a;
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0208af
        /* renamed from: b */
        public ClipDescription mo70925b() {
            return this.f2294b;
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0209ag
        /* renamed from: c */
        public Uri mo70924c() {
            return this.f2295c;
        }
    }

    @AbstractC0213ak(m72229a = 25)
    /* renamed from: android.support.h.a.a.c$a */
    /* loaded from: classes3.dex */
    private static final class C0507a implements AbstractC0509c {
        @AbstractC0208af

        /* renamed from: a */
        final InputContentInfo f2292a;

        C0507a(@AbstractC0208af Object obj) {
            this.f2292a = (InputContentInfo) obj;
        }

        C0507a(@AbstractC0208af Uri uri, @AbstractC0208af ClipDescription clipDescription, @AbstractC0209ag Uri uri2) {
            this.f2292a = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0208af
        /* renamed from: a */
        public Uri mo70926a() {
            return this.f2292a.getContentUri();
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0208af
        /* renamed from: b */
        public ClipDescription mo70925b() {
            return this.f2292a.getDescription();
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0209ag
        /* renamed from: c */
        public Uri mo70924c() {
            return this.f2292a.getLinkUri();
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        @AbstractC0209ag
        /* renamed from: d */
        public Object mo70923d() {
            return this.f2292a;
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        /* renamed from: e */
        public void mo70922e() {
            this.f2292a.requestPermission();
        }

        @Override // android.support.p016h.p017a.p018a.C0506c.AbstractC0509c
        /* renamed from: f */
        public void mo70921f() {
            this.f2292a.releasePermission();
        }
    }

    public C0506c(@AbstractC0208af Uri uri, @AbstractC0208af ClipDescription clipDescription, @AbstractC0209ag Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f2291a = new C0507a(uri, clipDescription, uri2);
        } else {
            this.f2291a = new C0508b(uri, clipDescription, uri2);
        }
    }

    private C0506c(@AbstractC0208af AbstractC0509c cVar) {
        this.f2291a = cVar;
    }

    @AbstractC0208af
    /* renamed from: a */
    public Uri m70933a() {
        return this.f2291a.mo70926a();
    }

    @AbstractC0208af
    /* renamed from: b */
    public ClipDescription m70931b() {
        return this.f2291a.mo70925b();
    }

    @AbstractC0209ag
    /* renamed from: c */
    public Uri m70930c() {
        return this.f2291a.mo70924c();
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static C0506c m70932a(@AbstractC0209ag Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C0506c(new C0507a(obj));
        }
        return null;
    }

    @AbstractC0209ag
    /* renamed from: d */
    public Object m70929d() {
        return this.f2291a.mo70923d();
    }

    /* renamed from: e */
    public void m70928e() {
        this.f2291a.mo70922e();
    }

    /* renamed from: f */
    public void m70927f() {
        this.f2291a.mo70921f();
    }
}
