package com.xiaomi.push;

import java.util.LinkedList;

/* renamed from: com.xiaomi.push.ao */
/* loaded from: classes5.dex */
public class C16795ao {

    /* renamed from: a */
    private LinkedList<C16796a> f52760a = new LinkedList<>();

    /* renamed from: com.xiaomi.push.ao$a */
    /* loaded from: classes5.dex */
    public static class C16796a {

        /* renamed from: d */
        private static final C16795ao f52761d = new C16795ao();

        /* renamed from: a */
        public int f52762a;

        /* renamed from: b */
        public String f52763b;

        /* renamed from: c */
        public Object f52764c;

        C16796a(int i, Object obj) {
            this.f52762a = i;
            this.f52764c = obj;
        }
    }

    /* renamed from: a */
    public static C16795ao m21373a() {
        return C16796a.f52761d;
    }

    /* renamed from: d */
    private void m21369d() {
        if (this.f52760a.size() > 100) {
            this.f52760a.removeFirst();
        }
    }

    /* renamed from: a */
    public synchronized void m21372a(Object obj) {
        this.f52760a.add(new C16796a(0, obj));
        m21369d();
    }

    /* renamed from: b */
    public synchronized int m21371b() {
        return this.f52760a.size();
    }

    /* renamed from: c */
    public synchronized LinkedList<C16796a> m21370c() {
        LinkedList<C16796a> linkedList;
        linkedList = this.f52760a;
        this.f52760a = new LinkedList<>();
        return linkedList;
    }
}
