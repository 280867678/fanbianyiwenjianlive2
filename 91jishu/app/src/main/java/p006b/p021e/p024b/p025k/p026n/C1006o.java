package p006b.p021e.p024b.p025k.p026n;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.p025k.C0969b;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.C0977f;

/* renamed from: b.e.b.k.n.o */
/* loaded from: classes.dex */
public class C1006o {

    /* renamed from: a */
    static int f5381a;

    /* renamed from: c */
    int f5383c;

    /* renamed from: e */
    int f5385e;

    /* renamed from: b */
    ArrayList<C0974e> f5382b = new ArrayList<>();

    /* renamed from: d */
    boolean f5384d = false;

    /* renamed from: f */
    ArrayList<C1007a> f5386f = null;

    /* renamed from: g */
    private int f5387g = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.o$a */
    /* loaded from: classes.dex */
    public class C1007a {

        /* renamed from: a */
        WeakReference<C0974e> f5388a;

        /* renamed from: b */
        int f5389b;

        /* renamed from: c */
        int f5390c;

        /* renamed from: d */
        int f5391d;

        /* renamed from: e */
        int f5392e;

        /* renamed from: f */
        int f5393f;

        /* renamed from: g */
        int f5394g;

        public C1007a(C0974e c0974e, C0956d c0956d, int i) {
            this.f5388a = new WeakReference<>(c0974e);
            this.f5389b = c0956d.m22414x(c0974e.f5158K);
            this.f5390c = c0956d.m22414x(c0974e.f5160L);
            this.f5391d = c0956d.m22414x(c0974e.f5162M);
            this.f5392e = c0956d.m22414x(c0974e.f5164N);
            this.f5393f = c0956d.m22414x(c0974e.f5165O);
            this.f5394g = i;
        }
    }

    public C1006o(int i) {
        this.f5383c = -1;
        this.f5385e = 0;
        int i2 = f5381a;
        f5381a = i2 + 1;
        this.f5383c = i2;
        this.f5385e = i;
    }

    /* renamed from: e */
    private String m22048e() {
        int i = this.f5385e;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    /* renamed from: j */
    private int m22043j(C0956d c0956d, ArrayList<C0974e> arrayList, int i) {
        int m22414x;
        C0971d c0971d;
        C0977f c0977f = (C0977f) arrayList.get(0).m22313L();
        c0956d.m22438D();
        c0977f.mo22150g(c0956d, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).mo22150g(c0956d, false);
        }
        if (i == 0 && c0977f.f5240Y0 > 0) {
            C0969b.m22360b(c0977f, c0956d, arrayList, 0);
        }
        if (i == 1 && c0977f.f5241Z0 > 0) {
            C0969b.m22360b(c0977f, c0956d, arrayList, 1);
        }
        try {
            c0956d.m22412z();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f5386f = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f5386f.add(new C1007a(arrayList.get(i3), c0956d, i));
        }
        if (i == 0) {
            m22414x = c0956d.m22414x(c0977f.f5158K);
            c0971d = c0977f.f5162M;
        } else {
            m22414x = c0956d.m22414x(c0977f.f5160L);
            c0971d = c0977f.f5164N;
        }
        int m22414x2 = c0956d.m22414x(c0971d);
        c0956d.m22438D();
        return m22414x2 - m22414x;
    }

    /* renamed from: a */
    public boolean m22052a(C0974e c0974e) {
        if (this.f5382b.contains(c0974e)) {
            return false;
        }
        this.f5382b.add(c0974e);
        return true;
    }

    /* renamed from: b */
    public void m22051b(ArrayList<C1006o> arrayList) {
        int size = this.f5382b.size();
        if (this.f5387g != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                C1006o c1006o = arrayList.get(i);
                if (this.f5387g == c1006o.f5383c) {
                    m22046g(this.f5385e, c1006o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: c */
    public int m22050c() {
        return this.f5383c;
    }

    /* renamed from: d */
    public int m22049d() {
        return this.f5385e;
    }

    /* renamed from: f */
    public int m22047f(C0956d c0956d, int i) {
        if (this.f5382b.size() == 0) {
            return 0;
        }
        return m22043j(c0956d, this.f5382b, i);
    }

    /* renamed from: g */
    public void m22046g(int i, C1006o c1006o) {
        Iterator<C0974e> it = this.f5382b.iterator();
        while (it.hasNext()) {
            C0974e next = it.next();
            c1006o.m22052a(next);
            int m22050c = c1006o.m22050c();
            if (i == 0) {
                next.f5161L0 = m22050c;
            } else {
                next.f5163M0 = m22050c;
            }
        }
        this.f5387g = c1006o.f5383c;
    }

    /* renamed from: h */
    public void m22045h(boolean z) {
        this.f5384d = z;
    }

    /* renamed from: i */
    public void m22044i(int i) {
        this.f5385e = i;
    }

    public String toString() {
        Iterator<C0974e> it;
        String str = m22048e() + " [" + this.f5383c + "] <";
        while (this.f5382b.iterator().hasNext()) {
            str = str + " " + it.next().m22252u();
        }
        return str + " >";
    }
}
