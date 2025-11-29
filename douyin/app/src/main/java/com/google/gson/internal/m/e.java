package com.google.gson.internal.m;

import com.google.gson.h;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.o;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;

/* compiled from: JsonTreeReader.java */
/* loaded from: classes.dex */
public final class e extends com.google.gson.stream.a {
    private static final Reader j1 = new a();
    private static final Object k1 = new Object();
    private Object[] f1 = new Object[32];
    private int g1 = 0;
    private String[] h1 = new String[32];
    private int[] i1 = new int[32];

    /* compiled from: JsonTreeReader.java */
    /* loaded from: classes.dex */
    static class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    }

    public e(k kVar) {
        super(j1);
        a(kVar);
    }

    private String X() {
        return " at path " + t();
    }

    private void a(JsonToken jsonToken) throws IOException {
        if (f0() != jsonToken) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + f0() + X());
        }
    }

    private Object i0() {
        return this.f1[this.g1 - 1];
    }

    private Object j0() {
        Object[] objArr = this.f1;
        int i = this.g1 - 1;
        this.g1 = i;
        Object obj = objArr[i];
        objArr[this.g1] = null;
        return obj;
    }

    @Override // com.google.gson.stream.a
    public void Q() throws IOException {
        a(JsonToken.BEGIN_ARRAY);
        a(((h) i0()).iterator());
        this.i1[this.g1 - 1] = 0;
    }

    @Override // com.google.gson.stream.a
    public void R() throws IOException {
        a(JsonToken.BEGIN_OBJECT);
        a(((m) i0()).w().iterator());
    }

    @Override // com.google.gson.stream.a
    public void T() throws IOException {
        a(JsonToken.END_ARRAY);
        j0();
        j0();
        int i = this.g1;
        if (i > 0) {
            int[] iArr = this.i1;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public void U() throws IOException {
        a(JsonToken.END_OBJECT);
        j0();
        j0();
        int i = this.g1;
        if (i > 0) {
            int[] iArr = this.i1;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public boolean V() throws IOException {
        JsonToken f0 = f0();
        return (f0 == JsonToken.END_OBJECT || f0 == JsonToken.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.a
    public boolean Y() throws IOException {
        a(JsonToken.BOOLEAN);
        boolean d2 = ((o) j0()).d();
        int i = this.g1;
        if (i > 0) {
            int[] iArr = this.i1;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return d2;
    }

    @Override // com.google.gson.stream.a
    public double Z() throws IOException {
        JsonToken f0 = f0();
        if (f0 == JsonToken.NUMBER || f0 == JsonToken.STRING) {
            double h = ((o) i0()).h();
            if (W() || (!Double.isNaN(h) && !Double.isInfinite(h))) {
                j0();
                int i = this.g1;
                if (i > 0) {
                    int[] iArr = this.i1;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return h;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + h);
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f0 + X());
    }

    @Override // com.google.gson.stream.a
    public int a0() throws IOException {
        JsonToken f0 = f0();
        if (f0 == JsonToken.NUMBER || f0 == JsonToken.STRING) {
            int j = ((o) i0()).j();
            j0();
            int i = this.g1;
            if (i > 0) {
                int[] iArr = this.i1;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return j;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f0 + X());
    }

    @Override // com.google.gson.stream.a
    public long b0() throws IOException {
        JsonToken f0 = f0();
        if (f0 == JsonToken.NUMBER || f0 == JsonToken.STRING) {
            long o = ((o) i0()).o();
            j0();
            int i = this.g1;
            if (i > 0) {
                int[] iArr = this.i1;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return o;
        }
        throw new IllegalStateException("Expected " + JsonToken.NUMBER + " but was " + f0 + X());
    }

    @Override // com.google.gson.stream.a
    public String c0() throws IOException {
        a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i0()).next();
        String str = (String) entry.getKey();
        this.h1[this.g1 - 1] = str;
        a(entry.getValue());
        return str;
    }

    @Override // com.google.gson.stream.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1 = new Object[]{k1};
        this.g1 = 1;
    }

    @Override // com.google.gson.stream.a
    public void d0() throws IOException {
        a(JsonToken.NULL);
        j0();
        int i = this.g1;
        if (i > 0) {
            int[] iArr = this.i1;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public String e0() throws IOException {
        JsonToken f0 = f0();
        if (f0 == JsonToken.STRING || f0 == JsonToken.NUMBER) {
            String r = ((o) j0()).r();
            int i = this.g1;
            if (i > 0) {
                int[] iArr = this.i1;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return r;
        }
        throw new IllegalStateException("Expected " + JsonToken.STRING + " but was " + f0 + X());
    }

    @Override // com.google.gson.stream.a
    public JsonToken f0() throws IOException {
        if (this.g1 == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object i0 = i0();
        if (i0 instanceof Iterator) {
            boolean z = this.f1[this.g1 - 2] instanceof m;
            Iterator it = (Iterator) i0;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            a(it.next());
            return f0();
        } else if (i0 instanceof m) {
            return JsonToken.BEGIN_OBJECT;
        } else {
            if (i0 instanceof h) {
                return JsonToken.BEGIN_ARRAY;
            }
            if (i0 instanceof o) {
                o oVar = (o) i0;
                if (oVar.y()) {
                    return JsonToken.STRING;
                }
                if (oVar.w()) {
                    return JsonToken.BOOLEAN;
                }
                if (oVar.x()) {
                    return JsonToken.NUMBER;
                }
                throw new AssertionError();
            } else if (i0 instanceof l) {
                return JsonToken.NULL;
            } else {
                if (i0 == k1) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    @Override // com.google.gson.stream.a
    public void g0() throws IOException {
        if (f0() == JsonToken.NAME) {
            c0();
            this.h1[this.g1 - 2] = "null";
        } else {
            j0();
            int i = this.g1;
            if (i > 0) {
                this.h1[i - 1] = "null";
            }
        }
        int i2 = this.g1;
        if (i2 > 0) {
            int[] iArr = this.i1;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    public void h0() throws IOException {
        a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i0()).next();
        a(entry.getValue());
        a(new o((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.a
    public String t() {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (i < this.g1) {
            Object[] objArr = this.f1;
            if (objArr[i] instanceof h) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.i1[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof m) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.h1;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.gson.stream.a
    public String toString() {
        return e.class.getSimpleName();
    }

    private void a(Object obj) {
        int i = this.g1;
        Object[] objArr = this.f1;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.i1, 0, iArr, 0, this.g1);
            System.arraycopy(this.h1, 0, strArr, 0, this.g1);
            this.f1 = objArr2;
            this.i1 = iArr;
            this.h1 = strArr;
        }
        Object[] objArr3 = this.f1;
        int i2 = this.g1;
        this.g1 = i2 + 1;
        objArr3[i2] = obj;
    }
}
