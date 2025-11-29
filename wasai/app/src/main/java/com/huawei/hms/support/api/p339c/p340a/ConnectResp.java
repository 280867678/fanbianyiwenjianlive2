package com.huawei.hms.support.api.p339c.p340a;

import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.huawei.hms.support.api.c.a.b */
/* loaded from: classes.dex */
public class ConnectResp implements IMessageEntity {
    @Packed

    /* renamed from: a */
    public List<Integer> f16256a = Arrays.asList(1, 2);
    @Packed

    /* renamed from: b */
    public String f16257b;

    public String toString() {
        StringBuilder sb = new StringBuilder("protocol version:");
        for (Integer num : this.f16256a) {
            sb.append(num);
            sb.append(',');
        }
        return sb.toString();
    }
}
