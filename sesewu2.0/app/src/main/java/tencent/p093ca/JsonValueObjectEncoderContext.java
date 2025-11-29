package tencent.p093ca;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
import tencent.p030aa.EncodingException;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p030aa.ValueEncoder;
import tencent.p030aa.ValueEncoderContext;

/* renamed from: tencent.ca.f */
/* loaded from: classes.dex */
public final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {

    /* renamed from: a */
    public boolean f6785a = true;

    /* renamed from: b */
    public final JsonWriter f6786b;

    /* renamed from: c */
    public final Map<Class<?>, ObjectEncoder<?>> f6787c;

    /* renamed from: d */
    public final Map<Class<?>, ValueEncoder<?>> f6788d;

    /* renamed from: e */
    public final ObjectEncoder<Object> f6789e;

    /* renamed from: f */
    public final boolean f6790f;

    public JsonValueObjectEncoderContext(Writer writer, Map<Class<?>, ObjectEncoder<?>> map, Map<Class<?>, ValueEncoder<?>> map2, ObjectEncoder<Object> eVar, boolean z) {
        this.f6786b = new JsonWriter(writer);
        this.f6787c = map;
        this.f6788d = map2;
        this.f6789e = eVar;
        this.f6790f = z;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: a */
    public ObjectEncoderContext mo9106a(FieldDescriptor dVar, boolean z) {
        String str = dVar.f5440a;
        m9381i();
        this.f6786b.name(str);
        m9381i();
        this.f6786b.value(z);
        return this;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: b */
    public ObjectEncoderContext mo9105b(FieldDescriptor dVar, long j) {
        String str = dVar.f5440a;
        m9381i();
        this.f6786b.name(str);
        m9381i();
        this.f6786b.value(j);
        return this;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: c */
    public ObjectEncoderContext mo9104c(FieldDescriptor dVar, int i) {
        String str = dVar.f5440a;
        m9381i();
        this.f6786b.name(str);
        m9381i();
        this.f6786b.value(i);
        return this;
    }

    @Override // tencent.p030aa.ValueEncoderContext
    /* renamed from: d */
    public ValueEncoderContext mo9091d(String str) {
        m9381i();
        this.f6786b.value(str);
        return this;
    }

    @Override // tencent.p030aa.ValueEncoderContext
    /* renamed from: e */
    public ValueEncoderContext mo9090e(boolean z) {
        m9381i();
        this.f6786b.value(z);
        return this;
    }

    @Override // tencent.p030aa.ObjectEncoderContext
    /* renamed from: f */
    public ObjectEncoderContext mo9101f(FieldDescriptor dVar, Object obj) {
        return m9382h(dVar.f5440a, obj);
    }

    /* renamed from: g */
    public JsonValueObjectEncoderContext m9383g(Object obj, boolean z) {
        int[] iArr;
        int i = 0;
        if (z) {
            if (obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number)) {
                Object[] objArr = new Object[1];
                objArr[0] = obj == null ? null : obj.getClass();
                throw new EncodingException(String.format("%s cannot be encoded inline", objArr));
            }
        }
        if (obj == null) {
            this.f6786b.nullValue();
            return this;
        } else if (obj instanceof Number) {
            this.f6786b.value((Number) obj);
            return this;
        } else if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                m9381i();
                this.f6786b.value(Base64.encodeToString((byte[]) obj, 2));
                return this;
            }
            this.f6786b.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i < length) {
                    this.f6786b.value(iArr[i]);
                    i++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i < length2) {
                    long j = jArr[i];
                    m9381i();
                    this.f6786b.value(j);
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i < length3) {
                    this.f6786b.value(dArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i < length4) {
                    this.f6786b.value(zArr[i]);
                    i++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    m9383g(number, false);
                }
            } else {
                for (Object obj2 : (Object[]) obj) {
                    m9383g(obj2, false);
                }
            }
            this.f6786b.endArray();
            return this;
        } else if (obj instanceof Collection) {
            this.f6786b.beginArray();
            for (Object obj3 : (Collection) obj) {
                m9383g(obj3, false);
            }
            this.f6786b.endArray();
            return this;
        } else if (obj instanceof Map) {
            this.f6786b.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    m9382h((String) key, entry.getValue());
                } catch (ClassCastException e) {
                    throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                }
            }
            this.f6786b.endObject();
            return this;
        } else {
            ObjectEncoder<?> eVar = this.f6787c.get(obj.getClass());
            if (eVar != null) {
                if (!z) {
                    this.f6786b.beginObject();
                }
                eVar.mo4709a(obj, this);
                if (!z) {
                    this.f6786b.endObject();
                }
                return this;
            }
            ValueEncoder<?> gVar = this.f6788d.get(obj.getClass());
            if (gVar != null) {
                gVar.mo4709a(obj, this);
                return this;
            } else if (obj instanceof Enum) {
                String name = ((Enum) obj).name();
                m9381i();
                this.f6786b.value(name);
                return this;
            } else {
                ObjectEncoder<Object> eVar2 = this.f6789e;
                if (!z) {
                    this.f6786b.beginObject();
                }
                eVar2.mo4709a(obj, this);
                if (!z) {
                    this.f6786b.endObject();
                }
                return this;
            }
        }
    }

    /* renamed from: h */
    public JsonValueObjectEncoderContext m9382h(String str, Object obj) {
        if (!this.f6790f) {
            m9381i();
            this.f6786b.name(str);
            if (obj != null) {
                return m9383g(obj, false);
            }
            this.f6786b.nullValue();
            return this;
        } else if (obj == null) {
            return this;
        } else {
            m9381i();
            this.f6786b.name(str);
            return m9383g(obj, false);
        }
    }

    /* renamed from: i */
    public final void m9381i() {
        if (!this.f6785a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
