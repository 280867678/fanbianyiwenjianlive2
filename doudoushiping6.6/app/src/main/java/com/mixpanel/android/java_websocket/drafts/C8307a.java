package com.mixpanel.android.java_websocket.drafts;

import com.mixpanel.android.java_websocket.drafts.Draft;
import com.mixpanel.android.java_websocket.exceptions.InvalidHandshakeException;
import com.mixpanel.android.java_websocket.p274b.AbstractC8291a;
import com.mixpanel.android.java_websocket.p274b.AbstractC8292b;

/* renamed from: com.mixpanel.android.java_websocket.drafts.a */
/* loaded from: classes3.dex */
public class C8307a extends Draft_10 {
    @Override // com.mixpanel.android.java_websocket.drafts.Draft_10, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public Draft.HandshakeState mo43161a(AbstractC8291a aVar) throws InvalidHandshakeException {
        if (m43169b(aVar) == 13) {
            return Draft.HandshakeState.MATCHED;
        }
        return Draft.HandshakeState.NOT_MATCHED;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft_10, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: a */
    public AbstractC8292b mo43158a(AbstractC8292b bVar) {
        super.mo43158a(bVar);
        bVar.mo43236a("Sec-WebSocket-Version", "13");
        return bVar;
    }

    @Override // com.mixpanel.android.java_websocket.drafts.Draft_10, com.mixpanel.android.java_websocket.drafts.Draft
    /* renamed from: c */
    public Draft mo43153c() {
        return new C8307a();
    }
}
