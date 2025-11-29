package p475k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p426f.p432u.AbstractC7534a;
import p451h.AbstractC7661e;
import p451h.AbstractC7666f0;
import p451h.C7663e0;
import p475k.C8122y;

/* renamed from: k.k */
/* loaded from: classes2.dex */
public abstract class AbstractC8069k<ResponseT, ReturnT> extends AbstractC8119v<ReturnT> {

    /* renamed from: a */
    private final C8113s f31329a;

    /* renamed from: b */
    private final AbstractC7661e.AbstractC7662a f31330b;

    /* renamed from: c */
    private final AbstractC8062h<AbstractC7666f0, ResponseT> f31331c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$a */
    /* loaded from: classes2.dex */
    public static final class C8070a<ResponseT, ReturnT> extends AbstractC8069k<ResponseT, ReturnT> {

        /* renamed from: d */
        private final AbstractC8053e<ResponseT, ReturnT> f31332d;

        C8070a(C8113s c8113s, AbstractC7661e.AbstractC7662a abstractC7662a, AbstractC8062h<AbstractC7666f0, ResponseT> abstractC8062h, AbstractC8053e<ResponseT, ReturnT> abstractC8053e) {
            super(c8113s, abstractC7662a, abstractC8062h);
            this.f31332d = abstractC8053e;
        }

        @Override // p475k.AbstractC8069k
        /* renamed from: c */
        protected ReturnT mo376c(AbstractC8052d<ResponseT> abstractC8052d, Object[] objArr) {
            return this.f31332d.mo243b(abstractC8052d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$b */
    /* loaded from: classes2.dex */
    public static final class C8071b<ResponseT> extends AbstractC8069k<ResponseT, Object> {

        /* renamed from: d */
        private final AbstractC8053e<ResponseT, AbstractC8052d<ResponseT>> f31333d;

        /* renamed from: e */
        private final boolean f31334e;

        C8071b(C8113s c8113s, AbstractC7661e.AbstractC7662a abstractC7662a, AbstractC8062h<AbstractC7666f0, ResponseT> abstractC8062h, AbstractC8053e<ResponseT, AbstractC8052d<ResponseT>> abstractC8053e, boolean z) {
            super(c8113s, abstractC7662a, abstractC8062h);
            this.f31333d = abstractC8053e;
            this.f31334e = z;
        }

        @Override // p475k.AbstractC8069k
        /* renamed from: c */
        protected Object mo376c(AbstractC8052d<ResponseT> abstractC8052d, Object[] objArr) {
            AbstractC8052d<ResponseT> mo243b = this.f31333d.mo243b(abstractC8052d);
            AbstractC7534a abstractC7534a = (AbstractC7534a) objArr[objArr.length - 1];
            try {
                return this.f31334e ? C8074m.m373b(mo243b, abstractC7534a) : C8074m.m374a(mo243b, abstractC7534a);
            } catch (Exception e) {
                return C8074m.m371d(e, abstractC7534a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$c */
    /* loaded from: classes2.dex */
    public static final class C8072c<ResponseT> extends AbstractC8069k<ResponseT, Object> {

        /* renamed from: d */
        private final AbstractC8053e<ResponseT, AbstractC8052d<ResponseT>> f31335d;

        C8072c(C8113s c8113s, AbstractC7661e.AbstractC7662a abstractC7662a, AbstractC8062h<AbstractC7666f0, ResponseT> abstractC8062h, AbstractC8053e<ResponseT, AbstractC8052d<ResponseT>> abstractC8053e) {
            super(c8113s, abstractC7662a, abstractC8062h);
            this.f31335d = abstractC8053e;
        }

        @Override // p475k.AbstractC8069k
        /* renamed from: c */
        protected Object mo376c(AbstractC8052d<ResponseT> abstractC8052d, Object[] objArr) {
            AbstractC8052d<ResponseT> mo243b = this.f31335d.mo243b(abstractC8052d);
            AbstractC7534a abstractC7534a = (AbstractC7534a) objArr[objArr.length - 1];
            try {
                return C8074m.m372c(mo243b, abstractC7534a);
            } catch (Exception e) {
                return C8074m.m371d(e, abstractC7534a);
            }
        }
    }

    AbstractC8069k(C8113s c8113s, AbstractC7661e.AbstractC7662a abstractC7662a, AbstractC8062h<AbstractC7666f0, ResponseT> abstractC8062h) {
        this.f31329a = c8113s;
        this.f31330b = abstractC7662a;
        this.f31331c = abstractC8062h;
    }

    /* renamed from: d */
    private static <ResponseT, ReturnT> AbstractC8053e<ResponseT, ReturnT> m379d(C8116u c8116u, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (AbstractC8053e<ResponseT, ReturnT>) c8116u.m296a(type, annotationArr);
        } catch (RuntimeException e) {
            throw C8122y.m263n(method, e, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: e */
    private static <ResponseT> AbstractC8062h<AbstractC7666f0, ResponseT> m378e(C8116u c8116u, Method method, Type type) {
        try {
            return c8116u.m289h(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw C8122y.m263n(method, e, "Unable to create converter for %s", type);
        }
    }

    /* renamed from: f */
    public static <ResponseT, ReturnT> AbstractC8069k<ResponseT, ReturnT> m377f(C8116u c8116u, Method method, C8113s c8113s) {
        Type genericReturnType;
        boolean z;
        boolean z2 = c8113s.f31441k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type m271f = C8122y.m271f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (C8122y.m269h(m271f) != C8115t.class || !(m271f instanceof ParameterizedType)) {
                z = false;
            } else {
                m271f = C8122y.m270g(0, (ParameterizedType) m271f);
                z = true;
            }
            genericReturnType = new C8122y.C8124b(null, AbstractC8052d.class, m271f);
            annotations = C8121x.m277a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        AbstractC8053e m379d = m379d(c8116u, method, genericReturnType, annotations);
        Type mo244a = m379d.mo244a();
        if (mo244a == C7663e0.class) {
            throw C8122y.m264m(method, "'" + C8122y.m269h(mo244a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (mo244a == C8115t.class) {
            throw C8122y.m264m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else {
            if (c8113s.f31433c.equals("HEAD") && !Void.class.equals(mo244a)) {
                throw C8122y.m264m(method, "HEAD method must use Void as response type.", new Object[0]);
            }
            AbstractC8062h m378e = m378e(c8116u, method, mo244a);
            AbstractC7661e.AbstractC7662a abstractC7662a = c8116u.f31471b;
            return !z2 ? new C8070a(c8113s, abstractC7662a, m378e, m379d) : z ? new C8072c(c8113s, abstractC7662a, m378e, m379d) : new C8071b(c8113s, abstractC7662a, m378e, m379d, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p475k.AbstractC8119v
    @Nullable
    /* renamed from: a */
    public final ReturnT mo279a(Object[] objArr) {
        return mo376c(new C8083n(this.f31329a, objArr, this.f31330b, this.f31331c), objArr);
    }

    @Nullable
    /* renamed from: c */
    protected abstract ReturnT mo376c(AbstractC8052d<ResponseT> abstractC8052d, Object[] objArr);
}
