package com.tomatolive.library.http.utils;

import android.support.annotation.AbstractC0208af;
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

/* loaded from: classes5.dex */
public class CustomGsonRequestBodyConverter<T> implements AbstractC21763g<T, AbstractC19973ac> {
    private static final C20160x MEDIA_TYPE = C20160x.m7622b("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final TypeAdapter<T> adapter;
    private final Gson gson;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CustomGsonRequestBodyConverter(Gson gson, TypeAdapter<T> typeAdapter) {
        this.gson = gson;
        this.adapter = typeAdapter;
    }

    @Override // retrofit2.AbstractC21763g
    /* renamed from: convert  reason: avoid collision after fix types in other method */
    public AbstractC19973ac convert2(@AbstractC0208af T t) throws IOException {
        C20173c cVar = new C20173c();
        JsonWriter newJsonWriter = this.gson.newJsonWriter(new OutputStreamWriter(cVar.mo7380c(), UTF_8));
        this.adapter.write(newJsonWriter, t);
        newJsonWriter.close();
        return AbstractC19973ac.create(MEDIA_TYPE, cVar.mo7329r());
    }
}
