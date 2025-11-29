package com.one.cucumber.retrofit;

import com.amazonaws.util.StringUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import okhttp3.AbstractC19979ae;
import okhttp3.C20160x;
import okio.AbstractC20178e;
import okio.C20173c;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.AbstractC21763g;

/* renamed from: com.one.cucumber.retrofit.i */
/* loaded from: classes4.dex */
public class C9310i<T> implements AbstractC21763g<AbstractC19979ae, T> {

    /* renamed from: a */
    private final Gson f30950a;

    /* renamed from: b */
    private final TypeAdapter<T> f30951b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C9310i(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f30950a = gson;
        this.f30951b = typeAdapter;
    }

    /* renamed from: a */
    public T convert(AbstractC19979ae aeVar) throws IOException {
        AbstractC20178e c = aeVar.mo342c();
        c.mo7350b(Long.MAX_VALUE);
        C20173c b = c.mo7351b();
        Charset charset = StringUtils.f9201a;
        C20160x a = aeVar.mo344a();
        if (a != null) {
            try {
                charset = a.m7624a(StringUtils.f9201a);
            } catch (UnsupportedCharsetException e) {
                e.printStackTrace();
            }
        }
        if (charset == null) {
            return null;
        }
        try {
            return this.f30951b.read(this.f30950a.newJsonReader(new StringReader(new JSONObject(b.clone().mo7358a(charset)).toString())));
        } catch (JSONException e2) {
            e2.printStackTrace();
            C9325n.m40404a(e2);
            return null;
        } finally {
            aeVar.close();
        }
    }
}
