package org.java_websocket.p583b;

import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.framing.AbstractC21169d;
import org.java_websocket.framing.AbstractC21170e;
import org.java_websocket.framing.Framedata;

/* renamed from: org.java_websocket.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC21135a extends C21136b {
    @Override // org.java_websocket.p583b.C21136b, org.java_websocket.p583b.AbstractC21137c
    /* renamed from: a */
    public void mo2782a(Framedata framedata) throws InvalidDataException {
        if ((framedata instanceof AbstractC21170e) && (framedata.mo2611g() || framedata.mo2610h())) {
            throw new InvalidFrameException("bad rsv RSV1: " + framedata.mo2612f() + " RSV2: " + framedata.mo2611g() + " RSV3: " + framedata.mo2610h());
        } else if (!(framedata instanceof AbstractC21169d)) {
        } else {
            if (framedata.mo2612f() || framedata.mo2611g() || framedata.mo2610h()) {
                throw new InvalidFrameException("bad rsv RSV1: " + framedata.mo2612f() + " RSV2: " + framedata.mo2611g() + " RSV3: " + framedata.mo2610h());
            }
        }
    }
}
