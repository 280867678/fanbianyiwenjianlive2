package retrofit2.p607a.p608a;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21763g;

/* renamed from: retrofit2.a.a.c */
/* loaded from: classes.dex */
final class C21706c<T> implements AbstractC21763g<AbstractC19979ae, T> {

    /* renamed from: a */
    private final Gson f67399a;

    /* renamed from: b */
    private final TypeAdapter<T> f67400b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21706c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f67399a = gson;
        this.f67400b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(AbstractC19979ae aeVar) throws IOException {
        JsonReader newJsonReader = this.f67399a.newJsonReader(aeVar.m8497f());
        try {
            T read = this.f67400b.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            aeVar.close();
        }
    }
}
