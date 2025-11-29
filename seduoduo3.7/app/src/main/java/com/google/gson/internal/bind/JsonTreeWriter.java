package com.google.gson.internal.bind;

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

/* loaded from: classes2.dex */
public final class JsonTreeWriter extends JsonWriter {

    /* renamed from: l */
    public static final Writer f27781l = new Writer() { // from class: com.google.gson.internal.bind.JsonTreeWriter.1
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    };

    /* renamed from: m */
    public static final JsonPrimitive f27782m = new JsonPrimitive("closed");

    /* renamed from: o */
    public String f27784o;

    /* renamed from: n */
    public final List<JsonElement> f27783n = new ArrayList();

    /* renamed from: p */
    public JsonElement f27785p = JsonNull.f27672a;

    public JsonTreeWriter() {
        super(f27781l);
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: S */
    public JsonWriter mo15187S() throws IOException {
        m15287a(JsonNull.f27672a);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: T */
    public final JsonElement mo15186T() {
        List<JsonElement> list = this.f27783n;
        return list.get(list.size() - 1);
    }

    /* renamed from: V */
    public JsonElement m15288V() {
        if (this.f27783n.isEmpty()) {
            return this.f27785p;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f27783n);
    }

    /* renamed from: a */
    public final void m15287a(JsonElement jsonElement) {
        if (this.f27784o != null) {
            if (!jsonElement.m15409j() || m15164g()) {
                ((JsonObject) mo15186T()).m15406a(this.f27784o, jsonElement);
            }
            this.f27784o = null;
        } else if (this.f27783n.isEmpty()) {
            this.f27785p = jsonElement;
        } else {
            JsonElement T = mo15186T();
            if (T instanceof JsonArray) {
                ((JsonArray) T).m15414a(jsonElement);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: c */
    public JsonWriter mo15173c() throws IOException {
        JsonArray jsonArray = new JsonArray();
        m15287a(jsonArray);
        this.f27783n.add(jsonArray);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f27783n.isEmpty()) {
            this.f27783n.add(f27782m);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: d */
    public JsonWriter mo15171d() throws IOException {
        JsonObject jsonObject = new JsonObject();
        m15287a(jsonObject);
        this.f27783n.add(jsonObject);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: e */
    public JsonWriter mo15169e() throws IOException {
        if (this.f27783n.isEmpty() || this.f27784o != null) {
            throw new IllegalStateException();
        } else if (mo15186T() instanceof JsonArray) {
            List<JsonElement> list = this.f27783n;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: f */
    public JsonWriter mo15166f() throws IOException {
        if (this.f27783n.isEmpty() || this.f27784o != null) {
            throw new IllegalStateException();
        } else if (mo15186T() instanceof JsonObject) {
            List<JsonElement> list = this.f27783n;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: g */
    public JsonWriter mo15163g(String str) throws IOException {
        if (str == null) {
            return mo15187S();
        }
        m15287a(new JsonPrimitive(str));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: d */
    public JsonWriter mo15170d(boolean z) throws IOException {
        m15287a(new JsonPrimitive(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo15177a(String str) throws IOException {
        if (this.f27783n.isEmpty() || this.f27784o != null) {
            throw new IllegalStateException();
        } else if (mo15186T() instanceof JsonObject) {
            this.f27784o = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo15179a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo15187S();
        }
        m15287a(new JsonPrimitive(bool));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo15180a(long j) throws IOException {
        m15287a(new JsonPrimitive(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    /* renamed from: a */
    public JsonWriter mo15178a(Number number) throws IOException {
        if (number == null) {
            return mo15187S();
        }
        if (!m15161i()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m15287a(new JsonPrimitive(number));
        return this;
    }
}
