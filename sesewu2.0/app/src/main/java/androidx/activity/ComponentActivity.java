package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ReportFragment;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p146e.OnBackPressedDispatcherOwner;
import tencent.p147e0.ActivityC1683e;
import tencent.p148e1.C1685a;
import tencent.p178f.ContextAwareHelper;
import tencent.p178f.OnContextAvailableListener;
import tencent.p209g.ActivityResultRegistry;
import tencent.p209g.ActivityResultRegistryOwner;
import tencent.p304j1.SavedStateRegistry;
import tencent.p304j1.SavedStateRegistryController;
import tencent.p304j1.SavedStateRegistryOwner;

/* loaded from: classes.dex */
public class ComponentActivity extends ActivityC1683e implements LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner {

    /* renamed from: c */
    public final LifecycleRegistry f42c;

    /* renamed from: d */
    public final SavedStateRegistryController f43d;

    /* renamed from: e */
    public ViewModelStore f44e;

    /* renamed from: b */
    public final ContextAwareHelper f41b = new ContextAwareHelper();

    /* renamed from: f */
    public final OnBackPressedDispatcher f45f = new OnBackPressedDispatcher(new RunnableC0014a());

    /* renamed from: g */
    public final ActivityResultRegistry f46g = new C0015b();

    /* renamed from: androidx.activity.ComponentActivity$a */
    /* loaded from: classes.dex */
    public class RunnableC0014a implements Runnable {
        public RunnableC0014a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$b */
    /* loaded from: classes.dex */
    public class C0015b extends ActivityResultRegistry {
        public C0015b() {
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$c */
    /* loaded from: classes.dex */
    public class C0016c implements SavedStateRegistry.AbstractC2532b {
        public C0016c() {
        }

        @Override // tencent.p304j1.SavedStateRegistry.AbstractC2532b
        @SuppressLint({"SyntheticAccessor"})
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            ActivityResultRegistry dVar = ComponentActivity.this.f46g;
            Objects.requireNonNull(dVar);
            bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(dVar.f9470c.values()));
            bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(dVar.f9470c.keySet()));
            bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(dVar.f9472e));
            bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) dVar.f9475h.clone());
            bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", dVar.f9468a);
            return bundle;
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$d */
    /* loaded from: classes.dex */
    public class C0017d implements OnContextAvailableListener {
        public C0017d() {
        }

        @Override // tencent.p178f.OnContextAvailableListener
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: a */
        public void mo894a(Context context) {
            Bundle a = ComponentActivity.this.f43d.f11151b.m7957a("android:support:activity-result");
            if (a != null) {
                ActivityResultRegistry dVar = ComponentActivity.this.f46g;
                Objects.requireNonNull(dVar);
                ArrayList<Integer> integerArrayList = a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                ArrayList<String> stringArrayList = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                if (!(stringArrayList == null || integerArrayList == null)) {
                    dVar.f9472e = a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    dVar.f9468a = (Random) a.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                    dVar.f9475h.putAll(a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                    for (int i = 0; i < stringArrayList.size(); i++) {
                        String str = stringArrayList.get(i);
                        if (dVar.f9470c.containsKey(str)) {
                            Integer remove = dVar.f9470c.remove(str);
                            if (!dVar.f9475h.containsKey(str)) {
                                dVar.f9469b.remove(remove);
                            }
                        }
                        int intValue = integerArrayList.get(i).intValue();
                        String str2 = stringArrayList.get(i);
                        dVar.f9469b.put(Integer.valueOf(intValue), str2);
                        dVar.f9470c.put(str2, Integer.valueOf(intValue));
                    }
                }
            }
        }
    }

    /* renamed from: androidx.activity.ComponentActivity$e */
    /* loaded from: classes.dex */
    public static final class C0018e {

        /* renamed from: a */
        public ViewModelStore f47a;
    }

    public ComponentActivity() {
        LifecycleRegistry hVar = new LifecycleRegistry(this);
        this.f42c = hVar;
        SavedStateRegistryController bVar = new SavedStateRegistryController(this);
        this.f43d = bVar;
        new AtomicInteger();
        if (hVar != null) {
            hVar.mo9812a(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.3
                @Override // tencent.p052b1.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
                    if (aVar == Lifecycle.EnumC0983a.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View peekDecorView = window != null ? window.peekDecorView() : null;
                        if (peekDecorView != null) {
                            peekDecorView.cancelPendingInputEvents();
                        }
                    }
                }
            });
            hVar.mo9812a(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.4
                @Override // tencent.p052b1.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
                    if (aVar == Lifecycle.EnumC0983a.ON_DESTROY) {
                        ComponentActivity.this.f41b.f8602b = null;
                        if (!ComponentActivity.this.isChangingConfigurations()) {
                            ComponentActivity.this.mo837s().m9795a();
                        }
                    }
                }
            });
            hVar.mo9812a(new LifecycleEventObserver() { // from class: androidx.activity.ComponentActivity.5
                @Override // tencent.p052b1.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
                    ComponentActivity.this.m12549n();
                    LifecycleRegistry hVar2 = ComponentActivity.this.f42c;
                    hVar2.m9809d("removeObserver");
                    hVar2.f5702a.mo4463j(this);
                }
            });
            bVar.f11151b.m7956b("android:support:activity-result", new C0016c());
            m12550m(new C0017d());
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        m12548o();
        super.addContentView(view, layoutParams);
    }

    @Override // tencent.p052b1.LifecycleOwner
    /* renamed from: e */
    public Lifecycle mo839e() {
        return this.f42c;
    }

    @Override // tencent.p146e.OnBackPressedDispatcherOwner
    /* renamed from: g */
    public final OnBackPressedDispatcher mo887g() {
        return this.f45f;
    }

    @Override // tencent.p304j1.SavedStateRegistryOwner
    /* renamed from: h */
    public final SavedStateRegistry mo838h() {
        return this.f43d.f11151b;
    }

    @Override // tencent.p209g.ActivityResultRegistryOwner
    /* renamed from: i */
    public final ActivityResultRegistry mo886i() {
        return this.f46g;
    }

    /* renamed from: m */
    public final void m12550m(OnContextAvailableListener bVar) {
        ContextAwareHelper aVar = this.f41b;
        if (aVar.f8602b != null) {
            bVar.mo894a(aVar.f8602b);
        }
        aVar.f8601a.add(bVar);
    }

    /* renamed from: n */
    public void m12549n() {
        if (this.f44e == null) {
            C0018e eVar = (C0018e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.f44e = eVar.f47a;
            }
            if (this.f44e == null) {
                this.f44e = new ViewModelStore();
            }
        }
    }

    /* renamed from: o */
    public final void m12548o() {
        getWindow().getDecorView().setTag(R.id.view_tree_lifecycle_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_view_model_store_owner, this);
        getWindow().getDecorView().setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.f46g.m8527a(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f45f.m12547a();
    }

    @Override // tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f43d.m7953a(bundle);
        ContextAwareHelper aVar = this.f41b;
        aVar.f8602b = this;
        for (OnContextAvailableListener bVar : aVar.f8601a) {
            bVar.mo894a(this);
        }
        super.onCreate(bundle);
        ReportFragment.m9797c(this);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (!this.f46g.m8527a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0018e eVar;
        ViewModelStore tVar = this.f44e;
        if (tVar == null && (eVar = (C0018e) getLastNonConfigurationInstance()) != null) {
            tVar = eVar.f47a;
        }
        if (tVar == null) {
            return null;
        }
        C0018e eVar2 = new C0018e();
        eVar2.f47a = tVar;
        return eVar2;
    }

    @Override // tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        LifecycleRegistry hVar = this.f42c;
        if (hVar instanceof LifecycleRegistry) {
            Lifecycle.EnumC0984b bVar = Lifecycle.EnumC0984b.CREATED;
            hVar.m9809d("setCurrentState");
            hVar.m9806g(bVar);
        }
        super.onSaveInstanceState(bundle);
        this.f43d.m7952b(bundle);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C1685a.m8971e()) {
                Trace.beginSection("reportFullyDrawn() for " + getComponentName());
            }
            super.reportFullyDrawn();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // tencent.p052b1.ViewModelStoreOwner
    /* renamed from: s */
    public ViewModelStore mo837s() {
        if (getApplication() != null) {
            m12549n();
            return this.f44e;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m12548o();
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        m12548o();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        m12548o();
        super.setContentView(view, layoutParams);
    }
}
