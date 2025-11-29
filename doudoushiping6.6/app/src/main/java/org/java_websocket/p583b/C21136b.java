package org.java_websocket.p583b;

import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.framing.Framedata;

/* renamed from: org.java_websocket.b.b */
/* loaded from: classes.dex */
public class C21136b implements AbstractC21137c {
    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: a */
    public String mo2784a() {
        return "";
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: a */
    public boolean mo2783a(String str) {
        return true;
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: b */
    public String mo2781b() {
        return "";
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: b */
    public void mo2779b(Framedata framedata) throws InvalidDataException {
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: b */
    public boolean mo2780b(String str) {
        return true;
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: c */
    public void mo2777c(Framedata framedata) {
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: d */
    public void mo2776d() {
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: a */
    public void mo2782a(Framedata framedata) throws InvalidDataException {
        if (framedata.mo2612f() || framedata.mo2611g() || framedata.mo2610h()) {
            throw new InvalidFrameException("bad rsv RSV1: " + framedata.mo2612f() + " RSV2: " + framedata.mo2611g() + " RSV3: " + framedata.mo2610h());
        }
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    /* renamed from: c */
    public AbstractC21137c mo2778c() {
        return new C21136b();
    }

    @Override // org.java_websocket.p583b.AbstractC21137c
    public String toString() {
        return getClass().getSimpleName();
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass();
    }
}
