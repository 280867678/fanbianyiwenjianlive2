package androidx.core.view.q0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: InputContentInfoCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0035c f1198a;

    /* compiled from: InputContentInfoCompat.java */
    /* loaded from: classes.dex */
    private static final class b implements AbstractC0035c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Uri f1200a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f1201b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Uri f1202c;

        b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f1200a = uri;
            this.f1201b = clipDescription;
            this.f1202c = uri2;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @NonNull
        public Uri a() {
            return this.f1200a;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        public void b() {
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @Nullable
        public Uri c() {
            return this.f1202c;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @NonNull
        public ClipDescription d() {
            return this.f1201b;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @Nullable
        public Object e() {
            return null;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        public void f() {
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: androidx.core.view.q0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private interface AbstractC0035c {
        @NonNull
        Uri a();

        void b();

        @Nullable
        Uri c();

        @NonNull
        ClipDescription d();

        @Nullable
        Object e();

        void f();
    }

    public c(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f1198a = new a(uri, clipDescription, uri2);
        } else {
            this.f1198a = new b(uri, clipDescription, uri2);
        }
    }

    @NonNull
    public Uri a() {
        return this.f1198a.a();
    }

    @NonNull
    public ClipDescription b() {
        return this.f1198a.d();
    }

    @Nullable
    public Uri c() {
        return this.f1198a.c();
    }

    public void d() {
        this.f1198a.f();
    }

    public void e() {
        this.f1198a.b();
    }

    @Nullable
    public Object f() {
        return this.f1198a.e();
    }

    /* compiled from: InputContentInfoCompat.java */
    @RequiresApi(25)
    /* loaded from: classes.dex */
    private static final class a implements AbstractC0035c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f1199a;

        a(@NonNull Object obj) {
            this.f1199a = (InputContentInfo) obj;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @NonNull
        public Uri a() {
            return this.f1199a.getContentUri();
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        public void b() {
            this.f1199a.requestPermission();
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @Nullable
        public Uri c() {
            return this.f1199a.getLinkUri();
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @NonNull
        public ClipDescription d() {
            return this.f1199a.getDescription();
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        @Nullable
        public Object e() {
            return this.f1199a;
        }

        @Override // androidx.core.view.q0.c.AbstractC0035c
        public void f() {
            this.f1199a.releasePermission();
        }

        a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f1199a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    @Nullable
    public static c a(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new c(new a(obj));
        }
        return null;
    }

    private c(@NonNull AbstractC0035c cVar) {
        this.f1198a = cVar;
    }
}
