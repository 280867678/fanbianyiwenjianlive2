package org.aspectj.p543b.p544a.p545a;

import java.util.Stack;

/* renamed from: org.aspectj.b.a.a.e */
/* loaded from: classes.dex */
public class C20273e implements AbstractC20272d {

    /* renamed from: org.aspectj.b.a.a.e$1 */
    /* loaded from: classes.dex */
    class C202741 {
    }

    /* renamed from: org.aspectj.b.a.a.e$b */
    /* loaded from: classes.dex */
    private static class C20277b extends ThreadLocal implements AbstractC20271c {
        private C20277b() {
        }

        C20277b(C202741 r1) {
            this();
        }

        @Override // java.lang.ThreadLocal
        public Object initialValue() {
            return new Stack();
        }

        @Override // org.aspectj.p543b.p544a.p545a.AbstractC20271c
        /* renamed from: a */
        public Stack mo7232a() {
            return (Stack) get();
        }

        @Override // org.aspectj.p543b.p544a.p545a.AbstractC20271c
        /* renamed from: b */
        public void mo7231b() {
            remove();
        }
    }

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20272d
    /* renamed from: a */
    public AbstractC20271c mo7234a() {
        return new C20277b(null);
    }

    /* renamed from: org.aspectj.b.a.a.e$a */
    /* loaded from: classes.dex */
    private static class C20275a extends ThreadLocal implements AbstractC20268a {
        private C20275a() {
        }

        C20275a(C202741 r1) {
            this();
        }

        @Override // java.lang.ThreadLocal
        public Object initialValue() {
            return new C20276a();
        }

        /* renamed from: e */
        public C20276a m7235e() {
            return (C20276a) get();
        }

        @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
        /* renamed from: d */
        public void mo7236d() {
            remove();
        }

        @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
        /* renamed from: a */
        public void mo7239a() {
            m7235e().f62576a++;
        }

        @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
        /* renamed from: b */
        public void mo7238b() {
            C20276a e = m7235e();
            e.f62576a--;
        }

        @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
        /* renamed from: c */
        public boolean mo7237c() {
            return m7235e().f62576a != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: org.aspectj.b.a.a.e$a$a */
        /* loaded from: classes.dex */
        public static class C20276a {

            /* renamed from: a */
            protected int f62576a = 0;

            C20276a() {
            }
        }
    }

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20272d
    /* renamed from: b */
    public AbstractC20268a mo7233b() {
        return new C20275a(null);
    }
}
