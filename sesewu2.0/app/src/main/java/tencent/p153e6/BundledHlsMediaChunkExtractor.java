package tencent.p153e6;

import tencent.p120d5.Extractor;
import tencent.p120d5.PositionHolder;
import tencent.p679v4.Format;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.e6.e */
/* loaded from: classes.dex */
public final class BundledHlsMediaChunkExtractor implements HlsMediaChunkExtractor {

    /* renamed from: d */
    public static final PositionHolder f8265d = new PositionHolder();

    /* renamed from: a */
    public final Extractor f8266a;

    /* renamed from: b */
    public final Format f8267b;

    /* renamed from: c */
    public final TimestampAdjuster f8268c;

    public BundledHlsMediaChunkExtractor(Extractor gVar, Format y0Var, TimestampAdjuster l0Var) {
        this.f8266a = gVar;
        this.f8267b = y0Var;
        this.f8268c = l0Var;
    }
}
