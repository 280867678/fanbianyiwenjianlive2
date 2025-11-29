package e.j.b.p.d;

import io.agora.rtc.Constants;

/* compiled from: DataMatrixSymbolInfo144.java */
/* loaded from: classes.dex */
public final class d extends k {
    public d() {
        super(false, 1558, 620, 22, 22, 36, -1, 62);
    }

    @Override // e.j.b.p.d.k
    public int a(int i2) {
        return i2 <= 8 ? Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED : Constants.ERR_PUBLISH_STREAM_NOT_FOUND;
    }

    @Override // e.j.b.p.d.k
    public int d() {
        return 10;
    }
}
