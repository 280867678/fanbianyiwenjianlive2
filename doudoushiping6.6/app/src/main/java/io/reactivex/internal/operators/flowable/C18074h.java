package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.subscribers.BlockingSubscriber;
import io.reactivex.internal.subscribers.BoundedSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.C18523d;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.LinkedBlockingQueue;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.h */
/* loaded from: classes3.dex */
public final class C18074h {
    private C18074h() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T> void m16817a(AbstractC20359b<? extends T> bVar, AbstractC20360c<? super T> cVar) {
        Object poll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        BlockingSubscriber blockingSubscriber = new BlockingSubscriber(linkedBlockingQueue);
        bVar.subscribe(blockingSubscriber);
        do {
            try {
                if (!blockingSubscriber.isCancelled()) {
                    poll = linkedBlockingQueue.poll();
                    if (poll == null) {
                        if (!blockingSubscriber.isCancelled()) {
                            C18522c.m16572a();
                            poll = linkedBlockingQueue.take();
                        } else {
                            return;
                        }
                    }
                    if (blockingSubscriber.isCancelled() || poll == BlockingSubscriber.TERMINATED) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (InterruptedException e) {
                blockingSubscriber.cancel();
                cVar.onError(e);
                return;
            }
        } while (!NotificationLite.acceptFull(poll, cVar));
    }

    /* renamed from: a */
    public static <T> void m16820a(AbstractC20359b<? extends T> bVar) {
        C18523d dVar = new C18523d();
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(Functions.m16971b(), dVar, dVar, Functions.f56475l);
        bVar.subscribe(lambdaSubscriber);
        C18522c.m16571a(dVar, lambdaSubscriber);
        Throwable th = dVar.f58995a;
        if (th != null) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* renamed from: a */
    public static <T> void m16819a(AbstractC20359b<? extends T> bVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        m16817a(bVar, new LambdaSubscriber(gVar, gVar2, aVar, Functions.f56475l));
    }

    /* renamed from: a */
    public static <T> void m16818a(AbstractC20359b<? extends T> bVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, int i) {
        C17871a.m16931a(gVar, "onNext is null");
        C17871a.m16931a(gVar2, "onError is null");
        C17871a.m16931a(aVar, "onComplete is null");
        C17871a.m16936a(i, "number > 0 required");
        m16817a(bVar, new BoundedSubscriber(gVar, gVar2, aVar, Functions.m16970b(i), i));
    }
}
