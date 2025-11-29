package com.google.gson.internal.p240a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;

/* renamed from: com.google.gson.internal.a.e */
/* loaded from: classes2.dex */
public final class JsonTreeReader extends JsonReader {

    /* renamed from: b */
    private static final Reader f25393b = new Reader() { // from class: com.google.gson.internal.a.e.1
        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: c */
    private static final Object f25394c = new Object();

    /* renamed from: d */
    private Object[] f25395d = new Object[32];

    /* renamed from: e */
    private int f25396e = 0;

    /* renamed from: f */
    private String[] f25397f = new String[32];

    /* renamed from: g */
    private int[] f25398g = new int[32];

    public JsonTreeReader(JsonElement kVar) {
        super(f25393b);
        m16298a(kVar);
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: a */
    public void mo16072a() throws IOException {
        m16299a(JsonToken.BEGIN_ARRAY);
        m16298a(((JsonArray) m16296t()).iterator());
        this.f25398g[this.f25396e - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: b */
    public void mo16067b() throws IOException {
        m16299a(JsonToken.END_ARRAY);
        m16295u();
        m16295u();
        int i = this.f25396e;
        if (i > 0) {
            int[] iArr = this.f25398g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: c */
    public void mo16062c() throws IOException {
        m16299a(JsonToken.BEGIN_OBJECT);
        m16298a(((JsonObject) m16296t()).m16115b().iterator());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: d */
    public void mo16060d() throws IOException {
        m16299a(JsonToken.END_OBJECT);
        m16295u();
        m16295u();
        int i = this.f25396e;
        if (i > 0) {
            int[] iArr = this.f25398g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: e */
    public boolean mo16059e() throws IOException {
        JsonToken f = mo16058f();
        return (f == JsonToken.END_OBJECT || f == JsonToken.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: f */
    public JsonToken mo16058f() throws IOException {
        if (this.f25396e == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object t = m16296t();
        if (t instanceof Iterator) {
            boolean z = this.f25395d[this.f25396e - 2] instanceof JsonObject;
            Iterator it = (Iterator) t;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            m16298a(it.next());
            return mo16058f();
        } else if (t instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (t instanceof JsonArray) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (t instanceof JsonPrimitive) {
                JsonPrimitive oVar = (JsonPrimitive) t;
                if (oVar.m16084z()) {
                    return JsonToken.STRING;
                }
                if (oVar.m16101b()) {
                    return JsonToken.BOOLEAN;
                }
                if (oVar.m16085y()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (t instanceof JsonNull) {
                return JsonToken.NULL;
            } else {
                if (t == f25394c) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    /* renamed from: t */
    private Object m16296t() {
        return this.f25395d[this.f25396e - 1];
    }

    /* renamed from: u */
    private Object m16295u() {
        Object[] objArr = this.f25395d;
        int i = this.f25396e - 1;
        this.f25396e = i;
        Object obj = objArr[i];
        objArr[this.f25396e] = null;
        return obj;
    }

    /* renamed from: a */
    private void m16299a(JsonToken jsonToken) throws IOException {
        if (mo16058f() != jsonToken) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + mo16058f() + m16294v());
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: g */
    public String mo16057g() throws IOException {
        m16299a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m16296t()).next();
        String str = (String) entry.getKey();
        this.f25397f[this.f25396e - 1] = str;
        m16298a(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: h */
    public String mo16056h() throws IOException {
        JsonToken f = mo16058f();
        if (f == JsonToken.STRING || f == JsonToken.NUMBER) {
            String d = ((JsonPrimitive) m16295u()).mo16098d();
            int i = this.f25396e;
            if (i > 0) {
                int[] iArr = this.f25398g;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return d;
        }
        throw new IllegalStateException("Expected " + JsonToken.STRING + " but was " + f + m16294v());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: i */
    public boolean mo16055i() throws IOException {
        m16299a(JsonToken.BOOLEAN);
        boolean n = ((JsonPrimitive) m16295u()).mo16088n();
        int i = this.f25396e;
        if (i > 0) {
            int[] iArr = this.f25398g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return n;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: j */
    public void mo16054j() throws IOException {
        m16299a(JsonToken.NULL);
        m16295u();
        int i = this.f25396e;
        if (i > 0) {
            int[] iArr = this.f25398g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: k */
    public double mo16053k() throws IOException {
        JsonToken f = mo16058f();
        if (f == JsonToken.NUMBER || f == JsonToken.STRING) {
            double e = ((JsonPrimitive) m16296t()).mo16097e();
            if (m16047q() || (!Double.isNaN(e) && !Double.isInfinite(e))) {
                m16295u();
                int i = this.f25396e;
                if (i > 0) {
                    int[] iArr = this.f25398g;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return e;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + e);
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f + m16294v());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: l */
    public long mo16052l() throws IOException {
        JsonToken f = mo16058f();
        if (f == JsonToken.NUMBER || f == JsonToken.STRING) {
            long i = ((JsonPrimitive) m16296t()).mo16093i();
            m16295u();
            int i2 = this.f25396e;
            if (i2 > 0) {
                int[] iArr = this.f25398g;
                int i3 = i2 - 1;
                iArr[i3] = iArr[i3] + 1;
            }
            return i;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f + m16294v());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: m */
    public int mo16051m() throws IOException {
        JsonToken f = mo16058f();
        if (f == JsonToken.NUMBER || f == JsonToken.STRING) {
            int j = ((JsonPrimitive) m16296t()).mo16092j();
            m16295u();
            int i = this.f25396e;
            if (i > 0) {
                int[] iArr = this.f25398g;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return j;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f + m16294v());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25395d = new Object[]{f25394c};
        this.f25396e = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: n */
    public void mo16050n() throws IOException {
        if (mo16058f() == JsonToken.NAME) {
            mo16057g();
            this.f25397f[this.f25396e - 2] = "null";
        } else {
            m16295u();
            int i = this.f25396e;
            if (i > 0) {
                this.f25397f[i - 1] = "null";
            }
        }
        int i2 = this.f25396e;
        if (i2 > 0) {
            int[] iArr = this.f25398g;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: o */
    public void m16297o() throws IOException {
        m16299a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m16296t()).next();
        m16298a(entry.getValue());
        m16298a(new JsonPrimitive((String) entry.getKey()));
    }

    /* renamed from: a */
    private void m16298a(Object obj) {
        int i = this.f25396e;
        Object[] objArr = this.f25395d;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f25398g, 0, iArr, 0, this.f25396e);
            System.arraycopy(this.f25397f, 0, strArr, 0, this.f25396e);
            this.f25395d = objArr2;
            this.f25398g = iArr;
            this.f25397f = strArr;
        }
        Object[] objArr3 = this.f25395d;
        int i2 = this.f25396e;
        this.f25396e = i2 + 1;
        objArr3[i2] = obj;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: p */
    public String mo16048p() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (i < this.f25396e) {
            Object[] objArr = this.f25395d;
            if (objArr[i] instanceof JsonArray) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f25398g[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof JsonObject) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f25397f;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    /* renamed from: v */
    private String m16294v() {
        return " at path " + mo16048p();
    }
}
