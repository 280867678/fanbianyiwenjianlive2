package tencent.p432n5;

import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorsFactory;
import tencent.p774y6.TimestampAdjuster;

/* compiled from: lambda */
/* renamed from: tencent.n5.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C3393e implements ExtractorsFactory {

    /* renamed from: a */
    public static final /* synthetic */ C3393e f14334a = new C3393e();

    @Override // tencent.p120d5.ExtractorsFactory
    /* renamed from: a */
    public final Extractor[] mo6426a() {
        return new Extractor[]{new TsExtractor(1, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(0), 112800)};
    }
}
