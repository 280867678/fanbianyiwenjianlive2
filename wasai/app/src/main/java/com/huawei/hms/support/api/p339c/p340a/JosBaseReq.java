package com.huawei.hms.support.api.p339c.p340a;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;

/* renamed from: com.huawei.hms.support.api.c.a.e */
/* loaded from: classes.dex */
public class JosBaseReq implements IMessageEntity {
    @Packed

    /* renamed from: a */
    private String f16260a;
    @Packed

    /* renamed from: b */
    private String f16261b;

    /* renamed from: a */
    public void m8024a(String str) {
        this.f16260a = str;
    }

    /* renamed from: b */
    public void m8023b(String str) {
        this.f16261b = str;
    }
}
