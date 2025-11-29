package com.kwai.filedownloader;

import com.kwai.filedownloader.a;
import com.kwai.filedownloader.message.MessageSnapshot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a */
    private final ArrayList<a.AbstractC0326a> f3898a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a */
        private static final h f3899a = new h((byte) 0);
    }

    private h() {
        this.f3898a = new ArrayList<>();
    }

    /* synthetic */ h(byte b2) {
        this();
    }

    public static h a() {
        return a.f3899a;
    }

    public final int a(int i) {
        int i2;
        synchronized (this.f3898a) {
            Iterator<a.AbstractC0326a> it = this.f3898a.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (it.next().b(i)) {
                    i2++;
                }
            }
        }
        return i2;
    }

    public final void a(List<a.AbstractC0326a> list) {
        synchronized (this.f3898a) {
            Iterator<a.AbstractC0326a> it = this.f3898a.iterator();
            while (it.hasNext()) {
                a.AbstractC0326a next = it.next();
                if (!list.contains(next)) {
                    list.add(next);
                }
            }
            this.f3898a.clear();
        }
    }

    public final boolean a(a.AbstractC0326a abstractC0326a) {
        return this.f3898a.isEmpty() || !this.f3898a.contains(abstractC0326a);
    }

    public final boolean a(a.AbstractC0326a abstractC0326a, MessageSnapshot messageSnapshot) {
        boolean remove;
        byte b2 = messageSnapshot.b();
        synchronized (this.f3898a) {
            remove = this.f3898a.remove(abstractC0326a);
        }
        if (com.kwai.filedownloader.e.d.f3885a && this.f3898a.size() == 0) {
            com.kwai.filedownloader.e.d.e(this, "remove %s left %d %d", abstractC0326a, Byte.valueOf(b2), Integer.valueOf(this.f3898a.size()));
        }
        if (remove) {
            t c = abstractC0326a.G().c();
            if (b2 == -4) {
                c.g(messageSnapshot);
            } else if (b2 == -3) {
                c.e(com.kwai.filedownloader.message.f.a(messageSnapshot));
            } else if (b2 == -2) {
                c.i(messageSnapshot);
            } else if (b2 == -1) {
                c.h(messageSnapshot);
            }
        } else {
            com.kwai.filedownloader.e.d.a(this, "remove error, not exist: %s %d", abstractC0326a, Byte.valueOf(b2));
        }
        return remove;
    }

    public final int b() {
        return this.f3898a.size();
    }

    public final List<a.AbstractC0326a> b(int i) {
        byte v;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f3898a) {
            Iterator<a.AbstractC0326a> it = this.f3898a.iterator();
            while (it.hasNext()) {
                a.AbstractC0326a next = it.next();
                if (next.b(i) && !next.H() && (v = next.F().v()) != 0 && v != 10) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public final void b(a.AbstractC0326a abstractC0326a) {
        if (!abstractC0326a.F().d()) {
            abstractC0326a.J();
        }
        if (abstractC0326a.G().c().a()) {
            c(abstractC0326a);
        }
    }

    public final List<a.AbstractC0326a> c(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f3898a) {
            Iterator<a.AbstractC0326a> it = this.f3898a.iterator();
            while (it.hasNext()) {
                a.AbstractC0326a next = it.next();
                if (next.b(i) && !next.H()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public final void c(a.AbstractC0326a abstractC0326a) {
        if (abstractC0326a.K()) {
            return;
        }
        synchronized (this.f3898a) {
            if (this.f3898a.contains(abstractC0326a)) {
                com.kwai.filedownloader.e.d.d(this, "already has %s", abstractC0326a);
            } else {
                abstractC0326a.L();
                this.f3898a.add(abstractC0326a);
                if (com.kwai.filedownloader.e.d.f3885a) {
                    com.kwai.filedownloader.e.d.e(this, "add list in all %s %d %d", abstractC0326a, Byte.valueOf(abstractC0326a.F().v()), Integer.valueOf(this.f3898a.size()));
                }
            }
        }
    }
}
