package com.trend.lazyinject.lib.ipc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import com.trend.lazyinject.lib.log.LOG;
import com.trend.lazyinject.lib.utils.BundlerCompat;
import com.trend.lazyinject.lib.utils.ValidateUtil;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class BundleWrapper {
    /* renamed from: a */
    public static Bundle m7420a(Bundle bundle, Object[] objArr) {
        if (ValidateUtil.m7392a(objArr)) {
            return bundle;
        }
        int[] iArr = new int[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                iArr[i] = 0;
            } else if (obj instanceof Serializable) {
                iArr[i] = 1;
                bundle.putSerializable(m7422a(i), (Serializable) obj);
            } else if (obj instanceof Parcelable) {
                iArr[i] = 2;
                bundle.putParcelable(m7422a(i), (Parcelable) obj);
            } else if (obj instanceof IBinder) {
                iArr[i] = 3;
                BundlerCompat.m7398a(bundle, m7422a(i), (IBinder) obj);
            } else {
                LOG.m7410a("BundleWrapper", "find illegal arg type!");
                iArr[i] = 0;
            }
        }
        bundle.putIntArray("args_types", iArr);
        return bundle;
    }

    /* renamed from: b */
    public static Object m7418b(Bundle bundle) {
        int i;
        if (bundle == null || (i = bundle.getInt("ret_type", 0)) == 0) {
            return null;
        }
        if (i == 1) {
            return bundle.getSerializable("ret_value");
        }
        if (i == 2) {
            return bundle.getParcelable("ret_value");
        }
        if (i != 3) {
            return null;
        }
        return BundlerCompat.m7399a(bundle, "ret_value");
    }

    /* renamed from: a */
    public static Object[] m7421a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int[] intArray = bundle.getIntArray("args_types");
        if (ValidateUtil.m7393a(intArray)) {
            return null;
        }
        Object[] objArr = new Object[intArray.length];
        for (int i = 0; i < objArr.length; i++) {
            int i2 = intArray[i];
            if (i2 == 1) {
                objArr[i] = bundle.getSerializable(m7422a(i));
            } else if (i2 == 2) {
                objArr[i] = bundle.getParcelable(m7422a(i));
            } else if (i2 == 3) {
                objArr[i] = BundlerCompat.m7399a(bundle, m7422a(i));
            }
        }
        return objArr;
    }

    /* renamed from: a */
    public static Bundle m7419a(Object obj) {
        if (obj == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (obj instanceof Serializable) {
            bundle.putInt("ret_type", 1);
            bundle.putSerializable("ret_value", (Serializable) obj);
        } else if (obj instanceof Parcelable) {
            bundle.putInt("ret_type", 2);
            bundle.putParcelable("ret_value", (Parcelable) obj);
        } else if (obj instanceof IBinder) {
            bundle.putInt("ret_type", 3);
            BundlerCompat.m7398a(bundle, "ret_value", (IBinder) obj);
        } else {
            LOG.m7410a("BundleWrapper", "find illegal return type!");
            return null;
        }
        return bundle;
    }

    /* renamed from: a */
    public static String m7422a(int i) {
        return "arg_" + i;
    }
}
