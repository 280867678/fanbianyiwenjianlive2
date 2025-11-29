package retrofit2.p607a.p608a;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.AbstractC19973ac;
import okhttp3.C20160x;
import okio.C20173c;
import retrofit2.AbstractC21763g;

/* renamed from: retrofit2.a.a.b */
/* loaded from: classes.dex */
final class C21705b<T> implements AbstractC21763g<T, AbstractC19973ac> {

    /* renamed from: a */
    private static final C20160x f67395a = C20160x.m7622b("application/json; charset=UTF-8");

    /* renamed from: b */
    private static final Charset f67396b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final Gson f67397c;

    /* renamed from: d */
    private final TypeAdapter<T> f67398d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21705b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f67397c = gson;
        this.f67398d = typeAdapter;
    }

    /* renamed from: a */
    public AbstractC19973ac convert(T t) throws IOException {
        C20173c cVar = new C20173c();
        JsonWriter newJsonWriter = this.f67397c.newJsonWriter(new OutputStreamWriter(cVar.mo7380c(), f67396b));
        this.f67398d.write(newJsonWriter, t);
        newJsonWriter.close();
        return AbstractC19973ac.create(f67395a, cVar.mo7329r());
    }
}
