package com.tencent.beacon.base.net.b;

import android.text.TextUtils;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.c.g;
import com.tencent.beacon.pack.SocketRequestPackage;
import java.util.Map;

/* compiled from: SocketRequestConverter.java */
/* loaded from: classes2.dex */
public final class d implements c<k, SocketRequestPackage> {
    private Map<String, String> b(k kVar) {
        Map<String, String> d2 = kVar.d();
        if (!d2.containsKey("sid")) {
            String c2 = g.b().c();
            if (!TextUtils.isEmpty(c2)) {
                d2.put("sid", c2);
            }
        }
        return d2;
    }

    public SocketRequestPackage a(k kVar) {
        return new SocketRequestPackage(b(kVar), kVar.b());
    }
}
