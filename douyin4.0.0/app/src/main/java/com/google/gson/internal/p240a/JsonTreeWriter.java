package com.google.gson.internal.p240a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.gson.internal.a.f */
/* loaded from: classes2.dex */
public final class JsonTreeWriter extends JsonWriter {

    /* renamed from: a */
    private static final Writer f25399a = new Writer() { // from class: com.google.gson.internal.a.f.1
        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: b */
    private static final JsonPrimitive f25400b = new JsonPrimitive("closed");

    /* renamed from: d */
    private String f25402d;

    /* renamed from: c */
    private final List<JsonElement> f25401c = new ArrayList();

    /* renamed from: e */
    private JsonElement f25403e = JsonNull.f25584a;

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() throws IOException {
    }

    public JsonTreeWriter() {
        super(f25399a);
    }

    /* renamed from: a */
    public JsonElement m16293a() {
        if (this.f25401c.isEmpty()) {
            return this.f25403e;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f25401c);
    }

    /* renamed from: j */
    private JsonElement m16291j() {
        List<JsonElement> list = this.f25401c;
        return list.get(list.size() - 1);
    }

    /* renamed from: a */
    private void m16292a(JsonElement kVar) {
        if (this.f25402d != null) {
            if (!kVar.m16129s() || m16011i()) {
                ((JsonObject) m16291j()).m16120a(this.f25402d, kVar);
            }
            this.f25402d = null;
        } else if (this.f25401c.isEmpty()) {
            this.f25403e = kVar;
        } else {
            JsonElement j = m16291j();
            if (j instanceof JsonArray) {
                ((JsonArray) j).m16362a(kVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: b */
    public JsonWriter mo16026b() throws IOException {
        JsonArray hVar = new JsonArray();
        m16292a(hVar);
        this.f25401c.add(hVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: c */
    public JsonWriter mo16022c() throws IOException {
        if (this.f25401c.isEmpty() || this.f25402d != null) {
            throw new IllegalStateException();
        } else if (m16291j() instanceof JsonArray) {
            List<JsonElement> list = this.f25401c;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: d */
    public JsonWriter mo16019d() throws IOException {
        JsonObject mVar = new JsonObject();
        m16292a(mVar);
        this.f25401c.add(mVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: e */
    public JsonWriter mo16016e() throws IOException {
        if (this.f25401c.isEmpty() || this.f25402d != null) {
            throw new IllegalStateException();
        } else if (m16291j() instanceof JsonObject) {
            List<JsonElement> list = this.f25401c;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo16028a(String str) throws IOException {
        if (this.f25401c.isEmpty() || this.f25402d != null) {
            throw new IllegalStateException();
        } else if (m16291j() instanceof JsonObject) {
            this.f25402d = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: b */
    public JsonWriter mo16024b(String str) throws IOException {
        if (str == null) {
            return mo16014f();
        }
        m16292a(new JsonPrimitive(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: f */
    public JsonWriter mo16014f() throws IOException {
        m16292a(JsonNull.f25584a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo16027a(boolean z) throws IOException {
        m16292a(new JsonPrimitive(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo16030a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo16014f();
        }
        m16292a(new JsonPrimitive(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo16035a(double d) throws IOException {
        if (m16013g() || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            m16292a(new JsonPrimitive((Number) Double.valueOf(d)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo16031a(long j) throws IOException {
        m16292a(new JsonPrimitive((Number) Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo16029a(Number number) throws IOException {
        if (number == null) {
            return mo16014f();
        }
        if (!m16013g()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m16292a(new JsonPrimitive(number));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f25401c.isEmpty()) {
            this.f25401c.add(f25400b);
            return;
        }
        throw new IOException("Incomplete document");
    }
}
