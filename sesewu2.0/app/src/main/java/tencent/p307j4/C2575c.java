package tencent.p307j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p125da.AtProtobuf;
import tencent.p125da.Protobuf;
import tencent.p431n4.LogEventDropped;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* renamed from: tencent.j4.c */
/* loaded from: classes.dex */
public final class C2575c implements ObjectEncoder<LogEventDropped> {

    /* renamed from: a */
    public static final C2575c f11428a = new C2575c();

    /* renamed from: b */
    public static final FieldDescriptor f11429b;

    /* renamed from: c */
    public static final FieldDescriptor f11430c;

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
        f11429b = new FieldDescriptor("eventsDroppedCount", map, null);
        AtProtobuf cVar2 = new AtProtobuf(3, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(cVar2.annotationType(), cVar2);
        if (hashMap2 == null) {
            map2 = Collections.emptyMap();
        } else {
            map2 = Collections.unmodifiableMap(new HashMap(hashMap2));
        }
        f11430c = new FieldDescriptor("reason", map2, null);
    }

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        LogEventDropped cVar = (LogEventDropped) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9105b(f11429b, cVar.f14278a);
        fVar2.mo9101f(f11430c, cVar.f14279b);
    }
}
