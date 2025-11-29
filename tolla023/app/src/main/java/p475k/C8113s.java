package p475k;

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
import p426f.p432u.AbstractC7534a;
import p451h.C7651c0;
import p451h.C7914v;
import p451h.C7917w;
import p451h.C7924y;
import p451h.C7926z;
import p475k.AbstractC8090p;
import p475k.p478b0.AbstractC8020a;
import p475k.p478b0.AbstractC8021b;
import p475k.p478b0.AbstractC8022c;
import p475k.p478b0.AbstractC8023d;
import p475k.p478b0.AbstractC8024e;
import p475k.p478b0.AbstractC8025f;
import p475k.p478b0.AbstractC8026g;
import p475k.p478b0.AbstractC8027h;
import p475k.p478b0.AbstractC8028i;
import p475k.p478b0.AbstractC8029j;
import p475k.p478b0.AbstractC8030k;
import p475k.p478b0.AbstractC8031l;
import p475k.p478b0.AbstractC8032m;
import p475k.p478b0.AbstractC8033n;
import p475k.p478b0.AbstractC8034o;
import p475k.p478b0.AbstractC8035p;
import p475k.p478b0.AbstractC8036q;
import p475k.p478b0.AbstractC8037r;
import p475k.p478b0.AbstractC8038s;
import p475k.p478b0.AbstractC8039t;
import p475k.p478b0.AbstractC8040u;
import p475k.p478b0.AbstractC8041v;
import p475k.p478b0.AbstractC8043x;
import p475k.p478b0.AbstractC8044y;

/* renamed from: k.s */
/* loaded from: classes2.dex */
public final class C8113s {

    /* renamed from: a */
    private final Method f31431a;

    /* renamed from: b */
    private final C7917w f31432b;

    /* renamed from: c */
    final String f31433c;
    @Nullable

    /* renamed from: d */
    private final String f31434d;
    @Nullable

    /* renamed from: e */
    private final C7914v f31435e;
    @Nullable

    /* renamed from: f */
    private final C7924y f31436f;

    /* renamed from: g */
    private final boolean f31437g;

    /* renamed from: h */
    private final boolean f31438h;

    /* renamed from: i */
    private final boolean f31439i;

    /* renamed from: j */
    private final AbstractC8090p<?>[] f31440j;

    /* renamed from: k */
    final boolean f31441k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.s$a */
    /* loaded from: classes2.dex */
    public static final class C8114a {

        /* renamed from: a */
        private static final Pattern f31442a = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: b */
        private static final Pattern f31443b = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: c */
        final C8116u f31444c;

        /* renamed from: d */
        final Method f31445d;

        /* renamed from: e */
        final Annotation[] f31446e;

        /* renamed from: f */
        final Annotation[][] f31447f;

        /* renamed from: g */
        final Type[] f31448g;

        /* renamed from: h */
        boolean f31449h;

        /* renamed from: i */
        boolean f31450i;

        /* renamed from: j */
        boolean f31451j;

        /* renamed from: k */
        boolean f31452k;

        /* renamed from: l */
        boolean f31453l;

        /* renamed from: m */
        boolean f31454m;

        /* renamed from: n */
        boolean f31455n;

        /* renamed from: o */
        boolean f31456o;
        @Nullable

        /* renamed from: p */
        String f31457p;

        /* renamed from: q */
        boolean f31458q;

        /* renamed from: r */
        boolean f31459r;

        /* renamed from: s */
        boolean f31460s;
        @Nullable

        /* renamed from: t */
        String f31461t;
        @Nullable

        /* renamed from: u */
        C7914v f31462u;
        @Nullable

        /* renamed from: v */
        C7924y f31463v;
        @Nullable

        /* renamed from: w */
        Set<String> f31464w;
        @Nullable

        /* renamed from: x */
        AbstractC8090p<?>[] f31465x;

        /* renamed from: y */
        boolean f31466y;

        C8114a(C8116u c8116u, Method method) {
            this.f31444c = c8116u;
            this.f31445d = method;
            this.f31446e = method.getAnnotations();
            this.f31448g = method.getGenericParameterTypes();
            this.f31447f = method.getParameterAnnotations();
        }

        /* renamed from: a */
        private static Class<?> m312a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: c */
        private C7914v m310c(String[] strArr) {
            C7914v.C7915a c7915a = new C7914v.C7915a();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw C8122y.m264m(this.f31445d, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f31463v = C7924y.m755e(trim);
                    } catch (IllegalArgumentException e) {
                        throw C8122y.m263n(this.f31445d, e, "Malformed content type: %s", trim);
                    }
                } else {
                    c7915a.m843a(substring, trim);
                }
            }
            return c7915a.m838f();
        }

        /* renamed from: d */
        private void m309d(String str, String str2, boolean z) {
            String str3 = this.f31457p;
            if (str3 == null) {
                this.f31457p = str;
                this.f31458q = z;
                if (str2.isEmpty()) {
                    return;
                }
                int indexOf = str2.indexOf(63);
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (f31442a.matcher(substring).find()) {
                        throw C8122y.m264m(this.f31445d, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.f31461t = str2;
                this.f31464w = m305h(str2);
                return;
            }
            throw C8122y.m264m(this.f31445d, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        /* renamed from: e */
        private void m308e(Annotation annotation) {
            String value;
            String str;
            String value2;
            String str2;
            if (annotation instanceof AbstractC8021b) {
                value = ((AbstractC8021b) annotation).value();
                str = "DELETE";
            } else if (annotation instanceof AbstractC8025f) {
                value = ((AbstractC8025f) annotation).value();
                str = "GET";
            } else if (!(annotation instanceof AbstractC8026g)) {
                if (annotation instanceof AbstractC8033n) {
                    value2 = ((AbstractC8033n) annotation).value();
                    str2 = "PATCH";
                } else if (annotation instanceof AbstractC8034o) {
                    value2 = ((AbstractC8034o) annotation).value();
                    str2 = "POST";
                } else if (annotation instanceof AbstractC8035p) {
                    value2 = ((AbstractC8035p) annotation).value();
                    str2 = "PUT";
                } else if (!(annotation instanceof AbstractC8032m)) {
                    if (annotation instanceof AbstractC8027h) {
                        AbstractC8027h abstractC8027h = (AbstractC8027h) annotation;
                        m309d(abstractC8027h.method(), abstractC8027h.path(), abstractC8027h.hasBody());
                        return;
                    } else if (annotation instanceof AbstractC8030k) {
                        String[] value3 = ((AbstractC8030k) annotation).value();
                        if (value3.length == 0) {
                            throw C8122y.m264m(this.f31445d, "@Headers annotation is empty.", new Object[0]);
                        }
                        this.f31462u = m310c(value3);
                        return;
                    } else if (annotation instanceof AbstractC8031l) {
                        if (this.f31459r) {
                            throw C8122y.m264m(this.f31445d, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        this.f31460s = true;
                        return;
                    } else if (!(annotation instanceof AbstractC8024e)) {
                        return;
                    } else {
                        if (this.f31460s) {
                            throw C8122y.m264m(this.f31445d, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        this.f31459r = true;
                        return;
                    }
                } else {
                    value = ((AbstractC8032m) annotation).value();
                    str = "OPTIONS";
                }
                m309d(str2, value2, true);
                return;
            } else {
                value = ((AbstractC8026g) annotation).value();
                str = "HEAD";
            }
            m309d(str, value, false);
        }

        @Nullable
        /* renamed from: f */
        private AbstractC8090p<?> m307f(int i, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            AbstractC8090p<?> abstractC8090p;
            if (annotationArr != null) {
                abstractC8090p = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC8090p<?> m306g = m306g(i, type, annotationArr, annotation);
                    if (m306g != null) {
                        if (abstractC8090p != null) {
                            throw C8122y.m262o(this.f31445d, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC8090p = m306g;
                    }
                }
            } else {
                abstractC8090p = null;
            }
            if (abstractC8090p == null) {
                if (z) {
                    try {
                        if (C8122y.m269h(type) == AbstractC7534a.class) {
                            this.f31466y = true;
                            return null;
                        }
                    } catch (NoClassDefFoundError unused) {
                    }
                }
                throw C8122y.m262o(this.f31445d, i, "No Retrofit annotation found.", new Object[0]);
            }
            return abstractC8090p;
        }

        @Nullable
        /* renamed from: g */
        private AbstractC8090p<?> m306g(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof AbstractC8044y) {
                m303j(i, type);
                if (this.f31456o) {
                    throw C8122y.m262o(this.f31445d, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f31452k) {
                    throw C8122y.m262o(this.f31445d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f31453l) {
                    throw C8122y.m262o(this.f31445d, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f31454m) {
                    throw C8122y.m262o(this.f31445d, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f31455n) {
                    throw C8122y.m262o(this.f31445d, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f31461t != null) {
                    throw C8122y.m262o(this.f31445d, i, "@Url cannot be used with @%s URL", this.f31457p);
                }
                this.f31456o = true;
                if (type != C7917w.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                    throw C8122y.m262o(this.f31445d, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                }
                return new AbstractC8090p.C8106p(this.f31445d, i);
            } else if (annotation instanceof AbstractC8038s) {
                m303j(i, type);
                if (this.f31453l) {
                    throw C8122y.m262o(this.f31445d, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f31454m) {
                    throw C8122y.m262o(this.f31445d, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f31455n) {
                    throw C8122y.m262o(this.f31445d, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f31456o) {
                    throw C8122y.m262o(this.f31445d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f31461t == null) {
                    throw C8122y.m262o(this.f31445d, i, "@Path can only be used with relative url on @%s", this.f31457p);
                }
                this.f31452k = true;
                AbstractC8038s abstractC8038s = (AbstractC8038s) annotation;
                String value = abstractC8038s.value();
                m304i(i, value);
                return new AbstractC8090p.C8101k(this.f31445d, i, value, this.f31444c.m288i(type, annotationArr), abstractC8038s.encoded());
            } else if (annotation instanceof AbstractC8039t) {
                m303j(i, type);
                AbstractC8039t abstractC8039t = (AbstractC8039t) annotation;
                String value2 = abstractC8039t.value();
                boolean encoded = abstractC8039t.encoded();
                Class<?> m269h = C8122y.m269h(type);
                this.f31453l = true;
                if (!Iterable.class.isAssignableFrom(m269h)) {
                    return m269h.isArray() ? new AbstractC8090p.C8102l(value2, this.f31444c.m288i(m312a(m269h.getComponentType()), annotationArr), encoded).m348b() : new AbstractC8090p.C8102l(value2, this.f31444c.m288i(type, annotationArr), encoded);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC8090p.C8102l(value2, this.f31444c.m288i(C8122y.m270g(0, (ParameterizedType) type), annotationArr), encoded).m347c();
                } else {
                    throw C8122y.m262o(this.f31445d, i, m269h.getSimpleName() + " must include generic type (e.g., " + m269h.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC8041v) {
                m303j(i, type);
                boolean encoded2 = ((AbstractC8041v) annotation).encoded();
                Class<?> m269h2 = C8122y.m269h(type);
                this.f31454m = true;
                if (!Iterable.class.isAssignableFrom(m269h2)) {
                    return m269h2.isArray() ? new AbstractC8090p.C8104n(this.f31444c.m288i(m312a(m269h2.getComponentType()), annotationArr), encoded2).m348b() : new AbstractC8090p.C8104n(this.f31444c.m288i(type, annotationArr), encoded2);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC8090p.C8104n(this.f31444c.m288i(C8122y.m270g(0, (ParameterizedType) type), annotationArr), encoded2).m347c();
                } else {
                    throw C8122y.m262o(this.f31445d, i, m269h2.getSimpleName() + " must include generic type (e.g., " + m269h2.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC8040u) {
                m303j(i, type);
                Class<?> m269h3 = C8122y.m269h(type);
                this.f31455n = true;
                if (!Map.class.isAssignableFrom(m269h3)) {
                    throw C8122y.m262o(this.f31445d, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type m268i = C8122y.m268i(type, m269h3, Map.class);
                if (!(m268i instanceof ParameterizedType)) {
                    throw C8122y.m262o(this.f31445d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) m268i;
                Type m270g = C8122y.m270g(0, parameterizedType);
                if (String.class == m270g) {
                    return new AbstractC8090p.C8103m(this.f31445d, i, this.f31444c.m288i(C8122y.m270g(1, parameterizedType), annotationArr), ((AbstractC8040u) annotation).encoded());
                }
                throw C8122y.m262o(this.f31445d, i, "@QueryMap keys must be of type String: " + m270g, new Object[0]);
            } else if (annotation instanceof AbstractC8028i) {
                m303j(i, type);
                String value3 = ((AbstractC8028i) annotation).value();
                Class<?> m269h4 = C8122y.m269h(type);
                if (!Iterable.class.isAssignableFrom(m269h4)) {
                    return m269h4.isArray() ? new AbstractC8090p.C8096f(value3, this.f31444c.m288i(m312a(m269h4.getComponentType()), annotationArr)).m348b() : new AbstractC8090p.C8096f(value3, this.f31444c.m288i(type, annotationArr));
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC8090p.C8096f(value3, this.f31444c.m288i(C8122y.m270g(0, (ParameterizedType) type), annotationArr)).m347c();
                } else {
                    throw C8122y.m262o(this.f31445d, i, m269h4.getSimpleName() + " must include generic type (e.g., " + m269h4.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC8029j) {
                if (type == C7914v.class) {
                    return new AbstractC8090p.C8098h(this.f31445d, i);
                }
                m303j(i, type);
                Class<?> m269h5 = C8122y.m269h(type);
                if (!Map.class.isAssignableFrom(m269h5)) {
                    throw C8122y.m262o(this.f31445d, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type m268i2 = C8122y.m268i(type, m269h5, Map.class);
                if (!(m268i2 instanceof ParameterizedType)) {
                    throw C8122y.m262o(this.f31445d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) m268i2;
                Type m270g2 = C8122y.m270g(0, parameterizedType2);
                if (String.class == m270g2) {
                    return new AbstractC8090p.C8097g(this.f31445d, i, this.f31444c.m288i(C8122y.m270g(1, parameterizedType2), annotationArr));
                }
                throw C8122y.m262o(this.f31445d, i, "@HeaderMap keys must be of type String: " + m270g2, new Object[0]);
            } else if (annotation instanceof AbstractC8022c) {
                m303j(i, type);
                if (!this.f31459r) {
                    throw C8122y.m262o(this.f31445d, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                AbstractC8022c abstractC8022c = (AbstractC8022c) annotation;
                String value4 = abstractC8022c.value();
                boolean encoded3 = abstractC8022c.encoded();
                this.f31449h = true;
                Class<?> m269h6 = C8122y.m269h(type);
                if (!Iterable.class.isAssignableFrom(m269h6)) {
                    return m269h6.isArray() ? new AbstractC8090p.C8094d(value4, this.f31444c.m288i(m312a(m269h6.getComponentType()), annotationArr), encoded3).m348b() : new AbstractC8090p.C8094d(value4, this.f31444c.m288i(type, annotationArr), encoded3);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC8090p.C8094d(value4, this.f31444c.m288i(C8122y.m270g(0, (ParameterizedType) type), annotationArr), encoded3).m347c();
                } else {
                    throw C8122y.m262o(this.f31445d, i, m269h6.getSimpleName() + " must include generic type (e.g., " + m269h6.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC8023d) {
                m303j(i, type);
                if (!this.f31459r) {
                    throw C8122y.m262o(this.f31445d, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> m269h7 = C8122y.m269h(type);
                if (!Map.class.isAssignableFrom(m269h7)) {
                    throw C8122y.m262o(this.f31445d, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type m268i3 = C8122y.m268i(type, m269h7, Map.class);
                if (!(m268i3 instanceof ParameterizedType)) {
                    throw C8122y.m262o(this.f31445d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) m268i3;
                Type m270g3 = C8122y.m270g(0, parameterizedType3);
                if (String.class == m270g3) {
                    AbstractC8062h m288i = this.f31444c.m288i(C8122y.m270g(1, parameterizedType3), annotationArr);
                    this.f31449h = true;
                    return new AbstractC8090p.C8095e(this.f31445d, i, m288i, ((AbstractC8023d) annotation).encoded());
                }
                throw C8122y.m262o(this.f31445d, i, "@FieldMap keys must be of type String: " + m270g3, new Object[0]);
            } else if (annotation instanceof AbstractC8036q) {
                m303j(i, type);
                if (!this.f31460s) {
                    throw C8122y.m262o(this.f31445d, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                AbstractC8036q abstractC8036q = (AbstractC8036q) annotation;
                this.f31450i = true;
                String value5 = abstractC8036q.value();
                Class<?> m269h8 = C8122y.m269h(type);
                if (value5.isEmpty()) {
                    if (Iterable.class.isAssignableFrom(m269h8)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw C8122y.m262o(this.f31445d, i, m269h8.getSimpleName() + " must include generic type (e.g., " + m269h8.getSimpleName() + "<String>)", new Object[0]);
                        } else {
                            if (!C7926z.C7929c.class.isAssignableFrom(C8122y.m269h(C8122y.m270g(0, (ParameterizedType) type)))) {
                                throw C8122y.m262o(this.f31445d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            return AbstractC8090p.C8105o.f31408a.m347c();
                        }
                    } else if (m269h8.isArray()) {
                        if (!C7926z.C7929c.class.isAssignableFrom(m269h8.getComponentType())) {
                            throw C8122y.m262o(this.f31445d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return AbstractC8090p.C8105o.f31408a.m348b();
                    } else if (C7926z.C7929c.class.isAssignableFrom(m269h8)) {
                        return AbstractC8090p.C8105o.f31408a;
                    } else {
                        throw C8122y.m262o(this.f31445d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                }
                C7914v m846e = C7914v.m846e("Content-Disposition", "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", abstractC8036q.encoding());
                if (Iterable.class.isAssignableFrom(m269h8)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw C8122y.m262o(this.f31445d, i, m269h8.getSimpleName() + " must include generic type (e.g., " + m269h8.getSimpleName() + "<String>)", new Object[0]);
                    } else {
                        Type m270g4 = C8122y.m270g(0, (ParameterizedType) type);
                        if (C7926z.C7929c.class.isAssignableFrom(C8122y.m269h(m270g4))) {
                            throw C8122y.m262o(this.f31445d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new AbstractC8090p.C8099i(this.f31445d, i, m846e, this.f31444c.m290g(m270g4, annotationArr, this.f31446e)).m347c();
                    }
                }
                if (!m269h8.isArray()) {
                    if (C7926z.C7929c.class.isAssignableFrom(m269h8)) {
                        throw C8122y.m262o(this.f31445d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC8090p.C8099i(this.f31445d, i, m846e, this.f31444c.m290g(type, annotationArr, this.f31446e));
                }
                Class<?> m312a = m312a(m269h8.getComponentType());
                if (C7926z.C7929c.class.isAssignableFrom(m312a)) {
                    throw C8122y.m262o(this.f31445d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC8090p.C8099i(this.f31445d, i, m846e, this.f31444c.m290g(m312a, annotationArr, this.f31446e)).m348b();
            } else if (annotation instanceof AbstractC8037r) {
                m303j(i, type);
                if (!this.f31460s) {
                    throw C8122y.m262o(this.f31445d, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f31450i = true;
                Class<?> m269h9 = C8122y.m269h(type);
                if (!Map.class.isAssignableFrom(m269h9)) {
                    throw C8122y.m262o(this.f31445d, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type m268i4 = C8122y.m268i(type, m269h9, Map.class);
                if (!(m268i4 instanceof ParameterizedType)) {
                    throw C8122y.m262o(this.f31445d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) m268i4;
                Type m270g5 = C8122y.m270g(0, parameterizedType4);
                if (String.class == m270g5) {
                    Type m270g6 = C8122y.m270g(1, parameterizedType4);
                    if (C7926z.C7929c.class.isAssignableFrom(C8122y.m269h(m270g6))) {
                        throw C8122y.m262o(this.f31445d, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC8090p.C8100j(this.f31445d, i, this.f31444c.m290g(m270g6, annotationArr, this.f31446e), ((AbstractC8037r) annotation).encoding());
                }
                throw C8122y.m262o(this.f31445d, i, "@PartMap keys must be of type String: " + m270g5, new Object[0]);
            } else if (!(annotation instanceof AbstractC8020a)) {
                if (!(annotation instanceof AbstractC8043x)) {
                    return null;
                } else {
                    m303j(i, type);
                    Class<?> m269h10 = C8122y.m269h(type);
                    for (int i2 = i - 1; i2 >= 0; i2--) {
                        AbstractC8090p<?> abstractC8090p = this.f31465x[i2];
                        if ((abstractC8090p instanceof AbstractC8090p.C8107q) && ((AbstractC8090p.C8107q) abstractC8090p).f31411a.equals(m269h10)) {
                            throw C8122y.m262o(this.f31445d, i, "@Tag type " + m269h10.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                        }
                    }
                    return new AbstractC8090p.C8107q(m269h10);
                }
            } else {
                m303j(i, type);
                if (this.f31459r || this.f31460s) {
                    throw C8122y.m262o(this.f31445d, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f31451j) {
                    throw C8122y.m262o(this.f31445d, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    AbstractC8062h m290g = this.f31444c.m290g(type, annotationArr, this.f31446e);
                    this.f31451j = true;
                    return new AbstractC8090p.C8093c(this.f31445d, i, m290g);
                } catch (RuntimeException e) {
                    throw C8122y.m261p(this.f31445d, e, i, "Unable to create @Body converter for %s", type);
                }
            }
        }

        /* renamed from: h */
        static Set<String> m305h(String str) {
            Matcher matcher = f31442a.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: i */
        private void m304i(int i, String str) {
            if (f31443b.matcher(str).matches()) {
                if (!this.f31464w.contains(str)) {
                    throw C8122y.m262o(this.f31445d, i, "URL \"%s\" does not contain \"{%s}\".", this.f31461t, str);
                }
                return;
            }
            throw C8122y.m262o(this.f31445d, i, "@Path parameter name must match %s. Found: %s", f31442a.pattern(), str);
        }

        /* renamed from: j */
        private void m303j(int i, Type type) {
            if (!C8122y.m267j(type)) {
                return;
            }
            throw C8122y.m262o(this.f31445d, i, "Parameter type must not include a type variable or wildcard: %s", type);
        }

        /* renamed from: b */
        C8113s m311b() {
            for (Annotation annotation : this.f31446e) {
                m308e(annotation);
            }
            if (this.f31457p != null) {
                if (!this.f31458q) {
                    if (this.f31460s) {
                        throw C8122y.m264m(this.f31445d, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (this.f31459r) {
                        throw C8122y.m264m(this.f31445d, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f31447f.length;
                this.f31465x = new AbstractC8090p[length];
                int i = length - 1;
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= length) {
                        break;
                    }
                    AbstractC8090p<?>[] abstractC8090pArr = this.f31465x;
                    Type type = this.f31448g[i2];
                    Annotation[] annotationArr = this.f31447f[i2];
                    if (i2 != i) {
                        z = false;
                    }
                    abstractC8090pArr[i2] = m307f(i2, type, annotationArr, z);
                    i2++;
                }
                if (this.f31461t == null && !this.f31456o) {
                    throw C8122y.m264m(this.f31445d, "Missing either @%s URL or @Url parameter.", this.f31457p);
                }
                boolean z2 = this.f31459r;
                if (!z2 && !this.f31460s && !this.f31458q && this.f31451j) {
                    throw C8122y.m264m(this.f31445d, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z2 && !this.f31449h) {
                    throw C8122y.m264m(this.f31445d, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (this.f31460s && !this.f31450i) {
                    throw C8122y.m264m(this.f31445d, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                return new C8113s(this);
            }
            throw C8122y.m264m(this.f31445d, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
    }

    C8113s(C8114a c8114a) {
        this.f31431a = c8114a.f31445d;
        this.f31432b = c8114a.f31444c.f31472c;
        this.f31433c = c8114a.f31457p;
        this.f31434d = c8114a.f31461t;
        this.f31435e = c8114a.f31462u;
        this.f31436f = c8114a.f31463v;
        this.f31437g = c8114a.f31458q;
        this.f31438h = c8114a.f31459r;
        this.f31439i = c8114a.f31460s;
        this.f31440j = c8114a.f31465x;
        this.f31441k = c8114a.f31466y;
    }

    /* renamed from: b */
    public static C8113s m313b(C8116u c8116u, Method method) {
        return new C8114a(c8116u, method).m311b();
    }

    /* renamed from: a */
    public C7651c0 m314a(Object[] objArr) {
        AbstractC8090p<?>[] abstractC8090pArr = this.f31440j;
        int length = objArr.length;
        if (length != abstractC8090pArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC8090pArr.length + ")");
        }
        C8111r c8111r = new C8111r(this.f31433c, this.f31432b, this.f31434d, this.f31435e, this.f31436f, this.f31437g, this.f31438h, this.f31439i);
        if (this.f31441k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            abstractC8090pArr[i].mo339a(c8111r, objArr[i]);
        }
        return c8111r.m320k().m1769h(C8073l.class, new C8073l(this.f31431a, arrayList)).m1776a();
    }
}
