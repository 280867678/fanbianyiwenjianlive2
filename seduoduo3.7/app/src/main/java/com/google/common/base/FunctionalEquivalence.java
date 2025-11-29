package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

@Beta
@GwtCompatible
/* loaded from: classes.dex */
public final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {

    /* renamed from: a */
    public final Function<F, ? extends T> f24419a;

    /* renamed from: b */
    public final Equivalence<T> f24420b;

    @Override // com.google.common.base.Equivalence
    /* renamed from: a */
    public boolean mo19044a(F f, F f2) {
        return this.f24420b.m19096b(this.f24419a.apply(f), this.f24419a.apply(f2));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FunctionalEquivalence)) {
            return false;
        }
        FunctionalEquivalence functionalEquivalence = (FunctionalEquivalence) obj;
        return this.f24419a.equals(functionalEquivalence.f24419a) && this.f24420b.equals(functionalEquivalence.f24420b);
    }

    public int hashCode() {
        return Objects.m19051a(this.f24419a, this.f24420b);
    }

    public String toString() {
        return this.f24420b + ".onResultOf(" + this.f24419a + ")";
    }

    @Override // com.google.common.base.Equivalence
    /* renamed from: a */
    public int mo19045a(F f) {
        return this.f24420b.m19097b(this.f24419a.apply(f));
    }
}
