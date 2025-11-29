package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class InputContentInfoCompat {

    /* renamed from: a */
    public final InputContentInfoCompatImpl f3761a;

    /* loaded from: classes.dex */
    private static final class InputContentInfoCompatBaseImpl implements InputContentInfoCompatImpl {
        @NonNull

        /* renamed from: a */
        public final Uri f3763a;
        @NonNull

        /* renamed from: b */
        public final ClipDescription f3764b;
        @Nullable

        /* renamed from: c */
        public final Uri f3765c;

        public InputContentInfoCompatBaseImpl(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f3763a = uri;
            this.f3764b = clipDescription;
            this.f3765c = uri2;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @Nullable
        /* renamed from: a */
        public Object mo39302a() {
            return null;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @NonNull
        /* renamed from: b */
        public Uri mo39301b() {
            return this.f3763a;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* renamed from: c */
        public void mo39300c() {
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @Nullable
        /* renamed from: d */
        public Uri mo39299d() {
            return this.f3765c;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @NonNull
        /* renamed from: e */
        public ClipDescription mo39298e() {
            return this.f3764b;
        }
    }

    /* loaded from: classes.dex */
    private interface InputContentInfoCompatImpl {
        @Nullable
        /* renamed from: a */
        Object mo39302a();

        @NonNull
        /* renamed from: b */
        Uri mo39301b();

        /* renamed from: c */
        void mo39300c();

        @Nullable
        /* renamed from: d */
        Uri mo39299d();

        @NonNull
        /* renamed from: e */
        ClipDescription mo39298e();
    }

    public InputContentInfoCompat(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f3761a = new InputContentInfoCompatApi25Impl(uri, clipDescription, uri2);
        } else {
            this.f3761a = new InputContentInfoCompatBaseImpl(uri, clipDescription, uri2);
        }
    }

    @NonNull
    /* renamed from: a */
    public Uri m39308a() {
        return this.f3761a.mo39301b();
    }

    @NonNull
    /* renamed from: b */
    public ClipDescription m39306b() {
        return this.f3761a.mo39298e();
    }

    @Nullable
    /* renamed from: c */
    public Uri m39305c() {
        return this.f3761a.mo39299d();
    }

    /* renamed from: d */
    public void m39304d() {
        this.f3761a.mo39300c();
    }

    @Nullable
    /* renamed from: e */
    public Object m39303e() {
        return this.f3761a.mo39302a();
    }

    /* loaded from: classes.dex */
    private static final class InputContentInfoCompatApi25Impl implements InputContentInfoCompatImpl {
        @NonNull

        /* renamed from: a */
        public final InputContentInfo f3762a;

        public InputContentInfoCompatApi25Impl(@NonNull Object obj) {
            this.f3762a = (InputContentInfo) obj;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @Nullable
        /* renamed from: a */
        public Object mo39302a() {
            return this.f3762a;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @NonNull
        /* renamed from: b */
        public Uri mo39301b() {
            return this.f3762a.getContentUri();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* renamed from: c */
        public void mo39300c() {
            this.f3762a.requestPermission();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @Nullable
        /* renamed from: d */
        public Uri mo39299d() {
            return this.f3762a.getLinkUri();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        @NonNull
        /* renamed from: e */
        public ClipDescription mo39298e() {
            return this.f3762a.getDescription();
        }

        public InputContentInfoCompatApi25Impl(@NonNull Uri uri, @NonNull ClipDescription clipDescription, @Nullable Uri uri2) {
            this.f3762a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    @Nullable
    /* renamed from: a */
    public static InputContentInfoCompat m39307a(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new InputContentInfoCompat(new InputContentInfoCompatApi25Impl(obj));
        }
        return null;
    }

    public InputContentInfoCompat(@NonNull InputContentInfoCompatImpl inputContentInfoCompatImpl) {
        this.f3761a = inputContentInfoCompatImpl;
    }
}
