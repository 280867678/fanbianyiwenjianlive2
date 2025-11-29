package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p304j1.SavedStateRegistry;
import tencent.p304j1.SavedStateRegistryOwner;
import tencent.p583s1.outline;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class Recreator implements LifecycleEventObserver {

    /* renamed from: a */
    public final SavedStateRegistryOwner f1124a;

    /* renamed from: androidx.savedstate.Recreator$a */
    /* loaded from: classes.dex */
    public static final class C0200a implements SavedStateRegistry.AbstractC2532b {

        /* renamed from: a */
        public final Set<String> f1125a = new HashSet();

        public C0200a(SavedStateRegistry aVar) {
            aVar.m7956b("androidx.savedstate.Restarter", this);
        }

        @Override // tencent.p304j1.SavedStateRegistry.AbstractC2532b
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f1125a));
            return bundle;
        }
    }

    public Recreator(SavedStateRegistryOwner cVar) {
        this.f1124a = cVar;
    }

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        Class cls;
        if (aVar == Lifecycle.EnumC0983a.ON_CREATE) {
            LifecycleRegistry hVar = (LifecycleRegistry) gVar.mo839e();
            hVar.m9809d("removeObserver");
            hVar.f5702a.mo4463j(this);
            Bundle a = this.f1124a.mo838h().m7957a("androidx.savedstate.Restarter");
            if (a != null) {
                ArrayList<String> stringArrayList = a.getStringArrayList("classes_to_restore");
                if (stringArrayList != null) {
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        try {
                            try {
                                Constructor declaredConstructor = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(SavedStateRegistry.AbstractC2531a.class).getDeclaredConstructor(new Class[0]);
                                declaredConstructor.setAccessible(true);
                                try {
                                    ((SavedStateRegistry.AbstractC2531a) declaredConstructor.newInstance(new Object[0])).mo7954a(this.f1124a);
                                } catch (Exception e) {
                                    throw new RuntimeException(outline.m3662D("Failed to instantiate ", next), e);
                                }
                            } catch (NoSuchMethodException e2) {
                                StringBuilder T = outline.m3646T("Class");
                                T.append(cls.getSimpleName());
                                T.append(" must have default constructor in order to be automatically recreated");
                                throw new IllegalStateException(T.toString(), e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            throw new RuntimeException(outline.m3661E("Class ", next, " wasn't found"), e3);
                        }
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
