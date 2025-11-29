package com.lody.virtual.helper.compat;

import android.os.Parcelable;
import java.lang.reflect.Method;
import java.util.List;
import mirror.RefConstructor;
import mirror.android.content.p388pm.ParceledListSlice;
import mirror.android.content.p388pm.ParceledListSliceJBMR2;

/* loaded from: classes2.dex */
public class ParceledListSliceCompat {
    public static Object create(List list) {
        RefConstructor<Parcelable> refConstructor = ParceledListSliceJBMR2.ctor;
        if (refConstructor != null) {
            return refConstructor.newInstance(list);
        }
        Parcelable newInstance = ParceledListSlice.ctor.newInstance();
        for (Object obj : list) {
            ParceledListSlice.append.call(newInstance, obj);
        }
        ParceledListSlice.setLastSlice.call(newInstance, true);
        return newInstance;
    }

    public static boolean isReturnParceledListSlice(Method method) {
        return method != null && method.getReturnType() == ParceledListSlice.TYPE;
    }
}
