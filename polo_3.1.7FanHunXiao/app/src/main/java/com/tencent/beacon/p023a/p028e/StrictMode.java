package com.tencent.beacon.p023a.p028e;

import android.content.Context;
import android.text.TextUtils;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.p023a.p026c.AppInfo;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.tencent.beacon.a.e.e */
/* loaded from: classes2.dex */
public class StrictMode {

    /* renamed from: a */
    public static AtomicBoolean f9891a = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m12891a(Context context) {
        if (!f9891a.get()) {
            return;
        }
        if (!AppInfo.m13027b(context, "android.permission.INTERNET") || !AppInfo.m13027b(context, DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            m12890a("当前无网络相关权限！");
        }
    }

    /* renamed from: a */
    public static void m12890a(String str) {
        ELog.m12904b("[strict]  " + str, new Object[0]);
        if (f9891a.get()) {
            throw new IllegalStateException("[strict] " + str);
        }
    }

    /* renamed from: a */
    public static void m12888a(Map map) {
        if (f9891a.get() && map != null) {
            for (Object obj : map.keySet()) {
                if (!(obj instanceof String)) {
                    m12890a("Key必须为String类型!");
                }
                if (!(map.get(obj) instanceof String)) {
                    m12890a("Value必须为String类型!");
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m12889a(String str, Object obj) {
        boolean z;
        if (obj instanceof String) {
            z = TextUtils.isEmpty((String) obj);
        } else {
            z = obj == null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(obj == null ? "=" : "!");
        sb.append("= null!");
        ELog.m12909a(sb.toString(), new Object[0]);
        if (!z || !f9891a.get()) {
            return z;
        }
        throw new NullPointerException(str + " == null!");
    }
}
