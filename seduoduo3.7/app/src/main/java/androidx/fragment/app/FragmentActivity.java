package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.SharedElementCallback;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import androidx.savedstate.SavedStateRegistry;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements ActivityCompat.OnRequestPermissionsResultCallback, ActivityCompat.RequestPermissionsRequestCodeValidator {

    /* renamed from: n */
    public boolean f4274n;

    /* renamed from: o */
    public boolean f4275o;

    /* renamed from: l */
    public final FragmentController f4272l = FragmentController.m38654a(new HostCallbacks());

    /* renamed from: m */
    public final LifecycleRegistry f4273m = new LifecycleRegistry(this);

    /* renamed from: p */
    public boolean f4276p = true;

    /* loaded from: classes.dex */
    class HostCallbacks extends FragmentHostCallback<FragmentActivity> implements ViewModelStoreOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, FragmentOnAttachListener {
        public HostCallbacks() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* renamed from: a */
        public void mo38630a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        @NonNull
        /* renamed from: f */
        public LayoutInflater mo38625f() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* renamed from: g */
        public void mo38624g() {
            FragmentActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // androidx.activity.result.ActivityResultRegistryOwner
        @NonNull
        public ActivityResultRegistry getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.LifecycleOwner
        @NonNull
        public Lifecycle getLifecycle() {
            return FragmentActivity.this.f4273m;
        }

        @Override // androidx.activity.OnBackPressedDispatcherOwner
        @NonNull
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.lifecycle.ViewModelStoreOwner
        @NonNull
        public ViewModelStore getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.FragmentHostCallback
        /* renamed from: a */
        public boolean mo38633a(@NonNull Fragment fragment) {
            return !FragmentActivity.this.isFinishing();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.fragment.app.FragmentHostCallback
        /* renamed from: e */
        public FragmentActivity mo38626e() {
            return FragmentActivity.this;
        }

        @Override // androidx.fragment.app.FragmentOnAttachListener
        /* renamed from: a */
        public void mo38440a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            FragmentActivity.this.onAttachFragment(fragment);
        }

        @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
        @Nullable
        /* renamed from: a */
        public View mo38634a(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // androidx.fragment.app.FragmentHostCallback, androidx.fragment.app.FragmentContainer
        /* renamed from: a */
        public boolean mo38635a() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }
    }

    public FragmentActivity() {
        m38672c();
    }

    @Nullable
    /* renamed from: a */
    public final View m38674a(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f4272l.m38656a(view, str, context, attributeSet);
    }

    /* renamed from: c */
    public final void m38672c() {
        getSavedStateRegistry().m36800a("android:support:fragments", new SavedStateRegistry.SavedStateProvider() { // from class: androidx.fragment.app.FragmentActivity.1
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            @NonNull
            /* renamed from: a */
            public Bundle mo36798a() {
                Bundle bundle = new Bundle();
                FragmentActivity.this.m38671d();
                FragmentActivity.this.f4273m.m38245a(Lifecycle.Event.ON_STOP);
                Parcelable l = FragmentActivity.this.f4272l.m38639l();
                if (l != null) {
                    bundle.putParcelable("android:support:fragments", l);
                }
                return bundle;
            }
        });
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: androidx.fragment.app.FragmentActivity.2
            @Override // androidx.activity.contextaware.OnContextAvailableListener
            /* renamed from: a */
            public void mo38669a(@NonNull Context context) {
                FragmentActivity.this.f4272l.m38655a((Fragment) null);
                Bundle a = FragmentActivity.this.getSavedStateRegistry().m36801a("android:support:fragments");
                if (a != null) {
                    FragmentActivity.this.f4272l.m38660a(a.getParcelable("android:support:fragments"));
                }
            }
        });
    }

    /* renamed from: d */
    public void m38671d() {
        do {
        } while (m38673a(getSupportFragmentManager(), Lifecycle.State.CREATED));
    }

    @Override // android.app.Activity
    public void dump(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f4274n);
        printWriter.print(" mResumed=");
        printWriter.print(this.f4275o);
        printWriter.print(" mStopped=");
        printWriter.print(this.f4276p);
        if (getApplication() != null) {
            LoaderManager.m38170a(this).mo38166a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f4272l.m38641j().m38556a(str, fileDescriptor, printWriter, strArr);
    }

    /* renamed from: e */
    public void m38670e() {
        this.f4273m.m38245a(Lifecycle.Event.ON_RESUME);
        this.f4272l.m38645f();
    }

    @NonNull
    public FragmentManager getSupportFragmentManager() {
        return this.f4272l.m38641j();
    }

    @NonNull
    @Deprecated
    public LoaderManager getSupportLoaderManager() {
        return LoaderManager.m38170a(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @CallSuper
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        this.f4272l.m38640k();
        super.onActivityResult(i, i2, intent);
    }

    @MainThread
    @Deprecated
    public void onAttachFragment(@NonNull Fragment fragment) {
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        this.f4272l.m38640k();
        super.onConfigurationChanged(configuration);
        this.f4272l.m38661a(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f4273m.m38245a(Lifecycle.Event.ON_CREATE);
        this.f4272l.m38652b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, @NonNull Menu menu) {
        if (i == 0) {
            return super.onCreatePanelMenu(i, menu) | this.f4272l.m38658a(menu, getMenuInflater());
        }
        return super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View a = m38674a(view, str, context, attributeSet);
        return a == null ? super.onCreateView(view, str, context, attributeSet) : a;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f4272l.m38648c();
        this.f4273m.m38245a(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f4272l.m38647d();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f4272l.m38650b(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.f4272l.m38657a(menuItem);
    }

    @Override // android.app.Activity
    @CallSuper
    public void onMultiWindowModeChanged(boolean z) {
        this.f4272l.m38653a(z);
    }

    @Override // android.app.Activity
    @CallSuper
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.f4272l.m38640k();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, @NonNull Menu menu) {
        if (i == 0) {
            this.f4272l.m38659a(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f4275o = false;
        this.f4272l.m38646e();
        this.f4273m.m38245a(Lifecycle.Event.ON_PAUSE);
    }

    @Override // android.app.Activity
    @CallSuper
    public void onPictureInPictureModeChanged(boolean z) {
        this.f4272l.m38649b(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m38670e();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, @Nullable View view, @NonNull Menu menu) {
        if (i == 0) {
            return m38675a(view, menu) | this.f4272l.m38651b(menu);
        }
        return super.onPreparePanel(i, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @CallSuper
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.f4272l.m38640k();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f4272l.m38640k();
        super.onResume();
        this.f4275o = true;
        this.f4272l.m38642i();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.f4272l.m38640k();
        super.onStart();
        this.f4276p = false;
        if (!this.f4274n) {
            this.f4274n = true;
            this.f4272l.m38662a();
        }
        this.f4272l.m38642i();
        this.f4273m.m38245a(Lifecycle.Event.ON_START);
        this.f4272l.m38644g();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f4272l.m38640k();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f4276p = true;
        m38671d();
        this.f4272l.m38643h();
        this.f4273m.m38245a(Lifecycle.Event.ON_STOP);
    }

    public void setEnterSharedElementCallback(@Nullable SharedElementCallback sharedElementCallback) {
        ActivityCompat.m40348a(this, sharedElementCallback);
    }

    public void setExitSharedElementCallback(@Nullable SharedElementCallback sharedElementCallback) {
        ActivityCompat.m40345b(this, sharedElementCallback);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            ActivityCompat.m40349a(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.m38773a(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        ActivityCompat.m40346b((Activity) this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        ActivityCompat.m40344c(this);
    }

    public void supportStartPostponedEnterTransition() {
        ActivityCompat.m40342e(this);
    }

    @Override // androidx.core.app.ActivityCompat.RequestPermissionsRequestCodeValidator
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    @Deprecated
    /* renamed from: a */
    public boolean m38675a(@Nullable View view, @NonNull Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @Nullable Bundle bundle) {
        if (i == -1) {
            ActivityCompat.m40350a(this, intent, -1, bundle);
        } else {
            fragment.m38775a(intent, i, bundle);
        }
    }

    /* renamed from: a */
    public static boolean m38673a(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean z = false;
        for (Fragment fragment : fragmentManager.m38607A()) {
            if (fragment != null) {
                if (fragment.m38692u() != null) {
                    z |= m38673a(fragment.m38711k(), state);
                }
                FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.f4207U;
                if (fragmentViewLifecycleOwner != null && fragmentViewLifecycleOwner.getLifecycle().mo38246a().m38247a(Lifecycle.State.STARTED)) {
                    fragment.f4207U.m38318a(state);
                    z = true;
                }
                if (fragment.f4206T.mo38246a().m38247a(Lifecycle.State.STARTED)) {
                    fragment.f4206T.m38231d(state);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    @Nullable
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View a = m38674a(null, str, context, attributeSet);
        return a == null ? super.onCreateView(str, context, attributeSet) : a;
    }

    @ContentView
    public FragmentActivity(@LayoutRes int i) {
        super(i);
        m38672c();
    }
}
