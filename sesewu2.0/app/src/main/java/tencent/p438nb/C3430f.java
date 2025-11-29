package tencent.p438nb;

import java.lang.ref.WeakReference;
import java.util.Objects;
import tencent.p469ob.DownloadProgressListener;
import tencent.p500pb.HttpProgressOnNextListener;
import tencent.p578rr.AbstractC5236i;
import tencent.p640tr.Disposable;

/* compiled from: ProgressDownSubscriber.java */
/* renamed from: tencent.nb.f */
/* loaded from: classes.dex */
public class C3430f<T> implements AbstractC5236i<T>, DownloadProgressListener {

    /* renamed from: a */
    public WeakReference<HttpProgressOnNextListener<T>> f14776a;

    /* renamed from: b */
    public DownInfo f14777b;

    /* renamed from: c */
    public Disposable f14778c;

    public C3430f(DownInfo aVar, HttpProgressOnNextListener<T> aVar2) {
        this.f14776a = new WeakReference<>(aVar2);
        this.f14777b = aVar;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: a */
    public void mo25a(Throwable th) {
        this.f14778c.mo21f();
        C3429d b = C3429d.m6784b();
        DownInfo aVar = this.f14777b;
        Objects.requireNonNull(b);
        if (aVar != null) {
            aVar.f14762i = DownState.STOP;
            if (b.f14774b.containsKey(aVar.f14756c)) {
                Disposable bVar = b.f14774b.get(aVar.f14756c).f14778c;
                if (bVar != null) {
                    bVar.mo21f();
                }
                b.f14774b.remove(aVar.f14756c);
            }
        }
        if (this.f14776a.get() != null) {
            this.f14776a.get().mo3531b(th);
        }
        this.f14777b.f14762i = DownState.ERROR;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: b */
    public void mo24b() {
        this.f14778c.mo21f();
        if (this.f14776a.get() != null) {
            this.f14776a.get().mo3532a();
        }
        this.f14777b.f14762i = DownState.FINISH;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: c */
    public void mo23c(Disposable bVar) {
        this.f14778c = bVar;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: d */
    public void mo22d(T t) {
        if (this.f14776a.get() != null) {
            this.f14776a.get().mo3530c(t);
        }
    }
}
