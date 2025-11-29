package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.b7 */
/* loaded from: classes6.dex */
public class C1239b7 {
    public static final Map<Class<? extends AbstractC2101z6>, AbstractC2101z6> OooO00o = new ArrayMap();
    public static final Map<Class<? extends AbstractC2101z6>, WeakReference<AbstractC2101z6>> OooO0O0 = new ArrayMap();
    public static final Set<Class<? extends AbstractC2101z6>> OooO0OO = new ArraySet();

    /* renamed from: com.google.android.exoplayer2.util.b7$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 implements Comparator<AbstractC2101z6> {
        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public int compare(AbstractC2101z6 z6Var, AbstractC2101z6 z6Var2) {
            return C2102z7.OooO0Oo().get(z6Var2.getClass()).OooOOO0() - C2102z7.OooO0Oo().get(z6Var.getClass()).OooOOO0();
        }
    }

    static {
        for (Map.Entry<Object, C2065y7> entry : C2102z7.OooO0Oo().entrySet()) {
            if (entry.getValue().OooOoO0()) {
                if (entry.getKey() instanceof String) {
                    OooO0OO.add(OooO0O0((String) entry.getKey()));
                } else {
                    OooO0OO.add((Class) entry.getKey());
                }
            }
        }
    }

    public static AbstractC2101z6 OooO00o(Class<? extends AbstractC2101z6> cls) {
        AbstractC2101z6 z6Var = OooO00o.get(cls);
        if (z6Var == null && OooO0O0.containsKey(cls)) {
            z6Var = OooO0O0.get(cls).get();
        }
        if (z6Var == null) {
            synchronized (C1239b7.class) {
                z6Var = OooO00o.get(cls);
                if (z6Var == null && OooO0O0.containsKey(cls)) {
                    z6Var = OooO0O0.get(cls).get();
                }
                if (z6Var == null) {
                    C2065y7 y7Var = C2102z7.OooO0Oo().get(cls);
                    if (y7Var == null) {
                        y7Var = C2065y7.OooO0o0(C2065y7.OooOo);
                        y7Var.OooO00o(cls, null, 0, false, 0);
                        C2102z7.OooO0Oo().put(cls, y7Var);
                    }
                    AbstractC2101z6 z6Var2 = null;
                    if (y7Var.OooOOOO() != null) {
                        z6Var2 = (AbstractC2101z6) y7Var.OooOOOO().OooO00o(null);
                    }
                    if (z6Var2 == null) {
                        z6Var2 = (AbstractC2101z6) C1314d8.OooO00o(cls, new Object[0]);
                    }
                    if (y7Var.OooO0oO() == 2) {
                        OooO00o.put(cls, z6Var2);
                    } else if (y7Var.OooO0oO() == 1) {
                        OooO0O0.put(cls, new WeakReference<>(z6Var2));
                    }
                    z6Var = z6Var2;
                }
            }
        }
        return z6Var;
    }

    public static Class<? extends AbstractC2101z6> OooO0O0(String str) {
        C2065y7 y7Var = C2102z7.OooO0Oo().get(str);
        if (y7Var != null) {
            return y7Var.OooOOO();
        }
        return null;
    }

    @NonNull
    public static Queue<AbstractC2101z6> OooO0OO(@NonNull C2065y7 y7Var) {
        ArraySet<Class> arraySet = new ArraySet(OooO0OO);
        Class<? extends AbstractC2101z6>[] OooOO0o = y7Var.OooOO0o();
        if (OooOO0o != null) {
            arraySet.addAll(Arrays.asList(OooOO0o));
        }
        String[] OooOO0O = y7Var.OooOO0O();
        if (OooOO0O != null) {
            for (String str : OooOO0O) {
                arraySet.add(OooO0O0(str));
            }
        }
        PriorityQueue priorityQueue = new PriorityQueue(11, new OooO0O0());
        for (Class cls : arraySet) {
            priorityQueue.add(OooO00o(cls));
        }
        return priorityQueue;
    }
}
