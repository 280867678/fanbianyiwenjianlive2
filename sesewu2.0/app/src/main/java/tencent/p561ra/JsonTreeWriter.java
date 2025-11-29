package tencent.p561ra;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import tencent.p468oa.JsonArray;
import tencent.p468oa.JsonElement;
import tencent.p468oa.JsonNull;
import tencent.p468oa.JsonObject;
import tencent.p468oa.JsonPrimitive;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.f */
/* loaded from: classes.dex */
public final class JsonTreeWriter extends JsonWriter {

    /* renamed from: o */
    public static final Writer f19746o = new C5100a();

    /* renamed from: p */
    public static final JsonPrimitive f19747p = new JsonPrimitive("closed");

    /* renamed from: m */
    public String f19749m;

    /* renamed from: l */
    public final List<JsonElement> f19748l = new ArrayList();

    /* renamed from: n */
    public JsonElement f19750n = JsonNull.f16361a;

    /* compiled from: JsonTreeWriter.java */
    /* renamed from: tencent.ra.f$a */
    /* loaded from: classes.dex */
    public class C5100a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public JsonTreeWriter() {
        super(f19746o);
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: S */
    public JsonWriter mo2252S() {
        if (this.f19748l.isEmpty() || this.f19749m != null) {
            throw new IllegalStateException();
        } else if (m3812u0() instanceof JsonArray) {
            List<JsonElement> list = this.f19748l;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: T */
    public JsonWriter mo2251T() {
        if (this.f19748l.isEmpty() || this.f19749m != null) {
            throw new IllegalStateException();
        } else if (m3812u0() instanceof JsonObject) {
            List<JsonElement> list = this.f19748l;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: W */
    public JsonWriter mo2250W(String str) {
        if (this.f19748l.isEmpty() || this.f19749m != null) {
            throw new IllegalStateException();
        } else if (m3812u0() instanceof JsonObject) {
            this.f19749m = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // tencent.p685va.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f19748l.isEmpty()) {
            this.f19748l.add(f19747p);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: d0 */
    public JsonWriter mo2247d0() {
        m3811v0(JsonNull.f16361a);
        return this;
    }

    @Override // tencent.p685va.JsonWriter, java.io.Flushable
    public void flush() {
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: o0 */
    public JsonWriter mo2242o0(long j) {
        m3811v0(new JsonPrimitive(Long.valueOf(j)));
        return this;
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: p0 */
    public JsonWriter mo2241p0(Boolean bool) {
        if (bool == null) {
            m3811v0(JsonNull.f16361a);
            return this;
        }
        m3811v0(new JsonPrimitive(bool));
        return this;
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: q */
    public JsonWriter mo2240q() {
        JsonArray lVar = new JsonArray();
        m3811v0(lVar);
        this.f19748l.add(lVar);
        return this;
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: q0 */
    public JsonWriter mo2239q0(Number number) {
        if (number == null) {
            m3811v0(JsonNull.f16361a);
            return this;
        }
        if (!this.f22550f) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m3811v0(new JsonPrimitive(number));
        return this;
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: r0 */
    public JsonWriter mo2238r0(String str) {
        if (str == null) {
            m3811v0(JsonNull.f16361a);
            return this;
        }
        m3811v0(new JsonPrimitive(str));
        return this;
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: s */
    public JsonWriter mo2237s() {
        JsonObject rVar = new JsonObject();
        m3811v0(rVar);
        this.f19748l.add(rVar);
        return this;
    }

    @Override // tencent.p685va.JsonWriter
    /* renamed from: s0 */
    public JsonWriter mo2236s0(boolean z) {
        m3811v0(new JsonPrimitive(Boolean.valueOf(z)));
        return this;
    }

    /* renamed from: u0 */
    public final JsonElement m3812u0() {
        List<JsonElement> list = this.f19748l;
        return list.get(list.size() - 1);
    }

    /* renamed from: v0 */
    public final void m3811v0(JsonElement oVar) {
        if (this.f19749m != null) {
            if (!(oVar instanceof JsonNull) || this.f22553i) {
                ((JsonObject) m3812u0()).f16362a.put(this.f19749m, oVar);
            }
            this.f19749m = null;
        } else if (this.f19748l.isEmpty()) {
            this.f19750n = oVar;
        } else {
            JsonElement u0 = m3812u0();
            if (u0 instanceof JsonArray) {
                ((JsonArray) u0).f16360a.add(oVar);
                return;
            }
            throw new IllegalStateException();
        }
    }
}
