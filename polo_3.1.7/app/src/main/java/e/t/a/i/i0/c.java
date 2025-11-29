package e.t.a.i.i0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* compiled from: GsonResponseBodyConverter.java */
/* loaded from: classes2.dex */
public final class c<T> implements Converter<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f13896a;

    /* renamed from: b  reason: collision with root package name */
    public final TypeAdapter<T> f13897b;

    public c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f13896a = gson;
        this.f13897b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader newJsonReader = this.f13896a.newJsonReader(responseBody.charStream());
        try {
            T read = this.f13897b.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
