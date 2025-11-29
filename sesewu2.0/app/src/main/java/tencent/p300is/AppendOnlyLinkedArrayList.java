package tencent.p300is;

/* renamed from: tencent.is.a */
/* loaded from: classes.dex */
public class AppendOnlyLinkedArrayList<T> {

    /* renamed from: a */
    public final Object[] f10991a;

    /* renamed from: b */
    public Object[] f10992b;

    /* renamed from: c */
    public int f10993c;

    public AppendOnlyLinkedArrayList(int i) {
        Object[] objArr = new Object[i + 1];
        this.f10991a = objArr;
        this.f10992b = objArr;
    }

    /* renamed from: a */
    public void m8072a(T t) {
        int i = this.f10993c;
        if (i == 4) {
            Object[] objArr = new Object[5];
            this.f10992b[4] = objArr;
            this.f10992b = objArr;
            i = 0;
        }
        this.f10992b[i] = t;
        this.f10993c = i + 1;
    }
}
