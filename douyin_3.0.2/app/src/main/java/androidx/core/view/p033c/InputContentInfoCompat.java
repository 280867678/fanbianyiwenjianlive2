package androidx.core.view.p033c;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* renamed from: androidx.core.view.c.c */
/* loaded from: classes.dex */
public final class InputContentInfoCompat {

    /* renamed from: a */
    private final AbstractC0498c f4023a;

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: androidx.core.view.c.c$c */
    /* loaded from: classes.dex */
    private interface AbstractC0498c {
        @NonNull
        /* renamed from: a */
        Uri mo34729a();

        @NonNull
        /* renamed from: b */
        ClipDescription mo34728b();

        @Nullable
        /* renamed from: c */
        Uri mo34727c();

        @Nullable
        /* renamed from: d */
        Object mo34726d();

        /* renamed from: e */
        void mo34725e();

        /* renamed from: f */
        void mo34724f();
    }

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: androidx.core.view.c.c$b */
    /* loaded from: classes.dex */
    private static final class C0497b implements AbstractC0498c {
        @NonNull

        /* renamed from: a */
        private final Uri f4025a;
        @NonNull

        /* renamed from: b */
        private final ClipDescription f4026b;
        @Nullable

        /* renamed from: c */
        private final Uri f4027c;

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @Nullable
        /* renamed from: d */
        public Object mo34726d() {
            return null;
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        /* renamed from: e */
        public void mo34725e() {
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        /* renamed from: f */
        public void mo34724f() {
        }

        C0497b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f4025a = uri;
            this.f4026b = clipDescription;
            this.f4027c = uri2;
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @NonNull
        /* renamed from: a */
        public Uri mo34729a() {
            return this.f4025a;
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @NonNull
        /* renamed from: b */
        public ClipDescription mo34728b() {
            return this.f4026b;
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @Nullable
        /* renamed from: c */
        public Uri mo34727c() {
            return this.f4027c;
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    @RequiresApi(25)
    /* renamed from: androidx.core.view.c.c$a */
    /* loaded from: classes.dex */
    private static final class C0496a implements AbstractC0498c {
        @NonNull

        /* renamed from: a */
        final InputContentInfo f4024a;

        C0496a(@NonNull Object obj) {
            this.f4024a = (InputContentInfo) obj;
        }

        C0496a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f4024a = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @NonNull
        /* renamed from: a */
        public Uri mo34729a() {
            return this.f4024a.getContentUri();
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @NonNull
        /* renamed from: b */
        public ClipDescription mo34728b() {
            return this.f4024a.getDescription();
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @Nullable
        /* renamed from: c */
        public Uri mo34727c() {
            return this.f4024a.getLinkUri();
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        @Nullable
        /* renamed from: d */
        public Object mo34726d() {
            return this.f4024a;
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        /* renamed from: e */
        public void mo34725e() {
            this.f4024a.requestPermission();
        }

        @Override // androidx.core.view.p033c.InputContentInfoCompat.AbstractC0498c
        /* renamed from: f */
        public void mo34724f() {
            this.f4024a.releasePermission();
        }
    }

    public InputContentInfoCompat(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f4023a = new C0496a(uri, clipDescription, uri2);
        } else {
            this.f4023a = new C0497b(uri, clipDescription, uri2);
        }
    }

    private InputContentInfoCompat(@NonNull AbstractC0498c cVar) {
        this.f4023a = cVar;
    }

    @NonNull
    /* renamed from: a */
    public Uri m34736a() {
        return this.f4023a.mo34729a();
    }

    @NonNull
    /* renamed from: b */
    public ClipDescription m34734b() {
        return this.f4023a.mo34728b();
    }

    @Nullable
    /* renamed from: c */
    public Uri m34733c() {
        return this.f4023a.mo34727c();
    }

    @Nullable
    /* renamed from: a */
    public static InputContentInfoCompat m34735a(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new InputContentInfoCompat(new C0496a(obj));
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public Object m34732d() {
        return this.f4023a.mo34726d();
    }

    /* renamed from: e */
    public void m34731e() {
        this.f4023a.mo34725e();
    }

    /* renamed from: f */
    public void m34730f() {
        this.f4023a.mo34724f();
    }
}
