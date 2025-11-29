package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import androidx.core.p007os.UserManagerCompat;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.events.Publisher;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatInfo;
import com.google.firebase.internal.DataCollectionConfigStorage;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.platforminfo.KotlinDetector;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public class FirebaseApp {

    /* renamed from: a */
    public static final Object f26707a = new Object();

    /* renamed from: b */
    public static final Executor f26708b = new UiExecutor();

    /* renamed from: c */
    public static final Map<String, FirebaseApp> f26709c = new ArrayMap();

    /* renamed from: d */
    public final Context f26710d;

    /* renamed from: e */
    public final String f26711e;

    /* renamed from: f */
    public final FirebaseOptions f26712f;

    /* renamed from: g */
    public final ComponentRuntime f26713g;

    /* renamed from: j */
    public final Lazy<DataCollectionConfigStorage> f26716j;

    /* renamed from: h */
    public final AtomicBoolean f26714h = new AtomicBoolean(false);

    /* renamed from: i */
    public final AtomicBoolean f26715i = new AtomicBoolean();

    /* renamed from: k */
    public final List<BackgroundStateChangeListener> f26717k = new CopyOnWriteArrayList();

    /* renamed from: l */
    public final List<FirebaseAppLifecycleListener> f26718l = new CopyOnWriteArrayList();

    @KeepForSdk
    /* loaded from: classes2.dex */
    public interface BackgroundStateChangeListener {
        @KeepForSdk
        /* renamed from: a */
        void m16676a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(14)
    /* loaded from: classes2.dex */
    public static class GlobalBackgroundStateListener implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a */
        public static AtomicReference<GlobalBackgroundStateListener> f26719a = new AtomicReference<>();

        /* renamed from: b */
        public static void m16673b(Context context) {
            if (PlatformVersion.m24745a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f26719a.get() == null) {
                    GlobalBackgroundStateListener globalBackgroundStateListener = new GlobalBackgroundStateListener();
                    if (f26719a.compareAndSet(null, globalBackgroundStateListener)) {
                        BackgroundDetector.m24954a(application);
                        BackgroundDetector.m24955a().m24953a(globalBackgroundStateListener);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        /* renamed from: a */
        public void mo16674a(boolean z) {
            synchronized (FirebaseApp.f26707a) {
                Iterator it = new ArrayList(FirebaseApp.f26709c.values()).iterator();
                while (it.hasNext()) {
                    FirebaseApp firebaseApp = (FirebaseApp) it.next();
                    if (firebaseApp.f26714h.get()) {
                        firebaseApp.m16688a(z);
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class UiExecutor implements Executor {

        /* renamed from: a */
        public static final Handler f26720a = new Handler(Looper.getMainLooper());

        public UiExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            f26720a.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(24)
    /* loaded from: classes2.dex */
    public static class UserUnlockReceiver extends BroadcastReceiver {

        /* renamed from: a */
        public static AtomicReference<UserUnlockReceiver> f26721a = new AtomicReference<>();

        /* renamed from: b */
        public final Context f26722b;

        public UserUnlockReceiver(Context context) {
            this.f26722b = context;
        }

        /* renamed from: b */
        public static void m16670b(Context context) {
            if (f26721a.get() == null) {
                UserUnlockReceiver userUnlockReceiver = new UserUnlockReceiver(context);
                if (f26721a.compareAndSet(null, userUnlockReceiver)) {
                    context.registerReceiver(userUnlockReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (FirebaseApp.f26707a) {
                for (FirebaseApp firebaseApp : FirebaseApp.f26709c.values()) {
                    firebaseApp.m16680h();
                }
            }
            m16672a();
        }

        /* renamed from: a */
        public void m16672a() {
            this.f26722b.unregisterReceiver(this);
        }
    }

    public FirebaseApp(Context context, String str, FirebaseOptions firebaseOptions) {
        Preconditions.m24858a(context);
        this.f26710d = context;
        Preconditions.m24851b(str);
        this.f26711e = str;
        Preconditions.m24858a(firebaseOptions);
        this.f26712f = firebaseOptions;
        List<ComponentRegistrar> a = ComponentDiscovery.m16605a(context, ComponentDiscoveryService.class).m16606a();
        String a2 = KotlinDetector.m15465a();
        Executor executor = f26708b;
        Component[] componentArr = new Component[8];
        componentArr[0] = Component.m16626a(context, Context.class, new Class[0]);
        componentArr[1] = Component.m16626a(this, FirebaseApp.class, new Class[0]);
        componentArr[2] = Component.m16626a(firebaseOptions, FirebaseOptions.class, new Class[0]);
        componentArr[3] = LibraryVersionComponent.m15461a("fire-android", "");
        componentArr[4] = LibraryVersionComponent.m15461a("fire-core", "19.3.1");
        componentArr[5] = a2 != null ? LibraryVersionComponent.m15461a("kotlin", a2) : null;
        componentArr[6] = DefaultUserAgentPublisher.m15472a();
        componentArr[7] = DefaultHeartBeatInfo.m15611a();
        this.f26713g = new ComponentRuntime(executor, a, componentArr);
        this.f26716j = new Lazy<>(FirebaseApp$$Lambda$1.m16677a(this, context));
    }

    @NonNull
    /* renamed from: d */
    public static FirebaseApp m16684d() {
        FirebaseApp firebaseApp;
        synchronized (f26707a) {
            firebaseApp = f26709c.get("[DEFAULT]");
            if (firebaseApp == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.m24737a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return firebaseApp;
    }

    @NonNull
    /* renamed from: c */
    public Context m16685c() {
        m16687b();
        return this.f26710d;
    }

    @NonNull
    /* renamed from: e */
    public String m16683e() {
        m16687b();
        return this.f26711e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseApp)) {
            return false;
        }
        return this.f26711e.equals(((FirebaseApp) obj).m16683e());
    }

    @NonNull
    /* renamed from: f */
    public FirebaseOptions m16682f() {
        m16687b();
        return this.f26712f;
    }

    @KeepForSdk
    /* renamed from: g */
    public String m16681g() {
        return Base64Utils.m24764a(m16683e().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.m24764a(m16682f().m16667b().getBytes(Charset.defaultCharset()));
    }

    /* renamed from: h */
    public final void m16680h() {
        if (!UserManagerCompat.m39885a(this.f26710d)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m16683e());
            UserUnlockReceiver.m16670b(this.f26710d);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m16683e());
        this.f26713g.m16597a(m16678j());
    }

    public int hashCode() {
        return this.f26711e.hashCode();
    }

    @KeepForSdk
    /* renamed from: i */
    public boolean m16679i() {
        m16687b();
        return this.f26716j.get().m15476a();
    }

    @KeepForSdk
    @VisibleForTesting
    /* renamed from: j */
    public boolean m16678j() {
        return "[DEFAULT]".equals(m16683e());
    }

    public String toString() {
        return Objects.m24864a(this).m24861a(VUserManagerService.TAG_NAME, this.f26711e).m24861a("options", this.f26712f).toString();
    }

    /* renamed from: b */
    public final void m16687b() {
        Preconditions.m24849b(!this.f26715i.get(), "FirebaseApp was deleted");
    }

    @Nullable
    /* renamed from: a */
    public static FirebaseApp m16696a(@NonNull Context context) {
        synchronized (f26707a) {
            if (f26709c.containsKey("[DEFAULT]")) {
                return m16684d();
            }
            FirebaseOptions a = FirebaseOptions.m16668a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return m16695a(context, a);
        }
    }

    @NonNull
    /* renamed from: a */
    public static FirebaseApp m16695a(@NonNull Context context, @NonNull FirebaseOptions firebaseOptions) {
        return m16694a(context, firebaseOptions, "[DEFAULT]");
    }

    @NonNull
    /* renamed from: a */
    public static FirebaseApp m16694a(@NonNull Context context, @NonNull FirebaseOptions firebaseOptions, @NonNull String str) {
        FirebaseApp firebaseApp;
        GlobalBackgroundStateListener.m16673b(context);
        String a = m16689a(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f26707a) {
            boolean z = !f26709c.containsKey(a);
            Preconditions.m24849b(z, "FirebaseApp name " + a + " already exists!");
            Preconditions.m24857a(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, a, firebaseOptions);
            f26709c.put(a, firebaseApp);
        }
        firebaseApp.m16680h();
        return firebaseApp;
    }

    @KeepForSdk
    /* renamed from: a */
    public <T> T m16690a(Class<T> cls) {
        m16687b();
        return (T) this.f26713g.mo16564a(cls);
    }

    /* renamed from: a */
    public static /* synthetic */ DataCollectionConfigStorage m16692a(FirebaseApp firebaseApp, Context context) {
        return new DataCollectionConfigStorage(context, firebaseApp.m16681g(), (Publisher) firebaseApp.f26713g.mo16564a(Publisher.class));
    }

    /* renamed from: a */
    public final void m16688a(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        for (BackgroundStateChangeListener backgroundStateChangeListener : this.f26717k) {
            backgroundStateChangeListener.m16676a(z);
        }
    }

    /* renamed from: a */
    public static String m16689a(@NonNull String str) {
        return str.trim();
    }
}
