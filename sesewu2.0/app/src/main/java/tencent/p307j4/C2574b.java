package tencent.p307j4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p125da.AtProtobuf;
import tencent.p125da.Protobuf;
import tencent.p431n4.GlobalMetrics;

/* compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* renamed from: tencent.j4.b */
/* loaded from: classes.dex */
public final class C2574b implements ObjectEncoder<GlobalMetrics> {

    /* renamed from: a */
    public static final C2574b f11426a = new C2574b();

    /* renamed from: b */
    public static final FieldDescriptor f11427b;

    static {
        Map map;
        AtProtobuf cVar = new AtProtobuf(1, Protobuf.EnumC1511a.DEFAULT);
        HashMap hashMap = new HashMap();
        hashMap.put(cVar.annotationType(), cVar);
        if (hashMap == null) {
            map = Collections.emptyMap();
        } else {
            map = Collections.unmodifiableMap(new HashMap(hashMap));
        }
        f11427b = new FieldDescriptor("storageMetrics", map, null);
    }

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        fVar.mo9101f(f11427b, ((GlobalMetrics) obj).f14276a);
    }
}
