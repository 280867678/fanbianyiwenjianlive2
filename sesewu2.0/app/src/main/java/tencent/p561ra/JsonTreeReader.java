package tencent.p561ra;

import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import tencent.p468oa.JsonArray;
import tencent.p468oa.JsonNull;
import tencent.p468oa.JsonObject;
import tencent.p468oa.JsonPrimitive;
import tencent.p530qa.LinkedTreeMap;
import tencent.p583s1.outline;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;

/* renamed from: tencent.ra.e */
/* loaded from: classes.dex */
public final class JsonTreeReader extends JsonReader {

    /* renamed from: u */
    public static final Object f19741u = new Object();

    /* renamed from: q */
    public Object[] f19742q;

    /* renamed from: r */
    public int f19743r;

    /* renamed from: s */
    public String[] f19744s;

    /* renamed from: t */
    public int[] f19745t;

    /* compiled from: JsonTreeReader.java */
    /* renamed from: tencent.ra.e$a */
    /* loaded from: classes.dex */
    public class C5099a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    static {
        new C5099a();
    }

    /* renamed from: l0 */
    private String m3813l0() {
        StringBuilder T = outline.m3646T(" at path ");
        T.append(mo2274a0());
        return T.toString();
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: B0 */
    public void mo2280B0() {
        if (mo2257w0() == JsonToken.NAME) {
            mo2264q0();
            this.f19744s[this.f19743r - 2] = "null";
        } else {
            m3815F0();
            int i = this.f19743r;
            if (i > 0) {
                this.f19744s[i - 1] = "null";
            }
        }
        int i2 = this.f19743r;
        if (i2 > 0) {
            int[] iArr = this.f19745t;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    /* renamed from: D0 */
    public final void m3817D0(JsonToken bVar) {
        if (mo2257w0() != bVar) {
            throw new IllegalStateException("Expected " + bVar + " but was " + mo2257w0() + m3813l0());
        }
    }

    /* renamed from: E0 */
    public final Object m3816E0() {
        return this.f19742q[this.f19743r - 1];
    }

    /* renamed from: F0 */
    public final Object m3815F0() {
        Object[] objArr = this.f19742q;
        int i = this.f19743r - 1;
        this.f19743r = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: G0 */
    public final void m3814G0(Object obj) {
        int i = this.f19743r;
        Object[] objArr = this.f19742q;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.f19742q = Arrays.copyOf(objArr, i2);
            this.f19745t = Arrays.copyOf(this.f19745t, i2);
            this.f19744s = (String[]) Arrays.copyOf(this.f19744s, i2);
        }
        Object[] objArr2 = this.f19742q;
        int i3 = this.f19743r;
        this.f19743r = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: S */
    public void mo2277S() {
        m3817D0(JsonToken.END_ARRAY);
        m3815F0();
        m3815F0();
        int i = this.f19743r;
        if (i > 0) {
            int[] iArr = this.f19745t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: T */
    public void mo2276T() {
        m3817D0(JsonToken.END_OBJECT);
        m3815F0();
        m3815F0();
        int i = this.f19743r;
        if (i > 0) {
            int[] iArr = this.f19745t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: a0 */
    public String mo2274a0() {
        StringBuilder P = outline.m3650P('$');
        int i = 0;
        while (i < this.f19743r) {
            Object[] objArr = this.f19742q;
            if (objArr[i] instanceof JsonArray) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    P.append('[');
                    P.append(this.f19745t[i]);
                    P.append(']');
                }
            } else if (objArr[i] instanceof JsonObject) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    P.append('.');
                    String[] strArr = this.f19744s;
                    if (strArr[i] != null) {
                        P.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return P.toString();
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: b */
    public void mo2273b() {
        m3817D0(JsonToken.BEGIN_ARRAY);
        m3814G0(((JsonArray) m3816E0()).iterator());
        this.f19745t[this.f19743r - 1] = 0;
    }

    @Override // tencent.p685va.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19742q = new Object[]{f19741u};
        this.f19743r = 1;
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: d0 */
    public boolean mo2272d0() {
        JsonToken w0 = mo2257w0();
        return (w0 == JsonToken.END_OBJECT || w0 == JsonToken.END_ARRAY) ? false : true;
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: m0 */
    public boolean mo2269m0() {
        m3817D0(JsonToken.BOOLEAN);
        boolean g = ((JsonPrimitive) m3815F0()).m5356g();
        int i = this.f19743r;
        if (i > 0) {
            int[] iArr = this.f19745t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return g;
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: n0 */
    public double mo2268n0() {
        JsonToken w0 = mo2257w0();
        JsonToken bVar = JsonToken.NUMBER;
        if (w0 == bVar || w0 == JsonToken.STRING) {
            JsonPrimitive tVar = (JsonPrimitive) m3816E0();
            double doubleValue = tVar.f16363a instanceof Number ? tVar.m5355h().doubleValue() : Double.parseDouble(tVar.m5354i());
            if (this.f22518b || (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue))) {
                m3815F0();
                int i = this.f19743r;
                if (i > 0) {
                    int[] iArr = this.f19745t;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return doubleValue;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + doubleValue);
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + w0 + m3813l0());
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: o0 */
    public int mo2267o0() {
        JsonToken w0 = mo2257w0();
        JsonToken bVar = JsonToken.NUMBER;
        if (w0 == bVar || w0 == JsonToken.STRING) {
            JsonPrimitive tVar = (JsonPrimitive) m3816E0();
            int intValue = tVar.f16363a instanceof Number ? tVar.m5355h().intValue() : Integer.parseInt(tVar.m5354i());
            m3815F0();
            int i = this.f19743r;
            if (i > 0) {
                int[] iArr = this.f19745t;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return intValue;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + w0 + m3813l0());
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: p0 */
    public long mo2266p0() {
        JsonToken w0 = mo2257w0();
        JsonToken bVar = JsonToken.NUMBER;
        if (w0 == bVar || w0 == JsonToken.STRING) {
            JsonPrimitive tVar = (JsonPrimitive) m3816E0();
            long longValue = tVar.f16363a instanceof Number ? tVar.m5355h().longValue() : Long.parseLong(tVar.m5354i());
            m3815F0();
            int i = this.f19743r;
            if (i > 0) {
                int[] iArr = this.f19745t;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return longValue;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + w0 + m3813l0());
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: q */
    public void mo2265q() {
        m3817D0(JsonToken.BEGIN_OBJECT);
        m3814G0(new LinkedTreeMap.C4581b.C4582a((LinkedTreeMap.C4581b) ((JsonObject) m3816E0()).f16362a.entrySet()));
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: q0 */
    public String mo2264q0() {
        m3817D0(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m3816E0()).next();
        String str = (String) entry.getKey();
        this.f19744s[this.f19743r - 1] = str;
        m3814G0(entry.getValue());
        return str;
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: s0 */
    public void mo2261s0() {
        m3817D0(JsonToken.NULL);
        m3815F0();
        int i = this.f19743r;
        if (i > 0) {
            int[] iArr = this.f19745t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // tencent.p685va.JsonReader
    public String toString() {
        return JsonTreeReader.class.getSimpleName();
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: u0 */
    public String mo2259u0() {
        JsonToken w0 = mo2257w0();
        JsonToken bVar = JsonToken.STRING;
        if (w0 == bVar || w0 == JsonToken.NUMBER) {
            String i = ((JsonPrimitive) m3815F0()).m5354i();
            int i2 = this.f19743r;
            if (i2 > 0) {
                int[] iArr = this.f19745t;
                int i3 = i2 - 1;
                iArr[i3] = iArr[i3] + 1;
            }
            return i;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + w0 + m3813l0());
    }

    @Override // tencent.p685va.JsonReader
    /* renamed from: w0 */
    public JsonToken mo2257w0() {
        if (this.f19743r == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object E0 = m3816E0();
        if (E0 instanceof Iterator) {
            boolean z = this.f19742q[this.f19743r - 2] instanceof JsonObject;
            Iterator it = (Iterator) E0;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            m3814G0(it.next());
            return mo2257w0();
        } else if (E0 instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (E0 instanceof JsonArray) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (E0 instanceof JsonPrimitive) {
                Object obj = ((JsonPrimitive) E0).f16363a;
                if (obj instanceof String) {
                    return JsonToken.STRING;
                }
                if (obj instanceof Boolean) {
                    return JsonToken.BOOLEAN;
                }
                if (obj instanceof Number) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (E0 instanceof JsonNull) {
                return JsonToken.NULL;
            } else {
                if (E0 == f19741u) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }
}
