package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* renamed from: tencent.bu.e */
/* loaded from: classes.dex */
public interface CallAdapter<R, T> {

    /* compiled from: CallAdapter.java */
    /* renamed from: tencent.bu.e$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1174a {
        @Nullable
        /* renamed from: a */
        public abstract CallAdapter<?, ?> mo9305a(Type type, Annotation[] annotationArr, Retrofit b0Var);
    }

    /* renamed from: a */
    Type mo9307a();

    /* renamed from: b */
    T mo9306b(Call<R> dVar);
}
