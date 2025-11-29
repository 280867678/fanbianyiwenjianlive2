package retrofit2;

import com.amazonaws.services.p092s3.Headers;
import com.android.volley.toolbox.C3132g;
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
import javax.annotation.Nullable;
import okhttp3.C19971ab;
import okhttp3.C20154u;
import okhttp3.C20156v;
import okhttp3.C20160x;
import okhttp3.C20161y;
import retrofit2.AbstractC21782n;
import retrofit2.p609b.AbstractC21727a;
import retrofit2.p609b.AbstractC21728b;
import retrofit2.p609b.AbstractC21729c;
import retrofit2.p609b.AbstractC21730d;
import retrofit2.p609b.AbstractC21731e;
import retrofit2.p609b.AbstractC21732f;
import retrofit2.p609b.AbstractC21733g;
import retrofit2.p609b.AbstractC21734h;
import retrofit2.p609b.AbstractC21735i;
import retrofit2.p609b.AbstractC21736j;
import retrofit2.p609b.AbstractC21737k;
import retrofit2.p609b.AbstractC21738l;
import retrofit2.p609b.AbstractC21739m;
import retrofit2.p609b.AbstractC21740n;
import retrofit2.p609b.AbstractC21741o;
import retrofit2.p609b.AbstractC21742p;
import retrofit2.p609b.AbstractC21743q;
import retrofit2.p609b.AbstractC21744r;
import retrofit2.p609b.AbstractC21745s;
import retrofit2.p609b.AbstractC21746t;
import retrofit2.p609b.AbstractC21747u;
import retrofit2.p609b.AbstractC21748v;
import retrofit2.p609b.AbstractC21750x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.q */
/* loaded from: classes3.dex */
public final class C21804q {

    /* renamed from: a */
    final String f67525a;

    /* renamed from: b */
    private final Method f67526b;

    /* renamed from: c */
    private final C20156v f67527c;
    @Nullable

    /* renamed from: d */
    private final String f67528d;
    @Nullable

    /* renamed from: e */
    private final C20154u f67529e;
    @Nullable

    /* renamed from: f */
    private final C20160x f67530f;

    /* renamed from: g */
    private final boolean f67531g;

    /* renamed from: h */
    private final boolean f67532h;

    /* renamed from: i */
    private final boolean f67533i;

    /* renamed from: j */
    private final AbstractC21782n<?>[] f67534j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C21804q m311a(C21807s sVar, Method method) {
        return new C21805a(sVar, method).m309a();
    }

    C21804q(C21805a aVar) {
        this.f67526b = aVar.f67539b;
        this.f67527c = aVar.f67538a.f67564b;
        this.f67525a = aVar.f67551n;
        this.f67528d = aVar.f67555r;
        this.f67529e = aVar.f67556s;
        this.f67530f = aVar.f67557t;
        this.f67531g = aVar.f67552o;
        this.f67532h = aVar.f67553p;
        this.f67533i = aVar.f67554q;
        this.f67534j = aVar.f67559v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C19971ab m310a(Object[] objArr) throws IOException {
        AbstractC21782n<?>[] nVarArr = this.f67534j;
        int length = objArr.length;
        if (length == nVarArr.length) {
            C21802p pVar = new C21802p(this.f67525a, this.f67527c, this.f67528d, this.f67529e, this.f67530f, this.f67531g, this.f67532h, this.f67533i);
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                nVarArr[i].mo332a(pVar, objArr[i]);
            }
            return pVar.m322a().m8560a((Class<? super Class>) C21774k.class, (Class) new C21774k(this.f67526b, arrayList)).m8544d();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + nVarArr.length + ")");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: retrofit2.q$a */
    /* loaded from: classes3.dex */
    public static final class C21805a {

        /* renamed from: a */
        final C21807s f67538a;

        /* renamed from: b */
        final Method f67539b;

        /* renamed from: c */
        final Annotation[] f67540c;

        /* renamed from: d */
        final Annotation[][] f67541d;

        /* renamed from: e */
        final Type[] f67542e;

        /* renamed from: f */
        boolean f67543f;

        /* renamed from: g */
        boolean f67544g;

        /* renamed from: h */
        boolean f67545h;

        /* renamed from: i */
        boolean f67546i;

        /* renamed from: j */
        boolean f67547j;

        /* renamed from: k */
        boolean f67548k;

        /* renamed from: l */
        boolean f67549l;

        /* renamed from: m */
        boolean f67550m;
        @Nullable

        /* renamed from: n */
        String f67551n;

        /* renamed from: o */
        boolean f67552o;

        /* renamed from: p */
        boolean f67553p;

        /* renamed from: q */
        boolean f67554q;
        @Nullable

        /* renamed from: r */
        String f67555r;
        @Nullable

        /* renamed from: s */
        C20154u f67556s;
        @Nullable

        /* renamed from: t */
        C20160x f67557t;
        @Nullable

        /* renamed from: u */
        Set<String> f67558u;
        @Nullable

        /* renamed from: v */
        AbstractC21782n<?>[] f67559v;

        /* renamed from: x */
        private static final Pattern f67536x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: w */
        private static final String f67535w = "[a-zA-Z][a-zA-Z0-9_-]*";

        /* renamed from: y */
        private static final Pattern f67537y = Pattern.compile(f67535w);

        C21805a(C21807s sVar, Method method) {
            this.f67538a = sVar;
            this.f67539b = method;
            this.f67540c = method.getAnnotations();
            this.f67542e = method.getGenericParameterTypes();
            this.f67541d = method.getParameterAnnotations();
        }

        /* renamed from: a */
        C21804q m309a() {
            for (Annotation annotation : this.f67540c) {
                m301a(annotation);
            }
            if (this.f67551n != null) {
                if (!this.f67552o) {
                    if (this.f67554q) {
                        throw C21811u.m252a(this.f67539b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (this.f67553p) {
                        throw C21811u.m252a(this.f67539b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.f67541d.length;
                this.f67559v = new AbstractC21782n[length];
                for (int i = 0; i < length; i++) {
                    this.f67559v[i] = m306a(i, this.f67542e[i], this.f67541d[i]);
                }
                if (this.f67555r == null && !this.f67550m) {
                    throw C21811u.m252a(this.f67539b, "Missing either @%s URL or @Url parameter.", this.f67551n);
                } else if (!this.f67553p && !this.f67554q && !this.f67552o && this.f67545h) {
                    throw C21811u.m252a(this.f67539b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                } else if (this.f67553p && !this.f67543f) {
                    throw C21811u.m252a(this.f67539b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                } else if (!this.f67554q || this.f67544g) {
                    return new C21804q(this);
                } else {
                    throw C21811u.m252a(this.f67539b, "Multipart method must contain at least one @Part.", new Object[0]);
                }
            } else {
                throw C21811u.m252a(this.f67539b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }

        /* renamed from: a */
        private void m301a(Annotation annotation) {
            if (annotation instanceof AbstractC21728b) {
                m302a("DELETE", ((AbstractC21728b) annotation).m403a(), false);
            } else if (annotation instanceof AbstractC21732f) {
                m302a("GET", ((AbstractC21732f) annotation).m395a(), false);
            } else if (annotation instanceof AbstractC21733g) {
                m302a("HEAD", ((AbstractC21733g) annotation).m393a(), false);
            } else if (annotation instanceof AbstractC21740n) {
                m302a(C3132g.C3133a.f9394a, ((AbstractC21740n) annotation).m386a(), true);
            } else if (annotation instanceof AbstractC21741o) {
                m302a("POST", ((AbstractC21741o) annotation).m385a(), true);
            } else if (annotation instanceof AbstractC21742p) {
                m302a("PUT", ((AbstractC21742p) annotation).m384a(), true);
            } else if (annotation instanceof AbstractC21739m) {
                m302a("OPTIONS", ((AbstractC21739m) annotation).m387a(), false);
            } else if (annotation instanceof AbstractC21734h) {
                AbstractC21734h hVar = (AbstractC21734h) annotation;
                m302a(hVar.m392a(), hVar.m391b(), hVar.m390c());
            } else if (annotation instanceof AbstractC21737k) {
                String[] a = ((AbstractC21737k) annotation).m388a();
                if (a.length != 0) {
                    this.f67556s = m300a(a);
                    return;
                }
                throw C21811u.m252a(this.f67539b, "@Headers annotation is empty.", new Object[0]);
            } else if (annotation instanceof AbstractC21738l) {
                if (!this.f67553p) {
                    this.f67554q = true;
                    return;
                }
                throw C21811u.m252a(this.f67539b, "Only one encoding annotation is allowed.", new Object[0]);
            } else if (!(annotation instanceof AbstractC21731e)) {
            } else {
                if (!this.f67554q) {
                    this.f67553p = true;
                    return;
                }
                throw C21811u.m252a(this.f67539b, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        /* renamed from: a */
        private void m302a(String str, String str2, boolean z) {
            String str3 = this.f67551n;
            if (str3 == null) {
                this.f67551n = str;
                this.f67552o = z;
                if (!str2.isEmpty()) {
                    int indexOf = str2.indexOf(63);
                    if (indexOf != -1 && indexOf < str2.length() - 1) {
                        String substring = str2.substring(indexOf + 1);
                        if (f67536x.matcher(substring).find()) {
                            throw C21811u.m252a(this.f67539b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                        }
                    }
                    this.f67555r = str2;
                    this.f67558u = m303a(str2);
                    return;
                }
                return;
            }
            throw C21811u.m252a(this.f67539b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        /* renamed from: a */
        private C20154u m300a(String[] strArr) {
            C20154u.C20155a aVar = new C20154u.C20155a();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw C21811u.m252a(this.f67539b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f67557t = C20160x.m7625a(trim);
                    } catch (IllegalArgumentException e) {
                        throw C21811u.m250a(this.f67539b, e, "Malformed content type: %s", trim);
                    }
                } else {
                    aVar.m7733a(substring, trim);
                }
            }
            return aVar.m7735a();
        }

        /* renamed from: a */
        private AbstractC21782n<?> m306a(int i, Type type, @Nullable Annotation[] annotationArr) {
            AbstractC21782n<?> nVar = null;
            if (annotationArr != null) {
                AbstractC21782n<?> nVar2 = null;
                for (Annotation annotation : annotationArr) {
                    AbstractC21782n<?> a = m305a(i, type, annotationArr, annotation);
                    if (a != null) {
                        if (nVar2 == null) {
                            nVar2 = a;
                        } else {
                            throw C21811u.m253a(this.f67539b, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
                nVar = nVar2;
            }
            if (nVar != null) {
                return nVar;
            }
            throw C21811u.m253a(this.f67539b, i, "No Retrofit annotation found.", new Object[0]);
        }

        @Nullable
        /* renamed from: a */
        private AbstractC21782n<?> m305a(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof AbstractC21750x) {
                m307a(i, type);
                if (this.f67550m) {
                    throw C21811u.m253a(this.f67539b, i, "Multiple @Url method annotations found.", new Object[0]);
                } else if (this.f67546i) {
                    throw C21811u.m253a(this.f67539b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f67547j) {
                    throw C21811u.m253a(this.f67539b, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                } else if (this.f67548k) {
                    throw C21811u.m253a(this.f67539b, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f67549l) {
                    throw C21811u.m253a(this.f67539b, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f67555r == null) {
                    this.f67550m = true;
                    if (type == C20156v.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                        return new AbstractC21782n.C21797m();
                    }
                    throw C21811u.m253a(this.f67539b, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                } else {
                    throw C21811u.m253a(this.f67539b, i, "@Url cannot be used with @%s URL", this.f67551n);
                }
            } else if (annotation instanceof AbstractC21745s) {
                m307a(i, type);
                if (this.f67547j) {
                    throw C21811u.m253a(this.f67539b, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                } else if (this.f67548k) {
                    throw C21811u.m253a(this.f67539b, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.f67549l) {
                    throw C21811u.m253a(this.f67539b, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.f67550m) {
                    throw C21811u.m253a(this.f67539b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.f67555r != null) {
                    this.f67546i = true;
                    AbstractC21745s sVar = (AbstractC21745s) annotation;
                    String a = sVar.m380a();
                    m308a(i, a);
                    return new AbstractC21782n.C21792h(a, this.f67538a.m274c(type, annotationArr), sVar.m379b());
                } else {
                    throw C21811u.m253a(this.f67539b, i, "@Path can only be used with relative url on @%s", this.f67551n);
                }
            } else if (annotation instanceof AbstractC21746t) {
                m307a(i, type);
                AbstractC21746t tVar = (AbstractC21746t) annotation;
                String a2 = tVar.m378a();
                boolean b = tVar.m377b();
                Class<?> a3 = C21811u.m249a(type);
                this.f67547j = true;
                if (Iterable.class.isAssignableFrom(a3)) {
                    if (type instanceof ParameterizedType) {
                        return new AbstractC21782n.C21793i(a2, this.f67538a.m274c(C21811u.m257a(0, (ParameterizedType) type), annotationArr), b).m340a();
                    }
                    Method method = this.f67539b;
                    throw C21811u.m253a(method, i, a3.getSimpleName() + " must include generic type (e.g., " + a3.getSimpleName() + "<String>)", new Object[0]);
                } else if (a3.isArray()) {
                    return new AbstractC21782n.C21793i(a2, this.f67538a.m274c(m304a(a3.getComponentType()), annotationArr), b).m339b();
                } else {
                    return new AbstractC21782n.C21793i(a2, this.f67538a.m274c(type, annotationArr), b);
                }
            } else if (annotation instanceof AbstractC21748v) {
                m307a(i, type);
                boolean a4 = ((AbstractC21748v) annotation).m375a();
                Class<?> a5 = C21811u.m249a(type);
                this.f67548k = true;
                if (Iterable.class.isAssignableFrom(a5)) {
                    if (type instanceof ParameterizedType) {
                        return new AbstractC21782n.C21795k(this.f67538a.m274c(C21811u.m257a(0, (ParameterizedType) type), annotationArr), a4).m340a();
                    }
                    Method method2 = this.f67539b;
                    throw C21811u.m253a(method2, i, a5.getSimpleName() + " must include generic type (e.g., " + a5.getSimpleName() + "<String>)", new Object[0]);
                } else if (a5.isArray()) {
                    return new AbstractC21782n.C21795k(this.f67538a.m274c(m304a(a5.getComponentType()), annotationArr), a4).m339b();
                } else {
                    return new AbstractC21782n.C21795k(this.f67538a.m274c(type, annotationArr), a4);
                }
            } else if (annotation instanceof AbstractC21747u) {
                m307a(i, type);
                Class<?> a6 = C21811u.m249a(type);
                this.f67549l = true;
                if (Map.class.isAssignableFrom(a6)) {
                    Type b2 = C21811u.m239b(type, a6, Map.class);
                    if (b2 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) b2;
                        Type a7 = C21811u.m257a(0, parameterizedType);
                        if (String.class == a7) {
                            return new AbstractC21782n.C21794j(this.f67538a.m274c(C21811u.m257a(1, parameterizedType), annotationArr), ((AbstractC21747u) annotation).m376a());
                        }
                        Method method3 = this.f67539b;
                        throw C21811u.m253a(method3, i, "@QueryMap keys must be of type String: " + a7, new Object[0]);
                    }
                    throw C21811u.m253a(this.f67539b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw C21811u.m253a(this.f67539b, i, "@QueryMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof AbstractC21735i) {
                m307a(i, type);
                String a8 = ((AbstractC21735i) annotation).m389a();
                Class<?> a9 = C21811u.m249a(type);
                if (Iterable.class.isAssignableFrom(a9)) {
                    if (type instanceof ParameterizedType) {
                        return new AbstractC21782n.C21788d(a8, this.f67538a.m274c(C21811u.m257a(0, (ParameterizedType) type), annotationArr)).m340a();
                    }
                    Method method4 = this.f67539b;
                    throw C21811u.m253a(method4, i, a9.getSimpleName() + " must include generic type (e.g., " + a9.getSimpleName() + "<String>)", new Object[0]);
                } else if (a9.isArray()) {
                    return new AbstractC21782n.C21788d(a8, this.f67538a.m274c(m304a(a9.getComponentType()), annotationArr)).m339b();
                } else {
                    return new AbstractC21782n.C21788d(a8, this.f67538a.m274c(type, annotationArr));
                }
            } else if (annotation instanceof AbstractC21736j) {
                m307a(i, type);
                Class<?> a10 = C21811u.m249a(type);
                if (Map.class.isAssignableFrom(a10)) {
                    Type b3 = C21811u.m239b(type, a10, Map.class);
                    if (b3 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) b3;
                        Type a11 = C21811u.m257a(0, parameterizedType2);
                        if (String.class == a11) {
                            return new AbstractC21782n.C21789e(this.f67538a.m274c(C21811u.m257a(1, parameterizedType2), annotationArr));
                        }
                        Method method5 = this.f67539b;
                        throw C21811u.m253a(method5, i, "@HeaderMap keys must be of type String: " + a11, new Object[0]);
                    }
                    throw C21811u.m253a(this.f67539b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw C21811u.m253a(this.f67539b, i, "@HeaderMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof AbstractC21729c) {
                m307a(i, type);
                if (this.f67553p) {
                    AbstractC21729c cVar = (AbstractC21729c) annotation;
                    String a12 = cVar.m401a();
                    boolean b4 = cVar.m399b();
                    this.f67543f = true;
                    Class<?> a13 = C21811u.m249a(type);
                    if (Iterable.class.isAssignableFrom(a13)) {
                        if (type instanceof ParameterizedType) {
                            return new AbstractC21782n.C21786b(a12, this.f67538a.m274c(C21811u.m257a(0, (ParameterizedType) type), annotationArr), b4).m340a();
                        }
                        Method method6 = this.f67539b;
                        throw C21811u.m253a(method6, i, a13.getSimpleName() + " must include generic type (e.g., " + a13.getSimpleName() + "<String>)", new Object[0]);
                    } else if (a13.isArray()) {
                        return new AbstractC21782n.C21786b(a12, this.f67538a.m274c(m304a(a13.getComponentType()), annotationArr), b4).m339b();
                    } else {
                        return new AbstractC21782n.C21786b(a12, this.f67538a.m274c(type, annotationArr), b4);
                    }
                } else {
                    throw C21811u.m253a(this.f67539b, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
            } else if (annotation instanceof AbstractC21730d) {
                m307a(i, type);
                if (this.f67553p) {
                    Class<?> a14 = C21811u.m249a(type);
                    if (Map.class.isAssignableFrom(a14)) {
                        Type b5 = C21811u.m239b(type, a14, Map.class);
                        if (b5 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) b5;
                            Type a15 = C21811u.m257a(0, parameterizedType3);
                            if (String.class == a15) {
                                AbstractC21763g c = this.f67538a.m274c(C21811u.m257a(1, parameterizedType3), annotationArr);
                                this.f67543f = true;
                                return new AbstractC21782n.C21787c(c, ((AbstractC21730d) annotation).m398a());
                            }
                            Method method7 = this.f67539b;
                            throw C21811u.m253a(method7, i, "@FieldMap keys must be of type String: " + a15, new Object[0]);
                        }
                        throw C21811u.m253a(this.f67539b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw C21811u.m253a(this.f67539b, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw C21811u.m253a(this.f67539b, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            } else if (annotation instanceof AbstractC21743q) {
                m307a(i, type);
                if (this.f67554q) {
                    AbstractC21743q qVar = (AbstractC21743q) annotation;
                    this.f67544g = true;
                    String a16 = qVar.m383a();
                    Class<?> a17 = C21811u.m249a(type);
                    if (!a16.isEmpty()) {
                        C20154u a18 = C20154u.m7745a(Headers.f8278b, "form-data; name=\"" + a16 + "\"", "Content-Transfer-Encoding", qVar.m382b());
                        if (Iterable.class.isAssignableFrom(a17)) {
                            if (type instanceof ParameterizedType) {
                                Type a19 = C21811u.m257a(0, (ParameterizedType) type);
                                if (!C20161y.C20163b.class.isAssignableFrom(C21811u.m249a(a19))) {
                                    return new AbstractC21782n.C21790f(a18, this.f67538a.m282a(a19, annotationArr, this.f67540c)).m340a();
                                }
                                throw C21811u.m253a(this.f67539b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                            }
                            Method method8 = this.f67539b;
                            throw C21811u.m253a(method8, i, a17.getSimpleName() + " must include generic type (e.g., " + a17.getSimpleName() + "<String>)", new Object[0]);
                        } else if (a17.isArray()) {
                            Class<?> a20 = m304a(a17.getComponentType());
                            if (!C20161y.C20163b.class.isAssignableFrom(a20)) {
                                return new AbstractC21782n.C21790f(a18, this.f67538a.m282a(a20, annotationArr, this.f67540c)).m339b();
                            }
                            throw C21811u.m253a(this.f67539b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        } else if (!C20161y.C20163b.class.isAssignableFrom(a17)) {
                            return new AbstractC21782n.C21790f(a18, this.f67538a.m282a(type, annotationArr, this.f67540c));
                        } else {
                            throw C21811u.m253a(this.f67539b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                    } else if (Iterable.class.isAssignableFrom(a17)) {
                        if (!(type instanceof ParameterizedType)) {
                            Method method9 = this.f67539b;
                            throw C21811u.m253a(method9, i, a17.getSimpleName() + " must include generic type (e.g., " + a17.getSimpleName() + "<String>)", new Object[0]);
                        } else if (C20161y.C20163b.class.isAssignableFrom(C21811u.m249a(C21811u.m257a(0, (ParameterizedType) type)))) {
                            return AbstractC21782n.C21796l.f67507a.m340a();
                        } else {
                            throw C21811u.m253a(this.f67539b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                    } else if (a17.isArray()) {
                        if (C20161y.C20163b.class.isAssignableFrom(a17.getComponentType())) {
                            return AbstractC21782n.C21796l.f67507a.m339b();
                        }
                        throw C21811u.m253a(this.f67539b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    } else if (C20161y.C20163b.class.isAssignableFrom(a17)) {
                        return AbstractC21782n.C21796l.f67507a;
                    } else {
                        throw C21811u.m253a(this.f67539b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                } else {
                    throw C21811u.m253a(this.f67539b, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
            } else if (annotation instanceof AbstractC21744r) {
                m307a(i, type);
                if (this.f67554q) {
                    this.f67544g = true;
                    Class<?> a21 = C21811u.m249a(type);
                    if (Map.class.isAssignableFrom(a21)) {
                        Type b6 = C21811u.m239b(type, a21, Map.class);
                        if (b6 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) b6;
                            Type a22 = C21811u.m257a(0, parameterizedType4);
                            if (String.class == a22) {
                                Type a23 = C21811u.m257a(1, parameterizedType4);
                                if (!C20161y.C20163b.class.isAssignableFrom(C21811u.m249a(a23))) {
                                    return new AbstractC21782n.C21791g(this.f67538a.m282a(a23, annotationArr, this.f67540c), ((AbstractC21744r) annotation).m381a());
                                }
                                throw C21811u.m253a(this.f67539b, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            Method method10 = this.f67539b;
                            throw C21811u.m253a(method10, i, "@PartMap keys must be of type String: " + a22, new Object[0]);
                        }
                        throw C21811u.m253a(this.f67539b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw C21811u.m253a(this.f67539b, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw C21811u.m253a(this.f67539b, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            } else if (!(annotation instanceof AbstractC21727a)) {
                return null;
            } else {
                m307a(i, type);
                if (this.f67553p || this.f67554q) {
                    throw C21811u.m253a(this.f67539b, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                } else if (!this.f67545h) {
                    try {
                        AbstractC21763g a24 = this.f67538a.m282a(type, annotationArr, this.f67540c);
                        this.f67545h = true;
                        return new AbstractC21782n.C21785a(a24);
                    } catch (RuntimeException e) {
                        throw C21811u.m251a(this.f67539b, e, i, "Unable to create @Body converter for %s", type);
                    }
                } else {
                    throw C21811u.m253a(this.f67539b, i, "Multiple @Body method annotations found.", new Object[0]);
                }
            }
        }

        /* renamed from: a */
        private void m307a(int i, Type type) {
            if (C21811u.m237d(type)) {
                throw C21811u.m253a(this.f67539b, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        /* renamed from: a */
        private void m308a(int i, String str) {
            if (!f67537y.matcher(str).matches()) {
                throw C21811u.m253a(this.f67539b, i, "@Path parameter name must match %s. Found: %s", f67536x.pattern(), str);
            } else if (!this.f67558u.contains(str)) {
                throw C21811u.m253a(this.f67539b, i, "URL \"%s\" does not contain \"{%s}\".", this.f67555r, str);
            }
        }

        /* renamed from: a */
        static Set<String> m303a(String str) {
            Matcher matcher = f67536x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* renamed from: a */
        private static Class<?> m304a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }
    }
}
