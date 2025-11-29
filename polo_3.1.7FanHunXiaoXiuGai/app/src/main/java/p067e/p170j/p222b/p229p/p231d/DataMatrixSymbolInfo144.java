package p067e.p170j.p222b.p229p.p231d;

import io.agora.rtc.Constants;

/* renamed from: e.j.b.p.d.d */
/* loaded from: classes.dex */
public final class DataMatrixSymbolInfo144 extends SymbolInfo {
    public DataMatrixSymbolInfo144() {
        super(false, 1558, 620, 22, 22, 36, -1, 62);
    }

    @Override // p067e.p170j.p222b.p229p.p231d.SymbolInfo
    /* renamed from: a */
    public int mo5645a(int i) {
        return i <= 8 ? Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED : Constants.ERR_PUBLISH_STREAM_NOT_FOUND;
    }

    @Override // p067e.p170j.p222b.p229p.p231d.SymbolInfo
    /* renamed from: d */
    public int mo5640d() {
        return 10;
    }
}
