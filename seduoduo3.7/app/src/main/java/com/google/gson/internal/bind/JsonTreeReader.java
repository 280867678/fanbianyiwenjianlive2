package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class JsonTreeReader extends JsonReader {

    /* renamed from: q */
    public static final Reader f27775q = new Reader() { // from class: com.google.gson.internal.bind.JsonTreeReader.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: r */
    public static final Object f27776r = new Object();

    /* renamed from: s */
    public Object[] f27777s = new Object[32];

    /* renamed from: t */
    public int f27778t = 0;

    /* renamed from: u */
    public String[] f27779u = new String[32];

    /* renamed from: v */
    public int[] f27780v = new int[32];

    public JsonTreeReader(JsonElement jsonElement) {
        super(f27775q);
        m15293b(jsonElement);
    }

    /* renamed from: j */
    private String m15290j() {
        return " at path " + mo15223F();
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: F */
    public String mo15223F() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.f27778t) {
            Object[] objArr = this.f27777s;
            if (objArr[i] instanceof JsonArray) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f27780v[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof JsonObject) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f27779u;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: S */
    public boolean mo15222S() throws IOException {
        m15294a(JsonToken.BOOLEAN);
        boolean n = ((JsonPrimitive) m15291ia()).m15402n();
        int i = this.f27778t;
        if (i > 0) {
            int[] iArr = this.f27780v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return n;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: T */
    public double mo15221T() throws IOException {
        JsonToken aa = mo15209aa();
        if (aa == JsonToken.NUMBER || aa == JsonToken.STRING) {
            double o = ((JsonPrimitive) m15292ha()).m15401o();
            if (m15190i() || (!Double.isNaN(o) && !Double.isInfinite(o))) {
                m15291ia();
                int i = this.f27778t;
                if (i > 0) {
                    int[] iArr = this.f27780v;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return o;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + o);
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + aa + m15290j());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: U */
    public int mo15220U() throws IOException {
        JsonToken aa = mo15209aa();
        if (aa == JsonToken.NUMBER || aa == JsonToken.STRING) {
            int p = ((JsonPrimitive) m15292ha()).m15400p();
            m15291ia();
            int i = this.f27778t;
            if (i > 0) {
                int[] iArr = this.f27780v;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return p;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + aa + m15290j());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: V */
    public long mo15219V() throws IOException {
        JsonToken aa = mo15209aa();
        if (aa == JsonToken.NUMBER || aa == JsonToken.STRING) {
            long q = ((JsonPrimitive) m15292ha()).m15399q();
            m15291ia();
            int i = this.f27778t;
            if (i > 0) {
                int[] iArr = this.f27780v;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return q;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + aa + m15290j());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: W */
    public String mo15218W() throws IOException {
        m15294a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m15292ha()).next();
        String str = (String) entry.getKey();
        this.f27779u[this.f27778t - 1] = str;
        m15293b(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: X */
    public void mo15217X() throws IOException {
        m15294a(JsonToken.NULL);
        m15291ia();
        int i = this.f27778t;
        if (i > 0) {
            int[] iArr = this.f27780v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: Y */
    public String mo15216Y() throws IOException {
        JsonToken aa = mo15209aa();
        if (aa == JsonToken.STRING || aa == JsonToken.NUMBER) {
            String s = ((JsonPrimitive) m15291ia()).m15397s();
            int i = this.f27778t;
            if (i > 0) {
                int[] iArr = this.f27780v;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return s;
        }
        throw new IllegalStateException("Expected " + JsonToken.STRING + " but was " + aa + m15290j());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: a */
    public void mo15214a() throws IOException {
        m15294a(JsonToken.BEGIN_ARRAY);
        m15293b(((JsonArray) m15292ha()).iterator());
        this.f27780v[this.f27778t - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: aa */
    public JsonToken mo15209aa() throws IOException {
        if (this.f27778t == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object ha = m15292ha();
        if (ha instanceof Iterator) {
            boolean z = this.f27777s[this.f27778t - 2] instanceof JsonObject;
            Iterator it = (Iterator) ha;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            m15293b(it.next());
            return mo15209aa();
        } else if (ha instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (ha instanceof JsonArray) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (ha instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) ha;
                if (jsonPrimitive.m15394v()) {
                    return JsonToken.STRING;
                }
                if (jsonPrimitive.m15396t()) {
                    return JsonToken.BOOLEAN;
                }
                if (jsonPrimitive.m15395u()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (ha instanceof JsonNull) {
                return JsonToken.NULL;
            } else {
                if (ha == f27776r) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: b */
    public void mo15208b() throws IOException {
        m15294a(JsonToken.BEGIN_OBJECT);
        m15293b(((JsonObject) m15292ha()).entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27777s = new Object[]{f27776r};
        this.f27778t = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: f */
    public void mo15195f() throws IOException {
        m15294a(JsonToken.END_ARRAY);
        m15291ia();
        m15291ia();
        int i = this.f27778t;
        if (i > 0) {
            int[] iArr = this.f27780v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: g */
    public void mo15193g() throws IOException {
        m15294a(JsonToken.END_OBJECT);
        m15291ia();
        m15291ia();
        int i = this.f27778t;
        if (i > 0) {
            int[] iArr = this.f27780v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: ga */
    public void mo15192ga() throws IOException {
        if (mo15209aa() == JsonToken.NAME) {
            mo15218W();
            this.f27779u[this.f27778t - 2] = "null";
        } else {
            m15291ia();
            int i = this.f27778t;
            if (i > 0) {
                this.f27779u[i - 1] = "null";
            }
        }
        int i2 = this.f27778t;
        if (i2 > 0) {
            int[] iArr = this.f27780v;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: h */
    public boolean mo15191h() throws IOException {
        JsonToken aa = mo15209aa();
        return (aa == JsonToken.END_OBJECT || aa == JsonToken.END_ARRAY) ? false : true;
    }

    /* renamed from: ha */
    public final Object m15292ha() {
        return this.f27777s[this.f27778t - 1];
    }

    /* renamed from: ia */
    public final Object m15291ia() {
        Object[] objArr = this.f27777s;
        int i = this.f27778t - 1;
        this.f27778t = i;
        Object obj = objArr[i];
        objArr[this.f27778t] = null;
        return obj;
    }

    /* renamed from: ja */
    public void m15289ja() throws IOException {
        m15294a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m15292ha()).next();
        m15293b(entry.getValue());
        m15293b(new JsonPrimitive((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return JsonTreeReader.class.getSimpleName();
    }

    /* renamed from: b */
    public final void m15293b(Object obj) {
        int i = this.f27778t;
        Object[] objArr = this.f27777s;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.f27777s = Arrays.copyOf(objArr, i2);
            this.f27780v = Arrays.copyOf(this.f27780v, i2);
            this.f27779u = (String[]) Arrays.copyOf(this.f27779u, i2);
        }
        Object[] objArr2 = this.f27777s;
        int i3 = this.f27778t;
        this.f27778t = i3 + 1;
        objArr2[i3] = obj;
    }

    /* renamed from: a */
    public final void m15294a(JsonToken jsonToken) throws IOException {
        if (mo15209aa() != jsonToken) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + mo15209aa() + m15290j());
        }
    }
}
