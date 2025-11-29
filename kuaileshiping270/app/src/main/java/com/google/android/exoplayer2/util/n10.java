package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class n10 extends a30 implements x00 {
    @Override // com.google.android.exoplayer2.util.x00
    public n10 OooO0OO() {
        return this;
    }

    public final String OooOOo(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        Object OooOO0 = OooOO0();
        if (OooOO0 != null) {
            boolean z = true;
            for (c30 c30Var = (c30) OooOO0; !C1907tw.OooO00o(c30Var, this); c30Var = c30Var.OooOO0O()) {
                if (c30Var instanceof i10) {
                    i10 i10Var = (i10) c30Var;
                    if (z) {
                        z = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(i10Var);
                }
            }
            sb.append("]");
            String sb2 = sb.toString();
            C1907tw.OooO0Oo(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    @Override // com.google.android.exoplayer2.util.x00
    public boolean isActive() {
        return true;
    }

    @Override // com.google.android.exoplayer2.util.c30
    public String toString() {
        return c00.OooO0OO() ? OooOOo("Active") : super.toString();
    }
}
