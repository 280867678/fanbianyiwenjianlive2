package p472k;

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
import p423f.p429u.AbstractC7165a;
import p448h.C7281c0;
import p448h.C7523v;
import p448h.C7526w;
import p448h.C7533y;
import p448h.C7535z;
import p472k.AbstractC7697p;
import p472k.p475b0.AbstractC7627a;
import p472k.p475b0.AbstractC7628b;
import p472k.p475b0.AbstractC7629c;
import p472k.p475b0.AbstractC7630d;
import p472k.p475b0.AbstractC7631e;
import p472k.p475b0.AbstractC7632f;
import p472k.p475b0.AbstractC7633g;
import p472k.p475b0.AbstractC7634h;
import p472k.p475b0.AbstractC7635i;
import p472k.p475b0.AbstractC7636j;
import p472k.p475b0.AbstractC7637k;
import p472k.p475b0.AbstractC7638l;
import p472k.p475b0.AbstractC7639m;
import p472k.p475b0.AbstractC7640n;
import p472k.p475b0.AbstractC7641o;
import p472k.p475b0.AbstractC7642p;
import p472k.p475b0.AbstractC7643q;
import p472k.p475b0.AbstractC7644r;
import p472k.p475b0.AbstractC7645s;
import p472k.p475b0.AbstractC7646t;
import p472k.p475b0.AbstractC7647u;
import p472k.p475b0.AbstractC7648v;
import p472k.p475b0.AbstractC7650x;
import p472k.p475b0.AbstractC7651y;

/* renamed from: k.s */
/* loaded from: classes2.dex */
public final class C7720s {

    /* renamed from: a */
    private final Method f27710a;

    /* renamed from: b */
    private final C7526w f27711b;

    /* renamed from: c */
    final String f27712c;
    @Nullable

    /* renamed from: d */
    private final String f27713d;
    @Nullable

    /* renamed from: e */
    private final C7523v f27714e;
    @Nullable

    /* renamed from: f */
    private final C7533y f27715f;

    /* renamed from: g */
    private final boolean f27716g;

    /* renamed from: h */
    private final boolean f27717h;

    /* renamed from: i */
    private final boolean f27718i;

    /* renamed from: j */
    private final AbstractC7697p<?>[] f27719j;

    /* renamed from: k */
    final boolean f27720k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.s$a */
    /* loaded from: classes2.dex */
    public static final class C7721a {

        /* renamed from: a */
        private static final Pattern f27721a = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: b */
        private static final Pattern f27722b = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: c */
        final C7723u f27723c;

        /* renamed from: d */
        final Method f27724d;

        /* renamed from: e */
        final Annotation[] f27725e;

        /* renamed from: f */
        final Annotation[][] f27726f;

        /* renamed from: g */
        final Type[] f27727g;

        /* renamed from: h */
        boolean f27728h;

        /* renamed from: i */
        boolean f27729i;

        /* renamed from: j */
        boolean f27730j;

        /* renamed from: k */
        boolean f27731k;

        /* renamed from: l */
        boolean f27732l;

        /* renamed from: m */
        boolean f27733m;

        /* renamed from: n */
        boolean f27734n;

        /* renamed from: o */
        boolean f27735o;
        @Nullable

        /* renamed from: p */
        String f27736p;

        /* renamed from: q */
        boolean f27737q;

        /* renamed from: r */
        boolean f27738r;

        /* renamed from: s */
        boolean f27739s;
        @Nullable

        /* renamed from: t */
        String f27740t;
        @Nullable

        /* renamed from: u */
        C7523v f27741u;
        @Nullable

        /* renamed from: v */
        C7533y f27742v;
        @Nullable

        /* renamed from: w */
        Set<String> f27743w;
        @Nullable

        /* renamed from: x */
        AbstractC7697p<?>[] f27744x;

        /* renamed from: y */
        boolean f27745y;

        C7721a(C7723u c7723u, Method method) {
            this.f27723c = c7723u;
            this.f27724d = method;
            this.f27725e = method.getAnnotations();
            this.f27727g = method.getGenericParameterTypes();
            this.f27726f = method.getParameterAnnotations();
        }

        /* renamed from: a */
        private static Class<?> m32572a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: c */
        private C7523v m32573c(String[] strArr) {
            C7523v.C7524a c7524a = new C7523v.C7524a();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw C7729y.m32620m(this.f27724d, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f27742v = C7533y.m31965e(trim);
                    } catch (IllegalArgumentException e) {
                        throw C7729y.m32621n(this.f27724d, e, "Malformed content type: %s", trim);
                    }
                } else {
                    c7524a.mo25874a(substring, trim);
                }
            }
            return c7524a.mo25879f();
        }

        /* renamed from: d */
        private void m32574d(String str, String str2, boolean z) {
            String str3 = this.f27736p;
            if (str3 == null) {
                this.f27736p = str;
                this.f27737q = z;
                if (str2.isEmpty()) {
                    return;
                }
                int indexOf = str2.indexOf(63);
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (f27721a.matcher(substring).find()) {
                        throw C7729y.m32620m(this.f27724d, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.f27740t = str2;
                this.f27743w = m32578h(str2);
                return;
            }
            throw C7729y.m32620m(this.f27724d, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        /* renamed from: e */
        private void m32575e(Annotation annotation) {
            String value;
            String str;
            String value2;
            String str2;
            if (annotation instanceof AbstractC7628b) {
                value = ((AbstractC7628b) annotation).value();
                str = "DELETE";
            } else if (annotation instanceof AbstractC7632f) {
                value = ((AbstractC7632f) annotation).value();
                str = "GET";
            } else if (!(annotation instanceof AbstractC7633g)) {
                if (annotation instanceof AbstractC7640n) {
                    value2 = ((AbstractC7640n) annotation).value();
                    str2 = "PATCH";
                } else if (annotation instanceof AbstractC7641o) {
                    value2 = ((AbstractC7641o) annotation).value();
                    str2 = "POST";
                } else if (annotation instanceof AbstractC7642p) {
                    value2 = ((AbstractC7642p) annotation).value();
                    str2 = "PUT";
                } else if (!(annotation instanceof AbstractC7639m)) {
                    if (annotation instanceof AbstractC7634h) {
                        AbstractC7634h abstractC7634h = (AbstractC7634h) annotation;
                        m32574d(abstractC7634h.method(), abstractC7634h.path(), abstractC7634h.hasBody());
                        return;
                    } else if (annotation instanceof AbstractC7637k) {
                        String[] value3 = ((AbstractC7637k) annotation).value();
                        if (value3.length == 0) {
                            throw C7729y.m32620m(this.f27724d, "@Headers annotation is empty.", new Object[0]);
                        }
                        this.f27741u = m32573c(value3);
                        return;
                    } else if (annotation instanceof AbstractC7638l) {
                        if (this.f27738r) {
                            throw C7729y.m32620m(this.f27724d, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        this.f27739s = true;
                        return;
                    } else if (!(annotation instanceof AbstractC7631e)) {
                        return;
                    } else {
                        if (this.f27739s) {
                            throw C7729y.m32620m(this.f27724d, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                        this.f27738r = true;
                        return;
                    }
                } else {
                    value = ((AbstractC7639m) annotation).value();
                    str = "OPTIONS";
                }
                m32574d(str2, value2, true);
                return;
            } else {
                value = ((AbstractC7633g) annotation).value();
                str = "HEAD";
            }
            m32574d(str, value, false);
        }

        @Nullable
        /* renamed from: f */
        private AbstractC7697p<?> m32576f(int i, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            AbstractC7697p<?> abstractC7697p;
            if (annotationArr != null) {
                abstractC7697p = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC7697p<?> m32577g = m32577g(i, type, annotationArr, annotation);
                    if (m32577g != null) {
                        if (abstractC7697p != null) {
                            throw C7729y.m32622o(this.f27724d, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        abstractC7697p = m32577g;
                    }
                }
            } else {
                abstractC7697p = null;
            }
            if (abstractC7697p == null) {
                if (z) {
                    try {
                        if (C7729y.m32615h(type) == AbstractC7165a.class) {
                            this.f27745y = true;
                            return null;
                        }
                    } catch (NoClassDefFoundError unused) {
                    }
                }
                throw C7729y.m32622o(this.f27724d, i, "No Retrofit annotation found.", new Object[0]);
            }
            return abstractC7697p;
        }

        @Nullable
        /* renamed from: g */
        private AbstractC7697p<?> m32577g(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof AbstractC7651y) {
                m32580j(i, type);
                if (this.f27735o) {
                    throw C7729y.m32622o(this.f27724d, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f27731k) {
                    throw C7729y.m32622o(this.f27724d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f27732l) {
                    throw C7729y.m32622o(this.f27724d, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f27733m) {
                    throw C7729y.m32622o(this.f27724d, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f27734n) {
                    throw C7729y.m32622o(this.f27724d, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f27740t != null) {
                    throw C7729y.m32622o(this.f27724d, i, "@Url cannot be used with @%s URL", this.f27736p);
                }
                this.f27735o = true;
                if (type != C7526w.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                    throw C7729y.m32622o(this.f27724d, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                }
                return new AbstractC7697p.C7713p(this.f27724d, i);
            } else if (annotation instanceof AbstractC7645s) {
                m32580j(i, type);
                if (this.f27732l) {
                    throw C7729y.m32622o(this.f27724d, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f27733m) {
                    throw C7729y.m32622o(this.f27724d, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f27734n) {
                    throw C7729y.m32622o(this.f27724d, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f27735o) {
                    throw C7729y.m32622o(this.f27724d, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f27740t == null) {
                    throw C7729y.m32622o(this.f27724d, i, "@Path can only be used with relative url on @%s", this.f27736p);
                }
                this.f27731k = true;
                AbstractC7645s abstractC7645s = (AbstractC7645s) annotation;
                String value = abstractC7645s.value();
                m32579i(i, value);
                return new AbstractC7697p.C7708k(this.f27724d, i, value, this.f27723c.mo26359i(type, annotationArr), abstractC7645s.encoded());
            } else if (annotation instanceof AbstractC7646t) {
                m32580j(i, type);
                AbstractC7646t abstractC7646t = (AbstractC7646t) annotation;
                String value2 = abstractC7646t.value();
                boolean encoded = abstractC7646t.encoded();
                Class<?> m32615h = C7729y.m32615h(type);
                this.f27732l = true;
                if (!Iterable.class.isAssignableFrom(m32615h)) {
                    return m32615h.isArray() ? new AbstractC7697p.C7709l(value2, this.f27723c.mo26359i(m32572a(m32615h.getComponentType()), annotationArr), encoded).mo26317b() : new AbstractC7697p.C7709l(value2, this.f27723c.mo26359i(type, annotationArr), encoded);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7697p.C7709l(value2, this.f27723c.mo26359i(C7729y.m32614g(0, (ParameterizedType) type), annotationArr), encoded).mo26318c();
                } else {
                    throw C7729y.m32622o(this.f27724d, i, m32615h.getSimpleName() + " must include generic type (e.g., " + m32615h.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7648v) {
                m32580j(i, type);
                boolean encoded2 = ((AbstractC7648v) annotation).encoded();
                Class<?> m32615h2 = C7729y.m32615h(type);
                this.f27733m = true;
                if (!Iterable.class.isAssignableFrom(m32615h2)) {
                    return m32615h2.isArray() ? new AbstractC7697p.C7711n(this.f27723c.mo26359i(m32572a(m32615h2.getComponentType()), annotationArr), encoded2).mo26317b() : new AbstractC7697p.C7711n(this.f27723c.mo26359i(type, annotationArr), encoded2);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7697p.C7711n(this.f27723c.mo26359i(C7729y.m32614g(0, (ParameterizedType) type), annotationArr), encoded2).mo26318c();
                } else {
                    throw C7729y.m32622o(this.f27724d, i, m32615h2.getSimpleName() + " must include generic type (e.g., " + m32615h2.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7647u) {
                m32580j(i, type);
                Class<?> m32615h3 = C7729y.m32615h(type);
                this.f27734n = true;
                if (!Map.class.isAssignableFrom(m32615h3)) {
                    throw C7729y.m32622o(this.f27724d, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type m32616i = C7729y.m32616i(type, m32615h3, Map.class);
                if (!(m32616i instanceof ParameterizedType)) {
                    throw C7729y.m32622o(this.f27724d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) m32616i;
                Type m32614g = C7729y.m32614g(0, parameterizedType);
                if (String.class == m32614g) {
                    return new AbstractC7697p.C7710m(this.f27724d, i, this.f27723c.mo26359i(C7729y.m32614g(1, parameterizedType), annotationArr), ((AbstractC7647u) annotation).encoded());
                }
                throw C7729y.m32622o(this.f27724d, i, "@QueryMap keys must be of type String: " + m32614g, new Object[0]);
            } else if (annotation instanceof AbstractC7635i) {
                m32580j(i, type);
                String value3 = ((AbstractC7635i) annotation).value();
                Class<?> m32615h4 = C7729y.m32615h(type);
                if (!Iterable.class.isAssignableFrom(m32615h4)) {
                    return m32615h4.isArray() ? new AbstractC7697p.C7703f(value3, this.f27723c.mo26359i(m32572a(m32615h4.getComponentType()), annotationArr)).mo26317b() : new AbstractC7697p.C7703f(value3, this.f27723c.mo26359i(type, annotationArr));
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7697p.C7703f(value3, this.f27723c.mo26359i(C7729y.m32614g(0, (ParameterizedType) type), annotationArr)).mo26318c();
                } else {
                    throw C7729y.m32622o(this.f27724d, i, m32615h4.getSimpleName() + " must include generic type (e.g., " + m32615h4.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7636j) {
                if (type == C7523v.class) {
                    return new AbstractC7697p.C7705h(this.f27724d, i);
                }
                m32580j(i, type);
                Class<?> m32615h5 = C7729y.m32615h(type);
                if (!Map.class.isAssignableFrom(m32615h5)) {
                    throw C7729y.m32622o(this.f27724d, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type m32616i2 = C7729y.m32616i(type, m32615h5, Map.class);
                if (!(m32616i2 instanceof ParameterizedType)) {
                    throw C7729y.m32622o(this.f27724d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) m32616i2;
                Type m32614g2 = C7729y.m32614g(0, parameterizedType2);
                if (String.class == m32614g2) {
                    return new AbstractC7697p.C7704g(this.f27724d, i, this.f27723c.mo26359i(C7729y.m32614g(1, parameterizedType2), annotationArr));
                }
                throw C7729y.m32622o(this.f27724d, i, "@HeaderMap keys must be of type String: " + m32614g2, new Object[0]);
            } else if (annotation instanceof AbstractC7629c) {
                m32580j(i, type);
                if (!this.f27738r) {
                    throw C7729y.m32622o(this.f27724d, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                AbstractC7629c abstractC7629c = (AbstractC7629c) annotation;
                String value4 = abstractC7629c.value();
                boolean encoded3 = abstractC7629c.encoded();
                this.f27728h = true;
                Class<?> m32615h6 = C7729y.m32615h(type);
                if (!Iterable.class.isAssignableFrom(m32615h6)) {
                    return m32615h6.isArray() ? new AbstractC7697p.C7701d(value4, this.f27723c.mo26359i(m32572a(m32615h6.getComponentType()), annotationArr), encoded3).mo26317b() : new AbstractC7697p.C7701d(value4, this.f27723c.mo26359i(type, annotationArr), encoded3);
                } else if (type instanceof ParameterizedType) {
                    return new AbstractC7697p.C7701d(value4, this.f27723c.mo26359i(C7729y.m32614g(0, (ParameterizedType) type), annotationArr), encoded3).mo26318c();
                } else {
                    throw C7729y.m32622o(this.f27724d, i, m32615h6.getSimpleName() + " must include generic type (e.g., " + m32615h6.getSimpleName() + "<String>)", new Object[0]);
                }
            } else if (annotation instanceof AbstractC7630d) {
                m32580j(i, type);
                if (!this.f27738r) {
                    throw C7729y.m32622o(this.f27724d, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> m32615h7 = C7729y.m32615h(type);
                if (!Map.class.isAssignableFrom(m32615h7)) {
                    throw C7729y.m32622o(this.f27724d, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type m32616i3 = C7729y.m32616i(type, m32615h7, Map.class);
                if (!(m32616i3 instanceof ParameterizedType)) {
                    throw C7729y.m32622o(this.f27724d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) m32616i3;
                Type m32614g3 = C7729y.m32614g(0, parameterizedType3);
                if (String.class == m32614g3) {
                    AbstractC7669h mo26359i = this.f27723c.mo26359i(C7729y.m32614g(1, parameterizedType3), annotationArr);
                    this.f27728h = true;
                    return new AbstractC7697p.C7702e(this.f27724d, i, mo26359i, ((AbstractC7630d) annotation).encoded());
                }
                throw C7729y.m32622o(this.f27724d, i, "@FieldMap keys must be of type String: " + m32614g3, new Object[0]);
            } else if (annotation instanceof AbstractC7643q) {
                m32580j(i, type);
                if (!this.f27739s) {
                    throw C7729y.m32622o(this.f27724d, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                AbstractC7643q abstractC7643q = (AbstractC7643q) annotation;
                this.f27729i = true;
                String value5 = abstractC7643q.value();
                Class<?> m32615h8 = C7729y.m32615h(type);
                if (value5.isEmpty()) {
                    if (Iterable.class.isAssignableFrom(m32615h8)) {
                        if (!(type instanceof ParameterizedType)) {
                            throw C7729y.m32622o(this.f27724d, i, m32615h8.getSimpleName() + " must include generic type (e.g., " + m32615h8.getSimpleName() + "<String>)", new Object[0]);
                        } else {
                            if (!C7535z.C7538c.class.isAssignableFrom(C7729y.m32615h(C7729y.m32614g(0, (ParameterizedType) type)))) {
                                throw C7729y.m32622o(this.f27724d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            return AbstractC7697p.C7712o.f27687a.mo26318c();
                        }
                    } else if (m32615h8.isArray()) {
                        if (!C7535z.C7538c.class.isAssignableFrom(m32615h8.getComponentType())) {
                            throw C7729y.m32622o(this.f27724d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        return AbstractC7697p.C7712o.f27687a.mo26317b();
                    } else if (C7535z.C7538c.class.isAssignableFrom(m32615h8)) {
                        return AbstractC7697p.C7712o.f27687a;
                    } else {
                        throw C7729y.m32622o(this.f27724d, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                }
                C7523v m31872e = C7523v.m31872e("Content-Disposition", "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", abstractC7643q.encoding());
                if (Iterable.class.isAssignableFrom(m32615h8)) {
                    if (!(type instanceof ParameterizedType)) {
                        throw C7729y.m32622o(this.f27724d, i, m32615h8.getSimpleName() + " must include generic type (e.g., " + m32615h8.getSimpleName() + "<String>)", new Object[0]);
                    } else {
                        Type m32614g4 = C7729y.m32614g(0, (ParameterizedType) type);
                        if (C7535z.C7538c.class.isAssignableFrom(C7729y.m32615h(m32614g4))) {
                            throw C7729y.m32622o(this.f27724d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new AbstractC7697p.C7706i(this.f27724d, i, m31872e, this.f27723c.mo26357g(m32614g4, annotationArr, this.f27725e)).mo26318c();
                    }
                }
                if (!m32615h8.isArray()) {
                    if (C7535z.C7538c.class.isAssignableFrom(m32615h8)) {
                        throw C7729y.m32622o(this.f27724d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new AbstractC7697p.C7706i(this.f27724d, i, m31872e, this.f27723c.mo26357g(type, annotationArr, this.f27725e));
                }
                Class<?> m32572a = m32572a(m32615h8.getComponentType());
                if (C7535z.C7538c.class.isAssignableFrom(m32572a)) {
                    throw C7729y.m32622o(this.f27724d, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new AbstractC7697p.C7706i(this.f27724d, i, m31872e, this.f27723c.mo26357g(m32572a, annotationArr, this.f27725e)).mo26317b();
            } else if (annotation instanceof AbstractC7644r) {
                m32580j(i, type);
                if (!this.f27739s) {
                    throw C7729y.m32622o(this.f27724d, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f27729i = true;
                Class<?> m32615h9 = C7729y.m32615h(type);
                if (!Map.class.isAssignableFrom(m32615h9)) {
                    throw C7729y.m32622o(this.f27724d, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type m32616i4 = C7729y.m32616i(type, m32615h9, Map.class);
                if (!(m32616i4 instanceof ParameterizedType)) {
                    throw C7729y.m32622o(this.f27724d, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) m32616i4;
                Type m32614g5 = C7729y.m32614g(0, parameterizedType4);
                if (String.class == m32614g5) {
                    Type m32614g6 = C7729y.m32614g(1, parameterizedType4);
                    if (C7535z.C7538c.class.isAssignableFrom(C7729y.m32615h(m32614g6))) {
                        throw C7729y.m32622o(this.f27724d, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new AbstractC7697p.C7707j(this.f27724d, i, this.f27723c.mo26357g(m32614g6, annotationArr, this.f27725e), ((AbstractC7644r) annotation).encoding());
                }
                throw C7729y.m32622o(this.f27724d, i, "@PartMap keys must be of type String: " + m32614g5, new Object[0]);
            } else if (!(annotation instanceof AbstractC7627a)) {
                if (!(annotation instanceof AbstractC7650x)) {
                    return null;
                } else {
                    m32580j(i, type);
                    Class<?> m32615h10 = C7729y.m32615h(type);
                    for (int i2 = i - 1; i2 >= 0; i2--) {
                        AbstractC7697p<?> abstractC7697p = this.f27744x[i2];
                        if ((abstractC7697p instanceof AbstractC7697p.C7714q) && ((AbstractC7697p.C7714q) abstractC7697p).f27690a.equals(m32615h10)) {
                            throw C7729y.m32622o(this.f27724d, i, "@Tag type " + m32615h10.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                        }
                    }
                    return new AbstractC7697p.C7714q(m32615h10);
                }
            } else {
                m32580j(i, type);
                if (this.f27738r || this.f27739s) {
                    throw C7729y.m32622o(this.f27724d, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f27730j) {
                    throw C7729y.m32622o(this.f27724d, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    AbstractC7669h mo26357g = this.f27723c.mo26357g(type, annotationArr, this.f27725e);
                    this.f27730j = true;
                    return new AbstractC7697p.C7700c(this.f27724d, i, mo26357g);
                } catch (RuntimeException e) {
                    throw C7729y.m32623p(this.f27724d, e, i, "Unable to create @Body converter for %s", type);
                }
            }
        }

        /* renamed from: h */
        static Set<String> m32578h(String str) {
            Matcher matcher = f27721a.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: i */
        private void m32579i(int i, String str) {
            if (f27722b.matcher(str).matches()) {
                if (!this.f27743w.contains(str)) {
                    throw C7729y.m32622o(this.f27724d, i, "URL \"%s\" does not contain \"{%s}\".", this.f27740t, str);
                }
                return;
            }
            throw C7729y.m32622o(this.f27724d, i, "@Path parameter name must match %s. Found: %s", f27721a.pattern(), str);
        }

        /* renamed from: j */
        private void m32580j(int i, Type type) {
            if (!C7729y.m32617j(type)) {
                return;
            }
            throw C7729y.m32622o(this.f27724d, i, "Parameter type must not include a type variable or wildcard: %s", type);
        }

        /* renamed from: b */
        C7720s mo26345b() {
            for (Annotation annotation : this.f27725e) {
                m32575e(annotation);
            }
            if (this.f27736p != null) {
                if (!this.f27737q) {
                    if (this.f27739s) {
                        throw C7729y.m32620m(this.f27724d, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (this.f27738r) {
                        throw C7729y.m32620m(this.f27724d, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f27726f.length;
                this.f27744x = new AbstractC7697p[length];
                int i = length - 1;
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= length) {
                        break;
                    }
                    AbstractC7697p<?>[] abstractC7697pArr = this.f27744x;
                    Type type = this.f27727g[i2];
                    Annotation[] annotationArr = this.f27726f[i2];
                    if (i2 != i) {
                        z = false;
                    }
                    abstractC7697pArr[i2] = m32576f(i2, type, annotationArr, z);
                    i2++;
                }
                if (this.f27740t == null && !this.f27735o) {
                    throw C7729y.m32620m(this.f27724d, "Missing either @%s URL or @Url parameter.", this.f27736p);
                }
                boolean z2 = this.f27738r;
                if (!z2 && !this.f27739s && !this.f27737q && this.f27730j) {
                    throw C7729y.m32620m(this.f27724d, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z2 && !this.f27728h) {
                    throw C7729y.m32620m(this.f27724d, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (this.f27739s && !this.f27729i) {
                    throw C7729y.m32620m(this.f27724d, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                return new C7720s(this);
            }
            throw C7729y.m32620m(this.f27724d, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
    }

    C7720s(C7721a c7721a) {
        this.f27710a = c7721a.f27724d;
        this.f27711b = c7721a.f27723c.f27751c;
        this.f27712c = c7721a.f27736p;
        this.f27713d = c7721a.f27740t;
        this.f27714e = c7721a.f27741u;
        this.f27715f = c7721a.f27742v;
        this.f27716g = c7721a.f27737q;
        this.f27717h = c7721a.f27738r;
        this.f27718i = c7721a.f27739s;
        this.f27719j = c7721a.f27744x;
        this.f27720k = c7721a.f27745y;
    }

    /* renamed from: b */
    public static C7720s m32570b(C7723u c7723u, Method method) {
        return new C7721a(c7723u, method).mo26345b();
    }

    /* renamed from: a */
    public C7281c0 mo26344a(Object[] objArr) {
        AbstractC7697p<?>[] abstractC7697pArr = this.f27719j;
        int length = objArr.length;
        if (length != abstractC7697pArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + abstractC7697pArr.length + ")");
        }
        C7718r c7718r = new C7718r(this.f27712c, this.f27711b, this.f27713d, this.f27714e, this.f27715f, this.f27716g, this.f27717h, this.f27718i);
        if (this.f27720k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            abstractC7697pArr[i].mo26316a(c7718r, objArr[i]);
        }
        return c7718r.mo26341k().mo25202h(C7680l.class, new C7680l(this.f27710a, arrayList)).mo25195a();
    }
}
