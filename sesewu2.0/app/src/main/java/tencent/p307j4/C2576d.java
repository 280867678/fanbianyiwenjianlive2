package tencent.p307j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p125da.AtProtobuf;
import tencent.p125da.Protobuf;
import tencent.p431n4.LogSourceMetrics;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* renamed from: tencent.j4.d */
/* loaded from: classes.dex */
public final class C2576d implements ObjectEncoder<LogSourceMetrics> {

    /* renamed from: a */
    public static final C2576d f11431a = new C2576d();

    /* renamed from: b */
    public static final FieldDescriptor f11432b;

    /* renamed from: c */
    public static final FieldDescriptor f11433c;

    static {
        Map map;
        Map map2;
        Protobuf.EnumC1511a aVar = Protobuf.EnumC1511a.DEFAULT;
        AtProtobuf cVar = new AtProtobuf(1, aVar);
        HashMap hashMap = new HashMap();
        hashMap.put(cVar.annotationType(), cVar);
        if (hashMap == null) {
            map = Collections.emptyMap();
        } else {
            map = Collections.unmodifiableMap(new HashMap(hashMap));
        }
        f11432b = new FieldDescriptor("logSource", map, null);
        AtProtobuf cVar2 = new AtProtobuf(2, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(cVar2.annotationType(), cVar2);
        if (hashMap2 == null) {
            map2 = Collections.emptyMap();
        } else {
            map2 = Collections.unmodifiableMap(new HashMap(hashMap2));
        }
        f11433c = new FieldDescriptor("logEventDropped", map2, null);
    }

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        LogSourceMetrics dVar = (LogSourceMetrics) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9101f(f11432b, dVar.f14289a);
        fVar2.mo9101f(f11433c, dVar.f14290b);
    }
}
