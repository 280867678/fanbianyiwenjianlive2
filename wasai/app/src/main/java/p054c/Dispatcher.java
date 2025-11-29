package p054c;

import com.zhihu.matisse.filter.Filter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import p054c.RealCall;
import p054c.p055a.Util;

/* renamed from: c.n */
/* loaded from: classes.dex */
public final class Dispatcher {
    @Nullable

    /* renamed from: c */
    private Runnable f5048c;
    @Nullable

    /* renamed from: d */
    private ExecutorService f5049d;

    /* renamed from: a */
    private int f5046a = 64;

    /* renamed from: b */
    private int f5047b = 5;

    /* renamed from: e */
    private final Deque<RealCall.C0900a> f5050e = new ArrayDeque();

    /* renamed from: f */
    private final Deque<RealCall.C0900a> f5051f = new ArrayDeque();

    /* renamed from: g */
    private final Deque<RealCall> f5052g = new ArrayDeque();

    /* renamed from: a */
    public synchronized ExecutorService m21069a() {
        if (this.f5049d == null) {
            this.f5049d = new ThreadPoolExecutor(0, (int) Filter.MAX, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.m21472a("OkHttp Dispatcher", false));
        }
        return this.f5049d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m21068a(RealCall.C0900a aVar) {
        if (this.f5051f.size() >= this.f5046a || m21061c(aVar) >= this.f5047b) {
            this.f5050e.add(aVar);
        } else {
            this.f5051f.add(aVar);
            m21069a().execute(aVar);
        }
    }

    /* renamed from: b */
    public synchronized void m21065b() {
        for (RealCall.C0900a aVar : this.f5050e) {
            aVar.m20895b().mo20903c();
        }
        for (RealCall.C0900a aVar2 : this.f5051f) {
            aVar2.m20895b().mo20903c();
        }
        for (RealCall zVar : this.f5052g) {
            zVar.mo20903c();
        }
    }

    /* renamed from: f */
    private void m21058f() {
        if (this.f5051f.size() < this.f5046a && !this.f5050e.isEmpty()) {
            Iterator<RealCall.C0900a> it2 = this.f5050e.iterator();
            while (it2.hasNext()) {
                RealCall.C0900a next = it2.next();
                if (m21061c(next) < this.f5047b) {
                    it2.remove();
                    this.f5051f.add(next);
                    m21069a().execute(next);
                }
                if (this.f5051f.size() >= this.f5046a) {
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    private int m21061c(RealCall.C0900a aVar) {
        int i = 0;
        for (RealCall.C0900a aVar2 : this.f5051f) {
            if (aVar2.m20896a().equals(aVar.m20896a())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m21067a(RealCall zVar) {
        this.f5052g.add(zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21064b(RealCall.C0900a aVar) {
        m21066a(this.f5051f, aVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21063b(RealCall zVar) {
        m21066a(this.f5052g, zVar, false);
    }

    /* renamed from: a */
    private <T> void m21066a(Deque<T> deque, T t, boolean z) {
        int e;
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                if (z) {
                    m21058f();
                }
                e = m21059e();
                runnable = this.f5048c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (e == 0 && runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: c */
    public synchronized List<Call> m21062c() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (RealCall.C0900a aVar : this.f5050e) {
            arrayList.add(aVar.m20895b());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: d */
    public synchronized List<Call> m21060d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f5052g);
        for (RealCall.C0900a aVar : this.f5051f) {
            arrayList.add(aVar.m20895b());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: e */
    public synchronized int m21059e() {
        return this.f5051f.size() + this.f5052g.size();
    }
}
