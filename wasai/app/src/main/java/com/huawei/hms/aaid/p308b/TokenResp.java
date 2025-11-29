package com.huawei.hms.aaid.p308b;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;

/* renamed from: com.huawei.hms.aaid.b.c */
/* loaded from: classes.dex */
public class TokenResp implements IMessageEntity {
    @Packed

    /* renamed from: b */
    private String f15360b;
    @Packed

    /* renamed from: a */
    private String f15359a = "";
    @Packed

    /* renamed from: c */
    private int f15361c = 0;

    /* renamed from: a */
    public String m9316a() {
        return this.f15359a;
    }

    /* renamed from: b */
    public int m9315b() {
        return this.f15361c;
    }

    /* renamed from: c */
    public String m9314c() {
        return this.f15360b;
    }
}
