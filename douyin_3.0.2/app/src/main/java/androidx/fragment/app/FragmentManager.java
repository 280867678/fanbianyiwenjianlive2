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

/* renamed from: androidx.fragment.app.g */
/* loaded from: classes.dex */
public abstract class FragmentManager {

    /* renamed from: a */
    static final FragmentFactory f5021a = new FragmentFactory();

    /* renamed from: b */
    public static final int f5022b = 1;

    /* renamed from: c */
    private FragmentFactory f5023c = null;

    /* compiled from: FragmentManager.java */
    /* renamed from: androidx.fragment.app.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC0576a {
        /* renamed from: a */
        int mo34020a();

        @StringRes
        /* renamed from: b */
        int mo34019b();

        @StringRes
        /* renamed from: c */
        int mo34018c();

        @Nullable
        /* renamed from: d */
        CharSequence mo34017d();

        @Nullable
        /* renamed from: e */
        CharSequence mo34016e();

        @Nullable
        /* renamed from: m */
        String mo34015m();
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: androidx.fragment.app.g$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0577b {
        public void onFragmentActivityCreated(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentAttached(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentCreated(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentDestroyed(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentPreAttached(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentResumed(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentStarted(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }

        public void onFragmentViewCreated(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        public void onFragmentViewDestroyed(@NonNull FragmentManager gVar, @NonNull Fragment fragment) {
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: androidx.fragment.app.g$c */
    /* loaded from: classes.dex */
    public interface AbstractC0578c {
        /* renamed from: a */
        void m34014a();
    }

    @Nullable
    /* renamed from: a */
    public abstract Fragment.SavedState mo33983a(@NonNull Fragment fragment);

    @Nullable
    /* renamed from: a */
    public abstract Fragment mo33996a(@IdRes int i);

    @Nullable
    /* renamed from: a */
    public abstract Fragment mo33991a(@NonNull Bundle bundle, @NonNull String str);

    @Nullable
    /* renamed from: a */
    public abstract Fragment mo33966a(@Nullable String str);

    @NonNull
    /* renamed from: a */
    public abstract FragmentTransaction mo33999a();

    /* renamed from: a */
    public abstract void mo33995a(int i, int i2);

    /* renamed from: a */
    public abstract void mo33990a(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment);

    /* renamed from: a */
    public abstract void mo33971a(@NonNull AbstractC0577b bVar);

    /* renamed from: a */
    public abstract void mo33970a(@NonNull AbstractC0577b bVar, boolean z);

    /* renamed from: a */
    public abstract void mo33969a(@NonNull AbstractC0578c cVar);

    /* renamed from: a */
    public abstract void mo33965a(@Nullable String str, int i);

    /* renamed from: a */
    public abstract void mo33963a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr);

    @NonNull
    /* renamed from: b */
    public abstract AbstractC0576a mo33958b(int i);

    /* renamed from: b */
    public abstract void mo33947b(@NonNull AbstractC0578c cVar);

    /* renamed from: b */
    public abstract boolean mo33957b(int i, int i2);

    /* renamed from: b */
    public abstract boolean mo33944b(@Nullable String str, int i);

    /* renamed from: c */
    public abstract boolean mo33940c();

    /* renamed from: d */
    public abstract void mo33933d();

    /* renamed from: e */
    public abstract boolean mo33927e();

    /* renamed from: f */
    public abstract int mo33923f();

    @NonNull
    /* renamed from: g */
    public abstract List<Fragment> mo33919g();

    /* renamed from: h */
    public abstract boolean mo33916h();

    @Nullable
    /* renamed from: i */
    public abstract Fragment mo33913i();

    /* renamed from: k */
    public abstract boolean mo33909k();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    /* renamed from: b */
    public FragmentTransaction m34021b() {
        return mo33999a();
    }

    /* renamed from: a */
    public void m34023a(@NonNull FragmentFactory eVar) {
        this.f5023c = eVar;
    }

    @NonNull
    /* renamed from: j */
    public FragmentFactory mo33911j() {
        if (this.f5023c == null) {
            this.f5023c = f5021a;
        }
        return this.f5023c;
    }

    /* renamed from: a */
    public static void m34022a(boolean z) {
        FragmentManagerImpl.f5033c = z;
    }
}
