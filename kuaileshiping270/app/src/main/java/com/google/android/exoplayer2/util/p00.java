package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class p00 implements x00 {
    public final boolean OooO0Oo;

    public p00(boolean z) {
        this.OooO0Oo = z;
    }

    @Override // com.google.android.exoplayer2.util.x00
    public n10 OooO0OO() {
        return null;
    }

    @Override // com.google.android.exoplayer2.util.x00
    public boolean isActive() {
        return this.OooO0Oo;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
