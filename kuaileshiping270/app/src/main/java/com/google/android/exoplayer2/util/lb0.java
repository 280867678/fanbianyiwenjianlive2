package com.google.android.exoplayer2.util;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class lb0<T> implements ra0<c60, T> {
    public final Gson OooO00o;
    public final TypeAdapter<T> OooO0O0;

    public lb0(Gson gson, TypeAdapter<T> typeAdapter) {
        this.OooO00o = gson;
        this.OooO0O0 = typeAdapter;
    }

    /* renamed from: OooO0O0 */
    public T OooO00o(c60 c60Var) throws IOException {
        JsonReader newJsonReader = this.OooO00o.newJsonReader(c60Var.OooO0Oo());
        try {
            T read = this.OooO0O0.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            c60Var.close();
        }
    }
}
