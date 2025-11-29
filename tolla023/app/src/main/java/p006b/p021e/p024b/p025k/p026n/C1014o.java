package p006b.p021e.p024b.p025k.p026n;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.p025k.C0977b;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;

/* renamed from: b.e.b.k.n.o */
/* loaded from: classes.dex */
public class C1014o {

    /* renamed from: a */
    static int f5366a;

    /* renamed from: c */
    int f5368c;

    /* renamed from: e */
    int f5370e;

    /* renamed from: b */
    ArrayList<C0982e> f5367b = new ArrayList<>();

    /* renamed from: d */
    boolean f5369d = false;

    /* renamed from: f */
    ArrayList<C1015a> f5371f = null;

    /* renamed from: g */
    private int f5372g = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.k.n.o$a */
    /* loaded from: classes.dex */
    public class C1015a {

        /* renamed from: a */
        WeakReference<C0982e> f5373a;

        /* renamed from: b */
        int f5374b;

        /* renamed from: c */
        int f5375c;

        /* renamed from: d */
        int f5376d;

        /* renamed from: e */
        int f5377e;

        /* renamed from: f */
        int f5378f;

        /* renamed from: g */
        int f5379g;

        public C1015a(C0982e c0982e, C0964d c0964d, int i) {
            this.f5373a = new WeakReference<>(c0982e);
            this.f5374b = c0964d.m23459x(c0982e.f5143K);
            this.f5375c = c0964d.m23459x(c0982e.f5145L);
            this.f5376d = c0964d.m23459x(c0982e.f5147M);
            this.f5377e = c0964d.m23459x(c0982e.f5149N);
            this.f5378f = c0964d.m23459x(c0982e.f5150O);
            this.f5379g = i;
        }
    }

    public C1014o(int i) {
        this.f5368c = -1;
        this.f5370e = 0;
        int i2 = f5366a;
        f5366a = i2 + 1;
        this.f5368c = i2;
        this.f5370e = i;
    }

    /* renamed from: e */
    private String m23093e() {
        int i = this.f5370e;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    /* renamed from: j */
    private int m23088j(C0964d c0964d, ArrayList<C0982e> arrayList, int i) {
        int m23459x;
        C0979d c0979d;
        C0985f c0985f = (C0985f) arrayList.get(0).m23358L();
        c0964d.m23483D();
        c0985f.mo23195g(c0964d, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).mo23195g(c0964d, false);
        }
        if (i == 0 && c0985f.f5225Y0 > 0) {
            C0977b.m23405b(c0985f, c0964d, arrayList, 0);
        }
        if (i == 1 && c0985f.f5226Z0 > 0) {
            C0977b.m23405b(c0985f, c0964d, arrayList, 1);
        }
        try {
            c0964d.m23457z();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f5371f = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f5371f.add(new C1015a(arrayList.get(i3), c0964d, i));
        }
        if (i == 0) {
            m23459x = c0964d.m23459x(c0985f.f5143K);
            c0979d = c0985f.f5147M;
        } else {
            m23459x = c0964d.m23459x(c0985f.f5145L);
            c0979d = c0985f.f5149N;
        }
        int m23459x2 = c0964d.m23459x(c0979d);
        c0964d.m23483D();
        return m23459x2 - m23459x;
    }

    /* renamed from: a */
    public boolean m23097a(C0982e c0982e) {
        if (this.f5367b.contains(c0982e)) {
            return false;
        }
        this.f5367b.add(c0982e);
        return true;
    }

    /* renamed from: b */
    public void m23096b(ArrayList<C1014o> arrayList) {
        int size = this.f5367b.size();
        if (this.f5372g != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                C1014o c1014o = arrayList.get(i);
                if (this.f5372g == c1014o.f5368c) {
                    m23091g(this.f5370e, c1014o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: c */
    public int m23095c() {
        return this.f5368c;
    }

    /* renamed from: d */
    public int m23094d() {
        return this.f5370e;
    }

    /* renamed from: f */
    public int m23092f(C0964d c0964d, int i) {
        if (this.f5367b.size() == 0) {
            return 0;
        }
        return m23088j(c0964d, this.f5367b, i);
    }

    /* renamed from: g */
    public void m23091g(int i, C1014o c1014o) {
        Iterator<C0982e> it = this.f5367b.iterator();
        while (it.hasNext()) {
            C0982e next = it.next();
            c1014o.m23097a(next);
            int m23095c = c1014o.m23095c();
            if (i == 0) {
                next.f5146L0 = m23095c;
            } else {
                next.f5148M0 = m23095c;
            }
        }
        this.f5372g = c1014o.f5368c;
    }

    /* renamed from: h */
    public void m23090h(boolean z) {
        this.f5369d = z;
    }

    /* renamed from: i */
    public void m23089i(int i) {
        this.f5370e = i;
    }

    public String toString() {
        Iterator<C0982e> it;
        String str = m23093e() + " [" + this.f5368c + "] <";
        while (this.f5367b.iterator().hasNext()) {
            str = str + " " + it.next().m23297u();
        }
        return str + " >";
    }
}
