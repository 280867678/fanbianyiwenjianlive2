package com.google.gson.internal.p220a;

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
/* loaded from: classes.dex */
public final class JsonTreeWriter extends JsonWriter {

    /* renamed from: a */
    private static final Writer f23373a = new Writer() { // from class: com.google.gson.internal.a.f.1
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
    private static final JsonPrimitive f23374b = new JsonPrimitive("closed");

    /* renamed from: d */
    private String f23376d;

    /* renamed from: c */
    private final List<JsonElement> f23375c = new ArrayList();

    /* renamed from: e */
    private JsonElement f23377e = JsonNull.f23558a;

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() throws IOException {
    }

    public JsonTreeWriter() {
        super(f23373a);
    }

    /* renamed from: a */
    public JsonElement m13708a() {
        if (this.f23375c.isEmpty()) {
            return this.f23377e;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f23375c);
    }

    /* renamed from: j */
    private JsonElement m13706j() {
        List<JsonElement> list = this.f23375c;
        return list.get(list.size() - 1);
    }

    /* renamed from: a */
    private void m13707a(JsonElement kVar) {
        if (this.f23376d != null) {
            if (!kVar.m13544s() || m13426i()) {
                ((JsonObject) m13706j()).m13535a(this.f23376d, kVar);
            }
            this.f23376d = null;
        } else if (this.f23375c.isEmpty()) {
            this.f23377e = kVar;
        } else {
            JsonElement j = m13706j();
            if (j instanceof JsonArray) {
                ((JsonArray) j).m13777a(kVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: b */
    public JsonWriter mo13441b() throws IOException {
        JsonArray hVar = new JsonArray();
        m13707a(hVar);
        this.f23375c.add(hVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: c */
    public JsonWriter mo13437c() throws IOException {
        if (this.f23375c.isEmpty() || this.f23376d != null) {
            throw new IllegalStateException();
        } else if (m13706j() instanceof JsonArray) {
            List<JsonElement> list = this.f23375c;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: d */
    public JsonWriter mo13434d() throws IOException {
        JsonObject mVar = new JsonObject();
        m13707a(mVar);
        this.f23375c.add(mVar);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: e */
    public JsonWriter mo13431e() throws IOException {
        if (this.f23375c.isEmpty() || this.f23376d != null) {
            throw new IllegalStateException();
        } else if (m13706j() instanceof JsonObject) {
            List<JsonElement> list = this.f23375c;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo13443a(String str) throws IOException {
        if (this.f23375c.isEmpty() || this.f23376d != null) {
            throw new IllegalStateException();
        } else if (m13706j() instanceof JsonObject) {
            this.f23376d = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: b */
    public JsonWriter mo13439b(String str) throws IOException {
        if (str == null) {
            return mo13429f();
        }
        m13707a(new JsonPrimitive(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: f */
    public JsonWriter mo13429f() throws IOException {
        m13707a(JsonNull.f23558a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo13442a(boolean z) throws IOException {
        m13707a(new JsonPrimitive(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo13445a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo13429f();
        }
        m13707a(new JsonPrimitive(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo13450a(double d) throws IOException {
        if (m13428g() || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            m13707a(new JsonPrimitive((Number) Double.valueOf(d)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo13446a(long j) throws IOException {
        m13707a(new JsonPrimitive((Number) Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo13444a(Number number) throws IOException {
        if (number == null) {
            return mo13429f();
        }
        if (!m13428g()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m13707a(new JsonPrimitive(number));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f23375c.isEmpty()) {
            this.f23375c.add(f23374b);
            return;
        }
        throw new IOException("Incomplete document");
    }
}
