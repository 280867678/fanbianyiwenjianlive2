package d.c.b.a.e;

import d.c.b.a.f.a;
import d.c.b.a.g.e;

/* compiled from: DefaultRetryPolicy.java */
/* loaded from: classes.dex */
public class h implements e {

    /* renamed from: a  reason: collision with root package name */
    private int f7412a;

    /* renamed from: b  reason: collision with root package name */
    private int f7413b;

    /* renamed from: c  reason: collision with root package name */
    private int f7414c;

    /* renamed from: d  reason: collision with root package name */
    private final float f7415d;

    public h() {
        this(2500, 1, 1.0f);
    }

    public h a(int i2) {
        this.f7412a = i2;
        return this;
    }

    public h b(int i2) {
        this.f7414c = i2;
        return this;
    }

    protected boolean c() {
        return this.f7413b <= this.f7414c;
    }

    public h(int i2, int i3, float f2) {
        this.f7412a = i2;
        this.f7414c = i3;
        this.f7415d = f2;
    }

    @Override // d.c.b.a.g.e
    public int a() {
        return this.f7412a;
    }

    @Override // d.c.b.a.g.e
    public int b() {
        return this.f7413b;
    }

    @Override // d.c.b.a.g.e
    public void a(a aVar) throws a {
        this.f7413b++;
        int i2 = this.f7412a;
        this.f7412a = i2 + ((int) (i2 * this.f7415d));
        if (!c()) {
            throw aVar;
        }
    }
}
