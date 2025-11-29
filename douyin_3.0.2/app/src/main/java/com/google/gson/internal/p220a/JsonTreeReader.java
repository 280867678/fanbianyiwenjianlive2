package com.google.gson.internal.p220a;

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
/* loaded from: classes.dex */
public final class JsonTreeReader extends JsonReader {

    /* renamed from: b */
    private static final Reader f23367b = new Reader() { // from class: com.google.gson.internal.a.e.1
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
    private static final Object f23368c = new Object();

    /* renamed from: d */
    private Object[] f23369d = new Object[32];

    /* renamed from: e */
    private int f23370e = 0;

    /* renamed from: f */
    private String[] f23371f = new String[32];

    /* renamed from: g */
    private int[] f23372g = new int[32];

    public JsonTreeReader(JsonElement kVar) {
        super(f23367b);
        m13713a(kVar);
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: a */
    public void mo13487a() throws IOException {
        m13714a(JsonToken.BEGIN_ARRAY);
        m13713a(((JsonArray) m13711t()).iterator());
        this.f23372g[this.f23370e - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: b */
    public void mo13482b() throws IOException {
        m13714a(JsonToken.END_ARRAY);
        m13710u();
        m13710u();
        int i = this.f23370e;
        if (i > 0) {
            int[] iArr = this.f23372g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: c */
    public void mo13477c() throws IOException {
        m13714a(JsonToken.BEGIN_OBJECT);
        m13713a(((JsonObject) m13711t()).m13530b().iterator());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: d */
    public void mo13475d() throws IOException {
        m13714a(JsonToken.END_OBJECT);
        m13710u();
        m13710u();
        int i = this.f23370e;
        if (i > 0) {
            int[] iArr = this.f23372g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: e */
    public boolean mo13474e() throws IOException {
        JsonToken f = mo13473f();
        return (f == JsonToken.END_OBJECT || f == JsonToken.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: f */
    public JsonToken mo13473f() throws IOException {
        if (this.f23370e == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object t = m13711t();
        if (t instanceof Iterator) {
            boolean z = this.f23369d[this.f23370e - 2] instanceof JsonObject;
            Iterator it = (Iterator) t;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            m13713a(it.next());
            return mo13473f();
        } else if (t instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (t instanceof JsonArray) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (t instanceof JsonPrimitive) {
                JsonPrimitive oVar = (JsonPrimitive) t;
                if (oVar.m13499z()) {
                    return JsonToken.STRING;
                }
                if (oVar.m13516b()) {
                    return JsonToken.BOOLEAN;
                }
                if (oVar.m13500y()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (t instanceof JsonNull) {
                return JsonToken.NULL;
            } else {
                if (t == f23368c) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    /* renamed from: t */
    private Object m13711t() {
        return this.f23369d[this.f23370e - 1];
    }

    /* renamed from: u */
    private Object m13710u() {
        Object[] objArr = this.f23369d;
        int i = this.f23370e - 1;
        this.f23370e = i;
        Object obj = objArr[i];
        objArr[this.f23370e] = null;
        return obj;
    }

    /* renamed from: a */
    private void m13714a(JsonToken jsonToken) throws IOException {
        if (mo13473f() != jsonToken) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + mo13473f() + m13709v());
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: g */
    public String mo13472g() throws IOException {
        m13714a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m13711t()).next();
        String str = (String) entry.getKey();
        this.f23371f[this.f23370e - 1] = str;
        m13713a(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: h */
    public String mo13471h() throws IOException {
        JsonToken f = mo13473f();
        if (f == JsonToken.STRING || f == JsonToken.NUMBER) {
            String d = ((JsonPrimitive) m13710u()).mo13513d();
            int i = this.f23370e;
            if (i > 0) {
                int[] iArr = this.f23372g;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return d;
        }
        throw new IllegalStateException("Expected " + JsonToken.STRING + " but was " + f + m13709v());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: i */
    public boolean mo13470i() throws IOException {
        m13714a(JsonToken.BOOLEAN);
        boolean n = ((JsonPrimitive) m13710u()).mo13503n();
        int i = this.f23370e;
        if (i > 0) {
            int[] iArr = this.f23372g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return n;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: j */
    public void mo13469j() throws IOException {
        m13714a(JsonToken.NULL);
        m13710u();
        int i = this.f23370e;
        if (i > 0) {
            int[] iArr = this.f23372g;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: k */
    public double mo13468k() throws IOException {
        JsonToken f = mo13473f();
        if (f == JsonToken.NUMBER || f == JsonToken.STRING) {
            double e = ((JsonPrimitive) m13711t()).mo13512e();
            if (m13462q() || (!Double.isNaN(e) && !Double.isInfinite(e))) {
                m13710u();
                int i = this.f23370e;
                if (i > 0) {
                    int[] iArr = this.f23372g;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return e;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + e);
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f + m13709v());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: l */
    public long mo13467l() throws IOException {
        JsonToken f = mo13473f();
        if (f == JsonToken.NUMBER || f == JsonToken.STRING) {
            long i = ((JsonPrimitive) m13711t()).mo13508i();
            m13710u();
            int i2 = this.f23370e;
            if (i2 > 0) {
                int[] iArr = this.f23372g;
                int i3 = i2 - 1;
                iArr[i3] = iArr[i3] + 1;
            }
            return i;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f + m13709v());
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: m */
    public int mo13466m() throws IOException {
        JsonToken f = mo13473f();
        if (f == JsonToken.NUMBER || f == JsonToken.STRING) {
            int j = ((JsonPrimitive) m13711t()).mo13507j();
            m13710u();
            int i = this.f23370e;
            if (i > 0) {
                int[] iArr = this.f23372g;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return j;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f + m13709v());
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23369d = new Object[]{f23368c};
        this.f23370e = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: n */
    public void mo13465n() throws IOException {
        if (mo13473f() == JsonToken.NAME) {
            mo13472g();
            this.f23371f[this.f23370e - 2] = "null";
        } else {
            m13710u();
            int i = this.f23370e;
            if (i > 0) {
                this.f23371f[i - 1] = "null";
            }
        }
        int i2 = this.f23370e;
        if (i2 > 0) {
            int[] iArr = this.f23372g;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: o */
    public void m13712o() throws IOException {
        m13714a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m13711t()).next();
        m13713a(entry.getValue());
        m13713a(new JsonPrimitive((String) entry.getKey()));
    }

    /* renamed from: a */
    private void m13713a(Object obj) {
        int i = this.f23370e;
        Object[] objArr = this.f23369d;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f23372g, 0, iArr, 0, this.f23370e);
            System.arraycopy(this.f23371f, 0, strArr, 0, this.f23370e);
            this.f23369d = objArr2;
            this.f23372g = iArr;
            this.f23371f = strArr;
        }
        Object[] objArr3 = this.f23369d;
        int i2 = this.f23370e;
        this.f23370e = i2 + 1;
        objArr3[i2] = obj;
    }

    @Override // com.google.gson.stream.JsonReader
    /* renamed from: p */
    public String mo13463p() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (i < this.f23370e) {
            Object[] objArr = this.f23369d;
            if (objArr[i] instanceof JsonArray) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f23372g[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof JsonObject) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f23371f;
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
    private String m13709v() {
        return " at path " + mo13463p();
    }
}
