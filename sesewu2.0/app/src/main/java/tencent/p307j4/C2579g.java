package tencent.p307j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p125da.AtProtobuf;
import tencent.p125da.Protobuf;
import tencent.p431n4.TimeWindow;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* renamed from: tencent.j4.g */
/* loaded from: classes.dex */
public final class C2579g implements ObjectEncoder<TimeWindow> {

    /* renamed from: a */
    public static final C2579g f11439a = new C2579g();

    /* renamed from: b */
    public static final FieldDescriptor f11440b;

    /* renamed from: c */
    public static final FieldDescriptor f11441c;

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
        f11440b = new FieldDescriptor("startMs", map, null);
        AtProtobuf cVar2 = new AtProtobuf(2, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(cVar2.annotationType(), cVar2);
        if (hashMap2 == null) {
            map2 = Collections.emptyMap();
        } else {
            map2 = Collections.unmodifiableMap(new HashMap(hashMap2));
        }
        f11441c = new FieldDescriptor("endMs", map2, null);
    }

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        TimeWindow fVar2 = (TimeWindow) obj;
        ObjectEncoderContext fVar3 = fVar;
        fVar3.mo9105b(f11440b, fVar2.f14295a);
        fVar3.mo9105b(f11441c, fVar2.f14296b);
    }
}
