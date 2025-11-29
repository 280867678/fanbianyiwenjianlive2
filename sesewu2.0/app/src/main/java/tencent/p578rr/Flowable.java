package tencent.p578rr;

import androidx.recyclerview.widget.RecyclerView;
import java.util.NoSuchElementException;
import java.util.Objects;
import tencent.p079bs.FlowableFilter;
import tencent.p238gs.BlockingFirstSubscriber;
import tencent.p238gs.StrictSubscriber;
import tencent.p269hs.SubscriptionHelper;
import tencent.p300is.ExceptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p702vr.AbstractC5962e;
import tencent.p828zt.AbstractC7293a;
import tencent.p828zt.AbstractC7294b;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.rr.d */
/* loaded from: classes.dex */
public abstract class Flowable<T> implements AbstractC7293a<T> {

    /* renamed from: a */
    public static final int f20054a = Math.max(1, Integer.getInteger("rx2.buffer-size", (int) RecyclerView.AbstractC0155d0.FLAG_IGNORE).intValue());

    @Override // tencent.p828zt.AbstractC7293a
    /* renamed from: a */
    public final void mo19a(AbstractC7294b<? super T> bVar) {
        if (bVar instanceof FlowableSubscriber) {
            m3726d((FlowableSubscriber) bVar);
            return;
        }
        Objects.requireNonNull(bVar, "s is null");
        m3726d(new StrictSubscriber(bVar));
    }

    /* renamed from: b */
    public final T m3728b() {
        BlockingFirstSubscriber cVar = new BlockingFirstSubscriber();
        m3726d(cVar);
        if (cVar.getCount() != 0) {
            try {
                cVar.await();
            } catch (InterruptedException e) {
                AbstractC7295c cVar2 = cVar.f10025c;
                cVar.f10025c = SubscriptionHelper.CANCELLED;
                if (cVar2 != null) {
                    cVar2.cancel();
                }
                throw ExceptionHelper.m8069a(e);
            }
        }
        Throwable th = cVar.f10024b;
        if (th == null) {
            T t = cVar.f10023a;
            if (t != null) {
                return t;
            }
            throw new NoSuchElementException();
        }
        throw ExceptionHelper.m8069a(th);
    }

    /* renamed from: c */
    public final Flowable<T> m3727c(AbstractC5962e<? super T> eVar) {
        return new FlowableFilter(this, eVar);
    }

    /* renamed from: d */
    public final void m3726d(FlowableSubscriber<? super T> eVar) {
        Objects.requireNonNull(eVar, "s is null");
        try {
            mo3725e(eVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C4209e.m5271h(th);
            RxJavaPlugins.m7678m(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: e */
    public abstract void mo3725e(AbstractC7294b<? super T> bVar);
}
