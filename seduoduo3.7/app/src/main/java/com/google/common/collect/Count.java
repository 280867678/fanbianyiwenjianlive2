package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Count implements Serializable {

    /* renamed from: a */
    public int f24899a;

    public boolean equals(Object obj) {
        return (obj instanceof Count) && ((Count) obj).f24899a == this.f24899a;
    }

    public int hashCode() {
        return this.f24899a;
    }

    public String toString() {
        return Integer.toString(this.f24899a);
    }
}
