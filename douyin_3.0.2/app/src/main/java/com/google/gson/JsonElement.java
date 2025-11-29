package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.google.gson.k */
/* loaded from: classes.dex */
public abstract class JsonElement {
    /* renamed from: o */
    public abstract JsonElement mo13502o();

    /* renamed from: p */
    public boolean m13547p() {
        return this instanceof JsonArray;
    }

    /* renamed from: q */
    public boolean m13546q() {
        return this instanceof JsonObject;
    }

    /* renamed from: r */
    public boolean m13545r() {
        return this instanceof JsonPrimitive;
    }

    /* renamed from: s */
    public boolean m13544s() {
        return this instanceof JsonNull;
    }

    /* renamed from: t */
    public JsonObject m13543t() {
        if (m13546q()) {
            return (JsonObject) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: u */
    public JsonArray m13542u() {
        if (m13547p()) {
            return (JsonArray) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: v */
    public JsonPrimitive m13541v() {
        if (m13545r()) {
            return (JsonPrimitive) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: w */
    public JsonNull m13540w() {
        if (m13544s()) {
            return (JsonNull) this;
        }
        throw new IllegalStateException("Not a JSON Null: " + this);
    }

    /* renamed from: n */
    public boolean mo13503n() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: x */
    Boolean mo13501x() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: c */
    public Number mo13514c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: d */
    public String mo13513d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: e */
    public double mo13512e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: h */
    public float mo13509h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: i */
    public long mo13508i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: j */
    public int mo13507j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: k */
    public byte mo13506k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: l */
    public char mo13505l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: f */
    public BigDecimal mo13511f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: g */
    public BigInteger mo13510g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: m */
    public short mo13504m() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter cVar = new JsonWriter(stringWriter);
            cVar.m13438b(true);
            Streams.m13554a(this, cVar);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
