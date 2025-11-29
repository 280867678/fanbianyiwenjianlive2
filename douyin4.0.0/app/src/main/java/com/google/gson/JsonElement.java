package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.google.gson.k */
/* loaded from: classes2.dex */
public abstract class JsonElement {
    /* renamed from: o */
    public abstract JsonElement mo16087o();

    /* renamed from: p */
    public boolean m16132p() {
        return this instanceof JsonArray;
    }

    /* renamed from: q */
    public boolean m16131q() {
        return this instanceof JsonObject;
    }

    /* renamed from: r */
    public boolean m16130r() {
        return this instanceof JsonPrimitive;
    }

    /* renamed from: s */
    public boolean m16129s() {
        return this instanceof JsonNull;
    }

    /* renamed from: t */
    public JsonObject m16128t() {
        if (m16131q()) {
            return (JsonObject) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* renamed from: u */
    public JsonArray m16127u() {
        if (m16132p()) {
            return (JsonArray) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* renamed from: v */
    public JsonPrimitive m16126v() {
        if (m16130r()) {
            return (JsonPrimitive) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* renamed from: w */
    public JsonNull m16125w() {
        if (m16129s()) {
            return (JsonNull) this;
        }
        throw new IllegalStateException("Not a JSON Null: " + this);
    }

    /* renamed from: n */
    public boolean mo16088n() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: x */
    Boolean mo16086x() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: c */
    public Number mo16099c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: d */
    public String mo16098d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: e */
    public double mo16097e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: h */
    public float mo16094h() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: i */
    public long mo16093i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: j */
    public int mo16092j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: k */
    public byte mo16091k() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: l */
    public char mo16090l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: f */
    public BigDecimal mo16096f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: g */
    public BigInteger mo16095g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* renamed from: m */
    public short mo16089m() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter cVar = new JsonWriter(stringWriter);
            cVar.m16023b(true);
            Streams.m16139a(this, cVar);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
