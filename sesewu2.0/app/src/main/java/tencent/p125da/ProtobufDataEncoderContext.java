package tencent.p125da;

import androidx.recyclerview.widget.RecyclerView;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p030aa.EncodingException;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p030aa.ValueEncoder;
import tencent.p125da.Protobuf;

/* renamed from: tencent.da.g */
/* loaded from: classes.dex */
public final class ProtobufDataEncoderContext implements ObjectEncoderContext {

    /* renamed from: f */
    public static final Charset f7481f = Charset.forName("UTF-8");

    /* renamed from: g */
    public static final FieldDescriptor f7482g;

    /* renamed from: h */
    public static final FieldDescriptor f7483h;

    /* renamed from: i */
    public static final ObjectEncoder<Map.Entry<Object, Object>> f7484i;

    /* renamed from: a */
    public OutputStream f7485a;

    /* renamed from: b */
    public final Map<Class<?>, ObjectEncoder<?>> f7486b;

    /* renamed from: c */
    public final Map<Class<?>, ValueEncoder<?>> f7487c;

    /* renamed from: d */
    public final ObjectEncoder<Object> f7488d;

    /* renamed from: e */
    public final ProtobufValueEncoderContext f7489e = new ProtobufValueEncoderContext(this);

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
        f7482g = new FieldDescriptor("key", map, null);
        AtProtobuf cVar2 = new AtProtobuf(2, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(cVar2.annotationType(), cVar2);
        if (hashMap2 == null) {
            map2 = Collections.emptyMap();
        } else {
            map2 = Collections.unmodifiableMap(new HashMap(hashMap2));
        }
        f7483h = new FieldDescriptor("value", map2, null);
        f7484i = C1509a.f7473a;
    }

    public ProtobufDataEncoderContext(OutputStream outputStream, Map<Class<?>, ObjectEncoder<?>> map, Map<Class<?>, ValueEncoder<?>> map2, ObjectEncoder<Object> eVar) {
        this.f7485a = outputStream;
        this.f7486b = map;
        this.f7487c = map2;
        this.f7488d = eVar;
    }

    /* renamed from: h */
    public static ByteBuffer m9099h(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: j */
    public static Protobuf m9097j(FieldDescriptor dVar) {
        Protobuf fVar = (Protobuf) ((Annotation) dVar.f5441b.get(Protobuf.class));
        if (fVar != null) {
            return fVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: k */
    public static int m9096k(FieldDescriptor dVar) {
        Protobuf fVar = (Protobuf) ((Annotation) dVar.f5441b.get(Protobuf.class));
        if (fVar != null) {
            return ((AtProtobuf) fVar).f7475a;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: a */
    public ObjectEncoderContext mo9106a(FieldDescriptor dVar, boolean z) {
        m9102e(dVar, z ? 1 : 0, true);
        return this;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: b */
    public ObjectEncoderContext mo9105b(FieldDescriptor dVar, long j) {
        m9100g(dVar, j, true);
        return this;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: c */
    public ObjectEncoderContext mo9104c(FieldDescriptor dVar, int i) {
        m9102e(dVar, i, true);
        return this;
    }

    /* renamed from: d */
    public ObjectEncoderContext m9103d(FieldDescriptor dVar, Object obj, boolean z) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            m9095l((m9096k(dVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f7481f);
            m9095l(bytes.length);
            this.f7485a.write(bytes);
            return this;
        } else if (obj instanceof Collection) {
            for (Object obj2 : (Collection) obj) {
                m9103d(dVar, obj2, false);
            }
            return this;
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                m9098i(f7484i, dVar, entry, false);
            }
            return this;
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (!z || doubleValue != 0.0d) {
                m9095l((m9096k(dVar) << 3) | 1);
                this.f7485a.write(m9099h(8).putDouble(doubleValue).array());
            }
            return this;
        } else if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (!z || floatValue != 0.0f) {
                m9095l((m9096k(dVar) << 3) | 5);
                this.f7485a.write(m9099h(4).putFloat(floatValue).array());
            }
            return this;
        } else if (obj instanceof Number) {
            m9100g(dVar, ((Number) obj).longValue(), z);
            return this;
        } else if (obj instanceof Boolean) {
            m9102e(dVar, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return this;
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return this;
            }
            m9095l((m9096k(dVar) << 3) | 2);
            m9095l(bArr.length);
            this.f7485a.write(bArr);
            return this;
        } else {
            ObjectEncoder<?> eVar = this.f7486b.get(obj.getClass());
            if (eVar != null) {
                m9098i(eVar, dVar, obj, z);
                return this;
            }
            ValueEncoder<?> gVar = this.f7487c.get(obj.getClass());
            if (gVar != null) {
                ProtobufValueEncoderContext iVar = this.f7489e;
                iVar.f7496a = false;
                iVar.f7498c = dVar;
                iVar.f7497b = z;
                gVar.mo4709a(obj, iVar);
                return this;
            } else if (obj instanceof ProtoEnum) {
                m9102e(dVar, ((ProtoEnum) obj).mo6876a(), true);
                return this;
            } else if (obj instanceof Enum) {
                m9102e(dVar, ((Enum) obj).ordinal(), true);
                return this;
            } else {
                m9098i(this.f7488d, dVar, obj, z);
                return this;
            }
        }
    }

    /* renamed from: e */
    public ProtobufDataEncoderContext m9102e(FieldDescriptor dVar, int i, boolean z) {
        if (z && i == 0) {
            return this;
        }
        m9095l(((AtProtobuf) m9097j(dVar)).f7475a << 3);
        m9095l(i);
        return this;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: f */
    public ObjectEncoderContext mo9101f(FieldDescriptor dVar, Object obj) {
        return m9103d(dVar, obj, true);
    }

    /* renamed from: g */
    public ProtobufDataEncoderContext m9100g(FieldDescriptor dVar, long j, boolean z) {
        if (z && j == 0) {
            return this;
        }
        m9095l(((AtProtobuf) m9097j(dVar)).f7475a << 3);
        m9094m(j);
        return this;
    }

    /* renamed from: i */
    public final <T> ProtobufDataEncoderContext m9098i(ObjectEncoder<T> eVar, FieldDescriptor dVar, T t, boolean z) {
        LengthCountingOutputStream dVar2 = new LengthCountingOutputStream();
        try {
            OutputStream outputStream = this.f7485a;
            this.f7485a = dVar2;
            eVar.mo4709a(t, this);
            this.f7485a = outputStream;
            long j = dVar2.f7476a;
            dVar2.close();
            if (z && j == 0) {
                return this;
            }
            m9095l((m9096k(dVar) << 3) | 2);
            m9094m(j);
            eVar.mo4709a(t, this);
            return this;
        } catch (Throwable th) {
            try {
                dVar2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: l */
    public final void m9095l(int i) {
        while ((i & (-128)) != 0) {
            this.f7485a.write((i & 127) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            i >>>= 7;
        }
        this.f7485a.write(i & 127);
    }

    /* renamed from: m */
    public final void m9094m(long j) {
        while (((-128) & j) != 0) {
            this.f7485a.write((((int) j) & 127) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            j >>>= 7;
        }
        this.f7485a.write(((int) j) & 127);
    }
}
