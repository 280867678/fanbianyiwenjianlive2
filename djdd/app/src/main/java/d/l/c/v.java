package d.l.c;

import java.util.LinkedList;

/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private LinkedList<a> f10928a = new LinkedList<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        private static final v f10929d = new v();

        /* renamed from: a  reason: collision with root package name */
        public int f10930a;

        /* renamed from: b  reason: collision with root package name */
        public String f10931b;

        /* renamed from: c  reason: collision with root package name */
        public Object f10932c;

        a(int i2, Object obj) {
            this.f10930a = i2;
            this.f10932c = obj;
        }
    }

    public static v a() {
        return a.f10929d;
    }

    /* renamed from: a  reason: collision with other method in class */
    private void m5952a() {
        if (this.f10928a.size() > 100) {
            this.f10928a.removeFirst();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized int m5953a() {
        return this.f10928a.size();
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized LinkedList<a> m5954a() {
        LinkedList<a> linkedList;
        linkedList = this.f10928a;
        this.f10928a = new LinkedList<>();
        return linkedList;
    }

    public synchronized void a(Object obj) {
        this.f10928a.add(new a(0, obj));
        m5952a();
    }
}
