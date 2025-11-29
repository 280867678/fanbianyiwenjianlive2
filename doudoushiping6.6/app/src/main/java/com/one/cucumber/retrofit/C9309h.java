package com.one.cucumber.retrofit;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.one.cucumber.net.NetLogImpl;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.AbstractC19973ac;
import okhttp3.C20160x;
import okio.C20173c;
import retrofit2.AbstractC21763g;

/* renamed from: com.one.cucumber.retrofit.h */
/* loaded from: classes4.dex */
public class C9309h<T> implements AbstractC21763g<T, AbstractC19973ac> {

    /* renamed from: a */
    private static final C20160x f30946a = C20160x.m7622b("application/json");

    /* renamed from: b */
    private static final Charset f30947b = Charset.forName("UTF-8");

    /* renamed from: c */
    private final Gson f30948c;

    /* renamed from: d */
    private final TypeAdapter<T> f30949d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C9309h(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f30948c = gson;
        this.f30949d = typeAdapter;
    }

    /* renamed from: a */
    public AbstractC19973ac convert(T t) throws IOException {
        JsonWriter newJsonWriter = this.f30948c.newJsonWriter(new OutputStreamWriter(new C20173c().mo7380c(), f30947b));
        this.f30949d.write(newJsonWriter, t);
        newJsonWriter.flush();
        new NetLogImpl().json(t.toString());
        return AbstractC19973ac.create(f30946a, t.toString());
    }
}
