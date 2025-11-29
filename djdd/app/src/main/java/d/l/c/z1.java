package d.l.c;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class z1 extends t1 {
    t1 o;
    final /* synthetic */ t1 p;
    final /* synthetic */ x1 q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(x1 x1Var, String str, t1 t1Var) {
        super(str);
        this.q = x1Var;
        this.p = t1Var;
        t1 t1Var2 = this.p;
        this.o = t1Var2;
        this.f10861d = this.f10861d;
        if (t1Var2 != null) {
            this.f10865h = t1Var2.f10865h;
        }
    }

    @Override // d.l.c.t1
    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        if (this.o != null) {
            arrayList.addAll(this.o.a(true));
        }
        synchronized (x1.f10988i) {
            t1 t1Var = x1.f10988i.get(this.f10861d);
            if (t1Var != null) {
                Iterator<String> it = t1Var.a(true).iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (arrayList.indexOf(next) == -1) {
                        arrayList.add(next);
                    }
                }
                arrayList.remove(this.f10861d);
                arrayList.add(this.f10861d);
            }
        }
        return arrayList;
    }

    @Override // d.l.c.t1
    public synchronized void a(String str, s1 s1Var) {
        if (this.o != null) {
            this.o.a(str, s1Var);
        }
    }

    @Override // d.l.c.t1
    public boolean b() {
        return false;
    }
}
