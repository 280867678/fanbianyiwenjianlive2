package e.t.a.i.i0;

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

/* compiled from: GsonRequestBodyConverter.java */
/* loaded from: classes2.dex */
public final class b<T> implements Converter<T, RequestBody> {

    /* renamed from: c  reason: collision with root package name */
    public static final MediaType f13892c = MediaType.get("application/json; charset=UTF-8");

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f13893d = Charset.forName("UTF-8");

    /* renamed from: a  reason: collision with root package name */
    public final Gson f13894a;

    /* renamed from: b  reason: collision with root package name */
    public final TypeAdapter<T> f13895b;

    public b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f13894a = gson;
        this.f13895b = typeAdapter;
    }

    @Override // retrofit2.Converter
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public RequestBody convert2(T t) throws IOException {
        Buffer buffer = new Buffer();
        JsonWriter newJsonWriter = this.f13894a.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), f13893d));
        this.f13895b.write(newJsonWriter, t);
        newJsonWriter.close();
        return RequestBody.create(f13892c, buffer.readByteString());
    }
}
