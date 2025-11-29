package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.Recreator;
import java.util.Map;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {
    @Nullable

    /* renamed from: b */
    public Bundle f5764b;

    /* renamed from: c */
    public boolean f5765c;

    /* renamed from: d */
    public Recreator.SavedStateProvider f5766d;

    /* renamed from: a */
    public SafeIterableMap<String, SavedStateProvider> f5763a = new SafeIterableMap<>();

    /* renamed from: e */
    public boolean f5767e = true;

    /* loaded from: classes.dex */
    public interface AutoRecreated {
        /* renamed from: a */
        void mo36799a(@NonNull SavedStateRegistryOwner savedStateRegistryOwner);
    }

    /* loaded from: classes.dex */
    public interface SavedStateProvider {
        @NonNull
        /* renamed from: a */
        Bundle mo36798a();
    }

    @Nullable
    @MainThread
    /* renamed from: a */
    public Bundle m36801a(@NonNull String str) {
        if (this.f5765c) {
            Bundle bundle = this.f5764b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f5764b.remove(str);
            if (this.f5764b.isEmpty()) {
                this.f5764b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    @MainThread
    /* renamed from: a */
    public void m36800a(@NonNull String str, @NonNull SavedStateProvider savedStateProvider) {
        if (this.f5763a.mo41555b(str, savedStateProvider) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    @MainThread
    /* renamed from: a */
    public void m36802a(@NonNull Class<? extends AutoRecreated> cls) {
        if (this.f5767e) {
            if (this.f5766d == null) {
                this.f5766d = new Recreator.SavedStateProvider(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f5766d.m36805a(cls.getName());
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    @MainThread
    /* renamed from: a */
    public void m36803a(@NonNull Lifecycle lifecycle, @Nullable Bundle bundle) {
        if (!this.f5765c) {
            if (bundle != null) {
                this.f5764b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
            lifecycle.mo38242a(new GenericLifecycleObserver() { // from class: androidx.savedstate.SavedStateRegistry.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                /* renamed from: a */
                public void mo36196a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        SavedStateRegistry.this.f5767e = true;
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        SavedStateRegistry.this.f5767e = false;
                    }
                }
            });
            this.f5765c = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    @MainThread
    /* renamed from: a */
    public void m36804a(@NonNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f5764b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        SafeIterableMap<String, SavedStateProvider>.IteratorWithAdditions e = this.f5763a.m41554e();
        while (e.hasNext()) {
            Map.Entry next = e.next();
            bundle2.putBundle((String) next.getKey(), ((SavedStateProvider) next.getValue()).mo36798a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
