package com.huawei.hms.support.api.p339c.p340a;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import java.util.List;

/* renamed from: com.huawei.hms.support.api.c.a.c */
/* loaded from: classes.dex */
public class DisconnectInfo implements IMessageEntity {
    @Packed

    /* renamed from: a */
    public List<String> f16258a;
    @Packed

    /* renamed from: b */
    public List<Object> f16259b;

    public DisconnectInfo() {
    }

    public DisconnectInfo(List<Object> list, List<String> list2) {
        this.f16259b = list;
        this.f16258a = list2;
    }
}
