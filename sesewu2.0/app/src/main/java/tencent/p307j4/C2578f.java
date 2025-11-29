package tencent.p307j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p125da.AtProtobuf;
import tencent.p125da.Protobuf;
import tencent.p431n4.StorageMetrics;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* renamed from: tencent.j4.f */
/* loaded from: classes.dex */
public final class C2578f implements ObjectEncoder<StorageMetrics> {

    /* renamed from: a */
    public static final C2578f f11436a = new C2578f();

    /* renamed from: b */
    public static final FieldDescriptor f11437b;

    /* renamed from: c */
    public static final FieldDescriptor f11438c;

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
        f11437b = new FieldDescriptor("currentCacheSizeBytes", map, null);
        AtProtobuf cVar2 = new AtProtobuf(2, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(cVar2.annotationType(), cVar2);
        if (hashMap2 == null) {
            map2 = Collections.emptyMap();
        } else {
            map2 = Collections.unmodifiableMap(new HashMap(hashMap2));
        }
        f11438c = new FieldDescriptor("maxCacheSizeBytes", map2, null);
    }

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        StorageMetrics eVar = (StorageMetrics) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9105b(f11437b, eVar.f14292a);
        fVar2.mo9105b(f11438c, eVar.f14293b);
    }
}
