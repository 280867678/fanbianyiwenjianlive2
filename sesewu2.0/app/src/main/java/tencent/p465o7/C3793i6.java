package tencent.p465o7;

import java.util.Objects;
import javax.annotation.CheckForNull;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.i6 */
/* loaded from: classes.dex */
public final class C3793i6 implements AbstractC3763g6 {
    @CheckForNull

    /* renamed from: a */
    public volatile AbstractC3763g6 f15713a;

    /* renamed from: b */
    public volatile boolean f15714b;
    @CheckForNull

    /* renamed from: c */
    public Object f15715c;

    public C3793i6(AbstractC3763g6 g6Var) {
        Objects.requireNonNull(g6Var);
        this.f15713a = g6Var;
    }

    @Override // tencent.p465o7.AbstractC3763g6
    /* renamed from: c */
    public final Object mo5443c() {
        if (!this.f15714b) {
            synchronized (this) {
                if (!this.f15714b) {
                    AbstractC3763g6 g6Var = this.f15713a;
                    g6Var.getClass();
                    Object c = g6Var.mo5443c();
                    this.f15715c = c;
                    this.f15714b = true;
                    this.f15713a = null;
                    return c;
                }
            }
        }
        return this.f15715c;
    }

    public final String toString() {
        Object obj = this.f15713a;
        if (obj == null) {
            String valueOf = String.valueOf(this.f15715c);
            obj = outline.m3652N(new StringBuilder(valueOf.length() + 25), "<supplier that returned ", valueOf, ">");
        }
        String obj2 = obj.toString();
        return outline.m3652N(new StringBuilder(obj2.length() + 19), "Suppliers.memoize(", obj2, ")");
    }
}
