package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0608f;
import androidx.lifecycle.AbstractC0610h;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class Recreator implements AbstractC0608f {

    /* renamed from: a */
    private final AbstractC0769b f3875a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.savedstate.Recreator$a */
    /* loaded from: classes.dex */
    public static final class C0764a implements SavedStateRegistry.AbstractC0767b {

        /* renamed from: a */
        final Set<String> f3876a = new HashSet();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0764a(SavedStateRegistry savedStateRegistry) {
            savedStateRegistry.mo4606d("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC0767b
        /* renamed from: a */
        public Bundle mo3611a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f3876a));
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void mo4602b(String str) {
            this.f3876a.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Recreator(AbstractC0769b abstractC0769b) {
        this.f3875a = abstractC0769b;
    }

    /* renamed from: h */
    private void m4465h(String str) {
        Class cls;
        try {
            try {
                Constructor declaredConstructor = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AbstractC0766a.class).getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    ((SavedStateRegistry.AbstractC0766a) declaredConstructor.newInstance(new Object[0])).mo3564a(this.f3875a);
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

    @Override // androidx.lifecycle.AbstractC0608f
    /* renamed from: c */
    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
        if (enumC0606a == AbstractC0605e.EnumC0606a.ON_CREATE) {
            abstractC0610h.getLifecycle().mo3580c(this);
            Bundle mo4603a = this.f3875a.getSavedStateRegistry().mo4603a("androidx.savedstate.Restarter");
            if (mo4603a == null) {
                return;
            }
            ArrayList<String> stringArrayList = mo4603a.getStringArrayList("classes_to_restore");
            if (stringArrayList == null) {
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                m4465h(it.next());
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
