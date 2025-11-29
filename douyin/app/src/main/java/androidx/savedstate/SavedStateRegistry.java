package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.f;
import androidx.lifecycle.i;
import androidx.savedstate.Recreator;
import java.util.Map;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class SavedStateRegistry {
    private static final String f = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Bundle f1939b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1940c;

    /* renamed from: d  reason: collision with root package name */
    private Recreator.a f1941d;

    /* renamed from: a  reason: collision with root package name */
    private b.a.a.c.b<String, b> f1938a = new b.a.a.c.b<>();
    boolean e = true;

    /* loaded from: classes.dex */
    public interface a {
        void a(@NonNull c cVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        @NonNull
        Bundle saveState();
    }

    @Nullable
    @MainThread
    public Bundle a(@NonNull String str) {
        if (this.f1940c) {
            Bundle bundle = this.f1939b;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            this.f1939b.remove(str);
            if (this.f1939b.isEmpty()) {
                this.f1939b = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    @MainThread
    public void b(@NonNull String str) {
        this.f1938a.remove(str);
    }

    @MainThread
    public void a(@NonNull String str, @NonNull b bVar) {
        if (this.f1938a.b(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    @MainThread
    public boolean a() {
        return this.f1940c;
    }

    @MainThread
    public void a(@NonNull Class<? extends a> cls) {
        if (this.e) {
            if (this.f1941d == null) {
                this.f1941d = new Recreator.a(this);
            }
            try {
                cls.getDeclaredConstructor(new Class[0]);
                this.f1941d.a(cls.getName());
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    public void a(@NonNull Lifecycle lifecycle, @Nullable Bundle bundle) {
        if (!this.f1940c) {
            if (bundle != null) {
                this.f1939b = bundle.getBundle(f);
            }
            lifecycle.a(new f() { // from class: androidx.savedstate.SavedStateRegistry.1
                @Override // androidx.lifecycle.g
                public void onStateChanged(i iVar, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        SavedStateRegistry.this.e = true;
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        SavedStateRegistry.this.e = false;
                    }
                }
            });
            this.f1940c = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already restored.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    public void a(@NonNull Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f1939b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        b.a.a.c.b<String, b>.d c2 = this.f1938a.c();
        while (c2.hasNext()) {
            Map.Entry next = c2.next();
            bundle2.putBundle((String) next.getKey(), ((b) next.getValue()).saveState());
        }
        bundle.putBundle(f, bundle2);
    }
}
