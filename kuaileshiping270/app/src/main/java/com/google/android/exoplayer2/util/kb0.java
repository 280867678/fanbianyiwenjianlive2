package com.google.android.exoplayer2.util;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okio.Buffer;

/* loaded from: classes6.dex */
public final class kb0<T> implements ra0<T, a60> {
    public static final u50 OooO0OO = u50.OooO0OO("application/json; charset=UTF-8");
    public static final Charset OooO0Oo = Charset.forName("UTF-8");
    public final Gson OooO00o;
    public final TypeAdapter<T> OooO0O0;

    public kb0(Gson gson, TypeAdapter<T> typeAdapter) {
        this.OooO00o = gson;
        this.OooO0O0 = typeAdapter;
    }

    /* renamed from: OooO0O0 */
    public a60 OooO00o(T t) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter newJsonWriter = this.OooO00o.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), OooO0Oo));
        this.OooO0O0.write(newJsonWriter, t);
        newJsonWriter.close();
        return a60.OooO0Oo(OooO0OO, buffer.readByteString());
    }
}
