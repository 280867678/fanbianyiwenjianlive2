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
    static final String f8329a = "classes_to_restore";

    /* renamed from: b */
    static final String f8330b = "androidx.savedstate.Restarter";

    /* renamed from: c */
    private final SavedStateRegistryOwner f8331c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Recreator(SavedStateRegistryOwner dVar) {
        this.f8331c = dVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            iVar.getLifecycle().mo37150b(this);
            Bundle a = this.f8331c.getSavedStateRegistry().m35850a(f8330b);
            if (a != null) {
                ArrayList<String> stringArrayList = a.getStringArrayList(f8329a);
                if (stringArrayList != null) {
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        m35856a(it.next());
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
    private void m35856a(String str) {
        Class cls;
        try {
            try {
                Constructor declaredConstructor = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AbstractC1092a.class).getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    ((SavedStateRegistry.AbstractC1092a) declaredConstructor.newInstance(new Object[0])).m35847a(this.f8331c);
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
    static final class C1090a implements SavedStateRegistry.AbstractC1093b {

        /* renamed from: a */
        final Set<String> f8332a = new HashSet();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C1090a(SavedStateRegistry bVar) {
            bVar.m35849a(Recreator.f8330b, this);
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC1093b
        @NonNull
        /* renamed from: a */
        public Bundle mo35846a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(Recreator.f8329a, new ArrayList<>(this.f8332a));
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m35855a(String str) {
            this.f8332a.add(str);
        }
    }
}
