package p067e.slzhibo.library.utils.gsonconverter;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

/* renamed from: e.t.a.i.i0.b */
/* loaded from: classes2.dex */
public final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {

    /* renamed from: c */
    public static final MediaType f20094c = MediaType.get("application/json; charset=UTF-8");

    /* renamed from: d */
    public static final Charset f20095d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final Gson f20096a;

    /* renamed from: b */
    public final TypeAdapter<T> f20097b;

    public GsonRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f20096a = gson;
        this.f20097b = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public RequestBody convert2(T t) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter newJsonWriter = this.f20096a.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), f20095d));
        this.f20097b.write(newJsonWriter, t);
        newJsonWriter.close();
        return RequestBody.create(f20094c, buffer.readByteString());
    }
}
