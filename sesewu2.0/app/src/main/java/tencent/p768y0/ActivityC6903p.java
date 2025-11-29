package tencent.p768y0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p084c1.LoaderManager;
import tencent.p146e.OnBackPressedDispatcherOwner;
import tencent.p147e0.ActivityCompat;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p209g.ActivityResultRegistry;
import tencent.p209g.ActivityResultRegistryOwner;

/* compiled from: FragmentActivity.java */
/* renamed from: tencent.y0.p */
/* loaded from: classes.dex */
public class ActivityC6903p extends ComponentActivity implements ActivityCompat.AbstractC1678a {

    /* renamed from: h */
    public final FragmentController f26070h;

    /* renamed from: j */
    public boolean f26072j;

    /* renamed from: k */
    public boolean f26073k;

    /* renamed from: i */
    public final LifecycleRegistry f26071i = new LifecycleRegistry(this);

    /* renamed from: l */
    public boolean f26074l = true;

    /* compiled from: FragmentActivity.java */
    /* renamed from: tencent.y0.p$a */
    /* loaded from: classes.dex */
    public class C6904a extends FragmentHostCallback<ActivityC6903p> implements ViewModelStoreOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner, FragmentOnAttachListener {
        public C6904a() {
            super(ActivityC6903p.this);
        }

        @Override // tencent.p768y0.FragmentOnAttachListener
        /* renamed from: a */
        public void mo888a(FragmentManager b0Var, Fragment mVar) {
            ActivityC6903p.this.m890r();
        }

        @Override // tencent.p768y0.FragmentContainer
        /* renamed from: b */
        public View mo843b(int i) {
            return ActivityC6903p.this.findViewById(i);
        }

        @Override // tencent.p768y0.FragmentContainer
        /* renamed from: c */
        public boolean mo842c() {
            Window window = ActivityC6903p.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // tencent.p768y0.FragmentHostCallback
        /* renamed from: d */
        public void mo814d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            ActivityC6903p.this.dump(str, null, printWriter, strArr);
        }

        @Override // tencent.p052b1.LifecycleOwner
        /* renamed from: e */
        public Lifecycle mo839e() {
            return ActivityC6903p.this.f26071i;
        }

        @Override // tencent.p768y0.FragmentHostCallback
        /* renamed from: f */
        public ActivityC6903p mo813f() {
            return ActivityC6903p.this;
        }

        @Override // tencent.p146e.OnBackPressedDispatcherOwner
        /* renamed from: g */
        public OnBackPressedDispatcher mo887g() {
            return ActivityC6903p.this.f45f;
        }

        @Override // tencent.p209g.ActivityResultRegistryOwner
        /* renamed from: i */
        public ActivityResultRegistry mo886i() {
            return ActivityC6903p.this.f46g;
        }

        @Override // tencent.p768y0.FragmentHostCallback
        /* renamed from: j */
        public LayoutInflater mo812j() {
            return ActivityC6903p.this.getLayoutInflater().cloneInContext(ActivityC6903p.this);
        }

        @Override // tencent.p768y0.FragmentHostCallback
        /* renamed from: k */
        public boolean mo811k(Fragment mVar) {
            return !ActivityC6903p.this.isFinishing();
        }

        @Override // tencent.p768y0.FragmentHostCallback
        /* renamed from: l */
        public void mo810l() {
            ActivityC6903p.this.mo889t();
        }

        @Override // tencent.p052b1.ViewModelStoreOwner
        /* renamed from: s */
        public ViewModelStore mo837s() {
            return ActivityC6903p.this.mo837s();
        }
    }

    public ActivityC6903p() {
        C6904a aVar = new C6904a();
        AppOpsManagerCompat.m9003e(aVar, "callbacks == null");
        this.f26070h = new FragmentController(aVar);
        this.f43d.f11151b.m7956b("android:support:fragments", new FragmentActivity(this));
        m12550m(new C6901o(this));
    }

    /* renamed from: q */
    public static boolean m891q(FragmentManager b0Var, Lifecycle.EnumC0984b bVar) {
        Lifecycle.EnumC0984b bVar2 = Lifecycle.EnumC0984b.STARTED;
        boolean z = false;
        for (Fragment mVar : b0Var.m1079M()) {
            if (mVar != null) {
                FragmentHostCallback<?> yVar = mVar.f26026s;
                if ((yVar == null ? null : yVar.mo813f()) != null) {
                    z |= m891q(mVar.m970A(), bVar);
                }
                FragmentViewLifecycleOwner v0Var = mVar.f26004Z;
                if (v0Var != null) {
                    v0Var.m840b();
                    if (v0Var.f26134b.f5703b.compareTo(bVar2) >= 0) {
                        LifecycleRegistry hVar = mVar.f26004Z.f26134b;
                        hVar.m9809d("setCurrentState");
                        hVar.m9806g(bVar);
                        z = true;
                    }
                }
                if (mVar.f26003Y.f5703b.compareTo(bVar2) >= 0) {
                    LifecycleRegistry hVar2 = mVar.f26003Y;
                    hVar2.m9809d("setCurrentState");
                    hVar2.m9806g(bVar);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // tencent.p147e0.ActivityCompat.AbstractC1678a
    @Deprecated
    /* renamed from: a */
    public final void mo893a(int i) {
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f26072j);
        printWriter.print(" mResumed=");
        printWriter.print(this.f26073k);
        printWriter.print(" mStopped=");
        printWriter.print(this.f26074l);
        if (getApplication() != null) {
            LoaderManager.m9560b(this).mo9559a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f26070h.f26136a.f26167d.m1029y(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f26070h.m836a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f26070h.m836a();
        super.onConfigurationChanged(configuration);
        this.f26070h.f26136a.f26167d.m1045k(configuration);
    }

    @Override // androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26071i.m9808e(Lifecycle.EnumC0983a.ON_CREATE);
        this.f26070h.f26136a.f26167d.m1041m();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        FragmentController wVar = this.f26070h;
        return onCreatePanelMenu | wVar.f26136a.f26167d.m1040n(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.f26070h.f26136a.f26167d.f25847f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f26070h.f26136a.f26167d.m1039o();
        this.f26071i.m9808e(Lifecycle.EnumC0983a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f26070h.f26136a.f26167d.m1038p();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f26070h.f26136a.f26167d.m1036r(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.f26070h.f26136a.f26167d.m1043l(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.f26070h.f26136a.f26167d.m1037q(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.f26070h.m836a();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.f26070h.f26136a.f26167d.m1035s(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f26073k = false;
        this.f26070h.f26136a.f26167d.m1031w(5);
        this.f26071i.m9808e(Lifecycle.EnumC0983a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.f26070h.f26136a.f26167d.m1033u(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f26071i.m9808e(Lifecycle.EnumC0983a.ON_RESUME);
        FragmentManager b0Var = this.f26070h.f26136a.f26167d;
        b0Var.f25832B = false;
        b0Var.f25833C = false;
        b0Var.f25840J.f25906g = false;
        b0Var.m1031w(7);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            return super.onPreparePanel(0, view, menu) | this.f26070h.f26136a.f26167d.m1032v(menu);
        }
        return super.onPreparePanel(i, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f26070h.m836a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f26070h.m836a();
        super.onResume();
        this.f26073k = true;
        this.f26070h.f26136a.f26167d.m1089C(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.f26070h.m836a();
        super.onStart();
        this.f26074l = false;
        if (!this.f26072j) {
            this.f26072j = true;
            FragmentManager b0Var = this.f26070h.f26136a.f26167d;
            b0Var.f25832B = false;
            b0Var.f25833C = false;
            b0Var.f25840J.f25906g = false;
            b0Var.m1031w(4);
        }
        this.f26070h.f26136a.f26167d.m1089C(true);
        this.f26071i.m9808e(Lifecycle.EnumC0983a.ON_START);
        FragmentManager b0Var2 = this.f26070h.f26136a.f26167d;
        b0Var2.f25832B = false;
        b0Var2.f25833C = false;
        b0Var2.f25840J.f25906g = false;
        b0Var2.m1031w(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f26070h.m836a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f26074l = true;
        do {
        } while (m891q(m892p(), Lifecycle.EnumC0984b.CREATED));
        FragmentManager b0Var = this.f26070h.f26136a.f26167d;
        b0Var.f25833C = true;
        b0Var.f25840J.f25906g = true;
        b0Var.m1031w(4);
        this.f26071i.m9808e(Lifecycle.EnumC0983a.ON_STOP);
    }

    /* renamed from: p */
    public FragmentManager m892p() {
        return this.f26070h.f26136a.f26167d;
    }

    @Deprecated
    /* renamed from: r */
    public void m890r() {
    }

    @Deprecated
    /* renamed from: t */
    public void mo889t() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.f26070h.f26136a.f26167d.f25847f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
