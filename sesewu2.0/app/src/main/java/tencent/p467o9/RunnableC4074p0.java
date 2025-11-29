package tencent.p467o9;

import java.util.concurrent.Callable;
import tencent.p620t7.AbstractC5403a;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.C5416i;

/* compiled from: Utils.java */
/* renamed from: tencent.o9.p0 */
/* loaded from: classes.dex */
public class RunnableC4074p0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Callable f16305a;

    /* renamed from: b */
    public final /* synthetic */ C5416i f16306b;

    /* compiled from: Utils.java */
    /* renamed from: tencent.o9.p0$a */
    /* loaded from: classes.dex */
    public class C4075a implements AbstractC5403a<T, Void> {
        public C4075a() {
        }

        @Override // tencent.p620t7.AbstractC5403a
        /* renamed from: a */
        public Void mo3388a(AbstractC5415h hVar) {
            if (hVar.mo3370k()) {
                C5416i iVar = RunnableC4074p0.this.f16306b;
                iVar.f20533a.m3384n(hVar.mo3373h());
                return null;
            }
            C5416i iVar2 = RunnableC4074p0.this.f16306b;
            iVar2.f20533a.m3385m(hVar.mo3374g());
            return null;
        }
    }

    public RunnableC4074p0(Callable callable, C5416i iVar) {
        this.f16305a = callable;
        this.f16306b = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((AbstractC5415h) this.f16305a.call()).mo3377d(new C4075a());
        } catch (Exception e) {
            this.f16306b.f20533a.m3385m(e);
        }
    }
}
