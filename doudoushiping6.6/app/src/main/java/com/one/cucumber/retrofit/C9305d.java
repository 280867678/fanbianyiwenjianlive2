package com.one.cucumber.retrofit;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21763g;
import retrofit2.C21807s;

/* renamed from: com.one.cucumber.retrofit.d */
/* loaded from: classes4.dex */
public class C9305d extends AbstractC21763g.AbstractC21764a {

    /* renamed from: a */
    private final Gson f30938a;

    /* renamed from: a */
    public static C9305d m40441a(Gson gson) {
        if (gson != null) {
            return new C9305d(gson);
        }
        throw new NullPointerException("gson == null");
    }

    private C9305d(Gson gson) {
        this.f30938a = gson;
    }

    /* renamed from: a */
    public static C9305d m40442a() {
        return m40441a(new Gson());
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    public AbstractC21763g<AbstractC19979ae, ?> responseBodyConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
        return new C9307f(this.f30938a, this.f30938a.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    public AbstractC21763g<?, AbstractC19973ac> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C21807s sVar) {
        return new C9306e(this.f30938a, this.f30938a.getAdapter(TypeToken.get(type)));
    }
}
