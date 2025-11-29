package com.p271e.p272a;

import android.net.NetworkInfo;
import com.p271e.p272a.C2962ae;
import com.p271e.p272a.Picasso;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.v */
/* loaded from: classes.dex */
public class PicassoExecutorService extends ThreadPoolExecutor {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PicassoExecutorService() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C2962ae.ThreadFactoryC2968e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public void m10079a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            m10080a(3);
            return;
        }
        int type = networkInfo.getType();
        if (!(type == 6 || type == 9)) {
            switch (type) {
                case 0:
                    int subtype = networkInfo.getSubtype();
                    switch (subtype) {
                        case 1:
                        case 2:
                            m10080a(1);
                            return;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        default:
                            switch (subtype) {
                                case 12:
                                    break;
                                case 13:
                                case 14:
                                case 15:
                                    m10080a(3);
                                    return;
                                default:
                                    m10080a(3);
                                    return;
                            }
                    }
                    m10080a(2);
                    return;
                case 1:
                    break;
                default:
                    m10080a(3);
                    return;
            }
        }
        m10080a(4);
    }

    /* renamed from: a */
    private void m10080a(int i) {
        setCorePoolSize(i);
        setMaximumPoolSize(i);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        C2998a aVar = new C2998a((BitmapHunter) runnable);
        execute(aVar);
        return aVar;
    }

    /* compiled from: PicassoExecutorService.java */
    /* renamed from: com.e.a.v$a */
    /* loaded from: classes.dex */
    private static final class C2998a extends FutureTask<BitmapHunter> implements Comparable<C2998a> {

        /* renamed from: a */
        private final BitmapHunter f14763a;

        public C2998a(BitmapHunter cVar) {
            super(cVar, null);
            this.f14763a = cVar;
        }

        /* renamed from: a */
        public int compareTo(C2998a aVar) {
            Picasso.EnumC2995e n = this.f14763a.m10159n();
            Picasso.EnumC2995e n2 = aVar.f14763a.m10159n();
            return n == n2 ? this.f14763a.f14624a - aVar.f14763a.f14624a : n2.ordinal() - n.ordinal();
        }
    }
}
