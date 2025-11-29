package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* loaded from: classes3.dex */
public final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {

    /* renamed from: a */
    public final Gson f44653a;

    /* renamed from: b */
    public final TypeAdapter<T> f44654b;

    public GsonResponseBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f44653a = gson;
        this.f44654b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader a = this.f44653a.m15441a(responseBody.m3098c());
        try {
            T a2 = this.f44654b.mo15235a(a);
            if (a.mo15209aa() == JsonToken.END_DOCUMENT) {
                return a2;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
