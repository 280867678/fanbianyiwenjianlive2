package tencent.p465o7;

import java.io.Serializable;
import java.util.Objects;
import javax.annotation.CheckForNull;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.h6 */
/* loaded from: classes.dex */
public final class C3778h6 implements Serializable, AbstractC3763g6 {

    /* renamed from: a */
    public volatile transient boolean f15688a;
    @CheckForNull

    /* renamed from: b */
    public transient Object f15689b;
    public final AbstractC3763g6 zza;

    public C3778h6(AbstractC3763g6 g6Var) {
        Objects.requireNonNull(g6Var);
        this.zza = g6Var;
    }

    @Override // tencent.p465o7.AbstractC3763g6
    /* renamed from: c */
    public final Object mo5443c() {
        if (!this.f15688a) {
            synchronized (this) {
                if (!this.f15688a) {
                    Object c = this.zza.mo5443c();
                    this.f15689b = c;
                    this.f15688a = true;
                    return c;
                }
            }
        }
        return this.f15689b;
    }

    public final String toString() {
        Object obj;
        if (this.f15688a) {
            String valueOf = String.valueOf(this.f15689b);
            obj = outline.m3652N(new StringBuilder(valueOf.length() + 25), "<supplier that returned ", valueOf, ">");
        } else {
            obj = this.zza;
        }
        String valueOf2 = String.valueOf(obj);
        return outline.m3652N(new StringBuilder(valueOf2.length() + 19), "Suppliers.memoize(", valueOf2, ")");
    }
}
