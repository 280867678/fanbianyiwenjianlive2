package com.huawei.updatesdk.service.p374d;

import com.huawei.updatesdk.service.p374d.C3539c;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.huawei.updatesdk.service.d.d */
/* loaded from: classes.dex */
public class C3542d extends ConcurrentHashMap<String, C3538b> {

    /* renamed from: a */
    private int f16581a;

    /* renamed from: com.huawei.updatesdk.service.d.d$a */
    /* loaded from: classes.dex */
    public enum EnumC3543a {
        INSTALL_TYPE
    }

    /* renamed from: a */
    public C3538b put(String str, C3538b bVar) {
        if (bVar == null) {
            return null;
        }
        if (-1 != bVar.m7513b()) {
            int i = this.f16581a + 1;
            this.f16581a = i;
            bVar.m7519a(i);
        }
        if (bVar.m7508e() == C3539c.EnumC3541b.INSTALL) {
            str = "pre_hispace_install_" + str;
        }
        super.remove(str);
        return (C3538b) super.put(str, bVar);
    }

    /* renamed from: a */
    public C3538b m7505a(String str, EnumC3543a aVar) {
        return (C3538b) super.get("pre_hispace_install_" + str);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return super.hashCode();
    }
}
