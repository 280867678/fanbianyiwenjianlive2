package com.huawei.agconnect.core.p302a;

import com.huawei.agconnect.core.C3188a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.agconnect.core.a.c */
/* loaded from: classes.dex */
public final class C3193c {

    /* renamed from: a */
    private Map<Class<?>, C3188a> f15264a = new HashMap();

    /* renamed from: b */
    private Map<Class<?>, Object> f15265b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3193c(List<C3188a> list) {
        if (list != null) {
            for (C3188a aVar : list) {
                this.f15264a.put(aVar.m9455a(), aVar);
            }
        }
    }
}
