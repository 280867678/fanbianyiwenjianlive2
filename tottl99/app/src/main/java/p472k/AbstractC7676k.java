package p472k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p423f.p429u.AbstractC7165a;
import p448h.AbstractC7291e;
import p448h.AbstractC7296f0;
import p448h.C7293e0;
import p472k.C7729y;

/* renamed from: k.k */
/* loaded from: classes2.dex */
public abstract class AbstractC7676k<ResponseT, ReturnT> extends AbstractC7726v<ReturnT> {

    /* renamed from: a */
    private final C7720s f27608a;

    /* renamed from: b */
    private final AbstractC7291e.AbstractC7292a f27609b;

    /* renamed from: c */
    private final AbstractC7669h<AbstractC7296f0, ResponseT> f27610c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$a */
    /* loaded from: classes2.dex */
    public static final class C7677a<ResponseT, ReturnT> extends AbstractC7676k<ResponseT, ReturnT> {

        /* renamed from: d */
        private final AbstractC7660e<ResponseT, ReturnT> f27611d;

        C7677a(C7720s c7720s, AbstractC7291e.AbstractC7292a abstractC7292a, AbstractC7669h<AbstractC7296f0, ResponseT> abstractC7669h, AbstractC7660e<ResponseT, ReturnT> abstractC7660e) {
            super(c7720s, abstractC7292a, abstractC7669h);
            this.f27611d = abstractC7660e;
        }

        @Override // p472k.AbstractC7676k
        /* renamed from: c */
        protected ReturnT mo26304c(AbstractC7659d<ResponseT> abstractC7659d, Object[] objArr) {
            return this.f27611d.mo26289b(abstractC7659d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$b */
    /* loaded from: classes2.dex */
    public static final class C7678b<ResponseT> extends AbstractC7676k<ResponseT, Object> {

        /* renamed from: d */
        private final AbstractC7660e<ResponseT, AbstractC7659d<ResponseT>> f27612d;

        /* renamed from: e */
        private final boolean f27613e;

        C7678b(C7720s c7720s, AbstractC7291e.AbstractC7292a abstractC7292a, AbstractC7669h<AbstractC7296f0, ResponseT> abstractC7669h, AbstractC7660e<ResponseT, AbstractC7659d<ResponseT>> abstractC7660e, boolean z) {
            super(c7720s, abstractC7292a, abstractC7669h);
            this.f27612d = abstractC7660e;
            this.f27613e = z;
        }

        @Override // p472k.AbstractC7676k
        /* renamed from: c */
        protected Object mo26304c(AbstractC7659d<ResponseT> abstractC7659d, Object[] objArr) {
            AbstractC7659d<ResponseT> mo26289b = this.f27612d.mo26289b(abstractC7659d);
            AbstractC7165a abstractC7165a = (AbstractC7165a) objArr[objArr.length - 1];
            try {
                return this.f27613e ? C7681m.m32484b(mo26289b, abstractC7165a) : C7681m.m32483a(mo26289b, abstractC7165a);
            } catch (Exception e) {
                return C7681m.m32486d(e, abstractC7165a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$c */
    /* loaded from: classes2.dex */
    public static final class C7679c<ResponseT> extends AbstractC7676k<ResponseT, Object> {

        /* renamed from: d */
        private final AbstractC7660e<ResponseT, AbstractC7659d<ResponseT>> f27614d;

        C7679c(C7720s c7720s, AbstractC7291e.AbstractC7292a abstractC7292a, AbstractC7669h<AbstractC7296f0, ResponseT> abstractC7669h, AbstractC7660e<ResponseT, AbstractC7659d<ResponseT>> abstractC7660e) {
            super(c7720s, abstractC7292a, abstractC7669h);
            this.f27614d = abstractC7660e;
        }

        @Override // p472k.AbstractC7676k
        /* renamed from: c */
        protected Object mo26304c(AbstractC7659d<ResponseT> abstractC7659d, Object[] objArr) {
            AbstractC7659d<ResponseT> mo26289b = this.f27614d.mo26289b(abstractC7659d);
            AbstractC7165a abstractC7165a = (AbstractC7165a) objArr[objArr.length - 1];
            try {
                return C7681m.m32485c(mo26289b, abstractC7165a);
            } catch (Exception e) {
                return C7681m.m32486d(e, abstractC7165a);
            }
        }
    }

    AbstractC7676k(C7720s c7720s, AbstractC7291e.AbstractC7292a abstractC7292a, AbstractC7669h<AbstractC7296f0, ResponseT> abstractC7669h) {
        this.f27608a = c7720s;
        this.f27609b = abstractC7292a;
        this.f27610c = abstractC7669h;
    }

    /* renamed from: d */
    private static <ResponseT, ReturnT> AbstractC7660e<ResponseT, ReturnT> m32474d(C7723u c7723u, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (AbstractC7660e<ResponseT, ReturnT>) c7723u.mo26351a(type, annotationArr);
        } catch (RuntimeException e) {
            throw C7729y.m32621n(method, e, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: e */
    private static <ResponseT> AbstractC7669h<AbstractC7296f0, ResponseT> m32475e(C7723u c7723u, Method method, Type type) {
        try {
            return c7723u.mo26358h(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw C7729y.m32621n(method, e, "Unable to create converter for %s", type);
        }
    }

    /* renamed from: f */
    public static <ResponseT, ReturnT> AbstractC7676k<ResponseT, ReturnT> m32476f(C7723u c7723u, Method method, C7720s c7720s) {
        Type genericReturnType;
        boolean z;
        boolean z2 = c7720s.f27720k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type m32613f = C7729y.m32613f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (C7729y.m32615h(m32613f) != C7722t.class || !(m32613f instanceof ParameterizedType)) {
                z = false;
            } else {
                m32613f = C7729y.m32614g(0, (ParameterizedType) m32613f);
                z = true;
            }
            genericReturnType = new C7729y.C7731b(null, AbstractC7659d.class, m32613f);
            annotations = C7728x.m32607a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        AbstractC7660e m32474d = m32474d(c7723u, method, genericReturnType, annotations);
        Type mo26288a = m32474d.mo26288a();
        if (mo26288a == C7293e0.class) {
            throw C7729y.m32620m(method, "'" + C7729y.m32615h(mo26288a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (mo26288a == C7722t.class) {
            throw C7729y.m32620m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else {
            if (c7720s.f27712c.equals("HEAD") && !Void.class.equals(mo26288a)) {
                throw C7729y.m32620m(method, "HEAD method must use Void as response type.", new Object[0]);
            }
            AbstractC7669h m32475e = m32475e(c7723u, method, mo26288a);
            AbstractC7291e.AbstractC7292a abstractC7292a = c7723u.f27750b;
            return !z2 ? new C7677a(c7720s, abstractC7292a, m32475e, m32474d) : z ? new C7679c(c7720s, abstractC7292a, m32475e, m32474d) : new C7678b(c7720s, abstractC7292a, m32475e, m32474d, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p472k.AbstractC7726v
    @Nullable
    /* renamed from: a */
    public final ReturnT mo26303a(Object[] objArr) {
        return mo26304c(new C7690n(this.f27608a, objArr, this.f27609b, this.f27610c), objArr);
    }

    @Nullable
    /* renamed from: c */
    protected abstract ReturnT mo26304c(AbstractC7659d<ResponseT> abstractC7659d, Object[] objArr);
}
