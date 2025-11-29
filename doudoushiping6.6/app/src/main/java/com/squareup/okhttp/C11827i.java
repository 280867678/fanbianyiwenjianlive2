package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11886g;
import com.squareup.okhttp.internal.C11892i;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.squareup.okhttp.i */
/* loaded from: classes5.dex */
public final class C11827i {

    /* renamed from: a */
    private static final int f40162a = 2;

    /* renamed from: b */
    private static final long f40163b = 300000;

    /* renamed from: c */
    private static final C11827i f40164c;

    /* renamed from: d */
    private final int f40165d;

    /* renamed from: e */
    private final long f40166e;

    /* renamed from: f */
    private final LinkedList<C11826h> f40167f = new LinkedList<>();

    /* renamed from: g */
    private final ExecutorService f40168g = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), C11892i.m32360a("OkHttp ConnectionPool", true));

    /* renamed from: h */
    private final Runnable f40169h = new Runnable() { // from class: com.squareup.okhttp.i.1
        @Override // java.lang.Runnable
        public void run() {
            ArrayList<C11826h> arrayList = new ArrayList(2);
            synchronized (C11827i.this) {
                ListIterator listIterator = C11827i.this.f40167f.listIterator(C11827i.this.f40167f.size());
                int i = 0;
                while (listIterator.hasPrevious()) {
                    C11826h hVar = (C11826h) listIterator.previous();
                    if (hVar.m32674f() && !hVar.m32685a(C11827i.this.f40166e)) {
                        if (hVar.m32671i()) {
                            i++;
                        }
                    }
                    listIterator.remove();
                    arrayList.add(hVar);
                    if (arrayList.size() == 2) {
                        break;
                    }
                }
                ListIterator listIterator2 = C11827i.this.f40167f.listIterator(C11827i.this.f40167f.size());
                while (listIterator2.hasPrevious() && i > C11827i.this.f40165d) {
                    C11826h hVar2 = (C11826h) listIterator2.previous();
                    if (hVar2.m32671i()) {
                        arrayList.add(hVar2);
                        listIterator2.remove();
                        i--;
                    }
                }
            }
            for (C11826h hVar3 : arrayList) {
                C11892i.m32358a(hVar3.m32675e());
            }
        }
    };

    static {
        String property = System.getProperty("http.keepAlive");
        String property2 = System.getProperty("http.keepAliveDuration");
        String property3 = System.getProperty("http.maxConnections");
        long parseLong = property2 != null ? Long.parseLong(property2) : 300000L;
        if (property != null && !Boolean.parseBoolean(property)) {
            f40164c = new C11827i(0, parseLong);
        } else if (property3 != null) {
            f40164c = new C11827i(Integer.parseInt(property3), parseLong);
        } else {
            f40164c = new C11827i(5, parseLong);
        }
    }

    public C11827i(int i, long j) {
        this.f40165d = i;
        this.f40166e = j * 1000 * 1000;
    }

    /* renamed from: a */
    List<C11826h> m32664a() {
        ArrayList arrayList;
        m32652g();
        synchronized (this) {
            arrayList = new ArrayList(this.f40167f);
        }
        return arrayList;
    }

    /* renamed from: g */
    private void m32652g() {
        try {
            this.f40168g.submit(new Runnable() { // from class: com.squareup.okhttp.i.2
                @Override // java.lang.Runnable
                public void run() {
                }
            }).get();
        } catch (Exception unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    public static C11827i m32660b() {
        return f40164c;
    }

    /* renamed from: c */
    public synchronized int m32657c() {
        return this.f40167f.size();
    }

    /* renamed from: d */
    public synchronized int m32655d() {
        int i;
        i = 0;
        Iterator<C11826h> it2 = this.f40167f.iterator();
        while (it2.hasNext()) {
            if (it2.next().m32668l()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: e */
    public synchronized int m32654e() {
        int i;
        i = 0;
        Iterator<C11826h> it2 = this.f40167f.iterator();
        while (it2.hasNext()) {
            if (!it2.next().m32668l()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public synchronized C11826h m32663a(C11810a aVar) {
        C11826h hVar;
        hVar = null;
        ListIterator<C11826h> listIterator = this.f40167f.listIterator(this.f40167f.size());
        while (listIterator.hasPrevious()) {
            C11826h previous = listIterator.previous();
            if (previous.m32676d().m31881a().equals(aVar) && previous.m32674f() && System.nanoTime() - previous.m32670j() < this.f40166e) {
                listIterator.remove();
                if (!previous.m32668l()) {
                    try {
                        C11886g.m32386a().mo32380a(previous.m32675e());
                    } catch (SocketException e) {
                        C11892i.m32358a(previous.m32675e());
                        C11886g a = C11886g.m32386a();
                        a.m32385a("Unable to tagSocket(): " + e);
                    }
                }
                hVar = previous;
                break;
            }
        }
        if (hVar != null && hVar.m32668l()) {
            this.f40167f.addFirst(hVar);
        }
        this.f40168g.execute(this.f40169h);
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32662a(C11826h hVar) {
        if (hVar.m32668l() || !hVar.m32680b()) {
            return;
        }
        if (!hVar.m32674f()) {
            C11892i.m32358a(hVar.m32675e());
            return;
        }
        try {
            C11886g.m32386a().mo32377b(hVar.m32675e());
            synchronized (this) {
                this.f40167f.addFirst(hVar);
                hVar.m32666n();
                hVar.m32672h();
            }
            this.f40168g.execute(this.f40169h);
        } catch (SocketException e) {
            C11886g a = C11886g.m32386a();
            a.m32385a("Unable to untagSocket(): " + e);
            C11892i.m32358a(hVar.m32675e());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32659b(C11826h hVar) {
        if (hVar.m32668l()) {
            this.f40168g.execute(this.f40169h);
            if (hVar.m32674f()) {
                synchronized (this) {
                    this.f40167f.addFirst(hVar);
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: f */
    public void m32653f() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f40167f);
            this.f40167f.clear();
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C11892i.m32358a(((C11826h) arrayList.get(i)).m32675e());
        }
    }
}
