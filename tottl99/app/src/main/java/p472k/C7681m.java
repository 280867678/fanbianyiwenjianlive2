package p472k;

import com.umeng.analytics.pro.C6448am;
import java.lang.reflect.Method;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import p423f.C7102d;
import p423f.C7109k;
import p423f.C7112l;
import p423f.C7118r;
import p423f.p429u.AbstractC7165a;
import p423f.p429u.p430d.C7173c;
import p423f.p429u.p430d.C7174d;
import p423f.p429u.p431e.p432a.AbstractC7177c;
import p423f.p429u.p431e.p432a.AbstractC7178d;
import p423f.p429u.p431e.p432a.C7180f;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: k.m */
/* loaded from: classes2.dex */
public final class C7681m {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$a */
    /* loaded from: classes2.dex */
    public static final class C7682a extends AbstractC7236m implements AbstractC7209l<Throwable, C7118r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7659d f27617b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7682a(AbstractC7659d abstractC7659d) {
            super(1);
            this.f27617b = abstractC7659d;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(Throwable th) {
            mo26307d(th);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo26307d(Throwable th) {
            this.f27617b.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$b */
    /* loaded from: classes2.dex */
    public static final class C7683b extends AbstractC7236m implements AbstractC7209l<Throwable, C7118r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7659d f27618b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7683b(AbstractC7659d abstractC7659d) {
            super(1);
            this.f27618b = abstractC7659d;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(Throwable th) {
            mo26308d(th);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo26308d(Throwable th) {
            this.f27618b.cancel();
        }
    }

    /* renamed from: k.m$c */
    /* loaded from: classes2.dex */
    public static final class C7684c implements AbstractC7662f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f27619a;

        C7684c(CancellableContinuation cancellableContinuation) {
            this.f27619a = cancellableContinuation;
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: a */
        public void mo26291a(AbstractC7659d<T> abstractC7659d, Throwable th) {
            C7234l.m30618f(abstractC7659d, "call");
            C7234l.m30618f(th, C6448am.f23979aH);
            C7109k.C7110a c7110a = C7109k.f26285a;
            this.f27619a.mo24989a(C7109k.m30387a(C7112l.m30388a(th)));
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: b */
        public void mo26292b(AbstractC7659d<T> abstractC7659d, C7722t<T> c7722t) {
            AbstractC7165a abstractC7165a;
            Object m30388a;
            C7234l.m30618f(abstractC7659d, "call");
            C7234l.m30618f(c7722t, "response");
            if (c7722t.mo26348d()) {
                m30388a = c7722t.mo26346a();
                if (m30388a == null) {
                    Object mo25192j = abstractC7659d.mo26282S().mo25192j(C7680l.class);
                    if (mo25192j == null) {
                        C7234l.m30625m();
                    }
                    C7234l.m30614b(mo25192j, "call.request().tag(Invocation::class.java)!!");
                    Method mo26305a = ((C7680l) mo25192j).mo26305a();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Response from ");
                    C7234l.m30614b(mo26305a, "method");
                    Class<?> declaringClass = mo26305a.getDeclaringClass();
                    C7234l.m30614b(declaringClass, "method.declaringClass");
                    sb.append(declaringClass.getName());
                    sb.append('.');
                    sb.append(mo26305a.getName());
                    sb.append(" was null but response body type was declared as non-null");
                    C7102d c7102d = new C7102d(sb.toString());
                    abstractC7165a = (AbstractC7165a) this.f27619a;
                    C7109k.C7110a c7110a = C7109k.f26285a;
                    m30388a = C7112l.m30388a(c7102d);
                } else {
                    abstractC7165a = (AbstractC7165a) this.f27619a;
                    C7109k.C7110a c7110a2 = C7109k.f26285a;
                }
            } else {
                abstractC7165a = this.f27619a;
                C7675j c7675j = new C7675j(c7722t);
                C7109k.C7110a c7110a3 = C7109k.f26285a;
                m30388a = C7112l.m30388a(c7675j);
            }
            abstractC7165a.mo24989a(C7109k.m30387a(m30388a));
        }
    }

    /* renamed from: k.m$d */
    /* loaded from: classes2.dex */
    public static final class C7685d implements AbstractC7662f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f27620a;

        C7685d(CancellableContinuation cancellableContinuation) {
            this.f27620a = cancellableContinuation;
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: a */
        public void mo26291a(AbstractC7659d<T> abstractC7659d, Throwable th) {
            C7234l.m30618f(abstractC7659d, "call");
            C7234l.m30618f(th, C6448am.f23979aH);
            C7109k.C7110a c7110a = C7109k.f26285a;
            this.f27620a.mo24989a(C7109k.m30387a(C7112l.m30388a(th)));
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: b */
        public void mo26292b(AbstractC7659d<T> abstractC7659d, C7722t<T> c7722t) {
            AbstractC7165a abstractC7165a;
            Object m30388a;
            C7234l.m30618f(abstractC7659d, "call");
            C7234l.m30618f(c7722t, "response");
            if (c7722t.mo26348d()) {
                abstractC7165a = (AbstractC7165a) this.f27620a;
                m30388a = c7722t.mo26346a();
                C7109k.C7110a c7110a = C7109k.f26285a;
            } else {
                abstractC7165a = this.f27620a;
                C7675j c7675j = new C7675j(c7722t);
                C7109k.C7110a c7110a2 = C7109k.f26285a;
                m30388a = C7112l.m30388a(c7675j);
            }
            abstractC7165a.mo24989a(C7109k.m30387a(m30388a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$e */
    /* loaded from: classes2.dex */
    public static final class C7686e extends AbstractC7236m implements AbstractC7209l<Throwable, C7118r> {

        /* renamed from: b */
        final /* synthetic */ AbstractC7659d f27621b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7686e(AbstractC7659d abstractC7659d) {
            super(1);
            this.f27621b = abstractC7659d;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(Throwable th) {
            mo26309d(th);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo26309d(Throwable th) {
            this.f27621b.cancel();
        }
    }

    /* renamed from: k.m$f */
    /* loaded from: classes2.dex */
    public static final class C7687f implements AbstractC7662f<T> {

        /* renamed from: a */
        final /* synthetic */ CancellableContinuation f27622a;

        C7687f(CancellableContinuation cancellableContinuation) {
            this.f27622a = cancellableContinuation;
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: a */
        public void mo26291a(AbstractC7659d<T> abstractC7659d, Throwable th) {
            C7234l.m30618f(abstractC7659d, "call");
            C7234l.m30618f(th, C6448am.f23979aH);
            C7109k.C7110a c7110a = C7109k.f26285a;
            this.f27622a.mo24989a(C7109k.m30387a(C7112l.m30388a(th)));
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: b */
        public void mo26292b(AbstractC7659d<T> abstractC7659d, C7722t<T> c7722t) {
            C7234l.m30618f(abstractC7659d, "call");
            C7234l.m30618f(c7722t, "response");
            C7109k.C7110a c7110a = C7109k.f26285a;
            this.f27622a.mo24989a(C7109k.m30387a(c7722t));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.m$g */
    /* loaded from: classes2.dex */
    public static final class RunnableC7688g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC7165a f27623a;

        /* renamed from: b */
        final /* synthetic */ Exception f27624b;

        RunnableC7688g(AbstractC7165a abstractC7165a, Exception exc) {
            this.f27623a = abstractC7165a;
            this.f27624b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC7165a m30554a;
            m30554a = C7173c.m30554a(this.f27623a);
            Exception exc = this.f27624b;
            C7109k.C7110a c7110a = C7109k.f26285a;
            m30554a.mo24989a(C7109k.m30387a(C7112l.m30388a(exc)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC7178d(mo25000c = "retrofit2.KotlinExtensions", mo25001f = "KotlinExtensions.kt", mo25002l = {113}, mo25003m = "suspendAndThrow")
    /* renamed from: k.m$h */
    /* loaded from: classes2.dex */
    public static final class C7689h extends AbstractC7177c {

        /* renamed from: d */
        /* synthetic */ Object f27625d;

        /* renamed from: e */
        int f27626e;

        /* renamed from: f */
        Object f27627f;

        C7689h(AbstractC7165a abstractC7165a) {
            super(abstractC7165a);
        }

        @Override // p423f.p429u.p431e.p432a.AbstractC7175a
        /* renamed from: c */
        public final Object mo24995c(Object obj) {
            this.f27625d = obj;
            this.f27626e |= Integer.MIN_VALUE;
            return C7681m.m32486d(null, this);
        }
    }

    /* renamed from: a */
    public static final <T> Object m32483a(AbstractC7659d<T> abstractC7659d, AbstractC7165a<? super T> abstractC7165a) {
        AbstractC7165a m30554a;
        Object m30555b;
        m30554a = C7173c.m30554a(abstractC7165a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m30554a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C7682a(abstractC7659d));
        abstractC7659d.mo26287l(new C7684c(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m30555b = C7174d.m30555b();
        if (result == m30555b) {
            C7180f.m30575b(abstractC7165a);
        }
        return result;
    }

    /* renamed from: b */
    public static final <T> Object m32484b(AbstractC7659d<T> abstractC7659d, AbstractC7165a<? super T> abstractC7165a) {
        AbstractC7165a m30554a;
        Object m30555b;
        m30554a = C7173c.m30554a(abstractC7165a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m30554a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C7683b(abstractC7659d));
        abstractC7659d.mo26287l(new C7685d(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m30555b = C7174d.m30555b();
        if (result == m30555b) {
            C7180f.m30575b(abstractC7165a);
        }
        return result;
    }

    /* renamed from: c */
    public static final <T> Object m32485c(AbstractC7659d<T> abstractC7659d, AbstractC7165a<? super C7722t<T>> abstractC7165a) {
        AbstractC7165a m30554a;
        Object m30555b;
        m30554a = C7173c.m30554a(abstractC7165a);
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(m30554a, 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C7686e(abstractC7659d));
        abstractC7659d.mo26287l(new C7687f(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        m30555b = C7174d.m30555b();
        if (result == m30555b) {
            C7180f.m30575b(abstractC7165a);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m32486d(Exception exc, AbstractC7165a<?> abstractC7165a) {
        C7689h c7689h;
        Object m30555b;
        int i;
        Object m30555b2;
        Object m30555b3;
        if (abstractC7165a instanceof C7689h) {
            c7689h = (C7689h) abstractC7165a;
            int i2 = c7689h.f27626e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7689h.f27626e = i2 - Integer.MIN_VALUE;
                Object obj = c7689h.f27625d;
                m30555b = C7174d.m30555b();
                i = c7689h.f27626e;
                if (i != 0) {
                    C7112l.m30389b(obj);
                    c7689h.f27627f = exc;
                    c7689h.f27626e = 1;
                    Dispatchers.getDefault().dispatch(c7689h.mo24990e(), new RunnableC7688g(c7689h, exc));
                    m30555b2 = C7174d.m30555b();
                    m30555b3 = C7174d.m30555b();
                    if (m30555b2 == m30555b3) {
                        C7180f.m30575b(c7689h);
                    }
                    if (m30555b2 == m30555b) {
                        return m30555b;
                    }
                } else if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    Exception exc2 = (Exception) c7689h.f27627f;
                    C7112l.m30389b(obj);
                }
                return C7118r.f26294a;
            }
        }
        c7689h = new C7689h(abstractC7165a);
        Object obj2 = c7689h.f27625d;
        m30555b = C7174d.m30555b();
        i = c7689h.f27626e;
        if (i != 0) {
        }
        return C7118r.f26294a;
    }
}
