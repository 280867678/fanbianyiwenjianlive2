package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.http.Streaming;

/* loaded from: classes3.dex */
public final class BuiltInConverters extends Converter.Factory {

    /* renamed from: a */
    public boolean f44442a = true;

    /* loaded from: classes3.dex */
    static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {

        /* renamed from: a */
        public static final BufferingResponseBodyConverter f44443a = new BufferingResponseBodyConverter();

        /* renamed from: a */
        public ResponseBody convert(ResponseBody responseBody) throws IOException {
            try {
                return Utils.m135a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {

        /* renamed from: a */
        public static final RequestBodyConverter f44444a = new RequestBodyConverter();

        /* renamed from: a */
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    /* loaded from: classes3.dex */
    static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {

        /* renamed from: a */
        public static final StreamingResponseBodyConverter f44445a = new StreamingResponseBodyConverter();

        /* renamed from: a */
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class ToStringConverter implements Converter<Object, String> {

        /* renamed from: a */
        public static final ToStringConverter f44446a = new ToStringConverter();

        @Override // retrofit2.Converter
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    /* loaded from: classes3.dex */
    static final class UnitResponseBodyConverter implements Converter<ResponseBody, Unit> {

        /* renamed from: a */
        public static final UnitResponseBodyConverter f44447a = new UnitResponseBodyConverter();

        /* renamed from: a */
        public Unit convert(ResponseBody responseBody) {
            responseBody.close();
            return Unit.f40224a;
        }
    }

    /* loaded from: classes3.dex */
    static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {

        /* renamed from: a */
        public static final VoidResponseBodyConverter f44448a = new VoidResponseBodyConverter();

        /* renamed from: a */
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<ResponseBody, ?> mo108a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == ResponseBody.class) {
            if (Utils.m133a(annotationArr, (Class<? extends Annotation>) Streaming.class)) {
                return StreamingResponseBodyConverter.f44445a;
            }
            return BufferingResponseBodyConverter.f44443a;
        } else if (type == Void.class) {
            return VoidResponseBodyConverter.f44448a;
        } else {
            if (!this.f44442a || type != Unit.class) {
                return null;
            }
            try {
                return UnitResponseBodyConverter.f44447a;
            } catch (NoClassDefFoundError unused) {
                this.f44442a = false;
                return null;
            }
        }
    }

    @Override // retrofit2.Converter.Factory
    /* renamed from: a */
    public Converter<?, RequestBody> mo107a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (RequestBody.class.isAssignableFrom(Utils.m131b(type))) {
            return RequestBodyConverter.f44444a;
        }
        return null;
    }
}
