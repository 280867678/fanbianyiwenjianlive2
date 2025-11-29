package org.java_websocket.framing;

import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p587f.C21165c;

/* renamed from: org.java_websocket.framing.i */
/* loaded from: classes.dex */
public class C21175i extends AbstractC21170e {
    public C21175i() {
        super(Framedata.Opcode.TEXT);
    }

    @Override // org.java_websocket.framing.AbstractC21170e, org.java_websocket.framing.AbstractC21171f
    /* renamed from: c */
    public void mo2607c() throws InvalidDataException {
        super.mo2607c();
        if (!C21165c.m2629b(mo2616d())) {
            throw new InvalidDataException(1007, "Received text is no valid utf8 string!");
        }
    }
}
