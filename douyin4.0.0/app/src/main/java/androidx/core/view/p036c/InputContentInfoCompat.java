package androidx.core.view.p036c;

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
    private final AbstractC0632c f5450a;

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: androidx.core.view.c.c$c */
    /* loaded from: classes.dex */
    private interface AbstractC0632c {
        @NonNull
        /* renamed from: a */
        Uri mo38440a();

        @NonNull
        /* renamed from: b */
        ClipDescription mo38439b();

        @Nullable
        /* renamed from: c */
        Uri mo38438c();

        @Nullable
        /* renamed from: d */
        Object mo38437d();

        /* renamed from: e */
        void mo38436e();

        /* renamed from: f */
        void mo38435f();
    }

    /* compiled from: InputContentInfoCompat.java */
    /* renamed from: androidx.core.view.c.c$b */
    /* loaded from: classes.dex */
    private static final class C0631b implements AbstractC0632c {
        @NonNull

        /* renamed from: a */
        private final Uri f5452a;
        @NonNull

        /* renamed from: b */
        private final ClipDescription f5453b;
        @Nullable

        /* renamed from: c */
        private final Uri f5454c;

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @Nullable
        /* renamed from: d */
        public Object mo38437d() {
            return null;
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        /* renamed from: e */
        public void mo38436e() {
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        /* renamed from: f */
        public void mo38435f() {
        }

        C0631b(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f5452a = uri;
            this.f5453b = clipDescription;
            this.f5454c = uri2;
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @NonNull
        /* renamed from: a */
        public Uri mo38440a() {
            return this.f5452a;
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @NonNull
        /* renamed from: b */
        public ClipDescription mo38439b() {
            return this.f5453b;
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @Nullable
        /* renamed from: c */
        public Uri mo38438c() {
            return this.f5454c;
        }
    }

    /* compiled from: InputContentInfoCompat.java */
    @RequiresApi(25)
    /* renamed from: androidx.core.view.c.c$a */
    /* loaded from: classes.dex */
    private static final class C0630a implements AbstractC0632c {
        @NonNull

        /* renamed from: a */
        final InputContentInfo f5451a;

        C0630a(@NonNull Object obj) {
            this.f5451a = (InputContentInfo) obj;
        }

        C0630a(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f5451a = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @NonNull
        /* renamed from: a */
        public Uri mo38440a() {
            return this.f5451a.getContentUri();
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @NonNull
        /* renamed from: b */
        public ClipDescription mo38439b() {
            return this.f5451a.getDescription();
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @Nullable
        /* renamed from: c */
        public Uri mo38438c() {
            return this.f5451a.getLinkUri();
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        @Nullable
        /* renamed from: d */
        public Object mo38437d() {
            return this.f5451a;
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        /* renamed from: e */
        public void mo38436e() {
            this.f5451a.requestPermission();
        }

        @Override // androidx.core.view.p036c.InputContentInfoCompat.AbstractC0632c
        /* renamed from: f */
        public void mo38435f() {
            this.f5451a.releasePermission();
        }
    }

    public InputContentInfoCompat(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f5450a = new C0630a(uri, clipDescription, uri2);
        } else {
            this.f5450a = new C0631b(uri, clipDescription, uri2);
        }
    }

    private InputContentInfoCompat(@NonNull AbstractC0632c cVar) {
        this.f5450a = cVar;
    }

    @NonNull
    /* renamed from: a */
    public Uri m38447a() {
        return this.f5450a.mo38440a();
    }

    @NonNull
    /* renamed from: b */
    public ClipDescription m38445b() {
        return this.f5450a.mo38439b();
    }

    @Nullable
    /* renamed from: c */
    public Uri m38444c() {
        return this.f5450a.mo38438c();
    }

    @Nullable
    /* renamed from: a */
    public static InputContentInfoCompat m38446a(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new InputContentInfoCompat(new C0630a(obj));
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public Object m38443d() {
        return this.f5450a.mo38437d();
    }

    /* renamed from: e */
    public void m38442e() {
        this.f5450a.mo38436e();
    }

    /* renamed from: f */
    public void m38441f() {
        this.f5450a.mo38435f();
    }
}
