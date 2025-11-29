package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;

/* loaded from: classes2.dex */
public abstract class JsonElement {
    /* renamed from: a */
    public JsonArray m15413a() {
        if (m15410i()) {
            return (JsonArray) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: e */
    public JsonObject m15412e() {
        if (m15408k()) {
            return (JsonObject) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: h */
    public JsonPrimitive m15411h() {
        if (m15407m()) {
            return (JsonPrimitive) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: i */
    public boolean m15410i() {
        return this instanceof JsonArray;
    }

    /* renamed from: j */
    public boolean m15409j() {
        return this instanceof JsonNull;
    }

    /* renamed from: k */
    public boolean m15408k() {
        return this instanceof JsonObject;
    }

    /* renamed from: m */
    public boolean m15407m() {
        return this instanceof JsonPrimitive;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.m15174b(true);
            Streams.m15304a(this, jsonWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
