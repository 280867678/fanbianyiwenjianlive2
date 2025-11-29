package tencent.p307j4;

import java.util.HashMap;
import tencent.p125da.ProtobufEncoder;
import tencent.p431n4.ClientMetrics;
import tencent.p431n4.GlobalMetrics;
import tencent.p431n4.LogEventDropped;
import tencent.p431n4.LogSourceMetrics;
import tencent.p431n4.StorageMetrics;
import tencent.p431n4.TimeWindow;

/* renamed from: tencent.j4.n */
/* loaded from: classes.dex */
public abstract class ProtoEncoderDoNotUse {

    /* renamed from: a */
    public static final ProtobufEncoder f11476a;

    static {
        ProtobufEncoder.C1512a aVar = new ProtobufEncoder.C1512a();
        aVar.mo9092a(ProtoEncoderDoNotUse.class, C2577e.f11434a);
        aVar.mo9092a(ClientMetrics.class, AutoProtoEncoderDoNotUseEncoder.f11421a);
        aVar.mo9092a(TimeWindow.class, C2579g.f11439a);
        aVar.mo9092a(LogSourceMetrics.class, C2576d.f11431a);
        aVar.mo9092a(LogEventDropped.class, C2575c.f11428a);
        aVar.mo9092a(GlobalMetrics.class, C2574b.f11426a);
        aVar.mo9092a(StorageMetrics.class, C2578f.f11436a);
        f11476a = new ProtobufEncoder(new HashMap(aVar.f7493a), new HashMap(aVar.f7494b), aVar.f7495c);
    }

    /* renamed from: a */
    public abstract ClientMetrics m7841a();
}
