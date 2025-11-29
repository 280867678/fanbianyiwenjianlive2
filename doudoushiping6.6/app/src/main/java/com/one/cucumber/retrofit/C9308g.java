package com.one.cucumber.retrofit;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21763g;
import retrofit2.C21807s;

/* renamed from: com.one.cucumber.retrofit.g */
/* loaded from: classes4.dex */
public class C9308g extends AbstractC21763g.AbstractC21764a {

    /* renamed from: a */
    private final Gson f30945a;

    /* renamed from: a */
    public static C9308g m40437a(Gson gson) {
        if (gson != null) {
            return new C9308g(gson);
        }
        throw new NullPointerException("gson == null");
    }

    private C9308g(Gson gson) {
        this.f30945a = gson;
    }

    /* renamed from: a */
    public static C9308g m40438a() {
        return m40437a(new Gson());
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    public AbstractC21763g<AbstractC19979ae, ?> responseBodyConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
        return new C9310i(this.f30945a, this.f30945a.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    public AbstractC21763g<?, AbstractC19973ac> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C21807s sVar) {
        return new C9309h(this.f30945a, this.f30945a.getAdapter(TypeToken.get(type)));
    }
}
