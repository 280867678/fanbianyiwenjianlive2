package com.tencent.beacon.base.net.p032b;

import android.text.TextUtils;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.p034c.StrategyHolder;
import com.tencent.beacon.pack.SocketRequestPackage;
import java.util.Map;

/* renamed from: com.tencent.beacon.base.net.b.d */
/* loaded from: classes2.dex */
public final class SocketRequestConverter implements Converter<JceRequestEntity, SocketRequestPackage> {
    /* renamed from: b */
    private Map<String, String> m12804b(JceRequestEntity kVar) {
        Map<String, String> d = kVar.m12851d();
        if (!d.containsKey("sid")) {
            String c = StrategyHolder.m12715b().m12713c();
            if (!TextUtils.isEmpty(c)) {
                d.put("sid", c);
            }
        }
        return d;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public SocketRequestPackage mo12671a(JceRequestEntity kVar) {
        return new SocketRequestPackage(m12804b(kVar), kVar.m12853b());
    }
}
