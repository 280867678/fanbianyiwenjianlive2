package com.bytedance.embedapplog.collector;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.embedapplog.IPicker;
import com.bytedance.embedapplog.b.e;
import com.bytedance.embedapplog.e.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashSet;

/* loaded from: classes.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b  reason: collision with root package name */
    private static int f1414b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static h f1415c = null;

    /* renamed from: d  reason: collision with root package name */
    private static h f1416d = null;

    /* renamed from: e  reason: collision with root package name */
    private static long f1417e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static String f1418f = null;

    /* renamed from: g  reason: collision with root package name */
    private static long f1419g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static String f1420h = null;

    /* renamed from: i  reason: collision with root package name */
    private static int f1421i = -1;

    /* renamed from: j  reason: collision with root package name */
    private static Object f1422j;

    /* renamed from: k  reason: collision with root package name */
    private static Object f1423k;
    private static final HashSet<Integer> l = new HashSet<>(8);

    /* renamed from: a  reason: collision with root package name */
    private final IPicker f1424a;

    public a(IPicker iPicker) {
        this.f1424a = iPicker;
    }

    public static h a(String str, String str2, long j2, String str3) {
        h hVar = new h();
        if (!TextUtils.isEmpty(str2)) {
            hVar.f1466k = str + m665("澟").intern() + str2;
        } else {
            hVar.f1466k = str;
        }
        hVar.f1434a = j2;
        hVar.f1464i = -1L;
        if (str3 == null) {
            str3 = "";
        }
        hVar.f1465j = str3;
        e.a(hVar);
        return hVar;
    }

    public static void a(Object obj) {
    }

    /* renamed from: ٌٌٌٍََََُُِِّّّّّّْٟٕٜٟٕٜٖٜٟٓٗٓٛٙٚٗٛٞٞٛٗ  reason: not valid java name and contains not printable characters */
    private static String m665(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28581));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48349));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23601));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌَََُُُُُِّْْْٜٖٕٟٔٗٗٞٗٛٓ٘ٛٚٛٚٛٓٙٓ  reason: not valid java name and contains not printable characters */
    private static int m666(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 529373862;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        l.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        l.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (f1416d != null) {
            a(f1423k);
        }
        h hVar = f1415c;
        if (hVar != null) {
            f1418f = hVar.f1466k;
            f1417e = System.currentTimeMillis();
            a(f1415c, f1417e);
            f1415c = null;
            if (!activity.isChild()) {
                f1421i = -1;
                f1422j = null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        f1415c = a(activity.getClass().getName(), "", System.currentTimeMillis(), f1418f);
        f1415c.l = !l.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        if (!activity.isChild()) {
            try {
                f1421i = activity.getWindow().getDecorView().hashCode();
                f1422j = activity;
            } catch (Exception e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        IPicker iPicker;
        f1414b++;
        if (f1414b == 1 && (iPicker = this.f1424a) != null) {
            iPicker.show(true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (f1418f != null) {
            f1414b--;
            if (f1414b <= 0) {
                f1418f = null;
                f1420h = null;
                f1419g = 0L;
                f1417e = 0L;
                IPicker iPicker = this.f1424a;
                if (iPicker != null) {
                    iPicker.show(false);
                }
            }
        }
    }

    public static h a(h hVar, long j2) {
        h hVar2 = (h) hVar.clone();
        hVar2.f1434a = j2;
        long j3 = j2 - hVar.f1434a;
        if (j3 >= 0) {
            hVar2.f1464i = j3;
        } else {
            com.bytedance.embedapplog.util.h.a(null);
        }
        e.a(hVar2);
        return hVar2;
    }
}
