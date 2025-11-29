package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import tencent.p332jt.C2805v;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.MediaType;

/* renamed from: tencent.bu.z */
/* loaded from: classes.dex */
public final class RequestFactory {

    /* renamed from: a */
    public final Method f6369a;

    /* renamed from: b */
    public final HttpUrl f6370b;

    /* renamed from: c */
    public final String f6371c;
    @Nullable

    /* renamed from: d */
    public final String f6372d;
    @Nullable

    /* renamed from: e */
    public final C2805v f6373e;
    @Nullable

    /* renamed from: f */
    public final MediaType f6374f;

    /* renamed from: g */
    public final boolean f6375g;

    /* renamed from: h */
    public final boolean f6376h;

    /* renamed from: i */
    public final boolean f6377i;

    /* renamed from: j */
    public final AbstractC1201w<?>[] f6378j;

    /* renamed from: k */
    public final boolean f6379k;

    /* compiled from: RequestFactory.java */
    /* renamed from: tencent.bu.z$a */
    /* loaded from: classes.dex */
    public static final class C1221a {

        /* renamed from: x */
        public static final Pattern f6380x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y */
        public static final Pattern f6381y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: a */
        public final Retrofit f6382a;

        /* renamed from: b */
        public final Method f6383b;

        /* renamed from: c */
        public final Annotation[] f6384c;

        /* renamed from: d */
        public final Annotation[][] f6385d;

        /* renamed from: e */
        public final Type[] f6386e;

        /* renamed from: f */
        public boolean f6387f;

        /* renamed from: g */
        public boolean f6388g;

        /* renamed from: h */
        public boolean f6389h;

        /* renamed from: i */
        public boolean f6390i;

        /* renamed from: j */
        public boolean f6391j;

        /* renamed from: k */
        public boolean f6392k;

        /* renamed from: l */
        public boolean f6393l;

        /* renamed from: m */
        public boolean f6394m;
        @Nullable

        /* renamed from: n */
        public String f6395n;

        /* renamed from: o */
        public boolean f6396o;

        /* renamed from: p */
        public boolean f6397p;

        /* renamed from: q */
        public boolean f6398q;
        @Nullable

        /* renamed from: r */
        public String f6399r;
        @Nullable

        /* renamed from: s */
        public C2805v f6400s;
        @Nullable

        /* renamed from: t */
        public MediaType f6401t;
        @Nullable

        /* renamed from: u */
        public Set<String> f6402u;
        @Nullable

        /* renamed from: v */
        public AbstractC1201w<?>[] f6403v;

        /* renamed from: w */
        public boolean f6404w;

        public C1221a(Retrofit b0Var, Method method) {
            this.f6382a = b0Var;
            this.f6383b = method;
            this.f6384c = method.getAnnotations();
            this.f6386e = method.getGenericParameterTypes();
            this.f6385d = method.getParameterAnnotations();
        }

        /* renamed from: a */
        public static Class<?> m9566a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        /* renamed from: b */
        public final void m9565b(String str, String str2, boolean z) {
            String str3 = this.f6395n;
            if (str3 == null) {
                this.f6395n = str;
                this.f6396o = z;
                if (!str2.isEmpty()) {
                    int indexOf = str2.indexOf(63);
                    if (indexOf != -1 && indexOf < str2.length() - 1) {
                        String substring = str2.substring(indexOf + 1);
                        if (f6380x.matcher(substring).find()) {
                            throw Utils.m9592j(this.f6383b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                        }
                    }
                    this.f6399r = str2;
                    Matcher matcher = f6380x.matcher(str2);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    while (matcher.find()) {
                        linkedHashSet.add(matcher.group(1));
                    }
                    this.f6402u = linkedHashSet;
                    return;
                }
                return;
            }
            throw Utils.m9592j(this.f6383b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        /* renamed from: c */
        public final void m9564c(int i, Type type) {
            if (Utils.m9594h(type)) {
                throw Utils.m9590l(this.f6383b, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public RequestFactory(C1221a aVar) {
        this.f6369a = aVar.f6383b;
        this.f6370b = aVar.f6382a.f6245c;
        this.f6371c = aVar.f6395n;
        this.f6372d = aVar.f6399r;
        this.f6373e = aVar.f6400s;
        this.f6374f = aVar.f6401t;
        this.f6375g = aVar.f6396o;
        this.f6376h = aVar.f6397p;
        this.f6377i = aVar.f6398q;
        this.f6378j = aVar.f6403v;
        this.f6379k = aVar.f6404w;
    }
}
