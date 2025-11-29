package com.one.cucumber.retrofit;

import com.amazonaws.util.StringUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10680c;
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

/* renamed from: com.one.cucumber.retrofit.f */
/* loaded from: classes4.dex */
public class C9307f<T> implements AbstractC21763g<AbstractC19979ae, T> {

    /* renamed from: a */
    private final Gson f30943a;

    /* renamed from: b */
    private final TypeAdapter<T> f30944b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C9307f(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f30943a = gson;
        this.f30944b = typeAdapter;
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
        String a2 = b.clone().mo7358a(charset);
        try {
            if (!C8915i.f29131a) {
                a2 = C10680c.m36280l(a2);
            }
            return this.f30944b.read(this.f30943a.newJsonReader(new StringReader(new JSONObject(a2).toString())));
        } catch (JSONException e2) {
            e2.printStackTrace();
            C9325n.m40404a(e2);
            return null;
        } finally {
            aeVar.close();
        }
    }
}
