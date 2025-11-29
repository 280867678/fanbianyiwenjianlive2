package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* loaded from: classes3.dex */
public final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {

    /* renamed from: a */
    public static final MediaType f44649a = MediaType.m3232a("application/json; charset=UTF-8");

    /* renamed from: b */
    public static final Charset f44650b = Charset.forName("UTF-8");

    /* renamed from: c */
    public final Gson f44651c;

    /* renamed from: d */
    public final TypeAdapter<T> f44652d;

    public GsonRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f44651c = gson;
        this.f44652d = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public RequestBody convert2(T t) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter a = this.f44651c.m15439a((Writer) new OutputStreamWriter(buffer.m2538d(), f44650b));
        this.f44652d.mo15233a(a, t);
        a.close();
        return RequestBody.m3143a(f44649a, buffer.m2536e());
    }
}
