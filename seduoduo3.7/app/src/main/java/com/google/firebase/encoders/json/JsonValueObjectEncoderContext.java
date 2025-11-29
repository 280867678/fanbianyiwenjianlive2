package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-encoders-json@@16.1.0 */
/* loaded from: classes2.dex */
public final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {

    /* renamed from: a */
    public JsonValueObjectEncoderContext f27493a = null;

    /* renamed from: b */
    public boolean f27494b = true;

    /* renamed from: c */
    public final JsonWriter f27495c;

    /* renamed from: d */
    public final Map<Class<?>, ObjectEncoder<?>> f27496d;

    /* renamed from: e */
    public final Map<Class<?>, ValueEncoder<?>> f27497e;

    /* renamed from: f */
    public final ObjectEncoder<Object> f27498f;

    /* renamed from: g */
    public final boolean f27499g;

    public JsonValueObjectEncoderContext(@NonNull Writer writer, @NonNull Map<Class<?>, ObjectEncoder<?>> map, @NonNull Map<Class<?>, ValueEncoder<?>> map2, ObjectEncoder<Object> objectEncoder, boolean z) {
        this.f27495c = new JsonWriter(writer);
        this.f27496d = map;
        this.f27497e = map2;
        this.f27498f = objectEncoder;
        this.f27499g = z;
    }

    /* renamed from: b */
    public final void m15618b() throws IOException {
        if (this.f27494b) {
            JsonValueObjectEncoderContext jsonValueObjectEncoderContext = this.f27493a;
            if (jsonValueObjectEncoderContext != null) {
                jsonValueObjectEncoderContext.m15618b();
                this.f27493a.f27494b = false;
                this.f27493a = null;
                this.f27495c.endObject();
                return;
            }
            return;
        }
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }

    /* renamed from: c */
    public final JsonValueObjectEncoderContext m15616c(@NonNull String str, @Nullable Object obj) throws IOException, EncodingException {
        if (obj == null) {
            return this;
        }
        m15618b();
        this.f27495c.name(str);
        return m15626a(obj, false);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext mo15622a(@NonNull String str, @Nullable Object obj) throws IOException {
        if (this.f27499g) {
            return m15616c(str, obj);
        }
        return m15617b(str, obj);
    }

    /* renamed from: b */
    public final JsonValueObjectEncoderContext m15617b(@NonNull String str, @Nullable Object obj) throws IOException, EncodingException {
        m15618b();
        this.f27495c.name(str);
        if (obj != null) {
            return m15626a(obj, false);
        }
        this.f27495c.nullValue();
        return this;
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext mo15624a(@NonNull String str, int i) throws IOException {
        m15618b();
        this.f27495c.name(str);
        return m15630a(i);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext mo15623a(@NonNull String str, long j) throws IOException {
        m15618b();
        this.f27495c.name(str);
        return m15629a(j);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext mo15621a(@NonNull String str, boolean z) throws IOException {
        m15618b();
        this.f27495c.name(str);
        return mo15620a(z);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext mo15625a(@Nullable String str) throws IOException {
        m15618b();
        this.f27495c.value(str);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext m15630a(int i) throws IOException {
        m15618b();
        this.f27495c.value(i);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext m15629a(long j) throws IOException {
        m15618b();
        this.f27495c.value(j);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext mo15620a(boolean z) throws IOException {
        m15618b();
        this.f27495c.value(z);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext m15619a(@Nullable byte[] bArr) throws IOException {
        m15618b();
        if (bArr == null) {
            this.f27495c.nullValue();
        } else {
            this.f27495c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public JsonValueObjectEncoderContext m15626a(@Nullable Object obj, boolean z) throws IOException {
        int[] iArr;
        int i = 0;
        if (z && m15627a(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new EncodingException(String.format("%s cannot be encoded inline", objArr));
        } else if (obj == null) {
            this.f27495c.nullValue();
            return this;
        } else if (obj instanceof Number) {
            this.f27495c.value((Number) obj);
            return this;
        } else if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                return m15619a((byte[]) obj);
            }
            this.f27495c.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i < length) {
                    this.f27495c.value(iArr[i]);
                    i++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i < length2) {
                    m15629a(jArr[i]);
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i < length3) {
                    this.f27495c.value(dArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i < length4) {
                    this.f27495c.value(zArr[i]);
                    i++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    m15626a((Object) number, false);
                }
            } else {
                for (Object obj2 : (Object[]) obj) {
                    m15626a(obj2, false);
                }
            }
            this.f27495c.endArray();
            return this;
        } else if (obj instanceof Collection) {
            this.f27495c.beginArray();
            for (Object obj3 : (Collection) obj) {
                m15626a(obj3, false);
            }
            this.f27495c.endArray();
            return this;
        } else if (obj instanceof Map) {
            this.f27495c.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    mo15622a((String) key, entry.getValue());
                } catch (ClassCastException e) {
                    throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                }
            }
            this.f27495c.endObject();
            return this;
        } else {
            ObjectEncoder<?> objectEncoder = this.f27496d.get(obj.getClass());
            if (objectEncoder != null) {
                return m15628a(objectEncoder, obj, z);
            }
            ValueEncoder<?> valueEncoder = this.f27497e.get(obj.getClass());
            if (valueEncoder != null) {
                valueEncoder.mo15633a(obj, this);
                return this;
            } else if (!(obj instanceof Enum)) {
                return m15628a(this.f27498f, obj, z);
            } else {
                mo15625a(((Enum) obj).name());
                return this;
            }
        }
    }

    /* renamed from: a */
    public JsonValueObjectEncoderContext m15628a(ObjectEncoder<Object> objectEncoder, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f27495c.beginObject();
        }
        objectEncoder.mo15633a(obj, this);
        if (!z) {
            this.f27495c.endObject();
        }
        return this;
    }

    /* renamed from: a */
    public final boolean m15627a(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* renamed from: a */
    public void m15631a() throws IOException {
        m15618b();
        this.f27495c.flush();
    }
}
