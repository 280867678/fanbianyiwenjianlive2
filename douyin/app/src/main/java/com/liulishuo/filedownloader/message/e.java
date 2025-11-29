package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.message.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: MessageSnapshotThreadPool.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f7949a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final c.b f7950b;

    /* compiled from: MessageSnapshotThreadPool.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<Integer> f7951a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f7952b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: MessageSnapshotThreadPool.java */
        /* renamed from: com.liulishuo.filedownloader.message.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class RunnableC0268a implements Runnable {
            final /* synthetic */ MessageSnapshot o0;

            RunnableC0268a(MessageSnapshot messageSnapshot) {
                this.o0 = messageSnapshot;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f7950b.a(this.o0);
                a.this.f7951a.remove(Integer.valueOf(this.o0.a()));
            }
        }

        public a(int i) {
            this.f7952b = com.liulishuo.filedownloader.n0.c.a(1, "Flow-" + i);
        }

        public void a(int i) {
            this.f7951a.add(Integer.valueOf(i));
        }

        public void a(MessageSnapshot messageSnapshot) {
            this.f7952b.execute(new RunnableC0268a(messageSnapshot));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i, c.b bVar) {
        this.f7950b = bVar;
        for (int i2 = 0; i2 < i; i2++) {
            this.f7949a.add(new a(i2));
        }
    }

    public void a(MessageSnapshot messageSnapshot) {
        a aVar = null;
        try {
            synchronized (this.f7949a) {
                int a2 = messageSnapshot.a();
                Iterator<a> it = this.f7949a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a next = it.next();
                    if (next.f7951a.contains(Integer.valueOf(a2))) {
                        aVar = next;
                        break;
                    }
                }
                if (aVar == null) {
                    int i = 0;
                    Iterator<a> it2 = this.f7949a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        a next2 = it2.next();
                        if (next2.f7951a.size() <= 0) {
                            aVar = next2;
                            break;
                        } else if (i == 0 || next2.f7951a.size() < i) {
                            i = next2.f7951a.size();
                            aVar = next2;
                        }
                    }
                }
                aVar.a(a2);
            }
        } finally {
            aVar.a(messageSnapshot);
        }
    }
}
