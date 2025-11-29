package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class Recreator implements GenericLifecycleObserver {

    /* renamed from: a */
    static final String f6943a = "classes_to_restore";

    /* renamed from: b */
    static final String f6944b = "androidx.savedstate.Restarter";

    /* renamed from: c */
    private final SavedStateRegistryOwner f6945c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Recreator(SavedStateRegistryOwner dVar) {
        this.f6945c = dVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            kVar.getLifecycle().mo33469b(this);
            Bundle a = this.f6945c.getSavedStateRegistry().m31864a(f6944b);
            if (a != null) {
                ArrayList<String> stringArrayList = a.getStringArrayList(f6943a);
                if (stringArrayList != null) {
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        m31871a(it.next());
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }

    /* renamed from: a */
    private void m31871a(String str) {
        Class cls;
        try {
            try {
                Constructor declaredConstructor = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AbstractC0931a.class).getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    ((SavedStateRegistry.AbstractC0931a) declaredConstructor.newInstance(new Object[0])).m31861a(this.f6945c);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to instantiate " + str, e);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalStateException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("Class " + str + " wasn't found", e3);
        }
    }

    /* renamed from: androidx.savedstate.Recreator$a */
    /* loaded from: classes.dex */
    static final class C0929a implements SavedStateRegistry.AbstractC0932b {

        /* renamed from: a */
        final Set<String> f6946a = new HashSet();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0929a(SavedStateRegistry bVar) {
            bVar.m31863a(Recreator.f6944b, this);
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC0932b
        @NonNull
        /* renamed from: a */
        public Bundle mo31860a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(Recreator.f6943a, new ArrayList<>(this.f6946a));
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m31870a(String str) {
            this.f6946a.add(str);
        }
    }
}
