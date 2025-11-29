package com.huawei.hms.support.api.p339c.p340a;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import java.util.List;

/* renamed from: com.huawei.hms.support.api.c.a.a */
/* loaded from: classes.dex */
public class ConnectInfo implements IMessageEntity {
    @Packed

    /* renamed from: a */
    private List<String> f16252a;
    @Packed

    /* renamed from: b */
    private List<Object> f16253b;
    @Packed

    /* renamed from: c */
    private String f16254c;
    @Packed

    /* renamed from: d */
    private String f16255d;

    public ConnectInfo() {
    }

    public ConnectInfo(List<String> list, List<Object> list2, String str, String str2) {
        this.f16252a = list;
        this.f16253b = list2;
        this.f16254c = str;
        this.f16255d = str2;
    }
}
