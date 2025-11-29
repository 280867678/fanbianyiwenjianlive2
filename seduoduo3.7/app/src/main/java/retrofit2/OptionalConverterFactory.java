package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* loaded from: classes3.dex */
public final class OptionalConverterFactory extends Converter.Factory {

    /* renamed from: a */
    public static final Converter.Factory f44494a = new OptionalConverterFactory();

    /* loaded from: classes3.dex */
    static final class OptionalConverter<T> implements Converter<ResponseBody, Optional<T>> {

        /* renamed from: a */
        public final Converter<ResponseBody, T> f44495a;

        public OptionalConverter(Converter<ResponseBody, T> converter) {
            this.f44495a = converter;
        }

        /* renamed from: a */
        public Optional<T> convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f44495a.convert(responseBody));
        }
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<ResponseBody, ?> mo108a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (Converter.Factory.m255a(type) != Optional.class) {
            return null;
        }
        return new OptionalConverter(retrofit.m159b(Converter.Factory.m256a(0, (ParameterizedType) type), annotationArr));
    }
}
