package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: androidx.lifecycle.y */
/* loaded from: classes.dex */
public class ViewModelProviders {
    /* renamed from: a */
    private static Application m33415a(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    /* renamed from: b */
    private static Activity m33410b(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public static ViewModelProvider m33414a(@NonNull Fragment fragment) {
        return m33413a(fragment, (ViewModelProvider.AbstractC0698b) null);
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public static ViewModelProvider m33412a(@NonNull FragmentActivity fragmentActivity) {
        return m33411a(fragmentActivity, (ViewModelProvider.AbstractC0698b) null);
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public static ViewModelProvider m33413a(@NonNull Fragment fragment, @Nullable ViewModelProvider.AbstractC0698b bVar) {
        Application a = m33415a(m33410b(fragment));
        if (bVar == null) {
            bVar = ViewModelProvider.C0697a.m33417a(a);
        }
        return new ViewModelProvider(fragment.getViewModelStore(), bVar);
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public static ViewModelProvider m33411a(@NonNull FragmentActivity fragmentActivity, @Nullable ViewModelProvider.AbstractC0698b bVar) {
        Application a = m33415a((Activity) fragmentActivity);
        if (bVar == null) {
            bVar = ViewModelProvider.C0697a.m33417a(a);
        }
        return new ViewModelProvider(fragmentActivity.getViewModelStore(), bVar);
    }

    /* compiled from: ViewModelProviders.java */
    @Deprecated
    /* renamed from: androidx.lifecycle.y$a */
    /* loaded from: classes.dex */
    public static class C0701a extends ViewModelProvider.C0697a {
        @Deprecated
        public C0701a(@NonNull Application application) {
            super(application);
        }
    }
}
