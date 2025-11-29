package com.huawei.updatesdk.p353a.p363b.p368d;

import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d;
import com.huawei.updatesdk.service.p371b.p372a.C3532c;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.updatesdk.a.b.d.a */
/* loaded from: classes.dex */
public class C3513a {

    /* renamed from: a */
    private static Map<String, Class> f16460a = new HashMap();

    static {
        f16460a.put("client.updateCheck", C3532c.class);
    }

    /* renamed from: a */
    public static C3518d m7658a(String str) throws InstantiationException, IllegalAccessException {
        Class cls = f16460a.get(str);
        if (cls != null) {
            return (C3518d) cls.newInstance();
        }
        throw new InstantiationException("ResponseBean class not found, method:" + str);
    }
}
