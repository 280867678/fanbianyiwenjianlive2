package com.faceunity.beautycontrolview.seekbar.internal.p160a;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.a.a */
/* loaded from: classes4.dex */
public abstract class AbstractC4713a {

    /* renamed from: com.faceunity.beautycontrolview.seekbar.internal.a.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC4714a {
        /* renamed from: a */
        void mo54979a(float f);
    }

    /* renamed from: a */
    public abstract void mo54978a();

    /* renamed from: a */
    public abstract void mo54977a(int i);

    /* renamed from: b */
    public abstract boolean mo54976b();

    /* renamed from: c */
    public abstract void mo54975c();

    AbstractC4713a() {
    }

    /* renamed from: a */
    public static final AbstractC4713a m54980a(float f, float f2, AbstractC4714a aVar) {
        return new C4715b(f, f2, aVar);
    }

    /* renamed from: com.faceunity.beautycontrolview.seekbar.internal.a.a$b */
    /* loaded from: classes4.dex */
    private static class C4715b extends AbstractC4713a {

        /* renamed from: a */
        private final AbstractC4714a f13803a;

        /* renamed from: b */
        private final float f13804b;

        @Override // com.faceunity.beautycontrolview.seekbar.internal.p160a.AbstractC4713a
        /* renamed from: a */
        public void mo54978a() {
        }

        @Override // com.faceunity.beautycontrolview.seekbar.internal.p160a.AbstractC4713a
        /* renamed from: a */
        public void mo54977a(int i) {
        }

        @Override // com.faceunity.beautycontrolview.seekbar.internal.p160a.AbstractC4713a
        /* renamed from: b */
        public boolean mo54976b() {
            return false;
        }

        public C4715b(float f, float f2, AbstractC4714a aVar) {
            this.f13803a = aVar;
            this.f13804b = f2;
        }

        @Override // com.faceunity.beautycontrolview.seekbar.internal.p160a.AbstractC4713a
        /* renamed from: c */
        public void mo54975c() {
            this.f13803a.mo54979a(this.f13804b);
        }
    }
}
