package p469k;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p421f.p427u.AbstractC7192a;
import p446h.AbstractC7318e;
import p446h.AbstractC7323f0;
import p446h.C7320e0;
import p469k.C7756y;

/* renamed from: k.k */
/* loaded from: classes2.dex */
public abstract class AbstractC7703k<ResponseT, ReturnT> extends AbstractC7753v<ReturnT> {

    /* renamed from: a */
    private final C7747s f30457a;

    /* renamed from: b */
    private final AbstractC7318e.AbstractC7319a f30458b;

    /* renamed from: c */
    private final AbstractC7696h<AbstractC7323f0, ResponseT> f30459c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$a */
    /* loaded from: classes2.dex */
    public static final class C7704a<ResponseT, ReturnT> extends AbstractC7703k<ResponseT, ReturnT> {

        /* renamed from: d */
        private final AbstractC7687e<ResponseT, ReturnT> f30460d;

        C7704a(C7747s c7747s, AbstractC7318e.AbstractC7319a abstractC7319a, AbstractC7696h<AbstractC7323f0, ResponseT> abstractC7696h, AbstractC7687e<ResponseT, ReturnT> abstractC7687e) {
            super(c7747s, abstractC7319a, abstractC7696h);
            this.f30460d = abstractC7687e;
        }

        @Override // p469k.AbstractC7703k
        /* renamed from: c */
        protected ReturnT mo344c(AbstractC7686d<ResponseT> abstractC7686d, Object[] objArr) {
            return this.f30460d.mo211b(abstractC7686d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$b */
    /* loaded from: classes2.dex */
    public static final class C7705b<ResponseT> extends AbstractC7703k<ResponseT, Object> {

        /* renamed from: d */
        private final AbstractC7687e<ResponseT, AbstractC7686d<ResponseT>> f30461d;

        /* renamed from: e */
        private final boolean f30462e;

        C7705b(C7747s c7747s, AbstractC7318e.AbstractC7319a abstractC7319a, AbstractC7696h<AbstractC7323f0, ResponseT> abstractC7696h, AbstractC7687e<ResponseT, AbstractC7686d<ResponseT>> abstractC7687e, boolean z) {
            super(c7747s, abstractC7319a, abstractC7696h);
            this.f30461d = abstractC7687e;
            this.f30462e = z;
        }

        @Override // p469k.AbstractC7703k
        /* renamed from: c */
        protected Object mo344c(AbstractC7686d<ResponseT> abstractC7686d, Object[] objArr) {
            AbstractC7686d<ResponseT> mo211b = this.f30461d.mo211b(abstractC7686d);
            AbstractC7192a abstractC7192a = (AbstractC7192a) objArr[objArr.length - 1];
            try {
                return this.f30462e ? C7708m.m341b(mo211b, abstractC7192a) : C7708m.m342a(mo211b, abstractC7192a);
            } catch (Exception e) {
                return C7708m.m339d(e, abstractC7192a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.k$c */
    /* loaded from: classes2.dex */
    public static final class C7706c<ResponseT> extends AbstractC7703k<ResponseT, Object> {

        /* renamed from: d */
        private final AbstractC7687e<ResponseT, AbstractC7686d<ResponseT>> f30463d;

        C7706c(C7747s c7747s, AbstractC7318e.AbstractC7319a abstractC7319a, AbstractC7696h<AbstractC7323f0, ResponseT> abstractC7696h, AbstractC7687e<ResponseT, AbstractC7686d<ResponseT>> abstractC7687e) {
            super(c7747s, abstractC7319a, abstractC7696h);
            this.f30463d = abstractC7687e;
        }

        @Override // p469k.AbstractC7703k
        /* renamed from: c */
        protected Object mo344c(AbstractC7686d<ResponseT> abstractC7686d, Object[] objArr) {
            AbstractC7686d<ResponseT> mo211b = this.f30463d.mo211b(abstractC7686d);
            AbstractC7192a abstractC7192a = (AbstractC7192a) objArr[objArr.length - 1];
            try {
                return C7708m.m340c(mo211b, abstractC7192a);
            } catch (Exception e) {
                return C7708m.m339d(e, abstractC7192a);
            }
        }
    }

    AbstractC7703k(C7747s c7747s, AbstractC7318e.AbstractC7319a abstractC7319a, AbstractC7696h<AbstractC7323f0, ResponseT> abstractC7696h) {
        this.f30457a = c7747s;
        this.f30458b = abstractC7319a;
        this.f30459c = abstractC7696h;
    }

    /* renamed from: d */
    private static <ResponseT, ReturnT> AbstractC7687e<ResponseT, ReturnT> m347d(C7750u c7750u, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (AbstractC7687e<ResponseT, ReturnT>) c7750u.m264a(type, annotationArr);
        } catch (RuntimeException e) {
            throw C7756y.m231n(method, e, "Unable to create call adapter for %s", type);
        }
    }

    /* renamed from: e */
    private static <ResponseT> AbstractC7696h<AbstractC7323f0, ResponseT> m346e(C7750u c7750u, Method method, Type type) {
        try {
            return c7750u.m257h(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw C7756y.m231n(method, e, "Unable to create converter for %s", type);
        }
    }

    /* renamed from: f */
    public static <ResponseT, ReturnT> AbstractC7703k<ResponseT, ReturnT> m345f(C7750u c7750u, Method method, C7747s c7747s) {
        Type genericReturnType;
        boolean z;
        boolean z2 = c7747s.f30569k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type m239f = C7756y.m239f(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (C7756y.m237h(m239f) != C7749t.class || !(m239f instanceof ParameterizedType)) {
                z = false;
            } else {
                m239f = C7756y.m238g(0, (ParameterizedType) m239f);
                z = true;
            }
            genericReturnType = new C7756y.C7758b(null, AbstractC7686d.class, m239f);
            annotations = C7755x.m245a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        AbstractC7687e m347d = m347d(c7750u, method, genericReturnType, annotations);
        Type mo212a = m347d.mo212a();
        if (mo212a == C7320e0.class) {
            throw C7756y.m232m(method, "'" + C7756y.m237h(mo212a).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        } else if (mo212a == C7749t.class) {
            throw C7756y.m232m(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        } else {
            if (c7747s.f30561c.equals("HEAD") && !Void.class.equals(mo212a)) {
                throw C7756y.m232m(method, "HEAD method must use Void as response type.", new Object[0]);
            }
            AbstractC7696h m346e = m346e(c7750u, method, mo212a);
            AbstractC7318e.AbstractC7319a abstractC7319a = c7750u.f30599b;
            return !z2 ? new C7704a(c7747s, abstractC7319a, m346e, m347d) : z ? new C7706c(c7747s, abstractC7319a, m346e, m347d) : new C7705b(c7747s, abstractC7319a, m346e, m347d, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p469k.AbstractC7753v
    @Nullable
    /* renamed from: a */
    public final ReturnT mo247a(Object[] objArr) {
        return mo344c(new C7717n(this.f30457a, objArr, this.f30458b, this.f30459c), objArr);
    }

    @Nullable
    /* renamed from: c */
    protected abstract ReturnT mo344c(AbstractC7686d<ResponseT> abstractC7686d, Object[] objArr);
}
