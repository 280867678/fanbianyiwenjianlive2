package com.tencent.beacon.a.e;

import android.content.Context;
import android.text.TextUtils;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.a.c.b;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: StrictMode.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static AtomicBoolean f5983a = new AtomicBoolean(false);

    public static void a(Context context) {
        if (!f5983a.get()) {
            return;
        }
        if (!b.b(context, "android.permission.INTERNET") || !b.b(context, DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)) {
            a("当前无网络相关权限！");
        }
    }

    public static void a(String str) {
        c.b("[strict]  " + str, new Object[0]);
        if (f5983a.get()) {
            throw new IllegalStateException("[strict] " + str);
        }
    }

    public static void a(Map map) {
        if (f5983a.get() && map != null) {
            for (Object obj : map.keySet()) {
                if (!(obj instanceof String)) {
                    a("Key必须为String类型!");
                }
                if (!(map.get(obj) instanceof String)) {
                    a("Value必须为String类型!");
                }
            }
        }
    }

    public static boolean a(String str, Object obj) {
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
        c.a(sb.toString(), new Object[0]);
        if (!z || !f5983a.get()) {
            return z;
        }
        throw new NullPointerException(str + " == null!");
    }
}
