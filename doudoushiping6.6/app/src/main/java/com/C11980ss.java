package com;

import arm.eh;
import java.util.UUID;

/* compiled from: ۢۖۖۖۢۖۢۢۖۖۖۖۢۖۢۖۖۖۢۖۢۢۢۢۢۢۢۖۢۖ */
/* renamed from: com.ss */
/* loaded from: classes6.dex */
public class C11980ss extends eh<UUID> {
    /* renamed from: a */
    public Object m31873a(C4682fX fXVar) {
        if (fXVar.mo43601A() != EnumC5175gF.NULL) {
            return UUID.fromString(fXVar.mo43582y());
        }
        fXVar.mo43583x();
        return null;
    }

    /* renamed from: a */
    public void m31872a(C7606hq hqVar, Object obj) {
        UUID uuid = (UUID) obj;
        hqVar.mo43527d(uuid == null ? null : uuid.toString());
    }
}
