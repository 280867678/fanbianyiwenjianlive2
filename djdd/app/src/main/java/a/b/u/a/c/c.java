package a.b.u.a.c;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* compiled from: InputContentInfoCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0020c f327a;

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    private static final class b implements AbstractC0020c {
        @g0

        /* renamed from: a  reason: collision with root package name */
        private final Uri f329a;
        @g0

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f330b;
        @h0

        /* renamed from: c  reason: collision with root package name */
        private final Uri f331c;

        b(@g0 Uri uri, @g0 ClipDescription clipDescription, @h0 Uri uri2) {
            this.f329a = uri;
            this.f330b = clipDescription;
            this.f331c = uri2;
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @g0
        public Uri a() {
            return this.f329a;
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        public void b() {
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @h0
        public Uri c() {
            return this.f331c;
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @h0
        public Object d() {
            return null;
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        public void e() {
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @g0
        public ClipDescription getDescription() {
            return this.f330b;
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: a.b.u.a.c.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private interface AbstractC0020c {
        @g0
        Uri a();

        void b();

        @h0
        Uri c();

        @h0
        Object d();

        void e();

        @g0
        ClipDescription getDescription();
    }

    public c(@g0 Uri uri, @g0 ClipDescription clipDescription, @h0 Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f327a = new a(uri, clipDescription, uri2);
        } else {
            this.f327a = new b(uri, clipDescription, uri2);
        }
    }

    @g0
    public Uri a() {
        return this.f327a.a();
    }

    @g0
    public ClipDescription b() {
        return this.f327a.getDescription();
    }

    @h0
    public Uri c() {
        return this.f327a.c();
    }

    public void d() {
        this.f327a.e();
    }

    public void e() {
        this.f327a.b();
    }

    @h0
    public Object f() {
        return this.f327a.d();
    }

    /* compiled from: InputContentInfoCompat.java */
    @l0(25)
    /* loaded from: classes.dex */
    private static final class a implements AbstractC0020c {
        @g0

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f328a;

        a(@g0 Object obj) {
            this.f328a = (InputContentInfo) obj;
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @g0
        public Uri a() {
            return this.f328a.getContentUri();
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        public void b() {
            this.f328a.requestPermission();
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @h0
        public Uri c() {
            return this.f328a.getLinkUri();
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @h0
        public Object d() {
            return this.f328a;
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        public void e() {
            this.f328a.releasePermission();
        }

        @Override // a.b.u.a.c.c.AbstractC0020c
        @g0
        public ClipDescription getDescription() {
            return this.f328a.getDescription();
        }

        a(@g0 Uri uri, @g0 ClipDescription clipDescription, @h0 Uri uri2) {
            this.f328a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    @h0
    public static c a(@h0 Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new c(new a(obj));
        }
        return null;
    }

    private c(@g0 AbstractC0020c cVar) {
        this.f327a = cVar;
    }
}
