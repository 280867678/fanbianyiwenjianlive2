package com.kwai.filedownloader.message;

import com.kwai.filedownloader.message.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final List<a> f3924a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final e.b f3925b;

    /* loaded from: classes6.dex */
    public class a {

        /* renamed from: b  reason: collision with root package name */
        private final List<Integer> f3927b = new ArrayList();
        private final Executor c;

        public a(int i) {
            this.c = com.kwai.filedownloader.e.b.a(1, "Flow-" + i);
        }

        public final void a(int i) {
            this.f3927b.add(Integer.valueOf(i));
        }

        public final void a(final MessageSnapshot messageSnapshot) {
            this.c.execute(new Runnable() { // from class: com.kwai.filedownloader.message.g.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.f3925b.a(messageSnapshot);
                    try {
                        a.this.f3927b.remove(Integer.valueOf(messageSnapshot.m()));
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i, e.b bVar) {
        this.f3925b = bVar;
        for (int i2 = 0; i2 < 5; i2++) {
            this.f3924a.add(new a(i2));
        }
    }

    public final void a(MessageSnapshot messageSnapshot) {
        a aVar = null;
        try {
            synchronized (this.f3924a) {
                int m = messageSnapshot.m();
                Iterator<a> it = this.f3924a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a next = it.next();
                    if (next.f3927b.contains(Integer.valueOf(m))) {
                        aVar = next;
                        break;
                    }
                }
                if (aVar == null) {
                    int i = 0;
                    Iterator<a> it2 = this.f3924a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        a next2 = it2.next();
                        if (next2.f3927b.size() <= 0) {
                            aVar = next2;
                            break;
                        } else if (i == 0 || next2.f3927b.size() < i) {
                            i = next2.f3927b.size();
                            aVar = next2;
                        }
                    }
                }
                aVar.a(m);
            }
        } finally {
            aVar.a(messageSnapshot);
        }
    }
}
