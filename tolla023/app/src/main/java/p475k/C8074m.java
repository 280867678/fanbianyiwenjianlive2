package p475k;

import com.umeng.analytics.pro.C6817am;
import java.lang.reflect.Method;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import p426f.C7471d;
import p426f.C7478k;
import p426f.C7481l;
import p426f.C7487r;
import p426f.p432u.AbstractC7534a;
import p426f.p432u.p433d.C7542c;
import p426f.p432u.p433d.C7543d;
import p426f.p432u.p434e.p435a.AbstractC7546c;
import p426f.p432u.p434e.p435a.AbstractC7547d;
import p426f.p432u.p434e.p435a.C7549f;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: k.m */
/* loaded from: classes2.dex */
public final class C8074m {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$a */
    /* loaded from: classes2.dex */
    public static final class C8075a extends AbstractC7605m implements AbstractC7578l<Throwable, C7487r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC8052d f31338b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C8075a(AbstractC8052d abstractC8052d) {
            super(1);
            this.f31338b = abstractC8052d;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(Throwable th) {
            m370d(th);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m370d(Throwable th) {
            this.f31338b.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$b */
    /* loaded from: classes2.dex */
    public static final class C8076b extends AbstractC7605m implements AbstractC7578l<Throwable, C7487r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC8052d f31339b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C8076b(AbstractC8052d abstractC8052d) {
            super(1);
            this.f31339b = abstractC8052d;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(Throwable th) {
            m369d(th);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m369d(Throwable th) {
            this.f31339b.cancel();
        }
    }

    /* renamed from: k.m$c */
    /* loaded from: classes2.dex */
    public static final class C8077c implements AbstractC8055f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f31340a;

        C8077c(CancellableContinuation cancellableContinuation) {
            this.f31340a = cancellableContinuation;
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: a */
        public void mo255a(AbstractC8052d<T> abstractC8052d, Throwable th) {
            C7603l.m1979f(abstractC8052d, "call");
            C7603l.m1979f(th, C6817am.f26898aH);
            C7478k.C7479a c7479a = C7478k.f29892a;
            this.f31340a.mo2029a(C7478k.m2200a(C7481l.m2199a(th)));
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: b */
        public void mo254b(AbstractC8052d<T> abstractC8052d, C8115t<T> c8115t) {
            AbstractC7534a abstractC7534a;
            Object m2199a;
            C7603l.m1979f(abstractC8052d, "call");
            C7603l.m1979f(c8115t, "response");
            if (c8115t.m299d()) {
                m2199a = c8115t.m302a();
                if (m2199a == null) {
                    Object m1778j = abstractC8052d.mo365S().m1778j(C8073l.class);
                    if (m1778j == null) {
                        C7603l.m1972m();
                    }
                    C7603l.m1983b(m1778j, "call.request().tag(Invocation::class.java)!!");
                    Method m375a = ((C8073l) m1778j).m375a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Response from ");
                    C7603l.m1983b(m375a, "method");
                    Class<?> declaringClass = m375a.getDeclaringClass();
                    C7603l.m1983b(declaringClass, "method.declaringClass");
                    sb.append(declaringClass.getName());
                    sb.append('.');
                    sb.append(m375a.getName());
                    sb.append(" was null but response body type was declared as non-null");
                    C7471d c7471d = new C7471d(sb.toString());
                    abstractC7534a = (AbstractC7534a) this.f31340a;
                    C7478k.C7479a c7479a = C7478k.f29892a;
                    m2199a = C7481l.m2199a(c7471d);
                } else {
                    abstractC7534a = (AbstractC7534a) this.f31340a;
                    C7478k.C7479a c7479a2 = C7478k.f29892a;
                }
            } else {
                abstractC7534a = this.f31340a;
                C8068j c8068j = new C8068j(c8115t);
                C7478k.C7479a c7479a3 = C7478k.f29892a;
                m2199a = C7481l.m2199a(c8068j);
            }
            abstractC7534a.mo2029a(C7478k.m2200a(m2199a));
        }
    }

    /* renamed from: k.m$d */
    /* loaded from: classes2.dex */
    public static final class C8078d implements AbstractC8055f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f31341a;

        C8078d(CancellableContinuation cancellableContinuation) {
            this.f31341a = cancellableContinuation;
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: a */
        public void mo255a(AbstractC8052d<T> abstractC8052d, Throwable th) {
            C7603l.m1979f(abstractC8052d, "call");
            C7603l.m1979f(th, C6817am.f26898aH);
            C7478k.C7479a c7479a = C7478k.f29892a;
            this.f31341a.mo2029a(C7478k.m2200a(C7481l.m2199a(th)));
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: b */
        public void mo254b(AbstractC8052d<T> abstractC8052d, C8115t<T> c8115t) {
            AbstractC7534a abstractC7534a;
            Object m2199a;
            C7603l.m1979f(abstractC8052d, "call");
            C7603l.m1979f(c8115t, "response");
            if (c8115t.m299d()) {
                abstractC7534a = (AbstractC7534a) this.f31341a;
                m2199a = c8115t.m302a();
                C7478k.C7479a c7479a = C7478k.f29892a;
            } else {
                abstractC7534a = this.f31341a;
                C8068j c8068j = new C8068j(c8115t);
                C7478k.C7479a c7479a2 = C7478k.f29892a;
                m2199a = C7481l.m2199a(c8068j);
            }
            abstractC7534a.mo2029a(C7478k.m2200a(m2199a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$e */
    /* loaded from: classes2.dex */
    public static final class C8079e extends AbstractC7605m implements AbstractC7578l<Throwable, C7487r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC8052d f31342b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C8079e(AbstractC8052d abstractC8052d) {
            super(1);
            this.f31342b = abstractC8052d;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(Throwable th) {
            m367d(th);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m367d(Throwable th) {
            this.f31342b.cancel();
        }
    }

    /* renamed from: k.m$f */
    /* loaded from: classes2.dex */
    public static final class C8080f implements AbstractC8055f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f31343a;

        C8080f(CancellableContinuation cancellableContinuation) {
            this.f31343a = cancellableContinuation;
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: a */
        public void mo255a(AbstractC8052d<T> abstractC8052d, Throwable th) {
            C7603l.m1979f(abstractC8052d, "call");
            C7603l.m1979f(th, C6817am.f26898aH);
            C7478k.C7479a c7479a = C7478k.f29892a;
            this.f31343a.mo2029a(C7478k.m2200a(C7481l.m2199a(th)));
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: b */
        public void mo254b(AbstractC8052d<T> abstractC8052d, C8115t<T> c8115t) {
            C7603l.m1979f(abstractC8052d, "call");
            C7603l.m1979f(c8115t, "response");
            C7478k.C7479a c7479a = C7478k.f29892a;
            this.f31343a.mo2029a(C7478k.m2200a(c8115t));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$g */
    /* loaded from: classes2.dex */
    public static final class RunnableC8081g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC7534a f31344a;

        /* renamed from: b */
        final /* synthetic */ Exception f31345b;

        RunnableC8081g(AbstractC7534a abstractC7534a, Exception exc) {
            this.f31344a = abstractC7534a;
            this.f31345b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC7534a m2032a;
            m2032a = C7542c.m2032a(this.f31344a);
            Exception exc = this.f31345b;
            C7478k.C7479a c7479a = C7478k.f29892a;
            m2032a.mo2029a(C7478k.m2200a(C7481l.m2199a(exc)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC7547d(m2025c = "retrofit2.KotlinExtensions", m2024f = "KotlinExtensions.kt", m2023l = {113}, m2022m = "suspendAndThrow")
    /* renamed from: k.m$h */
    /* loaded from: classes2.dex */
    public static final class C8082h extends AbstractC7546c {

        /* renamed from: d */
        /* synthetic */ Object f31346d;

        /* renamed from: e */
        int f31347e;

        /* renamed from: f */
        Object f31348f;

        C8082h(AbstractC7534a abstractC7534a) {
            super(abstractC7534a);
        }

        @Override // p426f.p432u.p434e.p435a.AbstractC7544a
        /* renamed from: c */
        public final Object mo366c(Object obj) {
            this.f31346d = obj;
            this.f31347e |= Integer.MIN_VALUE;
            return C8074m.m371d(null, this);
        }
    }

    /* renamed from: a */
    public static final <T> Object m374a(AbstractC8052d<T> abstractC8052d, AbstractC7534a<? super T> abstractC7534a) {
        AbstractC7534a m2032a;
        Object m2031b;
        m2032a = C7542c.m2032a(abstractC7534a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m2032a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C8075a(abstractC8052d));
        abstractC8052d.mo357n(new C8077c(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m2031b = C7543d.m2031b();
        if (result == m2031b) {
            C7549f.m2015b(abstractC7534a);
        }
        return result;
    }

    /* renamed from: b */
    public static final <T> Object m373b(AbstractC8052d<T> abstractC8052d, AbstractC7534a<? super T> abstractC7534a) {
        AbstractC7534a m2032a;
        Object m2031b;
        m2032a = C7542c.m2032a(abstractC7534a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m2032a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C8076b(abstractC8052d));
        abstractC8052d.mo357n(new C8078d(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m2031b = C7543d.m2031b();
        if (result == m2031b) {
            C7549f.m2015b(abstractC7534a);
        }
        return result;
    }

    /* renamed from: c */
    public static final <T> Object m372c(AbstractC8052d<T> abstractC8052d, AbstractC7534a<? super C8115t<T>> abstractC7534a) {
        AbstractC7534a m2032a;
        Object m2031b;
        m2032a = C7542c.m2032a(abstractC7534a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m2032a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C8079e(abstractC8052d));
        abstractC8052d.mo357n(new C8080f(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m2031b = C7543d.m2031b();
        if (result == m2031b) {
            C7549f.m2015b(abstractC7534a);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m371d(Exception exc, AbstractC7534a<?> abstractC7534a) {
        C8082h c8082h;
        Object m2031b;
        int i;
        Object m2031b2;
        Object m2031b3;
        if (abstractC7534a instanceof C8082h) {
            c8082h = (C8082h) abstractC7534a;
            int i2 = c8082h.f31347e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8082h.f31347e = i2 - Integer.MIN_VALUE;
                Object obj = c8082h.f31346d;
                m2031b = C7543d.m2031b();
                i = c8082h.f31347e;
                if (i != 0) {
                    C7481l.m2198b(obj);
                    c8082h.f31348f = exc;
                    c8082h.f31347e = 1;
                    Dispatchers.getDefault().dispatch(c8082h.mo2027e(), new RunnableC8081g(c8082h, exc));
                    m2031b2 = C7543d.m2031b();
                    m2031b3 = C7543d.m2031b();
                    if (m2031b2 == m2031b3) {
                        C7549f.m2015b(c8082h);
                    }
                    if (m2031b2 == m2031b) {
                        return m2031b;
                    }
                } else if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    Exception exc2 = (Exception) c8082h.f31348f;
                    C7481l.m2198b(obj);
                }
                return C7487r.f29901a;
            }
        }
        c8082h = new C8082h(abstractC7534a);
        Object obj2 = c8082h.f31346d;
        m2031b = C7543d.m2031b();
        i = c8082h.f31347e;
        if (i != 0) {
        }
        return C7487r.f29901a;
    }
}
