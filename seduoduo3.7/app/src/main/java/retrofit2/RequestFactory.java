package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import retrofit2.ParameterHandler;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;

/* loaded from: classes3.dex */
public final class RequestFactory {

    /* renamed from: a */
    public final Method f44558a;

    /* renamed from: b */
    public final HttpUrl f44559b;

    /* renamed from: c */
    public final String f44560c;

    /* renamed from: d */
    public final String f44561d;

    /* renamed from: e */
    public final Headers f44562e;

    /* renamed from: f */
    public final MediaType f44563f;

    /* renamed from: g */
    public final boolean f44564g;

    /* renamed from: h */
    public final boolean f44565h;

    /* renamed from: i */
    public final boolean f44566i;

    /* renamed from: j */
    public final ParameterHandler<?>[] f44567j;

    /* renamed from: k */
    public final boolean f44568k;

    public RequestFactory(Builder builder) {
        this.f44558a = builder.f44572d;
        this.f44559b = builder.f44571c.f44599c;
        this.f44560c = builder.f44584p;
        this.f44561d = builder.f44588t;
        this.f44562e = builder.f44589u;
        this.f44563f = builder.f44590v;
        this.f44564g = builder.f44585q;
        this.f44565h = builder.f44586r;
        this.f44566i = builder.f44587s;
        this.f44567j = builder.f44592x;
        this.f44568k = builder.f44593y;
    }

    /* renamed from: a */
    public static RequestFactory m186a(Retrofit retrofit, Method method) {
        return new Builder(retrofit, method).m184a();
    }

    /* renamed from: a */
    public Request m185a(Object[] objArr) throws IOException {
        ParameterHandler<?>[] parameterHandlerArr = this.f44567j;
        int length = objArr.length;
        if (length == parameterHandlerArr.length) {
            RequestBuilder requestBuilder = new RequestBuilder(this.f44560c, this.f44559b, this.f44561d, this.f44562e, this.f44563f, this.f44564g, this.f44565h, this.f44566i);
            if (this.f44568k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                parameterHandlerArr[i].mo211a(requestBuilder, objArr[i]);
            }
            return requestBuilder.m202a().m3154a((Class<? super Class>) Invocation.class, (Class) new Invocation(this.f44558a, arrayList)).m3155a();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + parameterHandlerArr.length + ")");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public static final Pattern f44569a = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: b */
        public static final Pattern f44570b = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: c */
        public final Retrofit f44571c;

        /* renamed from: d */
        public final Method f44572d;

        /* renamed from: e */
        public final Annotation[] f44573e;

        /* renamed from: f */
        public final Annotation[][] f44574f;

        /* renamed from: g */
        public final Type[] f44575g;

        /* renamed from: h */
        public boolean f44576h;

        /* renamed from: i */
        public boolean f44577i;

        /* renamed from: j */
        public boolean f44578j;

        /* renamed from: k */
        public boolean f44579k;

        /* renamed from: l */
        public boolean f44580l;

        /* renamed from: m */
        public boolean f44581m;

        /* renamed from: n */
        public boolean f44582n;

        /* renamed from: o */
        public boolean f44583o;

        /* renamed from: p */
        public String f44584p;

        /* renamed from: q */
        public boolean f44585q;

        /* renamed from: r */
        public boolean f44586r;

        /* renamed from: s */
        public boolean f44587s;

        /* renamed from: t */
        public String f44588t;

        /* renamed from: u */
        public Headers f44589u;

        /* renamed from: v */
        public MediaType f44590v;

        /* renamed from: w */
        public Set<String> f44591w;

        /* renamed from: x */
        public ParameterHandler<?>[] f44592x;

        /* renamed from: y */
        public boolean f44593y;

        public Builder(Retrofit retrofit, Method method) {
            this.f44571c = retrofit;
            this.f44572d = method;
            this.f44573e = method.getAnnotations();
            this.f44575g = method.getGenericParameterTypes();
            this.f44574f = method.getParameterAnnotations();
        }

        /* renamed from: a */
        public RequestFactory m184a() {
            for (Annotation annotation : this.f44573e) {
                m176a(annotation);
            }
            if (this.f44584p != null) {
                if (!this.f44585q) {
                    if (this.f44587s) {
                        throw Utils.m144a(this.f44572d, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (this.f44586r) {
                        throw Utils.m144a(this.f44572d, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f44574f.length;
                this.f44592x = new ParameterHandler[length];
                int i = length - 1;
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= length) {
                        break;
                    }
                    ParameterHandler<?>[] parameterHandlerArr = this.f44592x;
                    Type type = this.f44575g[i2];
                    Annotation[] annotationArr = this.f44574f[i2];
                    if (i2 != i) {
                        z = false;
                    }
                    parameterHandlerArr[i2] = m180a(i2, type, annotationArr, z);
                    i2++;
                }
                if (this.f44588t == null && !this.f44583o) {
                    throw Utils.m144a(this.f44572d, "Missing either @%s URL or @Url parameter.", this.f44584p);
                } else if (!this.f44586r && !this.f44587s && !this.f44585q && this.f44578j) {
                    throw Utils.m144a(this.f44572d, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                } else if (this.f44586r && !this.f44576h) {
                    throw Utils.m144a(this.f44572d, "Form-encoded method must contain at least one @Field.", new Object[0]);
                } else if (!this.f44587s || this.f44577i) {
                    return new RequestFactory(this);
                } else {
                    throw Utils.m144a(this.f44572d, "Multipart method must contain at least one @Part.", new Object[0]);
                }
            } else {
                throw Utils.m144a(this.f44572d, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }

        /* renamed from: a */
        public final void m176a(Annotation annotation) {
            if (annotation instanceof DELETE) {
                m177a("DELETE", ((DELETE) annotation).value(), false);
            } else if (annotation instanceof GET) {
                m177a("GET", ((GET) annotation).value(), false);
            } else if (annotation instanceof HEAD) {
                m177a("HEAD", ((HEAD) annotation).value(), false);
            } else if (annotation instanceof PATCH) {
                m177a("PATCH", ((PATCH) annotation).value(), true);
            } else if (annotation instanceof POST) {
                m177a("POST", ((POST) annotation).value(), true);
            } else if (annotation instanceof PUT) {
                m177a("PUT", ((PUT) annotation).value(), true);
            } else if (annotation instanceof OPTIONS) {
                m177a("OPTIONS", ((OPTIONS) annotation).value(), false);
            } else if (annotation instanceof HTTP) {
                HTTP http = (HTTP) annotation;
                m177a(http.method(), http.path(), http.hasBody());
            } else if (annotation instanceof retrofit2.http.Headers) {
                String[] value = ((retrofit2.http.Headers) annotation).value();
                if (value.length != 0) {
                    this.f44589u = m175a(value);
                    return;
                }
                throw Utils.m144a(this.f44572d, "@Headers annotation is empty.", new Object[0]);
            } else if (annotation instanceof Multipart) {
                if (!this.f44586r) {
                    this.f44587s = true;
                    return;
                }
                throw Utils.m144a(this.f44572d, "Only one encoding annotation is allowed.", new Object[0]);
            } else if (!(annotation instanceof FormUrlEncoded)) {
            } else {
                if (!this.f44587s) {
                    this.f44586r = true;
                    return;
                }
                throw Utils.m144a(this.f44572d, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        /* renamed from: a */
        public final void m177a(String str, String str2, boolean z) {
            String str3 = this.f44584p;
            if (str3 == null) {
                this.f44584p = str;
                this.f44585q = z;
                if (!str2.isEmpty()) {
                    int indexOf = str2.indexOf(63);
                    if (indexOf != -1 && indexOf < str2.length() - 1) {
                        String substring = str2.substring(indexOf + 1);
                        if (f44569a.matcher(substring).find()) {
                            throw Utils.m144a(this.f44572d, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                        }
                    }
                    this.f44588t = str2;
                    this.f44591w = m178a(str2);
                    return;
                }
                return;
            }
            throw Utils.m144a(this.f44572d, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        /* renamed from: a */
        public final Headers m175a(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw Utils.m144a(this.f44572d, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f44590v = MediaType.m3232a(trim);
                    } catch (IllegalArgumentException e) {
                        throw Utils.m142a(this.f44572d, e, "Malformed content type: %s", trim);
                    }
                } else {
                    builder.m3294a(substring, trim);
                }
            }
            return builder.m3296a();
        }

        /* renamed from: a */
        public final ParameterHandler<?> m180a(int i, Type type, Annotation[] annotationArr, boolean z) {
            ParameterHandler<?> parameterHandler;
            if (annotationArr != null) {
                parameterHandler = null;
                for (Annotation annotation : annotationArr) {
                    ParameterHandler<?> a = m181a(i, type, annotationArr, annotation);
                    if (a != null) {
                        if (parameterHandler == null) {
                            parameterHandler = a;
                        } else {
                            throw Utils.m145a(this.f44572d, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
            } else {
                parameterHandler = null;
            }
            if (parameterHandler != null) {
                return parameterHandler;
            }
            if (z) {
                try {
                    if (Utils.m131b(type) == Continuation.class) {
                        this.f44593y = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw Utils.m145a(this.f44572d, i, "No Retrofit annotation found.", new Object[0]);
        }

        /* renamed from: a */
        public final ParameterHandler<?> m181a(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof Url) {
                m182a(i, type);
                if (this.f44583o) {
                    throw Utils.m145a(this.f44572d, i, "Multiple @Url method annotations found.", new Object[0]);
                } else if (this.f44579k) {
                    throw Utils.m145a(this.f44572d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f44580l) {
                    throw Utils.m145a(this.f44572d, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                } else if (this.f44581m) {
                    throw Utils.m145a(this.f44572d, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f44582n) {
                    throw Utils.m145a(this.f44572d, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f44588t == null) {
                    this.f44583o = true;
                    if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                        return new ParameterHandler.RelativeUrl(this.f44572d, i);
                    }
                    throw Utils.m145a(this.f44572d, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                } else {
                    throw Utils.m145a(this.f44572d, i, "@Url cannot be used with @%s URL", this.f44584p);
                }
            } else if (annotation instanceof Path) {
                m182a(i, type);
                if (this.f44580l) {
                    throw Utils.m145a(this.f44572d, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                } else if (this.f44581m) {
                    throw Utils.m145a(this.f44572d, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f44582n) {
                    throw Utils.m145a(this.f44572d, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f44583o) {
                    throw Utils.m145a(this.f44572d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f44588t != null) {
                    this.f44579k = true;
                    Path path = (Path) annotation;
                    String value = path.value();
                    m183a(i, value);
                    return new ParameterHandler.Path(this.f44572d, i, value, this.f44571c.m158c(type, annotationArr), path.encoded());
                } else {
                    throw Utils.m145a(this.f44572d, i, "@Path can only be used with relative url on @%s", this.f44584p);
                }
            } else if (annotation instanceof Query) {
                m182a(i, type);
                Query query = (Query) annotation;
                String value2 = query.value();
                boolean encoded = query.encoded();
                Class<?> b = Utils.m131b(type);
                this.f44580l = true;
                if (Iterable.class.isAssignableFrom(b)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.Query(value2, this.f44571c.m158c(Utils.m132b(0, (ParameterizedType) type), annotationArr), encoded).m219b();
                    }
                    throw Utils.m145a(this.f44572d, i, b.getSimpleName() + " must include generic type (e.g., " + b.getSimpleName() + "<String>)", new Object[0]);
                } else if (b.isArray()) {
                    return new ParameterHandler.Query(value2, this.f44571c.m158c(m179a(b.getComponentType()), annotationArr), encoded).m220a();
                } else {
                    return new ParameterHandler.Query(value2, this.f44571c.m158c(type, annotationArr), encoded);
                }
            } else if (annotation instanceof QueryName) {
                m182a(i, type);
                boolean encoded2 = ((QueryName) annotation).encoded();
                Class<?> b2 = Utils.m131b(type);
                this.f44581m = true;
                if (Iterable.class.isAssignableFrom(b2)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.QueryName(this.f44571c.m158c(Utils.m132b(0, (ParameterizedType) type), annotationArr), encoded2).m219b();
                    }
                    throw Utils.m145a(this.f44572d, i, b2.getSimpleName() + " must include generic type (e.g., " + b2.getSimpleName() + "<String>)", new Object[0]);
                } else if (b2.isArray()) {
                    return new ParameterHandler.QueryName(this.f44571c.m158c(m179a(b2.getComponentType()), annotationArr), encoded2).m220a();
                } else {
                    return new ParameterHandler.QueryName(this.f44571c.m158c(type, annotationArr), encoded2);
                }
            } else if (annotation instanceof QueryMap) {
                m182a(i, type);
                Class<?> b3 = Utils.m131b(type);
                this.f44582n = true;
                if (Map.class.isAssignableFrom(b3)) {
                    Type b4 = Utils.m130b(type, b3, Map.class);
                    if (b4 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) b4;
                        Type b5 = Utils.m132b(0, parameterizedType);
                        if (String.class == b5) {
                            return new ParameterHandler.QueryMap(this.f44572d, i, this.f44571c.m158c(Utils.m132b(1, parameterizedType), annotationArr), ((QueryMap) annotation).encoded());
                        }
                        throw Utils.m145a(this.f44572d, i, "@QueryMap keys must be of type String: " + b5, new Object[0]);
                    }
                    throw Utils.m145a(this.f44572d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw Utils.m145a(this.f44572d, i, "@QueryMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof Header) {
                m182a(i, type);
                String value3 = ((Header) annotation).value();
                Class<?> b6 = Utils.m131b(type);
                if (Iterable.class.isAssignableFrom(b6)) {
                    if (type instanceof ParameterizedType) {
                        return new ParameterHandler.Header(value3, this.f44571c.m158c(Utils.m132b(0, (ParameterizedType) type), annotationArr)).m219b();
                    }
                    throw Utils.m145a(this.f44572d, i, b6.getSimpleName() + " must include generic type (e.g., " + b6.getSimpleName() + "<String>)", new Object[0]);
                } else if (b6.isArray()) {
                    return new ParameterHandler.Header(value3, this.f44571c.m158c(m179a(b6.getComponentType()), annotationArr)).m220a();
                } else {
                    return new ParameterHandler.Header(value3, this.f44571c.m158c(type, annotationArr));
                }
            } else if (annotation instanceof HeaderMap) {
                if (type == Headers.class) {
                    return new ParameterHandler.Headers(this.f44572d, i);
                }
                m182a(i, type);
                Class<?> b7 = Utils.m131b(type);
                if (Map.class.isAssignableFrom(b7)) {
                    Type b8 = Utils.m130b(type, b7, Map.class);
                    if (b8 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) b8;
                        Type b9 = Utils.m132b(0, parameterizedType2);
                        if (String.class == b9) {
                            return new ParameterHandler.HeaderMap(this.f44572d, i, this.f44571c.m158c(Utils.m132b(1, parameterizedType2), annotationArr));
                        }
                        throw Utils.m145a(this.f44572d, i, "@HeaderMap keys must be of type String: " + b9, new Object[0]);
                    }
                    throw Utils.m145a(this.f44572d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw Utils.m145a(this.f44572d, i, "@HeaderMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof Field) {
                m182a(i, type);
                if (this.f44586r) {
                    Field field = (Field) annotation;
                    String value4 = field.value();
                    boolean encoded3 = field.encoded();
                    this.f44576h = true;
                    Class<?> b10 = Utils.m131b(type);
                    if (Iterable.class.isAssignableFrom(b10)) {
                        if (type instanceof ParameterizedType) {
                            return new ParameterHandler.Field(value4, this.f44571c.m158c(Utils.m132b(0, (ParameterizedType) type), annotationArr), encoded3).m219b();
                        }
                        throw Utils.m145a(this.f44572d, i, b10.getSimpleName() + " must include generic type (e.g., " + b10.getSimpleName() + "<String>)", new Object[0]);
                    } else if (b10.isArray()) {
                        return new ParameterHandler.Field(value4, this.f44571c.m158c(m179a(b10.getComponentType()), annotationArr), encoded3).m220a();
                    } else {
                        return new ParameterHandler.Field(value4, this.f44571c.m158c(type, annotationArr), encoded3);
                    }
                } else {
                    throw Utils.m145a(this.f44572d, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
            } else if (annotation instanceof FieldMap) {
                m182a(i, type);
                if (this.f44586r) {
                    Class<?> b11 = Utils.m131b(type);
                    if (Map.class.isAssignableFrom(b11)) {
                        Type b12 = Utils.m130b(type, b11, Map.class);
                        if (b12 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) b12;
                            Type b13 = Utils.m132b(0, parameterizedType3);
                            if (String.class == b13) {
                                Converter c = this.f44571c.m158c(Utils.m132b(1, parameterizedType3), annotationArr);
                                this.f44576h = true;
                                return new ParameterHandler.FieldMap(this.f44572d, i, c, ((FieldMap) annotation).encoded());
                            }
                            throw Utils.m145a(this.f44572d, i, "@FieldMap keys must be of type String: " + b13, new Object[0]);
                        }
                        throw Utils.m145a(this.f44572d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw Utils.m145a(this.f44572d, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw Utils.m145a(this.f44572d, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            } else if (annotation instanceof Part) {
                m182a(i, type);
                if (this.f44587s) {
                    Part part = (Part) annotation;
                    this.f44577i = true;
                    String value5 = part.value();
                    Class<?> b14 = Utils.m131b(type);
                    if (!value5.isEmpty()) {
                        Headers a = Headers.m3302a("Content-Disposition", "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", part.encoding());
                        if (Iterable.class.isAssignableFrom(b14)) {
                            if (type instanceof ParameterizedType) {
                                Type b15 = Utils.m132b(0, (ParameterizedType) type);
                                if (!MultipartBody.Part.class.isAssignableFrom(Utils.m131b(b15))) {
                                    return new ParameterHandler.Part(this.f44572d, i, a, this.f44571c.m164a(b15, annotationArr, this.f44573e)).m219b();
                                }
                                throw Utils.m145a(this.f44572d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                            }
                            throw Utils.m145a(this.f44572d, i, b14.getSimpleName() + " must include generic type (e.g., " + b14.getSimpleName() + "<String>)", new Object[0]);
                        } else if (b14.isArray()) {
                            Class<?> a2 = m179a(b14.getComponentType());
                            if (!MultipartBody.Part.class.isAssignableFrom(a2)) {
                                return new ParameterHandler.Part(this.f44572d, i, a, this.f44571c.m164a(a2, annotationArr, this.f44573e)).m220a();
                            }
                            throw Utils.m145a(this.f44572d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        } else if (!MultipartBody.Part.class.isAssignableFrom(b14)) {
                            return new ParameterHandler.Part(this.f44572d, i, a, this.f44571c.m164a(type, annotationArr, this.f44573e));
                        } else {
                            throw Utils.m145a(this.f44572d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                    } else if (Iterable.class.isAssignableFrom(b14)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw Utils.m145a(this.f44572d, i, b14.getSimpleName() + " must include generic type (e.g., " + b14.getSimpleName() + "<String>)", new Object[0]);
                        } else if (MultipartBody.Part.class.isAssignableFrom(Utils.m131b(Utils.m132b(0, (ParameterizedType) type)))) {
                            return ParameterHandler.RawPart.f44535a.m219b();
                        } else {
                            throw Utils.m145a(this.f44572d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                    } else if (b14.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(b14.getComponentType())) {
                            return ParameterHandler.RawPart.f44535a.m220a();
                        }
                        throw Utils.m145a(this.f44572d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    } else if (MultipartBody.Part.class.isAssignableFrom(b14)) {
                        return ParameterHandler.RawPart.f44535a;
                    } else {
                        throw Utils.m145a(this.f44572d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                } else {
                    throw Utils.m145a(this.f44572d, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
            } else if (annotation instanceof PartMap) {
                m182a(i, type);
                if (this.f44587s) {
                    this.f44577i = true;
                    Class<?> b16 = Utils.m131b(type);
                    if (Map.class.isAssignableFrom(b16)) {
                        Type b17 = Utils.m130b(type, b16, Map.class);
                        if (b17 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) b17;
                            Type b18 = Utils.m132b(0, parameterizedType4);
                            if (String.class == b18) {
                                Type b19 = Utils.m132b(1, parameterizedType4);
                                if (!MultipartBody.Part.class.isAssignableFrom(Utils.m131b(b19))) {
                                    return new ParameterHandler.PartMap(this.f44572d, i, this.f44571c.m164a(b19, annotationArr, this.f44573e), ((PartMap) annotation).encoding());
                                }
                                throw Utils.m145a(this.f44572d, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw Utils.m145a(this.f44572d, i, "@PartMap keys must be of type String: " + b18, new Object[0]);
                        }
                        throw Utils.m145a(this.f44572d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw Utils.m145a(this.f44572d, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw Utils.m145a(this.f44572d, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            } else if (annotation instanceof Body) {
                m182a(i, type);
                if (this.f44586r || this.f44587s) {
                    throw Utils.m145a(this.f44572d, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                } else if (!this.f44578j) {
                    try {
                        Converter a3 = this.f44571c.m164a(type, annotationArr, this.f44573e);
                        this.f44578j = true;
                        return new ParameterHandler.Body(this.f44572d, i, a3);
                    } catch (RuntimeException e) {
                        throw Utils.m143a(this.f44572d, e, i, "Unable to create @Body converter for %s", type);
                    }
                } else {
                    throw Utils.m145a(this.f44572d, i, "Multiple @Body method annotations found.", new Object[0]);
                }
            } else if (!(annotation instanceof Tag)) {
                return null;
            } else {
                m182a(i, type);
                Class<?> b20 = Utils.m131b(type);
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    ParameterHandler<?> parameterHandler = this.f44592x[i2];
                    if ((parameterHandler instanceof ParameterHandler.Tag) && ((ParameterHandler.Tag) parameterHandler).f44538a.equals(b20)) {
                        throw Utils.m145a(this.f44572d, i, "@Tag type " + b20.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new ParameterHandler.Tag(b20);
            }
        }

        /* renamed from: a */
        public final void m182a(int i, Type type) {
            if (Utils.m129c(type)) {
                throw Utils.m145a(this.f44572d, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        /* renamed from: a */
        public final void m183a(int i, String str) {
            if (!f44570b.matcher(str).matches()) {
                throw Utils.m145a(this.f44572d, i, "@Path parameter name must match %s. Found: %s", f44569a.pattern(), str);
            } else if (!this.f44591w.contains(str)) {
                throw Utils.m145a(this.f44572d, i, "URL \"%s\" does not contain \"{%s}\".", this.f44588t, str);
            }
        }

        /* renamed from: a */
        public static Set<String> m178a(String str) {
            Matcher matcher = f44569a.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: a */
        public static Class<?> m179a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }
    }
}
