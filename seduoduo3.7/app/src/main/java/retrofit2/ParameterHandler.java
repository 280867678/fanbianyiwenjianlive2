package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
public abstract class ParameterHandler<T> {

    /* loaded from: classes3.dex */
    static final class Body<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final Method f44496a;

        /* renamed from: b */
        public final int f44497b;

        /* renamed from: c */
        public final Converter<T, RequestBody> f44498c;

        public Body(Method method, int i, Converter<T, RequestBody> converter) {
            this.f44496a = method;
            this.f44497b = i;
            this.f44498c = converter;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) {
            if (t != null) {
                try {
                    requestBuilder.m193a(this.f44498c.convert(t));
                } catch (IOException e) {
                    Method method = this.f44496a;
                    int i = this.f44497b;
                    throw Utils.m143a(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            } else {
                throw Utils.m145a(this.f44496a, this.f44497b, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class Field<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final String f44499a;

        /* renamed from: b */
        public final Converter<T, String> f44500b;

        /* renamed from: c */
        public final boolean f44501c;

        public Field(String str, Converter<T, String> converter, boolean z) {
            this.f44499a = (String) Objects.requireNonNull(str, "name == null");
            this.f44500b = converter;
            this.f44501c = z;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) throws IOException {
            String convert;
            if (t != null && (convert = this.f44500b.convert(t)) != null) {
                requestBuilder.m198a(this.f44499a, convert, this.f44501c);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {

        /* renamed from: a */
        public final Method f44502a;

        /* renamed from: b */
        public final int f44503b;

        /* renamed from: c */
        public final Converter<T, String> f44504c;

        /* renamed from: d */
        public final boolean f44505d;

        public FieldMap(Method method, int i, Converter<T, String> converter, boolean z) {
            this.f44502a = method;
            this.f44503b = i;
            this.f44504c = converter;
            this.f44505d = z;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo211a(RequestBuilder requestBuilder, Object obj) throws IOException {
            m217a(requestBuilder, (Map) ((Map) obj));
        }

        /* renamed from: a */
        public void m217a(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String convert = this.f44504c.convert(value);
                            if (convert != null) {
                                requestBuilder.m198a(key, convert, this.f44505d);
                            } else {
                                Method method = this.f44502a;
                                int i = this.f44503b;
                                throw Utils.m145a(method, i, "Field map value '" + value + "' converted to null by " + this.f44504c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f44502a;
                            int i2 = this.f44503b;
                            throw Utils.m145a(method2, i2, "Field map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw Utils.m145a(this.f44502a, this.f44503b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m145a(this.f44502a, this.f44503b, "Field map was null.", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class Header<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final String f44506a;

        /* renamed from: b */
        public final Converter<T, String> f44507b;

        public Header(String str, Converter<T, String> converter) {
            this.f44506a = (String) Objects.requireNonNull(str, "name == null");
            this.f44507b = converter;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) throws IOException {
            String convert;
            if (t != null && (convert = this.f44507b.convert(t)) != null) {
                requestBuilder.m199a(this.f44506a, convert);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {

        /* renamed from: a */
        public final Method f44508a;

        /* renamed from: b */
        public final int f44509b;

        /* renamed from: c */
        public final Converter<T, String> f44510c;

        public HeaderMap(Method method, int i, Converter<T, String> converter) {
            this.f44508a = method;
            this.f44509b = i;
            this.f44510c = converter;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo211a(RequestBuilder requestBuilder, Object obj) throws IOException {
            m216a(requestBuilder, (Map) ((Map) obj));
        }

        /* renamed from: a */
        public void m216a(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            requestBuilder.m199a(key, this.f44510c.convert(value));
                        } else {
                            Method method = this.f44508a;
                            int i = this.f44509b;
                            throw Utils.m145a(method, i, "Header map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw Utils.m145a(this.f44508a, this.f44509b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m145a(this.f44508a, this.f44509b, "Header map was null.", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class Headers extends ParameterHandler<okhttp3.Headers> {

        /* renamed from: a */
        public final Method f44511a;

        /* renamed from: b */
        public final int f44512b;

        public Headers(Method method, int i) {
            this.f44511a = method;
            this.f44512b = i;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo211a(RequestBuilder requestBuilder, okhttp3.Headers headers) {
            if (headers != null) {
                requestBuilder.m196a(headers);
                return;
            }
            throw Utils.m145a(this.f44511a, this.f44512b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class Part<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final Method f44513a;

        /* renamed from: b */
        public final int f44514b;

        /* renamed from: c */
        public final okhttp3.Headers f44515c;

        /* renamed from: d */
        public final Converter<T, RequestBody> f44516d;

        public Part(Method method, int i, okhttp3.Headers headers, Converter<T, RequestBody> converter) {
            this.f44513a = method;
            this.f44514b = i;
            this.f44515c = headers;
            this.f44516d = converter;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) {
            if (t != null) {
                try {
                    requestBuilder.m195a(this.f44515c, this.f44516d.convert(t));
                } catch (IOException e) {
                    Method method = this.f44513a;
                    int i = this.f44514b;
                    throw Utils.m145a(method, i, "Unable to convert " + t + " to RequestBody", e);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class PartMap<T> extends ParameterHandler<Map<String, T>> {

        /* renamed from: a */
        public final Method f44517a;

        /* renamed from: b */
        public final int f44518b;

        /* renamed from: c */
        public final Converter<T, RequestBody> f44519c;

        /* renamed from: d */
        public final String f44520d;

        public PartMap(Method method, int i, Converter<T, RequestBody> converter, String str) {
            this.f44517a = method;
            this.f44518b = i;
            this.f44519c = converter;
            this.f44520d = str;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo211a(RequestBuilder requestBuilder, Object obj) throws IOException {
            m214a(requestBuilder, (Map) ((Map) obj));
        }

        /* renamed from: a */
        public void m214a(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            requestBuilder.m195a(okhttp3.Headers.m3302a("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f44520d), this.f44519c.convert(value));
                        } else {
                            Method method = this.f44517a;
                            int i = this.f44518b;
                            throw Utils.m145a(method, i, "Part map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw Utils.m145a(this.f44517a, this.f44518b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m145a(this.f44517a, this.f44518b, "Part map was null.", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class Path<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final Method f44521a;

        /* renamed from: b */
        public final int f44522b;

        /* renamed from: c */
        public final String f44523c;

        /* renamed from: d */
        public final Converter<T, String> f44524d;

        /* renamed from: e */
        public final boolean f44525e;

        public Path(Method method, int i, String str, Converter<T, String> converter, boolean z) {
            this.f44521a = method;
            this.f44522b = i;
            this.f44523c = (String) Objects.requireNonNull(str, "name == null");
            this.f44524d = converter;
            this.f44525e = z;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) throws IOException {
            if (t != null) {
                requestBuilder.m191b(this.f44523c, this.f44524d.convert(t), this.f44525e);
                return;
            }
            Method method = this.f44521a;
            int i = this.f44522b;
            throw Utils.m145a(method, i, "Path parameter \"" + this.f44523c + "\" value must not be null.", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class Query<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final String f44526a;

        /* renamed from: b */
        public final Converter<T, String> f44527b;

        /* renamed from: c */
        public final boolean f44528c;

        public Query(String str, Converter<T, String> converter, boolean z) {
            this.f44526a = (String) Objects.requireNonNull(str, "name == null");
            this.f44527b = converter;
            this.f44528c = z;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) throws IOException {
            String convert;
            if (t != null && (convert = this.f44527b.convert(t)) != null) {
                requestBuilder.m190c(this.f44526a, convert, this.f44528c);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {

        /* renamed from: a */
        public final Method f44529a;

        /* renamed from: b */
        public final int f44530b;

        /* renamed from: c */
        public final Converter<T, String> f44531c;

        /* renamed from: d */
        public final boolean f44532d;

        public QueryMap(Method method, int i, Converter<T, String> converter, boolean z) {
            this.f44529a = method;
            this.f44530b = i;
            this.f44531c = converter;
            this.f44532d = z;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo211a(RequestBuilder requestBuilder, Object obj) throws IOException {
            m213a(requestBuilder, (Map) ((Map) obj));
        }

        /* renamed from: a */
        public void m213a(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value != null) {
                            String convert = this.f44531c.convert(value);
                            if (convert != null) {
                                requestBuilder.m190c(key, convert, this.f44532d);
                            } else {
                                Method method = this.f44529a;
                                int i = this.f44530b;
                                throw Utils.m145a(method, i, "Query map value '" + value + "' converted to null by " + this.f44531c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                            }
                        } else {
                            Method method2 = this.f44529a;
                            int i2 = this.f44530b;
                            throw Utils.m145a(method2, i2, "Query map contained null value for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw Utils.m145a(this.f44529a, this.f44530b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m145a(this.f44529a, this.f44530b, "Query map was null", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class QueryName<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final Converter<T, String> f44533a;

        /* renamed from: b */
        public final boolean f44534b;

        public QueryName(Converter<T, String> converter, boolean z) {
            this.f44533a = converter;
            this.f44534b = z;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) throws IOException {
            if (t != null) {
                requestBuilder.m190c(this.f44533a.convert(t), null, this.f44534b);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class RawPart extends ParameterHandler<MultipartBody.Part> {

        /* renamed from: a */
        public static final RawPart f44535a = new RawPart();

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo211a(RequestBuilder requestBuilder, MultipartBody.Part part) {
            if (part != null) {
                requestBuilder.m194a(part);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class RelativeUrl extends ParameterHandler<Object> {

        /* renamed from: a */
        public final Method f44536a;

        /* renamed from: b */
        public final int f44537b;

        public RelativeUrl(Method method, int i) {
            this.f44536a = method;
            this.f44537b = i;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, Object obj) {
            if (obj != null) {
                requestBuilder.m200a(obj);
                return;
            }
            throw Utils.m145a(this.f44536a, this.f44537b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* loaded from: classes3.dex */
    static final class Tag<T> extends ParameterHandler<T> {

        /* renamed from: a */
        public final Class<T> f44538a;

        public Tag(Class<T> cls) {
            this.f44538a = cls;
        }

        @Override // retrofit2.ParameterHandler
        /* renamed from: a */
        public void mo211a(RequestBuilder requestBuilder, T t) {
            requestBuilder.m201a((Class<Class<T>>) this.f44538a, (Class<T>) t);
        }
    }

    /* renamed from: a */
    public final ParameterHandler<Object> m220a() {
        return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // retrofit2.ParameterHandler
            /* renamed from: a */
            public void mo211a(RequestBuilder requestBuilder, Object obj) throws IOException {
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        ParameterHandler.this.mo211a(requestBuilder, Array.get(obj, i));
                    }
                }
            }
        };
    }

    /* renamed from: a */
    public abstract void mo211a(RequestBuilder requestBuilder, T t) throws IOException;

    /* renamed from: b */
    public final ParameterHandler<Iterable<T>> m219b() {
        return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
            @Override // retrofit2.ParameterHandler
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo211a(RequestBuilder requestBuilder, Object obj) throws IOException {
                m218a(requestBuilder, (Iterable) ((Iterable) obj));
            }

            /* renamed from: a */
            public void m218a(RequestBuilder requestBuilder, Iterable<T> iterable) throws IOException {
                if (iterable != null) {
                    for (T t : iterable) {
                        ParameterHandler.this.mo211a(requestBuilder, t);
                    }
                }
            }
        };
    }
}
