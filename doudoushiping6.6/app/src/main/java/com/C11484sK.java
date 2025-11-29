package com;

import arm.d2;
import arm.e2;
import arm.z1;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;

/* compiled from: ۢۖۖۢۖۖۖۖۢۢۖۢۢۖۢۖۢۖۢۖۖۢۖۖۖۢۢۢۖۖ */
/* renamed from: com.sK */
/* loaded from: classes6.dex */
public class C11484sK {

    /* renamed from: a */
    public final Map<d2.a, List<z1>> f39296a;

    /* renamed from: a */
    public static void m33454a(List<z1> list, e2 e2Var, d2.a aVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C15816tq tqVar = list.get(size);
                if (tqVar != null) {
                    try {
                        int i = tqVar.f49071a;
                        if (i == 0) {
                            tqVar.f49072b.invoke(obj, new Object[0]);
                        } else if (i == 1) {
                            tqVar.f49072b.invoke(obj, e2Var);
                        } else if (i == 2) {
                            tqVar.f49072b.invoke(obj, e2Var, aVar);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e2) {
                        throw new RuntimeException("Failed to call observer method", e2.getCause());
                    }
                } else {
                    throw null;
                }
            }
        }
    }
}
