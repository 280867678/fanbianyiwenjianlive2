package tencent.p307j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p125da.AtProtobuf;
import tencent.p125da.Protobuf;
import tencent.p431n4.ClientMetrics;

/* renamed from: tencent.j4.a */
/* loaded from: classes.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements ObjectEncoder<ClientMetrics> {

    /* renamed from: a */
    public static final AutoProtoEncoderDoNotUseEncoder f11421a = new AutoProtoEncoderDoNotUseEncoder();

    /* renamed from: b */
    public static final FieldDescriptor f11422b;

    /* renamed from: c */
    public static final FieldDescriptor f11423c;

    /* renamed from: d */
    public static final FieldDescriptor f11424d;

    /* renamed from: e */
    public static final FieldDescriptor f11425e;

    static {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        Protobuf.EnumC1511a aVar = Protobuf.EnumC1511a.DEFAULT;
        AtProtobuf cVar = new AtProtobuf(1, aVar);
        HashMap hashMap = new HashMap();
        hashMap.put(cVar.annotationType(), cVar);
        if (hashMap == null) {
            map = Collections.emptyMap();
        } else {
            map = Collections.unmodifiableMap(new HashMap(hashMap));
        }
        f11422b = new FieldDescriptor("window", map, null);
        AtProtobuf cVar2 = new AtProtobuf(2, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(cVar2.annotationType(), cVar2);
        if (hashMap2 == null) {
            map2 = Collections.emptyMap();
        } else {
            map2 = Collections.unmodifiableMap(new HashMap(hashMap2));
        }
        f11423c = new FieldDescriptor("logSourceMetrics", map2, null);
        AtProtobuf cVar3 = new AtProtobuf(3, aVar);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(cVar3.annotationType(), cVar3);
        if (hashMap3 == null) {
            map3 = Collections.emptyMap();
        } else {
            map3 = Collections.unmodifiableMap(new HashMap(hashMap3));
        }
        f11424d = new FieldDescriptor("globalMetrics", map3, null);
        AtProtobuf cVar4 = new AtProtobuf(4, aVar);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(cVar4.annotationType(), cVar4);
        if (hashMap4 == null) {
            map4 = Collections.emptyMap();
        } else {
            map4 = Collections.unmodifiableMap(new HashMap(hashMap4));
        }
        f11425e = new FieldDescriptor("appNamespace", map4, null);
    }

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        ClientMetrics aVar = (ClientMetrics) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9101f(f11422b, aVar.f14267a);
        fVar2.mo9101f(f11423c, aVar.f14268b);
        fVar2.mo9101f(f11424d, aVar.f14269c);
        fVar2.mo9101f(f11425e, aVar.f14270d);
    }
}
