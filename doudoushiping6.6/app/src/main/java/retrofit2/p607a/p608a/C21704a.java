package retrofit2.p607a.p608a;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21763g;
import retrofit2.C21807s;

/* renamed from: retrofit2.a.a.a */
/* loaded from: classes.dex */
public final class C21704a extends AbstractC21763g.AbstractC21764a {

    /* renamed from: a */
    private final Gson f67394a;

    /* renamed from: a */
    public static C21704a m419a() {
        return m418a(new Gson());
    }

    /* renamed from: a */
    public static C21704a m418a(Gson gson) {
        if (gson != null) {
            return new C21704a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    private C21704a(Gson gson) {
        this.f67394a = gson;
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    public AbstractC21763g<AbstractC19979ae, ?> responseBodyConverter(Type type, Annotation[] annotationArr, C21807s sVar) {
        return new C21706c(this.f67394a, this.f67394a.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.AbstractC21763g.AbstractC21764a
    public AbstractC21763g<?, AbstractC19973ac> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C21807s sVar) {
        return new C21705b(this.f67394a, this.f67394a.getAdapter(TypeToken.get(type)));
    }
}
