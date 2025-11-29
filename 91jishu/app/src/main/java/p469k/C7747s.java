package p469k;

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
import javax.annotation.Nullable;
import p421f.p427u.AbstractC7192a;
import p446h.C7308c0;
import p446h.C7550v;
import p446h.C7553w;
import p446h.C7560y;
import p446h.C7562z;
import p469k.AbstractC7724p;
import p469k.p472b0.AbstractC7654a;
import p469k.p472b0.AbstractC7655b;
import p469k.p472b0.AbstractC7656c;
import p469k.p472b0.AbstractC7657d;
import p469k.p472b0.AbstractC7658e;
import p469k.p472b0.AbstractC7659f;
import p469k.p472b0.AbstractC7660g;
import p469k.p472b0.AbstractC7661h;
import p469k.p472b0.AbstractC7662i;
import p469k.p472b0.AbstractC7663j;
import p469k.p472b0.AbstractC7664k;
import p469k.p472b0.AbstractC7665l;
import p469k.p472b0.AbstractC7666m;
import p469k.p472b0.AbstractC7667n;
import p469k.p472b0.AbstractC7668o;
import p469k.p472b0.AbstractC7669p;
import p469k.p472b0.AbstractC7670q;
import p469k.p472b0.AbstractC7671r;
import p469k.p472b0.AbstractC7672s;
import p469k.p472b0.AbstractC7673t;
import p469k.p472b0.AbstractC7674u;
import p469k.p472b0.AbstractC7675v;
import p469k.p472b0.AbstractC7677x;
import p469k.p472b0.AbstractC7678y;

/* renamed from: k.s */
/* loaded from: classes2.dex */
public final class C7747s {

    /* renamed from: a */
    private final Method f30559a;

    /* renamed from: b */
    private final C7553w f30560b;

    /* renamed from: c */
    final String f30561c;
    @Nullable

    /* renamed from: d */
    private final String f30562d;
    @Nullable

    /* renamed from: e */
    private final C7550v f30563e;
    @Nullable

    /* renamed from: f */
    private final C7560y f30564f;

    /* renamed from: g */
    private final boolean f30565g;

    /* renamed from: h */
    private final boolean f30566h;

    /* renamed from: i */
    private final boolean f30567i;

    /* renamed from: j */
    private final AbstractC7724p<?>[] f30568j;

    /* renamed from: k */
    final boolean f30569k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.s$a */
    /* loaded from: classes2.dex */
    public static final class C7748a {

        /* renamed from: a */
        private static final Pattern f30570a = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: b */
        private static final Pattern f30571b = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: c */
        final C7750u f30572c;

        /* renamed from: d */
        final Method f30573d;

        /* renamed from: e */
        final Annotation[] f30574e;

        /* renamed from: f */
        final Annotation[][] f30575f;

        /* renamed from: g */
        final Type[] f30576g;

        /* renamed from: h */
        boolean f30577h;

        /* renamed from: i */
        boolean f30578i;

        /* renamed from: j */
        boolean f30579j;

        /* renamed from: k */
        boolean f30580k;

        /* renamed from: l */
        boolean f30581l;

        /* renamed from: m */
        boolean f30582m;

        /* renamed from: n */
        boolean f30583n;

        /* renamed from: o */
        boolean f30584o;
        @Nullable

        /* renamed from: p */
        String f30585p;

        /* renamed from: q */
        boolean f30586q;

        /* renamed from: r */
        boolean f30587r;

        /* renamed from: s */
        boolean f30588s;
        @Nullable

        /* renamed from: t */
        String f30589t;
        @Nullable

        /* renamed from: u */
        C7550v f30590u;
        @Nullable

        /* renamed from: v */
        C7560y f30591v;
        @Nullable

        /* renamed from: w */
        Set<String> f30592w;
        @Nullable

        /* renamed from: x */
        AbstractC7724p<?>[] f30593x;

        /* renamed from: y */
        boolean f30594y;

        C7748a(C7750u c7750u, Method method) {
            this.f30572c = c7750u;
            this.f30573d = method;
            this.f30574e = method.getAnnotations();
            this.f30576g = method.getGenericParameterTypes();
            this.f30575f = method.getParameterAnnotations();
        }

        /* renamed from: a */
        private static Class<?> m280a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: c */
        private C7550v m278c(String[] strArr) {
            C7550v.C7551a c7551a = new C7550v.C7551a();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw C7756y.m232m(this.f30573d, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f30591v = C7560y.m707e(trim);
                    } catch (IllegalArgumentException e) {
                        throw C7756y.m231n(this.f30573d, e, "Malformed content type: %s", trim);
                    }
                } else {
                    c7551a.m795a(substring, trim);
                }
            }
            return c7551a.m790f();
        }

        /* renamed from: d */
        private void m277d(String str, String str2, boolean z) {
            String str3 = this.f30585p;
            if (str3 == null) {
                this.f30585p = str;
                this.f30586q = z;
                if (str2.isEmpty()) {
                    return;
                }
                int indexOf = str2.indexOf(63);
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (f30570a.matcher(substring).find()) {
                        throw C7756y.m232m(this.f30573d, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.f30589t = str2;
                this.f30592w = m273h(str2);
                return;
            }
            throw C7756y.m232m(this.f30573d, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        /* renamed from: e */
        private void m276e(Annotation annotation) {
            String value;
            String str;
            String value2;
            String str2;
            if (annotation instanceof AbstractC7655b) {
                value = ((AbstractC7655b) annotation).value();
                str = "DELETE";
            } else if (annotation instanceof AbstractC7659f) {
                value = ((AbstractC7659f) annotation).value();
                str = "GET";
            } else if (!(annotation instanceof AbstractC7660g)) {
                if (annotation instanceof AbstractC7667n) {
                    value2 = ((AbstractC7667n) annotation).value();
                    str2 = "PATCH";
                } else if (annotation instanceof AbstractC7668o) {
                    value2 = ((AbstractC7668o) annotation).value();
                    str2 = "POST";
                } else if (annotation instanceof AbstractC7669p) {
                    value2 = ((AbstractC7669p) annotation).value();
                    str2 = "PUT";
                } else if (!(annotation instanceof AbstractC7666m)) {
                    if (annotation instanceof AbstractC7661h) {
                        AbstractC7661h abstractC7661h = (AbstractC7661h) annotation;
                        m277d(abstractC7661h.method(), abstractC7661h.path(), abstractC7661h.hasBody());
                        return;
                    } else if (annotation instanceof AbstractC7664k) {
                        String[] value3 = ((AbstractC7664k) annotation).value();
                        if (value3.length == 0) {
                            throw C7756y.m232m(this.f30573d, "@Headers annotation is empty.", new Object[0]);
                        }
                        this.f30590u = m278c(value3);
                        return;
                    } else if (annotation instanceof AbstractC7665l) {
                        if (this.f30587r) {
                            throw C7756y.m232m(this.f30573d, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        this.f30588s = true;
                        return;
                    } else if (!(annotation instanceof AbstractC7658e)) {
                        return;
                    } else {
                        if (this.f30588s) {
                            throw C7756y.m232m(this.f30573d, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        this.f30587r = true;
                        return;
                    }
                } else {
                    value = ((AbstractC7666m) annotation).value();
                    str = "OPTIONS";
                }
                m277d(str2, value2, true);
                return;
            } else {
                value = ((AbstractC7660g) annotation).value();
                str = "HEAD";
            }
            m277d(str, value, false);
        }

        @Nullable
        /* renamed from: f */
        private AbstractC7724p<?> m275f(int i, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            AbstractC7724p<?> abstractC7724p;
            if (annotationArr != null) {
                abstractC7724p = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC7724p<?> m274g = m274g(i, type, annotationArr, annotation);
                    if (m274g != null) {
                        if (abstractC7724p != null) {
                            throw C7756y.m230o(this.f30573d, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC7724p = m274g;
                    }
                }
            } else {
                abstractC7724p = null;
            }
            if (abstractC7724p == null) {
                if (z) {
                    try {
                        if (C7756y.m237h(type) == AbstractC7192a.class) {
                            this.f30594y = true;
                            return null;
                        }
                    } catch (NoClassDefFoundError unused) {
                    }
                }
                throw C7756y.m230o(this.f30573d, i, "No Retrofit annotation found.", new Object[0]);
            }
            return abstractC7724p;
        }

        @Nullable
        /* renamed from: g */
        private AbstractC7724p<?> m274g(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof AbstractC7678y) {
                m271j(i, type);
                if (this.f30584o) {
                    throw C7756y.m230o(this.f30573d, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f30580k) {
                    throw C7756y.m230o(this.f30573d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f30581l) {
                    throw C7756y.m230o(this.f30573d, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f30582m) {
                    throw C7756y.m230o(this.f30573d, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f30583n) {
                    throw C7756y.m230o(this.f30573d, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f30589t != null) {
                    throw C7756y.m230o(this.f30573d, i, "@Url cannot be used with @%s URL", this.f30585p);
                }
                this.f30584o = true;
                if (type != C7553w.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                    throw C7756y.m230o(this.f30573d, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                }
                return new AbstractC7724p.C7740p(this.f30573d, i);
            } else if (annotation instanceof AbstractC7672s) {
                m271j(i, type);
                if (this.f30581l) {
                    throw C7756y.m230o(this.f30573d, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f30582m) {
                    throw C7756y.m230o(this.f30573d, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f30583n) {
                    throw C7756y.m230o(this.f30573d, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f30584o) {
                    throw C7756y.m230o(this.f30573d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f30589t == null) {
                    throw C7756y.m230o(this.f30573d, i, "@Path can only be used with relative url on @%s", this.f30585p);
                }
                this.f30580k = true;
                AbstractC7672s abstractC7672s = (AbstractC7672s) annotation;
                String value = abstractC7672s.value();
                m272i(i, value);
                return new AbstractC7724p.C7735k(this.f30573d, i, value, this.f30572c.m256i(type, annotationArr), abstractC7672s.encoded());
            } else if (annotation instanceof AbstractC7673t) {
                m271j(i, type);
                AbstractC7673t abstractC7673t = (AbstractC7673t) annotation;
                String value2 = abstractC7673t.value();
                boolean encoded = abstractC7673t.encoded();
                Class<?> m237h = C7756y.m237h(type);
                this.f30581l = true;
                if (!Iterable.class.isAssignableFrom(m237h)) {
                    return m237h.isArray() ? new AbstractC7724p.C7736l(value2, this.f30572c.m256i(m280a(m237h.getComponentType()), annotationArr), encoded).m316b() : new AbstractC7724p.C7736l(value2, this.f30572c.m256i(type, annotationArr), encoded);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7724p.C7736l(value2, this.f30572c.m256i(C7756y.m238g(0, (ParameterizedType) type), annotationArr), encoded).m315c();
                } else {
                    throw C7756y.m230o(this.f30573d, i, m237h.getSimpleName() + " must include generic type (e.g., " + m237h.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7675v) {
                m271j(i, type);
                boolean encoded2 = ((AbstractC7675v) annotation).encoded();
                Class<?> m237h2 = C7756y.m237h(type);
                this.f30582m = true;
                if (!Iterable.class.isAssignableFrom(m237h2)) {
                    return m237h2.isArray() ? new AbstractC7724p.C7738n(this.f30572c.m256i(m280a(m237h2.getComponentType()), annotationArr), encoded2).m316b() : new AbstractC7724p.C7738n(this.f30572c.m256i(type, annotationArr), encoded2);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7724p.C7738n(this.f30572c.m256i(C7756y.m238g(0, (ParameterizedType) type), annotationArr), encoded2).m315c();
                } else {
                    throw C7756y.m230o(this.f30573d, i, m237h2.getSimpleName() + " must include generic type (e.g., " + m237h2.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7674u) {
                m271j(i, type);
                Class<?> m237h3 = C7756y.m237h(type);
                this.f30583n = true;
                if (!Map.class.isAssignableFrom(m237h3)) {
                    throw C7756y.m230o(this.f30573d, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type m236i = C7756y.m236i(type, m237h3, Map.class);
                if (!(m236i instanceof ParameterizedType)) {
                    throw C7756y.m230o(this.f30573d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) m236i;
                Type m238g = C7756y.m238g(0, parameterizedType);
                if (String.class == m238g) {
                    return new AbstractC7724p.C7737m(this.f30573d, i, this.f30572c.m256i(C7756y.m238g(1, parameterizedType), annotationArr), ((AbstractC7674u) annotation).encoded());
                }
                throw C7756y.m230o(this.f30573d, i, "@QueryMap keys must be of type String: " + m238g, new Object[0]);
            } else if (annotation instanceof AbstractC7662i) {
                m271j(i, type);
                String value3 = ((AbstractC7662i) annotation).value();
                Class<?> m237h4 = C7756y.m237h(type);
                if (!Iterable.class.isAssignableFrom(m237h4)) {
                    return m237h4.isArray() ? new AbstractC7724p.C7730f(value3, this.f30572c.m256i(m280a(m237h4.getComponentType()), annotationArr)).m316b() : new AbstractC7724p.C7730f(value3, this.f30572c.m256i(type, annotationArr));
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7724p.C7730f(value3, this.f30572c.m256i(C7756y.m238g(0, (ParameterizedType) type), annotationArr)).m315c();
                } else {
                    throw C7756y.m230o(this.f30573d, i, m237h4.getSimpleName() + " must include generic type (e.g., " + m237h4.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7663j) {
                if (type == C7550v.class) {
                    return new AbstractC7724p.C7732h(this.f30573d, i);
                }
                m271j(i, type);
                Class<?> m237h5 = C7756y.m237h(type);
                if (!Map.class.isAssignableFrom(m237h5)) {
                    throw C7756y.m230o(this.f30573d, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type m236i2 = C7756y.m236i(type, m237h5, Map.class);
                if (!(m236i2 instanceof ParameterizedType)) {
                    throw C7756y.m230o(this.f30573d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) m236i2;
                Type m238g2 = C7756y.m238g(0, parameterizedType2);
                if (String.class == m238g2) {
                    return new AbstractC7724p.C7731g(this.f30573d, i, this.f30572c.m256i(C7756y.m238g(1, parameterizedType2), annotationArr));
                }
                throw C7756y.m230o(this.f30573d, i, "@HeaderMap keys must be of type String: " + m238g2, new Object[0]);
            } else if (annotation instanceof AbstractC7656c) {
                m271j(i, type);
                if (!this.f30587r) {
                    throw C7756y.m230o(this.f30573d, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                AbstractC7656c abstractC7656c = (AbstractC7656c) annotation;
                String value4 = abstractC7656c.value();
                boolean encoded3 = abstractC7656c.encoded();
                this.f30577h = true;
                Class<?> m237h6 = C7756y.m237h(type);
                if (!Iterable.class.isAssignableFrom(m237h6)) {
                    return m237h6.isArray() ? new AbstractC7724p.C7728d(value4, this.f30572c.m256i(m280a(m237h6.getComponentType()), annotationArr), encoded3).m316b() : new AbstractC7724p.C7728d(value4, this.f30572c.m256i(type, annotationArr), encoded3);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7724p.C7728d(value4, this.f30572c.m256i(C7756y.m238g(0, (ParameterizedType) type), annotationArr), encoded3).m315c();
                } else {
                    throw C7756y.m230o(this.f30573d, i, m237h6.getSimpleName() + " must include generic type (e.g., " + m237h6.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7657d) {
                m271j(i, type);
                if (!this.f30587r) {
                    throw C7756y.m230o(this.f30573d, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> m237h7 = C7756y.m237h(type);
                if (!Map.class.isAssignableFrom(m237h7)) {
                    throw C7756y.m230o(this.f30573d, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type m236i3 = C7756y.m236i(type, m237h7, Map.class);
                if (!(m236i3 instanceof ParameterizedType)) {
                    throw C7756y.m230o(this.f30573d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) m236i3;
                Type m238g3 = C7756y.m238g(0, parameterizedType3);
                if (String.class == m238g3) {
                    AbstractC7696h m256i = this.f30572c.m256i(C7756y.m238g(1, parameterizedType3), annotationArr);
                    this.f30577h = true;
                    return new AbstractC7724p.C7729e(this.f30573d, i, m256i, ((AbstractC7657d) annotation).encoded());
                }
                throw C7756y.m230o(this.f30573d, i, "@FieldMap keys must be of type String: " + m238g3, new Object[0]);
            } else if (annotation instanceof AbstractC7670q) {
                m271j(i, type);
                if (!this.f30588s) {
                    throw C7756y.m230o(this.f30573d, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                AbstractC7670q abstractC7670q = (AbstractC7670q) annotation;
                this.f30578i = true;
                String value5 = abstractC7670q.value();
                Class<?> m237h8 = C7756y.m237h(type);
                if (value5.isEmpty()) {
                    if (Iterable.class.isAssignableFrom(m237h8)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw C7756y.m230o(this.f30573d, i, m237h8.getSimpleName() + " must include generic type (e.g., " + m237h8.getSimpleName() + "<String>)", new Object[0]);
                        } else {
                            if (!C7562z.C7565c.class.isAssignableFrom(C7756y.m237h(C7756y.m238g(0, (ParameterizedType) type)))) {
                                throw C7756y.m230o(this.f30573d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            return AbstractC7724p.C7739o.f30536a.m315c();
                        }
                    } else if (m237h8.isArray()) {
                        if (!C7562z.C7565c.class.isAssignableFrom(m237h8.getComponentType())) {
                            throw C7756y.m230o(this.f30573d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return AbstractC7724p.C7739o.f30536a.m316b();
                    } else if (C7562z.C7565c.class.isAssignableFrom(m237h8)) {
                        return AbstractC7724p.C7739o.f30536a;
                    } else {
                        throw C7756y.m230o(this.f30573d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                }
                C7550v m798e = C7550v.m798e("Content-Disposition", "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", abstractC7670q.encoding());
                if (Iterable.class.isAssignableFrom(m237h8)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw C7756y.m230o(this.f30573d, i, m237h8.getSimpleName() + " must include generic type (e.g., " + m237h8.getSimpleName() + "<String>)", new Object[0]);
                    } else {
                        Type m238g4 = C7756y.m238g(0, (ParameterizedType) type);
                        if (C7562z.C7565c.class.isAssignableFrom(C7756y.m237h(m238g4))) {
                            throw C7756y.m230o(this.f30573d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new AbstractC7724p.C7733i(this.f30573d, i, m798e, this.f30572c.m258g(m238g4, annotationArr, this.f30574e)).m315c();
                    }
                }
                if (!m237h8.isArray()) {
                    if (C7562z.C7565c.class.isAssignableFrom(m237h8)) {
                        throw C7756y.m230o(this.f30573d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC7724p.C7733i(this.f30573d, i, m798e, this.f30572c.m258g(type, annotationArr, this.f30574e));
                }
                Class<?> m280a = m280a(m237h8.getComponentType());
                if (C7562z.C7565c.class.isAssignableFrom(m280a)) {
                    throw C7756y.m230o(this.f30573d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC7724p.C7733i(this.f30573d, i, m798e, this.f30572c.m258g(m280a, annotationArr, this.f30574e)).m316b();
            } else if (annotation instanceof AbstractC7671r) {
                m271j(i, type);
                if (!this.f30588s) {
                    throw C7756y.m230o(this.f30573d, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f30578i = true;
                Class<?> m237h9 = C7756y.m237h(type);
                if (!Map.class.isAssignableFrom(m237h9)) {
                    throw C7756y.m230o(this.f30573d, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type m236i4 = C7756y.m236i(type, m237h9, Map.class);
                if (!(m236i4 instanceof ParameterizedType)) {
                    throw C7756y.m230o(this.f30573d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) m236i4;
                Type m238g5 = C7756y.m238g(0, parameterizedType4);
                if (String.class == m238g5) {
                    Type m238g6 = C7756y.m238g(1, parameterizedType4);
                    if (C7562z.C7565c.class.isAssignableFrom(C7756y.m237h(m238g6))) {
                        throw C7756y.m230o(this.f30573d, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC7724p.C7734j(this.f30573d, i, this.f30572c.m258g(m238g6, annotationArr, this.f30574e), ((AbstractC7671r) annotation).encoding());
                }
                throw C7756y.m230o(this.f30573d, i, "@PartMap keys must be of type String: " + m238g5, new Object[0]);
            } else if (!(annotation instanceof AbstractC7654a)) {
                if (!(annotation instanceof AbstractC7677x)) {
                    return null;
                } else {
                    m271j(i, type);
                    Class<?> m237h10 = C7756y.m237h(type);
                    for (int i2 = i - 1; i2 >= 0; i2--) {
                        AbstractC7724p<?> abstractC7724p = this.f30593x[i2];
                        if ((abstractC7724p instanceof AbstractC7724p.C7741q) && ((AbstractC7724p.C7741q) abstractC7724p).f30539a.equals(m237h10)) {
                            throw C7756y.m230o(this.f30573d, i, "@Tag type " + m237h10.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                        }
                    }
                    return new AbstractC7724p.C7741q(m237h10);
                }
            } else {
                m271j(i, type);
                if (this.f30587r || this.f30588s) {
                    throw C7756y.m230o(this.f30573d, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f30579j) {
                    throw C7756y.m230o(this.f30573d, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    AbstractC7696h m258g = this.f30572c.m258g(type, annotationArr, this.f30574e);
                    this.f30579j = true;
                    return new AbstractC7724p.C7727c(this.f30573d, i, m258g);
                } catch (RuntimeException e) {
                    throw C7756y.m229p(this.f30573d, e, i, "Unable to create @Body converter for %s", type);
                }
            }
        }

        /* renamed from: h */
        static Set<String> m273h(String str) {
            Matcher matcher = f30570a.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: i */
        private void m272i(int i, String str) {
            if (f30571b.matcher(str).matches()) {
                if (!this.f30592w.contains(str)) {
                    throw C7756y.m230o(this.f30573d, i, "URL \"%s\" does not contain \"{%s}\".", this.f30589t, str);
                }
                return;
            }
            throw C7756y.m230o(this.f30573d, i, "@Path parameter name must match %s. Found: %s", f30570a.pattern(), str);
        }

        /* renamed from: j */
        private void m271j(int i, Type type) {
            if (!C7756y.m235j(type)) {
                return;
            }
            throw C7756y.m230o(this.f30573d, i, "Parameter type must not include a type variable or wildcard: %s", type);
        }

        /* renamed from: b */
        C7747s m279b() {
            for (Annotation annotation : this.f30574e) {
                m276e(annotation);
            }
            if (this.f30585p != null) {
                if (!this.f30586q) {
                    if (this.f30588s) {
                        throw C7756y.m232m(this.f30573d, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (this.f30587r) {
                        throw C7756y.m232m(this.f30573d, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f30575f.length;
                this.f30593x = new AbstractC7724p[length];
                int i = length - 1;
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= length) {
                        break;
                    }
                    AbstractC7724p<?>[] abstractC7724pArr = this.f30593x;
                    Type type = this.f30576g[i2];
                    Annotation[] annotationArr = this.f30575f[i2];
                    if (i2 != i) {
                        z = false;
                    }
                    abstractC7724pArr[i2] = m275f(i2, type, annotationArr, z);
                    i2++;
                }
                if (this.f30589t == null && !this.f30584o) {
                    throw C7756y.m232m(this.f30573d, "Missing either @%s URL or @Url parameter.", this.f30585p);
                }
                boolean z2 = this.f30587r;
                if (!z2 && !this.f30588s && !this.f30586q && this.f30579j) {
                    throw C7756y.m232m(this.f30573d, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z2 && !this.f30577h) {
                    throw C7756y.m232m(this.f30573d, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (this.f30588s && !this.f30578i) {
                    throw C7756y.m232m(this.f30573d, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                return new C7747s(this);
            }
            throw C7756y.m232m(this.f30573d, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
    }

    C7747s(C7748a c7748a) {
        this.f30559a = c7748a.f30573d;
        this.f30560b = c7748a.f30572c.f30600c;
        this.f30561c = c7748a.f30585p;
        this.f30562d = c7748a.f30589t;
        this.f30563e = c7748a.f30590u;
        this.f30564f = c7748a.f30591v;
        this.f30565g = c7748a.f30586q;
        this.f30566h = c7748a.f30587r;
        this.f30567i = c7748a.f30588s;
        this.f30568j = c7748a.f30593x;
        this.f30569k = c7748a.f30594y;
    }

    /* renamed from: b */
    public static C7747s m281b(C7750u c7750u, Method method) {
        return new C7748a(c7750u, method).m279b();
    }

    /* renamed from: a */
    public C7308c0 m282a(Object[] objArr) {
        AbstractC7724p<?>[] abstractC7724pArr = this.f30568j;
        int length = objArr.length;
        if (length != abstractC7724pArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC7724pArr.length + ")");
        }
        C7745r c7745r = new C7745r(this.f30561c, this.f30560b, this.f30562d, this.f30563e, this.f30564f, this.f30565g, this.f30566h, this.f30567i);
        if (this.f30569k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            abstractC7724pArr[i].mo307a(c7745r, objArr[i]);
        }
        return c7745r.m288k().m1655h(C7707l.class, new C7707l(this.f30559a, arrayList)).m1662a();
    }
}
