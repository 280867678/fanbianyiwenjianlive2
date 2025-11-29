package b.c.a;

import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class la {

    /* renamed from: b  reason: collision with root package name */
    public int f243b;
    public ka c = null;

    /* renamed from: a  reason: collision with root package name */
    public LinkedList<ka> f242a = new LinkedList<>();

    public la(int i) {
        this.f243b = i;
    }

    public double a() {
        int i;
        synchronized (this) {
            if (this.f242a.size() == 0) {
                return 0.0d;
            }
            long time = (new Date().getTime() - this.c.f239b) / 1000;
            int i2 = 1;
            while (true) {
                i = 0;
                if (i2 >= time) {
                    break;
                }
                ka kaVar = new ka(0);
                kaVar.f239b = this.c.f239b + (i2 * 1000);
                a(kaVar);
                i2++;
            }
            Iterator<ka> it2 = this.f242a.iterator();
            double d = 0.0d;
            while (it2.hasNext()) {
                d += Math.pow(it2.next().f238a, 2.0d);
                i++;
            }
            if (i == 0) {
                return 0.0d;
            }
            return Math.sqrt(d / i) / 1024.0d;
        }
    }

    public void a(int i) {
        synchronized (this) {
            long time = new Date().getTime();
            if (this.c == null) {
                this.c = new ka(0);
                a(this.c);
            }
            long j = (time - this.c.f239b) / 1000;
            if (j == 0) {
                this.c.f238a += i;
            } else {
                for (int i2 = 1; i2 < j; i2++) {
                    ka kaVar = new ka(0);
                    kaVar.f239b = this.c.f239b + (i2 * 1000);
                    a(kaVar);
                }
                this.c = new ka(i);
                a(this.c);
            }
        }
    }

    public final void a(ka kaVar) {
        if (this.f242a.size() < this.f243b) {
            this.f242a.add(kaVar);
        }
        if (this.f242a.size() == this.f243b) {
            this.f242a.remove();
            this.f242a.add(kaVar);
        }
    }

    public void b() {
        synchronized (this) {
            this.f242a.clear();
        }
    }
}
