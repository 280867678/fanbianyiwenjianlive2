package com.xiaomi.push;

import java.util.LinkedList;

/* renamed from: com.xiaomi.push.bi */
/* loaded from: classes2.dex */
public class C6342bi {

    /* renamed from: a */
    private LinkedList<C6343a> f24099a = new LinkedList<>();

    /* renamed from: com.xiaomi.push.bi$a */
    /* loaded from: classes2.dex */
    public static class C6343a {

        /* renamed from: a */
        private static final C6342bi f24100a = new C6342bi();

        /* renamed from: a */
        public int f24101a;

        /* renamed from: a */
        public Object f24102a;

        /* renamed from: a */
        public String f24103a;

        C6343a(int i, Object obj) {
            this.f24101a = i;
            this.f24102a = obj;
        }
    }

    /* renamed from: a */
    public static C6342bi m2539a() {
        return C6343a.f24100a;
    }

    /* renamed from: a */
    private void m2537a() {
        if (this.f24099a.size() > 100) {
            this.f24099a.removeFirst();
        }
    }

    /* renamed from: a */
    public synchronized int m2540a() {
        return this.f24099a.size();
    }

    /* renamed from: a */
    public synchronized LinkedList<C6343a> m2538a() {
        LinkedList<C6343a> linkedList;
        linkedList = this.f24099a;
        this.f24099a = new LinkedList<>();
        return linkedList;
    }

    /* renamed from: a */
    public synchronized void m2536a(Object obj) {
        this.f24099a.add(new C6343a(0, obj));
        m2537a();
    }
}
