package tencent.p125da;

import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.EncodingException;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ValueEncoder;
import tencent.p061ba.EncoderConfig;
import tencent.p583s1.outline;

/* renamed from: tencent.da.h */
/* loaded from: classes.dex */
public class ProtobufEncoder {

    /* renamed from: a */
    public final Map<Class<?>, ObjectEncoder<?>> f7490a;

    /* renamed from: b */
    public final Map<Class<?>, ValueEncoder<?>> f7491b;

    /* renamed from: c */
    public final ObjectEncoder<Object> f7492c;

    /* compiled from: ProtobufEncoder.java */
    /* renamed from: tencent.da.h$a */
    /* loaded from: classes.dex */
    public static final class C1512a implements EncoderConfig<C1512a> {

        /* renamed from: a */
        public final Map<Class<?>, ObjectEncoder<?>> f7493a = new HashMap();

        /* renamed from: b */
        public final Map<Class<?>, ValueEncoder<?>> f7494b = new HashMap();

        /* renamed from: c */
        public ObjectEncoder<Object> f7495c = C1510b.f7474a;

        @Override // tencent.p061ba.EncoderConfig
        /* renamed from: a */
        public C1512a mo9092a(Class cls, ObjectEncoder eVar) {
            this.f7493a.put(cls, eVar);
            this.f7494b.remove(cls);
            return this;
        }
    }

    public ProtobufEncoder(Map<Class<?>, ObjectEncoder<?>> map, Map<Class<?>, ValueEncoder<?>> map2, ObjectEncoder<Object> eVar) {
        this.f7490a = map;
        this.f7491b = map2;
        this.f7492c = eVar;
    }

    /* renamed from: a */
    public void m9093a(Object obj, OutputStream outputStream) {
        Map<Class<?>, ObjectEncoder<?>> map = this.f7490a;
        ProtobufDataEncoderContext gVar = new ProtobufDataEncoderContext(outputStream, map, this.f7491b, this.f7492c);
        if (obj != null) {
            ObjectEncoder<?> eVar = map.get(obj.getClass());
            if (eVar != null) {
                eVar.mo4709a(obj, gVar);
                return;
            }
            StringBuilder T = outline.m3646T("No encoder for ");
            T.append(obj.getClass());
            throw new EncodingException(T.toString());
        }
    }
}
