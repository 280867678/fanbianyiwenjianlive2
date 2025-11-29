package p007b.p023c.p024a;

import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: b.c.a.la */
public class C0795la {

    /* renamed from: a */
    public LinkedList<C0793ka> f708a;

    /* renamed from: b */
    public int f709b;

    /* renamed from: c */
    public C0793ka f710c = null;

    public C0795la(int i) {
        this.f709b = i;
        this.f708a = new LinkedList<>();
    }

    /* renamed from: a */
    public double mo11792a() {
        int i;
        synchronized (this) {
            if (this.f708a.size() == 0) {
                return 0.0d;
            }
            long time = (new Date().getTime() - this.f710c.f705b) / 1000;
            int i2 = 1;
            while (true) {
                i = 0;
                if (((long) i2) >= time) {
                    break;
                }
                C0793ka kaVar = new C0793ka(0);
                kaVar.f705b = this.f710c.f705b + ((long) (i2 * 1000));
                mo11794a(kaVar);
                i2++;
            }
            Iterator<C0793ka> it = this.f708a.iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += Math.pow((double) it.next().f704a, 2.0d);
                i++;
            }
            if (i == 0) {
                return 0.0d;
            }
            return Math.sqrt(d / ((double) i)) / 1024.0d;
        }
    }

    /* renamed from: a */
    public void mo11793a(int i) {
        synchronized (this) {
            long time = new Date().getTime();
            if (this.f710c == null) {
                this.f710c = new C0793ka(0);
                mo11794a(this.f710c);
            }
            long j = (time - this.f710c.f705b) / 1000;
            if (j == 0) {
                this.f710c.f704a += i;
            } else {
                for (int i2 = 1; ((long) i2) < j; i2++) {
                    C0793ka kaVar = new C0793ka(0);
                    kaVar.f705b = this.f710c.f705b + ((long) (i2 * 1000));
                    mo11794a(kaVar);
                }
                this.f710c = new C0793ka(i);
                mo11794a(this.f710c);
            }
        }
    }

    /* renamed from: a */
    public final void mo11794a(C0793ka kaVar) {
        if (this.f708a.size() < this.f709b) {
            this.f708a.add(kaVar);
        }
        if (this.f708a.size() == this.f709b) {
            this.f708a.remove();
            this.f708a.add(kaVar);
        }
    }

    /* renamed from: b */
    public void mo11795b() {
        synchronized (this) {
            this.f708a.clear();
        }
    }
}
