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
    private static final String f6948b = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    @Nullable

    /* renamed from: d */
    private Bundle f6951d;

    /* renamed from: e */
    private boolean f6952e;

    /* renamed from: f */
    private Recreator.C0929a f6953f;

    /* renamed from: c */
    private SafeIterableMap<String, AbstractC0932b> f6950c = new SafeIterableMap<>();

    /* renamed from: a */
    boolean f6949a = true;

    /* compiled from: SavedStateRegistry.java */
    /* renamed from: androidx.savedstate.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0931a {
        /* renamed from: a */
        void m31861a(@NonNull SavedStateRegistryOwner dVar);
    }

    /* compiled from: SavedStateRegistry.java */
    /* renamed from: androidx.savedstate.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC0932b {
        @NonNull
        /* renamed from: a */
        Bundle mo31860a();
    }

    @Nullable
    @MainThread
    /* renamed from: a */
    public Bundle m31864a(@NonNull String str) {
        if (this.f6952e) {
            Bundle bundle = this.f6951d;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f6951d.remove(str);
            if (this.f6951d.isEmpty()) {
                this.f6951d = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    @MainThread
    /* renamed from: a */
    public void m31863a(@NonNull String str, @NonNull AbstractC0932b bVar) {
        if (this.f6950c.mo38931a(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    @MainThread
    /* renamed from: b */
    public void m31862b(@NonNull String str) {
        this.f6950c.mo38929b(str);
    }

    @MainThread
    /* renamed from: a */
    public boolean m31868a() {
        return this.f6952e;
    }

    @MainThread
    /* renamed from: a */
    public void m31865a(@NonNull Class<? extends AbstractC0931a> cls) {
        if (this.f6949a) {
            if (this.f6953f == null) {
                this.f6953f = new Recreator.C0929a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f6953f.m31870a(cls.getName());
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
    public void m31866a(@NonNull Lifecycle lifecycle, @Nullable Bundle bundle) {
        if (!this.f6952e) {
            if (bundle != null) {
                this.f6951d = bundle.getBundle(f6948b);
            }
            lifecycle.mo33474a(new GenericLifecycleObserver() { // from class: androidx.savedstate.SavedStateRegistry$1
                @Override // androidx.lifecycle.LifecycleEventObserver
                /* renamed from: a */
                public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        SavedStateRegistry.this.f6949a = true;
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        SavedStateRegistry.this.f6949a = false;
                    }
                }
            });
            this.f6952e = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: a */
    public void m31867a(@NonNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f6951d;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        SafeIterableMap<String, AbstractC0932b>.C0047d c = this.f6950c.m38927c();
        while (c.hasNext()) {
            Map.Entry next = c.next();
            bundle2.putBundle((String) next.getKey(), ((AbstractC0932b) next.getValue()).mo31860a());
        }
        bundle.putBundle(f6948b, bundle2);
    }
}
