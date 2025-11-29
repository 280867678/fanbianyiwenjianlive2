package org.java_websocket.framing;

import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.framing.Framedata;

/* renamed from: org.java_websocket.framing.d */
/* loaded from: classes.dex */
public abstract class AbstractC21169d extends AbstractC21171f {
    public AbstractC21169d(Framedata.Opcode opcode) {
        super(opcode);
    }

    @Override // org.java_websocket.framing.AbstractC21171f
    /* renamed from: c */
    public void mo2607c() throws InvalidDataException {
        if (!mo2614e()) {
            throw new InvalidFrameException("Control frame cant have fin==false set");
        } else if (mo2612f()) {
            throw new InvalidFrameException("Control frame cant have rsv1==true set");
        } else if (mo2611g()) {
            throw new InvalidFrameException("Control frame cant have rsv2==true set");
        } else if (mo2610h()) {
            throw new InvalidFrameException("Control frame cant have rsv3==true set");
        }
    }
}
