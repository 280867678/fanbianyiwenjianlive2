package com.huawei.hms.framework.network.grs.local;

import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C3322a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.huawei.hms.framework.network.grs.local.b */
/* loaded from: classes.dex */
public class C3317b {

    /* renamed from: a */
    private static Map<String, C3317b> f15780a = new ConcurrentHashMap(16);

    /* renamed from: b */
    private AbstractC3316a f15781b;

    public C3317b(Context context) {
        m8789a(context);
        f15780a.put(context.getPackageName(), this);
    }

    /* renamed from: a */
    public static C3317b m8785a(String str) {
        return f15780a.get(str);
    }

    /* renamed from: a */
    public C3322a m8790a() {
        return this.f15781b.m8799a();
    }

    /* renamed from: a */
    public String m8786a(GrsBaseInfo grsBaseInfo, String str, String str2) {
        return this.f15781b.m8796a(grsBaseInfo, str, str2);
    }

    /* renamed from: a */
    public Map<String, String> m8787a(GrsBaseInfo grsBaseInfo, String str) {
        return this.f15781b.m8797a(grsBaseInfo, str);
    }

    /* renamed from: a */
    public void m8789a(Context context) {
        this.f15781b = new C3319d(context);
        if (!this.f15781b.m8793b()) {
            this.f15781b = new C3318c(context);
        }
    }

    /* renamed from: a */
    public void m8788a(GrsBaseInfo grsBaseInfo) {
        this.f15781b.m8798a(grsBaseInfo);
    }
}
