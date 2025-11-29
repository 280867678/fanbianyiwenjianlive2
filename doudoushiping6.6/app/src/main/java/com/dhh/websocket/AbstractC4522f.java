package com.dhh.websocket;

import io.reactivex.p468c.AbstractC17773g;
import okhttp3.AbstractC19983ag;
import okio.ByteString;

@Deprecated
/* renamed from: com.dhh.websocket.f */
/* loaded from: classes2.dex */
public abstract class AbstractC4522f implements AbstractC17773g<C4523g> {
    /* renamed from: a */
    public abstract void m55483a(String str);

    /* renamed from: a */
    public abstract void m55482a(AbstractC19983ag agVar);

    /* renamed from: a */
    public abstract void m55481a(ByteString byteString);

    /* renamed from: a */
    public void accept(C4523g gVar) throws Exception {
        if (gVar.m55473e()) {
            m55482a(gVar.m55476b());
        } else if (gVar.m55475c() != null) {
            m55483a(gVar.m55475c());
        } else if (gVar.m55474d() != null) {
            m55481a(gVar.m55474d());
        }
    }
}
