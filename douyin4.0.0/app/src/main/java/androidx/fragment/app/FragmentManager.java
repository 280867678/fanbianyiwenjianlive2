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
    static final FragmentFactory f6468a = new FragmentFactory();

    /* renamed from: b */
    public static final int f6469b = 1;

    /* renamed from: c */
    private FragmentFactory f6470c = null;

    /* compiled from: FragmentManager.java */
    /* renamed from: androidx.fragment.app.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC0711a {
        /* renamed from: a */
        int mo37698a();

        @StringRes
        /* renamed from: b */
        int mo37697b();

        @StringRes
        /* renamed from: c */
        int mo37696c();

        @Nullable
        /* renamed from: d */
        CharSequence mo37695d();

        @Nullable
        /* renamed from: e */
        CharSequence mo37694e();

        @Nullable
        /* renamed from: m */
        String mo37693m();
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: androidx.fragment.app.g$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0712b {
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
    public interface AbstractC0713c {
        /* renamed from: a */
        void m37692a();
    }

    @Nullable
    /* renamed from: a */
    public abstract Fragment.SavedState mo37661a(@NonNull Fragment fragment);

    @Nullable
    /* renamed from: a */
    public abstract Fragment mo37674a(@IdRes int i);

    @Nullable
    /* renamed from: a */
    public abstract Fragment mo37669a(@NonNull Bundle bundle, @NonNull String str);

    @Nullable
    /* renamed from: a */
    public abstract Fragment mo37644a(@Nullable String str);

    @NonNull
    /* renamed from: a */
    public abstract FragmentTransaction mo37677a();

    /* renamed from: a */
    public abstract void mo37673a(int i, int i2);

    /* renamed from: a */
    public abstract void mo37668a(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment);

    /* renamed from: a */
    public abstract void mo37649a(@NonNull AbstractC0712b bVar);

    /* renamed from: a */
    public abstract void mo37648a(@NonNull AbstractC0712b bVar, boolean z);

    /* renamed from: a */
    public abstract void mo37647a(@NonNull AbstractC0713c cVar);

    /* renamed from: a */
    public abstract void mo37643a(@Nullable String str, int i);

    /* renamed from: a */
    public abstract void mo37641a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr);

    @NonNull
    /* renamed from: b */
    public abstract AbstractC0711a mo37636b(int i);

    /* renamed from: b */
    public abstract void mo37625b(@NonNull AbstractC0713c cVar);

    /* renamed from: b */
    public abstract boolean mo37635b(int i, int i2);

    /* renamed from: b */
    public abstract boolean mo37622b(@Nullable String str, int i);

    /* renamed from: c */
    public abstract boolean mo37618c();

    /* renamed from: d */
    public abstract void mo37611d();

    /* renamed from: e */
    public abstract boolean mo37605e();

    /* renamed from: f */
    public abstract int mo37601f();

    @NonNull
    /* renamed from: g */
    public abstract List<Fragment> mo37597g();

    /* renamed from: h */
    public abstract boolean mo37594h();

    @Nullable
    /* renamed from: i */
    public abstract Fragment mo37591i();

    /* renamed from: k */
    public abstract boolean mo37587k();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    /* renamed from: b */
    public FragmentTransaction m37699b() {
        return mo37677a();
    }

    /* renamed from: a */
    public void m37701a(@NonNull FragmentFactory eVar) {
        this.f6470c = eVar;
    }

    @NonNull
    /* renamed from: j */
    public FragmentFactory mo37589j() {
        if (this.f6470c == null) {
            this.f6470c = f6468a;
        }
        return this.f6470c;
    }

    /* renamed from: a */
    public static void m37700a(boolean z) {
        FragmentManagerImpl.f6480c = z;
    }
}
