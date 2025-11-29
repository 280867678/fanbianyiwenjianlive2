package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import androidx.savedstate.Recreator;
import java.util.Map;

@SuppressLint({"RestrictedApi"})
/* renamed from: androidx.savedstate.b */
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: b */
    private static final String f8334b = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    @Nullable

    /* renamed from: d */
    private Bundle f8337d;

    /* renamed from: e */
    private boolean f8338e;

    /* renamed from: f */
    private Recreator.C1090a f8339f;

    /* renamed from: c */
    private SafeIterableMap<String, AbstractC1093b> f8336c = new SafeIterableMap<>();

    /* renamed from: a */
    boolean f8335a = true;

    /* compiled from: SavedStateRegistry.java */
    /* renamed from: androidx.savedstate.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1092a {
        /* renamed from: a */
        void m35847a(@NonNull SavedStateRegistryOwner dVar);
    }

    /* compiled from: SavedStateRegistry.java */
    /* renamed from: androidx.savedstate.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1093b {
        @NonNull
        /* renamed from: a */
        Bundle mo35846a();
    }

    @Nullable
    @MainThread
    /* renamed from: a */
    public Bundle m35850a(@NonNull String str) {
        if (this.f8338e) {
            Bundle bundle = this.f8337d;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f8337d.remove(str);
            if (this.f8337d.isEmpty()) {
                this.f8337d = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    @MainThread
    /* renamed from: a */
    public void m35849a(@NonNull String str, @NonNull AbstractC1093b bVar) {
        if (this.f8336c.mo43864a(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    @MainThread
    /* renamed from: b */
    public void m35848b(@NonNull String str) {
        this.f8336c.mo43862b(str);
    }

    @MainThread
    /* renamed from: a */
    public boolean m35854a() {
        return this.f8338e;
    }

    @MainThread
    /* renamed from: a */
    public void m35851a(@NonNull Class<? extends AbstractC1092a> cls) {
        if (this.f8335a) {
            if (this.f8339f == null) {
                this.f8339f = new Recreator.C1090a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f8339f.m35855a(cls.getName());
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: a */
    public void m35852a(@NonNull Lifecycle lifecycle, @Nullable Bundle bundle) {
        if (!this.f8338e) {
            if (bundle != null) {
                this.f8337d = bundle.getBundle(f8334b);
            }
            lifecycle.mo37155a(new GenericLifecycleObserver() { // from class: androidx.savedstate.SavedStateRegistry$1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        SavedStateRegistry.this.f8335a = true;
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        SavedStateRegistry.this.f8335a = false;
                    }
                }
            });
            this.f8338e = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: a */
    public void m35853a(@NonNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f8337d;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        SafeIterableMap<String, AbstractC1093b>.C0047d c = this.f8336c.m43860c();
        while (c.hasNext()) {
            Map.Entry next = c.next();
            bundle2.putBundle((String) next.getKey(), ((AbstractC1093b) next.getValue()).mo35846a());
        }
        bundle.putBundle(f8334b, bundle2);
    }
}
