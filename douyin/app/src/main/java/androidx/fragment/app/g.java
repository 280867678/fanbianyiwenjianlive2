package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: FragmentManager.java */
/* loaded from: classes.dex */
public abstract class g {
    static final e p0 = new e();
    public static final int q0 = 1;
    private e o0 = null;

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface a {
        int a();

        @Nullable
        CharSequence b();

        @StringRes
        int c();

        @StringRes
        int d();

        @Nullable
        CharSequence e();

        @Nullable
        String getName();
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void onFragmentActivityCreated(@NonNull g gVar, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentAttached(@NonNull g gVar, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentCreated(@NonNull g gVar, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentDestroyed(@NonNull g gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(@NonNull g gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull g gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentPreAttached(@NonNull g gVar, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull g gVar, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentResumed(@NonNull g gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(@NonNull g gVar, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentStarted(@NonNull g gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull g gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentViewCreated(@NonNull g gVar, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        public void onFragmentViewDestroyed(@NonNull g gVar, @NonNull Fragment fragment) {
        }
    }

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    @Nullable
    public abstract Fragment.SavedState a(@NonNull Fragment fragment);

    @Nullable
    public abstract Fragment a(@IdRes int i);

    @Nullable
    public abstract Fragment a(@NonNull Bundle bundle, @NonNull String str);

    @Nullable
    public abstract Fragment a(@Nullable String str);

    @NonNull
    public abstract m a();

    public abstract void a(int i, int i2);

    public abstract void a(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment);

    public void a(@NonNull e eVar) {
        this.o0 = eVar;
    }

    public abstract void a(@NonNull b bVar);

    public abstract void a(@NonNull b bVar, boolean z);

    public abstract void a(@NonNull c cVar);

    public abstract void a(@Nullable String str, int i);

    public abstract void a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr);

    @NonNull
    public abstract a b(int i);

    public abstract void b(@NonNull c cVar);

    public abstract boolean b();

    public abstract boolean b(int i, int i2);

    public abstract boolean b(@Nullable String str, int i);

    public abstract int c();

    @NonNull
    public e d() {
        if (this.o0 == null) {
            this.o0 = p0;
        }
        return this.o0;
    }

    @NonNull
    public abstract List<Fragment> e();

    @Nullable
    public abstract Fragment f();

    public abstract boolean g();

    public abstract boolean h();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public m i() {
        return a();
    }

    public abstract void j();

    public abstract boolean k();

    public static void a(boolean z) {
        h.W0 = z;
    }
}
