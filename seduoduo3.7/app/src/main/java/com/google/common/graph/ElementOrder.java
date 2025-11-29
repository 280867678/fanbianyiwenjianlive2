package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import java.util.Comparator;

@Beta
/* loaded from: classes2.dex */
public final class ElementOrder<T> {

    /* renamed from: a */
    public final Type f25760a;

    /* renamed from: b */
    public final Comparator<T> f25761b;

    /* renamed from: com.google.common.graph.ElementOrder$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C37751 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25762a = new int[Type.values().length];

        static {
            try {
                f25762a[Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25762a[Type.INSERTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25762a[Type.SORTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public enum Type {
        UNORDERED,
        INSERTION,
        SORTED
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElementOrder)) {
            return false;
        }
        ElementOrder elementOrder = (ElementOrder) obj;
        return this.f25760a == elementOrder.f25760a && Objects.m19052a(this.f25761b, elementOrder.f25761b);
    }

    public int hashCode() {
        return Objects.m19051a(this.f25760a, this.f25761b);
    }

    public String toString() {
        MoreObjects.ToStringHelper a = MoreObjects.m19062a(this).m19055a("type", this.f25760a);
        Comparator<T> comparator = this.f25761b;
        if (comparator != null) {
            a.m19055a("comparator", comparator);
        }
        return a.toString();
    }
}
