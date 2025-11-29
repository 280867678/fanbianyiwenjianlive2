package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.p168io.CharacterEscapes;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.core.util.C4840j;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public abstract class JsonGenerator implements AbstractC4826l, Closeable, Flushable {

    /* renamed from: a */
    protected AbstractC4812h f13918a;

    /* renamed from: a */
    public abstract int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) throws IOException;

    @Deprecated
    /* renamed from: a */
    public abstract JsonGenerator mo52651a(int i);

    /* renamed from: a */
    public abstract JsonGenerator mo52647a(Feature feature);

    /* renamed from: a */
    public abstract JsonGenerator mo52640a(AbstractC4811g gVar);

    /* renamed from: a */
    public JsonGenerator mo53997a(CharacterEscapes characterEscapes) {
        return this;
    }

    /* renamed from: a */
    public abstract AbstractC4811g mo52655a();

    /* renamed from: a */
    public abstract void mo52654a(char c) throws IOException;

    /* renamed from: a */
    public abstract void mo52653a(double d) throws IOException;

    /* renamed from: a */
    public abstract void mo52652a(float f) throws IOException;

    /* renamed from: a */
    public abstract void mo52648a(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    public abstract void mo52639a(AbstractC4825k kVar) throws IOException;

    /* renamed from: a */
    public abstract void mo52637a(String str) throws IOException;

    /* renamed from: a */
    public abstract void mo52636a(String str, int i, int i2) throws IOException;

    /* renamed from: a */
    public abstract void mo52634a(BigDecimal bigDecimal) throws IOException;

    /* renamed from: a */
    public abstract void mo52633a(BigInteger bigInteger) throws IOException;

    /* renamed from: a */
    public abstract void mo52631a(boolean z) throws IOException;

    /* renamed from: a */
    public abstract void mo52630a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    public abstract void mo52629a(char[] cArr, int i, int i2) throws IOException;

    /* renamed from: b */
    public abstract int mo52628b();

    /* renamed from: b */
    public JsonGenerator mo53991b(int i) {
        return this;
    }

    /* renamed from: b */
    public abstract JsonGenerator mo52626b(Feature feature);

    /* renamed from: b */
    public abstract void mo52627b(long j) throws IOException;

    /* renamed from: b */
    public abstract void mo52621b(AbstractC4813i iVar) throws IOException;

    /* renamed from: b */
    public abstract void mo52619b(String str) throws IOException;

    /* renamed from: b */
    public abstract void mo52618b(String str, int i, int i2) throws IOException;

    /* renamed from: b */
    public abstract void mo52616b(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: b */
    public abstract void mo52615b(char[] cArr, int i, int i2) throws IOException;

    /* renamed from: b */
    public boolean mo53989b(AbstractC4775c cVar) {
        return false;
    }

    /* renamed from: c */
    public int m54818c() {
        return 0;
    }

    /* renamed from: c */
    public abstract void mo52612c(AbstractC4813i iVar) throws IOException;

    /* renamed from: c */
    public abstract void mo52610c(String str) throws IOException;

    /* renamed from: c */
    public abstract void mo52609c(char[] cArr, int i, int i2) throws IOException;

    /* renamed from: c */
    public abstract boolean mo52614c(Feature feature);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    /* renamed from: d */
    public AbstractC4775c mo53987d() {
        return null;
    }

    /* renamed from: d */
    public abstract void mo52608d(int i) throws IOException;

    /* renamed from: d */
    public abstract void mo52604d(String str) throws IOException;

    /* renamed from: e */
    public abstract void mo52602e(String str) throws IOException;

    /* renamed from: f */
    public abstract JsonGenerator mo52601f();

    @Override // java.io.Flushable
    public abstract void flush() throws IOException;

    /* renamed from: g */
    public int mo53984g() {
        return 0;
    }

    /* renamed from: g */
    public abstract void mo52599g(Object obj) throws IOException;

    /* renamed from: h */
    public CharacterEscapes mo53983h() {
        return null;
    }

    /* renamed from: i */
    public Object mo53982i() {
        return null;
    }

    /* renamed from: i */
    public void mo53981i(String str) throws IOException {
    }

    /* renamed from: j */
    public int mo53980j() {
        return -1;
    }

    /* renamed from: l */
    public boolean mo52598l() {
        return false;
    }

    /* renamed from: m */
    public boolean mo52597m() {
        return false;
    }

    /* renamed from: n */
    public boolean mo52596n() {
        return false;
    }

    /* renamed from: o */
    public boolean mo53978o() {
        return true;
    }

    /* renamed from: p */
    public boolean mo54248p() {
        return false;
    }

    /* renamed from: q */
    public abstract void mo52595q() throws IOException;

    /* renamed from: r */
    public abstract void mo52594r() throws IOException;

    /* renamed from: s */
    public abstract void mo52593s() throws IOException;

    /* renamed from: t */
    public abstract void mo52592t() throws IOException;

    /* renamed from: u */
    public abstract void mo52591u() throws IOException;

    /* renamed from: v */
    public abstract AbstractC4795e mo52590v();

    @Override // com.fasterxml.jackson.core.AbstractC4826l
    public abstract Version version();

    /* renamed from: w */
    public abstract boolean mo52589w();

    /* loaded from: classes3.dex */
    public enum Feature {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        ESCAPE_NON_ASCII(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);
        
        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        public static int collectDefaults() {
            Feature[] values;
            int i = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    i |= feature.getMask();
                }
            }
            return i;
        }

        Feature(boolean z) {
            this._defaultState = z;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i) {
            return (i & this._mask) != 0;
        }

        public int getMask() {
            return this._mask;
        }
    }

    /* renamed from: a */
    public final JsonGenerator m54831a(Feature feature, boolean z) {
        if (z) {
            mo52647a(feature);
        } else {
            mo52626b(feature);
        }
        return this;
    }

    /* renamed from: a */
    public JsonGenerator mo52650a(int i, int i2) {
        return mo52651a((i & i2) | (mo52628b() & (i2 ^ (-1))));
    }

    /* renamed from: b */
    public JsonGenerator mo53990b(int i, int i2) {
        throw new IllegalArgumentException("No FormatFeatures defined for generator of type " + getClass().getName());
    }

    /* renamed from: a */
    public void mo54000a(AbstractC4775c cVar) {
        throw new UnsupportedOperationException("Generator of type " + getClass().getName() + " does not support schema of type '" + cVar.m54725a() + "'");
    }

    /* renamed from: a */
    public JsonGenerator mo53999a(AbstractC4812h hVar) {
        this.f13918a = hVar;
        return this;
    }

    /* renamed from: e */
    public AbstractC4812h mo53986e() {
        return this.f13918a;
    }

    /* renamed from: a */
    public JsonGenerator mo53998a(AbstractC4813i iVar) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: k */
    public Object mo53979k() {
        AbstractC4795e v = mo52590v();
        if (v == null) {
            return null;
        }
        return v.mo52520m();
    }

    /* renamed from: a */
    public void mo53995a(Object obj) {
        AbstractC4795e v = mo52590v();
        if (v != null) {
            v.mo52524a(obj);
        }
    }

    /* renamed from: c */
    public void mo53988c(int i) throws IOException {
        mo52595q();
    }

    /* renamed from: b */
    public void mo52620b(Object obj) throws IOException {
        mo52593s();
        mo53995a(obj);
    }

    /* renamed from: a */
    public void mo54001a(long j) throws IOException {
        mo52637a(Long.toString(j));
    }

    /* renamed from: a */
    public void mo53993a(int[] iArr, int i, int i2) throws IOException {
        if (iArr != null) {
            m54832a(iArr.length, i, i2);
            mo52595q();
            int i3 = i2 + i;
            while (i < i3) {
                mo52608d(iArr[i]);
                i++;
            }
            mo52594r();
            return;
        }
        throw new IllegalArgumentException("null array");
    }

    /* renamed from: a */
    public void mo53992a(long[] jArr, int i, int i2) throws IOException {
        if (jArr != null) {
            m54832a(jArr.length, i, i2);
            mo52595q();
            int i3 = i2 + i;
            while (i < i3) {
                mo52627b(jArr[i]);
                i++;
            }
            mo52594r();
            return;
        }
        throw new IllegalArgumentException("null array");
    }

    /* renamed from: a */
    public void mo53994a(double[] dArr, int i, int i2) throws IOException {
        if (dArr != null) {
            m54832a(dArr.length, i, i2);
            mo52595q();
            int i3 = i2 + i;
            while (i < i3) {
                mo52653a(dArr[i]);
                i++;
            }
            mo52594r();
            return;
        }
        throw new IllegalArgumentException("null array");
    }

    /* renamed from: a */
    public void mo53996a(Reader reader, int i) throws IOException {
        mo52588y();
    }

    /* renamed from: d */
    public void mo52606d(AbstractC4813i iVar) throws IOException {
        mo52610c(iVar.getValue());
    }

    /* renamed from: e */
    public void mo54385e(AbstractC4813i iVar) throws IOException {
        mo52604d(iVar.getValue());
    }

    /* renamed from: c */
    public void m54817c(byte[] bArr, int i, int i2) throws IOException {
        mo52648a(C4767a.m54792a(), bArr, i, i2);
    }

    /* renamed from: a */
    public void m54820a(byte[] bArr) throws IOException {
        mo52648a(C4767a.m54792a(), bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public int m54829a(InputStream inputStream, int i) throws IOException {
        return mo52649a(C4767a.m54792a(), inputStream, i);
    }

    /* renamed from: a */
    public void mo52632a(short s) throws IOException {
        mo52608d(s);
    }

    /* renamed from: c */
    public void mo52611c(Object obj) throws IOException {
        if (obj == null) {
            mo52591u();
        } else if (obj instanceof byte[]) {
            m54820a((byte[]) obj);
        } else {
            throw new JsonGenerationException("No native support for writing embedded objects of type " + obj.getClass().getName(), this);
        }
    }

    /* renamed from: d */
    public void mo52605d(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    /* renamed from: e */
    public void mo53985e(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    /* renamed from: f */
    public void mo52600f(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Type Ids", this);
    }

    /* renamed from: a */
    public WritableTypeId m54830a(WritableTypeId writableTypeId) throws IOException {
        Object obj = writableTypeId.f14434c;
        JsonToken jsonToken = writableTypeId.f14437f;
        if (mo52597m()) {
            writableTypeId.f14438g = false;
            mo52600f(obj);
        } else {
            String valueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
            writableTypeId.f14438g = true;
            WritableTypeId.Inclusion inclusion = writableTypeId.f14436e;
            if (jsonToken != JsonToken.START_OBJECT && inclusion.requiresObjectContext()) {
                inclusion = WritableTypeId.Inclusion.WRAPPER_ARRAY;
                writableTypeId.f14436e = inclusion;
            }
            int i = C47661.f13919a[inclusion.ordinal()];
            if (!(i == 1 || i == 2)) {
                if (i == 3) {
                    mo52620b(writableTypeId.f14432a);
                    mo54541a(writableTypeId.f14435d, valueOf);
                    return writableTypeId;
                } else if (i != 4) {
                    mo52595q();
                    mo52619b(valueOf);
                } else {
                    mo52593s();
                    mo52637a(valueOf);
                }
            }
        }
        if (jsonToken == JsonToken.START_OBJECT) {
            mo52620b(writableTypeId.f14432a);
        } else if (jsonToken == JsonToken.START_ARRAY) {
            mo52595q();
        }
        return writableTypeId;
    }

    /* renamed from: com.fasterxml.jackson.core.JsonGenerator$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C47661 {

        /* renamed from: a */
        static final /* synthetic */ int[] f13919a = new int[WritableTypeId.Inclusion.values().length];

        static {
            try {
                f13919a[WritableTypeId.Inclusion.PARENT_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13919a[WritableTypeId.Inclusion.PAYLOAD_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13919a[WritableTypeId.Inclusion.METADATA_PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13919a[WritableTypeId.Inclusion.WRAPPER_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13919a[WritableTypeId.Inclusion.WRAPPER_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: b */
    public WritableTypeId m54819b(WritableTypeId writableTypeId) throws IOException {
        JsonToken jsonToken = writableTypeId.f14437f;
        if (jsonToken == JsonToken.START_OBJECT) {
            mo52592t();
        } else if (jsonToken == JsonToken.START_ARRAY) {
            mo52594r();
        }
        if (writableTypeId.f14438g) {
            int i = C47661.f13919a[writableTypeId.f14436e.ordinal()];
            if (i == 1) {
                Object obj = writableTypeId.f14434c;
                mo54541a(writableTypeId.f14435d, obj instanceof String ? (String) obj : String.valueOf(obj));
            } else if (!(i == 2 || i == 3)) {
                if (i != 5) {
                    mo52592t();
                } else {
                    mo52594r();
                }
            }
        }
        return writableTypeId;
    }

    /* renamed from: a */
    public void mo54541a(String str, String str2) throws IOException {
        mo52637a(str);
        mo52619b(str2);
    }

    /* renamed from: a */
    public final void m54822a(String str, boolean z) throws IOException {
        mo52637a(str);
        mo52631a(z);
    }

    /* renamed from: f */
    public final void m54816f(String str) throws IOException {
        mo52637a(str);
        mo52591u();
    }

    /* renamed from: a */
    public final void m54826a(String str, int i) throws IOException {
        mo52637a(str);
        mo52608d(i);
    }

    /* renamed from: a */
    public final void m54825a(String str, long j) throws IOException {
        mo52637a(str);
        mo52627b(j);
    }

    /* renamed from: a */
    public final void m54828a(String str, double d) throws IOException {
        mo52637a(str);
        mo52653a(d);
    }

    /* renamed from: a */
    public final void m54827a(String str, float f) throws IOException {
        mo52637a(str);
        mo52652a(f);
    }

    /* renamed from: a */
    public final void m54823a(String str, BigDecimal bigDecimal) throws IOException {
        mo52637a(str);
        mo52634a(bigDecimal);
    }

    /* renamed from: a */
    public final void m54821a(String str, byte[] bArr) throws IOException {
        mo52637a(str);
        m54820a(bArr);
    }

    /* renamed from: g */
    public final void m54815g(String str) throws IOException {
        mo52637a(str);
        mo52595q();
    }

    /* renamed from: h */
    public final void m54813h(String str) throws IOException {
        mo52637a(str);
        mo52593s();
    }

    /* renamed from: a */
    public final void m54824a(String str, Object obj) throws IOException {
        mo52637a(str);
        mo52599g(obj);
    }

    /* renamed from: a */
    public void mo52645a(JsonParser jsonParser) throws IOException {
        JsonToken u = jsonParser.mo53942u();
        if (u == null) {
            m54812j("No current event to copy");
        }
        switch (u.m54793id()) {
            case -1:
                m54812j("No current event to copy");
                return;
            case 0:
            default:
                m54811x();
                return;
            case 1:
                mo52593s();
                return;
            case 2:
                mo52592t();
                return;
            case 3:
                mo52595q();
                return;
            case 4:
                mo52594r();
                return;
            case 5:
                mo52637a(jsonParser.mo52585E());
                return;
            case 6:
                if (jsonParser.mo52580K()) {
                    mo52629a(jsonParser.mo52583H(), jsonParser.mo52581J(), jsonParser.mo52582I());
                    return;
                } else {
                    mo52619b(jsonParser.mo52584G());
                    return;
                }
            case 7:
                JsonParser.NumberType M = jsonParser.mo52578M();
                if (M == JsonParser.NumberType.INT) {
                    mo52608d(jsonParser.mo52577P());
                    return;
                } else if (M == JsonParser.NumberType.BIG_INTEGER) {
                    mo52633a(jsonParser.mo52575R());
                    return;
                } else {
                    mo52627b(jsonParser.mo52576Q());
                    return;
                }
            case 8:
                JsonParser.NumberType M2 = jsonParser.mo52578M();
                if (M2 == JsonParser.NumberType.BIG_DECIMAL) {
                    mo52634a(jsonParser.mo52572U());
                    return;
                } else if (M2 == JsonParser.NumberType.FLOAT) {
                    mo52652a(jsonParser.mo52574S());
                    return;
                } else {
                    mo52653a(jsonParser.mo52573T());
                    return;
                }
            case 9:
                mo52631a(true);
                return;
            case 10:
                mo52631a(false);
                return;
            case 11:
                mo52591u();
                return;
            case 12:
                mo52599g(jsonParser.mo52571W());
                return;
        }
    }

    /* renamed from: b */
    public void mo52625b(JsonParser jsonParser) throws IOException {
        JsonToken u = jsonParser.mo53942u();
        if (u == null) {
            m54812j("No current event to copy");
        }
        int id = u.m54793id();
        if (id == 5) {
            mo52637a(jsonParser.mo52585E());
            id = jsonParser.mo52548n().m54793id();
        }
        if (id == 1) {
            mo52593s();
            while (jsonParser.mo52548n() != JsonToken.END_OBJECT) {
                mo52625b(jsonParser);
            }
            mo52592t();
        } else if (id != 3) {
            mo52645a(jsonParser);
        } else {
            mo52595q();
            while (jsonParser.mo52548n() != JsonToken.END_ARRAY) {
                mo52625b(jsonParser);
            }
            mo52594r();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void m54812j(String str) throws JsonGenerationException {
        throw new JsonGenerationException(str, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public final void m54811x() {
        C4840j.m53883b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: y */
    public void mo52588y() {
        throw new UnsupportedOperationException("Operation not supported by generator of type " + getClass().getName());
    }

    /* renamed from: a */
    protected final void m54832a(int i, int i2, int i3) {
        if (i2 < 0 || i2 + i3 > i) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void m54814h(Object obj) throws IOException {
        if (obj == null) {
            mo52591u();
        } else if (obj instanceof String) {
            mo52619b((String) obj);
        } else {
            if (obj instanceof Number) {
                Number number = (Number) obj;
                if (number instanceof Integer) {
                    mo52608d(number.intValue());
                    return;
                } else if (number instanceof Long) {
                    mo52627b(number.longValue());
                    return;
                } else if (number instanceof Double) {
                    mo52653a(number.doubleValue());
                    return;
                } else if (number instanceof Float) {
                    mo52652a(number.floatValue());
                    return;
                } else if (number instanceof Short) {
                    mo52632a(number.shortValue());
                    return;
                } else if (number instanceof Byte) {
                    mo52632a(number.byteValue());
                    return;
                } else if (number instanceof BigInteger) {
                    mo52633a((BigInteger) number);
                    return;
                } else if (number instanceof BigDecimal) {
                    mo52634a((BigDecimal) number);
                    return;
                } else if (number instanceof AtomicInteger) {
                    mo52608d(((AtomicInteger) number).get());
                    return;
                } else if (number instanceof AtomicLong) {
                    mo52627b(((AtomicLong) number).get());
                    return;
                }
            } else if (obj instanceof byte[]) {
                m54820a((byte[]) obj);
                return;
            } else if (obj instanceof Boolean) {
                mo52631a(((Boolean) obj).booleanValue());
                return;
            } else if (obj instanceof AtomicBoolean) {
                mo52631a(((AtomicBoolean) obj).get());
                return;
            }
            throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + obj.getClass().getName() + ")");
        }
    }
}
