package p006b.p021e.p024b.p025k.p026n;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.p025k.C0951b;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.C0959f;

/* renamed from: b.e.b.k.n.o */
/* loaded from: classes.dex */
public class C0988o {

    /* renamed from: a */
    static int f5375a;

    /* renamed from: c */
    int f5377c;

    /* renamed from: e */
    int f5379e;

    /* renamed from: b */
    ArrayList<C0956e> f5376b = new ArrayList<>();

    /* renamed from: d */
    boolean f5378d = false;

    /* renamed from: f */
    ArrayList<C0989a> f5380f = null;

    /* renamed from: g */
    private int f5381g = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.o$a */
    /* loaded from: classes.dex */
    public class C0989a {

        /* renamed from: a */
        WeakReference<C0956e> f5382a;

        /* renamed from: b */
        int f5383b;

        /* renamed from: c */
        int f5384c;

        /* renamed from: d */
        int f5385d;

        /* renamed from: e */
        int f5386e;

        /* renamed from: f */
        int f5387f;

        /* renamed from: g */
        int f5388g;

        public C0989a(C0956e c0956e, C0938d c0938d, int i) {
            this.f5382a = new WeakReference<>(c0956e);
            this.f5383b = c0938d.mo5514x(c0956e.f5152K);
            this.f5384c = c0938d.mo5514x(c0956e.f5154L);
            this.f5385d = c0938d.mo5514x(c0956e.f5156M);
            this.f5386e = c0938d.mo5514x(c0956e.f5158N);
            this.f5387f = c0938d.mo5514x(c0956e.f5159O);
            this.f5388g = i;
        }
    }

    public C0988o(int i) {
        this.f5377c = -1;
        this.f5379e = 0;
        int i2 = f5375a;
        f5375a = i2 + 1;
        this.f5377c = i2;
        this.f5379e = i;
    }

    /* renamed from: e */
    private String m5733e() {
        int i = this.f5379e;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    /* renamed from: j */
    private int m5734j(C0938d c0938d, ArrayList<C0956e> arrayList, int i) {
        int mo5514x;
        C0953d c0953d;
        C0959f c0959f = (C0959f) arrayList.get(0).mo5597L();
        c0938d.mo5496D();
        c0959f.mo5537g(c0938d, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).mo5537g(c0938d, false);
        }
        if (i == 0 && c0959f.f5234Y0 > 0) {
            C0951b.m5376b(c0959f, c0938d, arrayList, 0);
        }
        if (i == 1 && c0959f.f5235Z0 > 0) {
            C0951b.m5376b(c0959f, c0938d, arrayList, 1);
        }
        try {
            c0938d.mo5515z();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f5380f = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f5380f.add(new C0989a(arrayList.get(i3), c0938d, i));
        }
        if (i == 0) {
            mo5514x = c0938d.mo5514x(c0959f.f5152K);
            c0953d = c0959f.f5156M;
        } else {
            mo5514x = c0938d.mo5514x(c0959f.f5154L);
            c0953d = c0959f.f5158N;
        }
        int mo5514x2 = c0938d.mo5514x(c0953d);
        c0938d.mo5496D();
        return mo5514x2 - mo5514x;
    }

    /* renamed from: a */
    public boolean mo5793a(C0956e c0956e) {
        if (this.f5376b.contains(c0956e)) {
            return false;
        }
        this.f5376b.add(c0956e);
        return true;
    }

    /* renamed from: b */
    public void mo5794b(ArrayList<C0988o> arrayList) {
        int size = this.f5376b.size();
        if (this.f5381g != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                C0988o c0988o = arrayList.get(i);
                if (this.f5381g == c0988o.f5377c) {
                    mo5798g(this.f5379e, c0988o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: c */
    public int mo5795c() {
        return this.f5377c;
    }

    /* renamed from: d */
    public int mo5796d() {
        return this.f5379e;
    }

    /* renamed from: f */
    public int mo5797f(C0938d c0938d, int i) {
        if (this.f5376b.size() == 0) {
            return 0;
        }
        return m5734j(c0938d, this.f5376b, i);
    }

    /* renamed from: g */
    public void mo5798g(int i, C0988o c0988o) {
        Iterator<C0956e> it = this.f5376b.iterator();
        while (it.hasNext()) {
            C0956e next = it.next();
            c0988o.mo5793a(next);
            int mo5795c = c0988o.mo5795c();
            if (i == 0) {
                next.f5155L0 = mo5795c;
            } else {
                next.f5157M0 = mo5795c;
            }
        }
        this.f5381g = c0988o.f5377c;
    }

    /* renamed from: h */
    public void mo5799h(boolean z) {
        this.f5378d = z;
    }

    /* renamed from: i */
    public void mo5800i(int i) {
        this.f5379e = i;
    }

    public String toString() {
        Iterator<C0956e> it;
        String str = m5733e() + " [" + this.f5377c + "] <";
        while (this.f5376b.iterator().hasNext()) {
            str = str + " " + it.next().mo5660u();
        }
        return str + " >";
    }
}
