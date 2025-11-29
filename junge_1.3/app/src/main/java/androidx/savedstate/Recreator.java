package androidx.savedstate;

import a.n.d;
import a.n.e;
import a.n.g;
import a.n.h;
import a.s.a;
import a.s.c;
import android.annotation.SuppressLint;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class Recreator implements e {

    /* renamed from: a  reason: collision with root package name */
    public final c f1938a;

    public Recreator(c cVar) {
        this.f1938a = cVar;
    }

    @Override // a.n.e
    public void d(g gVar, d.a aVar) {
        Class cls;
        if (aVar == d.a.ON_CREATE) {
            ((h) gVar.a()).f1152a.d(this);
            a d2 = this.f1938a.d();
            if (d2.f1368c) {
                Bundle bundle = d2.f1367b;
                Bundle bundle2 = null;
                if (bundle != null) {
                    bundle2 = bundle.getBundle("androidx.savedstate.Restarter");
                    d2.f1367b.remove("androidx.savedstate.Restarter");
                    if (d2.f1367b.isEmpty()) {
                        d2.f1367b = null;
                    }
                }
                if (bundle2 != null) {
                    ArrayList<String> stringArrayList = bundle2.getStringArrayList("classes_to_restore");
                    if (stringArrayList != null) {
                        Iterator<String> it = stringArrayList.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            try {
                                try {
                                    Constructor declaredConstructor = Class.forName(next, false, Recreator.class.getClassLoader()).asSubclass(a.AbstractC0029a.class).getDeclaredConstructor(new Class[0]);
                                    declaredConstructor.setAccessible(true);
                                    try {
                                        ((a.AbstractC0029a) declaredConstructor.newInstance(new Object[0])).a(this.f1938a);
                                    } catch (Exception e2) {
                                        throw new RuntimeException(b.a.a.a.a.e("Failed to instantiate ", next), e2);
                                    }
                                } catch (NoSuchMethodException e3) {
                                    StringBuilder i = b.a.a.a.a.i("Class");
                                    i.append(cls.getSimpleName());
                                    i.append(" must have default constructor in order to be automatically recreated");
                                    throw new IllegalStateException(i.toString(), e3);
                                }
                            } catch (ClassNotFoundException e4) {
                                throw new RuntimeException(b.a.a.a.a.f("Class ", next, " wasn't found"), e4);
                            }
                        }
                        return;
                    }
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                return;
            }
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
