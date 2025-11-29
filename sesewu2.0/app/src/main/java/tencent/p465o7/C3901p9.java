package tencent.p465o7;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.p9 */
/* loaded from: classes.dex */
public final class C3901p9 implements Iterator {

    /* renamed from: a */
    public int f16009a = -1;

    /* renamed from: b */
    public boolean f16010b;

    /* renamed from: c */
    public Iterator f16011c;

    /* renamed from: d */
    public final /* synthetic */ C3931r9 f16012d;

    /* renamed from: a */
    public final Iterator m5807a() {
        if (this.f16011c == null) {
            this.f16011c = this.f16012d.f16050c.entrySet().iterator();
        }
        return this.f16011c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f16009a + 1 >= this.f16012d.f16049b.size()) {
            return !this.f16012d.f16050c.isEmpty() && m5807a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f16010b = true;
        int i = this.f16009a + 1;
        this.f16009a = i;
        if (i < this.f16012d.f16049b.size()) {
            return (Map.Entry) this.f16012d.f16049b.get(this.f16009a);
        }
        return (Map.Entry) m5807a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f16010b) {
            this.f16010b = false;
            C3931r9 r9Var = this.f16012d;
            int i = C3931r9.f16047g;
            r9Var.m5731h();
            if (this.f16009a < this.f16012d.f16049b.size()) {
                C3931r9 r9Var2 = this.f16012d;
                int i2 = this.f16009a;
                this.f16009a = i2 - 1;
                r9Var2.m5733f(i2);
                return;
            }
            m5807a().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
