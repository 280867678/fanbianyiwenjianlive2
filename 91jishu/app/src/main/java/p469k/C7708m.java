package p469k;

import com.umeng.analytics.pro.C6475am;
import java.lang.reflect.Method;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import p421f.C7129d;
import p421f.C7136k;
import p421f.C7139l;
import p421f.C7145r;
import p421f.p427u.AbstractC7192a;
import p421f.p427u.p428d.C7200c;
import p421f.p427u.p428d.C7201d;
import p421f.p427u.p429e.p430a.AbstractC7204c;
import p421f.p427u.p429e.p430a.AbstractC7205d;
import p421f.p427u.p429e.p430a.C7207f;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: k.m */
/* loaded from: classes2.dex */
public final class C7708m {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$a */
    /* loaded from: classes2.dex */
    public static final class C7709a extends AbstractC7263m implements AbstractC7236l<Throwable, C7145r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7686d f30466b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7709a(AbstractC7686d abstractC7686d) {
            super(1);
            this.f30466b = abstractC7686d;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(Throwable th) {
            m338d(th);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m338d(Throwable th) {
            this.f30466b.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$b */
    /* loaded from: classes2.dex */
    public static final class C7710b extends AbstractC7263m implements AbstractC7236l<Throwable, C7145r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7686d f30467b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7710b(AbstractC7686d abstractC7686d) {
            super(1);
            this.f30467b = abstractC7686d;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(Throwable th) {
            m337d(th);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m337d(Throwable th) {
            this.f30467b.cancel();
        }
    }

    /* renamed from: k.m$c */
    /* loaded from: classes2.dex */
    public static final class C7711c implements AbstractC7689f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f30468a;

        C7711c(CancellableContinuation cancellableContinuation) {
            this.f30468a = cancellableContinuation;
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: a */
        public void mo223a(AbstractC7686d<T> abstractC7686d, Throwable th) {
            C7261l.m1862f(abstractC7686d, "call");
            C7261l.m1862f(th, C6475am.f26140aH);
            C7136k.C7137a c7137a = C7136k.f29134a;
            this.f30468a.mo1912a(C7136k.m2076a(C7139l.m2075a(th)));
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: b */
        public void mo222b(AbstractC7686d<T> abstractC7686d, C7749t<T> c7749t) {
            AbstractC7192a abstractC7192a;
            Object m2075a;
            C7261l.m1862f(abstractC7686d, "call");
            C7261l.m1862f(c7749t, "response");
            if (c7749t.m267d()) {
                m2075a = c7749t.m270a();
                if (m2075a == null) {
                    Object m1664j = abstractC7686d.mo333S().m1664j(C7707l.class);
                    if (m1664j == null) {
                        C7261l.m1855m();
                    }
                    C7261l.m1866b(m1664j, "call.request().tag(Invocation::class.java)!!");
                    Method m343a = ((C7707l) m1664j).m343a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Response from ");
                    C7261l.m1866b(m343a, "method");
                    Class<?> declaringClass = m343a.getDeclaringClass();
                    C7261l.m1866b(declaringClass, "method.declaringClass");
                    sb.append(declaringClass.getName());
                    sb.append('.');
                    sb.append(m343a.getName());
                    sb.append(" was null but response body type was declared as non-null");
                    C7129d c7129d = new C7129d(sb.toString());
                    abstractC7192a = (AbstractC7192a) this.f30468a;
                    C7136k.C7137a c7137a = C7136k.f29134a;
                    m2075a = C7139l.m2075a(c7129d);
                } else {
                    abstractC7192a = (AbstractC7192a) this.f30468a;
                    C7136k.C7137a c7137a2 = C7136k.f29134a;
                }
            } else {
                abstractC7192a = this.f30468a;
                C7702j c7702j = new C7702j(c7749t);
                C7136k.C7137a c7137a3 = C7136k.f29134a;
                m2075a = C7139l.m2075a(c7702j);
            }
            abstractC7192a.mo1912a(C7136k.m2076a(m2075a));
        }
    }

    /* renamed from: k.m$d */
    /* loaded from: classes2.dex */
    public static final class C7712d implements AbstractC7689f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f30469a;

        C7712d(CancellableContinuation cancellableContinuation) {
            this.f30469a = cancellableContinuation;
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: a */
        public void mo223a(AbstractC7686d<T> abstractC7686d, Throwable th) {
            C7261l.m1862f(abstractC7686d, "call");
            C7261l.m1862f(th, C6475am.f26140aH);
            C7136k.C7137a c7137a = C7136k.f29134a;
            this.f30469a.mo1912a(C7136k.m2076a(C7139l.m2075a(th)));
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: b */
        public void mo222b(AbstractC7686d<T> abstractC7686d, C7749t<T> c7749t) {
            AbstractC7192a abstractC7192a;
            Object m2075a;
            C7261l.m1862f(abstractC7686d, "call");
            C7261l.m1862f(c7749t, "response");
            if (c7749t.m267d()) {
                abstractC7192a = (AbstractC7192a) this.f30469a;
                m2075a = c7749t.m270a();
                C7136k.C7137a c7137a = C7136k.f29134a;
            } else {
                abstractC7192a = this.f30469a;
                C7702j c7702j = new C7702j(c7749t);
                C7136k.C7137a c7137a2 = C7136k.f29134a;
                m2075a = C7139l.m2075a(c7702j);
            }
            abstractC7192a.mo1912a(C7136k.m2076a(m2075a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$e */
    /* loaded from: classes2.dex */
    public static final class C7713e extends AbstractC7263m implements AbstractC7236l<Throwable, C7145r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7686d f30470b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7713e(AbstractC7686d abstractC7686d) {
            super(1);
            this.f30470b = abstractC7686d;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(Throwable th) {
            m335d(th);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m335d(Throwable th) {
            this.f30470b.cancel();
        }
    }

    /* renamed from: k.m$f */
    /* loaded from: classes2.dex */
    public static final class C7714f implements AbstractC7689f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f30471a;

        C7714f(CancellableContinuation cancellableContinuation) {
            this.f30471a = cancellableContinuation;
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: a */
        public void mo223a(AbstractC7686d<T> abstractC7686d, Throwable th) {
            C7261l.m1862f(abstractC7686d, "call");
            C7261l.m1862f(th, C6475am.f26140aH);
            C7136k.C7137a c7137a = C7136k.f29134a;
            this.f30471a.mo1912a(C7136k.m2076a(C7139l.m2075a(th)));
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: b */
        public void mo222b(AbstractC7686d<T> abstractC7686d, C7749t<T> c7749t) {
            C7261l.m1862f(abstractC7686d, "call");
            C7261l.m1862f(c7749t, "response");
            C7136k.C7137a c7137a = C7136k.f29134a;
            this.f30471a.mo1912a(C7136k.m2076a(c7749t));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$g */
    /* loaded from: classes2.dex */
    public static final class RunnableC7715g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC7192a f30472a;

        /* renamed from: b */
        final /* synthetic */ Exception f30473b;

        RunnableC7715g(AbstractC7192a abstractC7192a, Exception exc) {
            this.f30472a = abstractC7192a;
            this.f30473b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC7192a m1915a;
            m1915a = C7200c.m1915a(this.f30472a);
            Exception exc = this.f30473b;
            C7136k.C7137a c7137a = C7136k.f29134a;
            m1915a.mo1912a(C7136k.m2076a(C7139l.m2075a(exc)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC7205d(m1908c = "retrofit2.KotlinExtensions", m1907f = "KotlinExtensions.kt", m1906l = {113}, m1905m = "suspendAndThrow")
    /* renamed from: k.m$h */
    /* loaded from: classes2.dex */
    public static final class C7716h extends AbstractC7204c {

        /* renamed from: d */
        /* synthetic */ Object f30474d;

        /* renamed from: e */
        int f30475e;

        /* renamed from: f */
        Object f30476f;

        C7716h(AbstractC7192a abstractC7192a) {
            super(abstractC7192a);
        }

        @Override // p421f.p427u.p429e.p430a.AbstractC7202a
        /* renamed from: c */
        public final Object mo334c(Object obj) {
            this.f30474d = obj;
            this.f30475e |= Integer.MIN_VALUE;
            return C7708m.m339d(null, this);
        }
    }

    /* renamed from: a */
    public static final <T> Object m342a(AbstractC7686d<T> abstractC7686d, AbstractC7192a<? super T> abstractC7192a) {
        AbstractC7192a m1915a;
        Object m1914b;
        m1915a = C7200c.m1915a(abstractC7192a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m1915a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C7709a(abstractC7686d));
        abstractC7686d.mo325l(new C7711c(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m1914b = C7201d.m1914b();
        if (result == m1914b) {
            C7207f.m1898b(abstractC7192a);
        }
        return result;
    }

    /* renamed from: b */
    public static final <T> Object m341b(AbstractC7686d<T> abstractC7686d, AbstractC7192a<? super T> abstractC7192a) {
        AbstractC7192a m1915a;
        Object m1914b;
        m1915a = C7200c.m1915a(abstractC7192a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m1915a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C7710b(abstractC7686d));
        abstractC7686d.mo325l(new C7712d(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m1914b = C7201d.m1914b();
        if (result == m1914b) {
            C7207f.m1898b(abstractC7192a);
        }
        return result;
    }

    /* renamed from: c */
    public static final <T> Object m340c(AbstractC7686d<T> abstractC7686d, AbstractC7192a<? super C7749t<T>> abstractC7192a) {
        AbstractC7192a m1915a;
        Object m1914b;
        m1915a = C7200c.m1915a(abstractC7192a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m1915a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C7713e(abstractC7686d));
        abstractC7686d.mo325l(new C7714f(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m1914b = C7201d.m1914b();
        if (result == m1914b) {
            C7207f.m1898b(abstractC7192a);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m339d(Exception exc, AbstractC7192a<?> abstractC7192a) {
        C7716h c7716h;
        Object m1914b;
        int i;
        Object m1914b2;
        Object m1914b3;
        if (abstractC7192a instanceof C7716h) {
            c7716h = (C7716h) abstractC7192a;
            int i2 = c7716h.f30475e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7716h.f30475e = i2 - Integer.MIN_VALUE;
                Object obj = c7716h.f30474d;
                m1914b = C7201d.m1914b();
                i = c7716h.f30475e;
                if (i != 0) {
                    C7139l.m2074b(obj);
                    c7716h.f30476f = exc;
                    c7716h.f30475e = 1;
                    Dispatchers.getDefault().dispatch(c7716h.mo1910e(), new RunnableC7715g(c7716h, exc));
                    m1914b2 = C7201d.m1914b();
                    m1914b3 = C7201d.m1914b();
                    if (m1914b2 == m1914b3) {
                        C7207f.m1898b(c7716h);
                    }
                    if (m1914b2 == m1914b) {
                        return m1914b;
                    }
                } else if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    Exception exc2 = (Exception) c7716h.f30476f;
                    C7139l.m2074b(obj);
                }
                return C7145r.f29143a;
            }
        }
        c7716h = new C7716h(abstractC7192a);
        Object obj2 = c7716h.f30474d;
        m1914b = C7201d.m1914b();
        i = c7716h.f30475e;
        if (i != 0) {
        }
        return C7145r.f29143a;
    }
}
