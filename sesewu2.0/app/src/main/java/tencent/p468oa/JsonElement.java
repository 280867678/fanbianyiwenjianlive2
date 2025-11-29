package tencent.p468oa;

import java.io.IOException;
import java.io.StringWriter;
import tencent.p561ra.TypeAdapters;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.oa.o */
/* loaded from: classes.dex */
public abstract class JsonElement {
    /* renamed from: f */
    public JsonPrimitive m5358f() {
        if (this instanceof JsonPrimitive) {
            return (JsonPrimitive) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter cVar = new JsonWriter(stringWriter);
            cVar.f22550f = true;
            TypeAdapters.f19810X.mo3802b(cVar, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
