package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class Recreator implements AbstractC0621f {

    /* renamed from: a */
    private final AbstractC0786b f3881a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.savedstate.Recreator$a */
    /* loaded from: classes.dex */
    public static final class C0781a implements SavedStateRegistry.AbstractC0784b {

        /* renamed from: a */
        final Set<String> f3882a = new HashSet();

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0781a(SavedStateRegistry savedStateRegistry) {
            savedStateRegistry.m23042d("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC0784b
        /* renamed from: a */
        public Bundle mo23039a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f3882a));
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m23046b(String str) {
            this.f3882a.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Recreator(AbstractC0786b abstractC0786b) {
        this.f3881a = abstractC0786b;
    }

    /* renamed from: h */
    private void m23047h(String str) {
        Class cls;
        try {
            try {
                Constructor declaredConstructor = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AbstractC0783a.class).getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    ((SavedStateRegistry.AbstractC0783a) declaredConstructor.newInstance(new Object[0])).mo23040a(this.f3881a);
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

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        if (enumC0619a == AbstractC0618e.EnumC0619a.ON_CREATE) {
            abstractC0623h.getLifecycle().mo23960c(this);
            Bundle m23045a = this.f3881a.getSavedStateRegistry().m23045a("androidx.savedstate.Restarter");
            if (m23045a == null) {
                return;
            }
            ArrayList<String> stringArrayList = m23045a.getStringArrayList("classes_to_restore");
            if (stringArrayList == null) {
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                m23047h(it.next());
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
