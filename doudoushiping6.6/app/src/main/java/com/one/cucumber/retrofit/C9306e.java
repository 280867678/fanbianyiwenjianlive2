package com.one.cucumber.retrofit;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.net.NetLogImpl;
import com.one.cucumber.utils.C10680c;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.AbstractC19973ac;
import okhttp3.C20160x;
import okio.C20173c;
import retrofit2.AbstractC21763g;

/* renamed from: com.one.cucumber.retrofit.e */
/* loaded from: classes4.dex */
public class C9306e<T> implements AbstractC21763g<T, AbstractC19973ac> {

    /* renamed from: a */
    private static final C20160x f30939a = C20160x.m7622b("application/json");

    /* renamed from: b */
    private static final Charset f30940b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final Gson f30941c;

    /* renamed from: d */
    private final TypeAdapter<T> f30942d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C9306e(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f30941c = gson;
        this.f30942d = typeAdapter;
    }

    /* renamed from: a */
    public AbstractC19973ac convert(T t) throws IOException {
        JsonWriter newJsonWriter = this.f30941c.newJsonWriter(new OutputStreamWriter(new C20173c().mo7380c(), f30940b));
        this.f30942d.write(newJsonWriter, t);
        newJsonWriter.flush();
        String obj = C8915i.f29131a ? t.toString() : C10680c.m36280l(t.toString());
        new NetLogImpl().json(obj);
        return AbstractC19973ac.create(f30939a, obj);
    }
}
