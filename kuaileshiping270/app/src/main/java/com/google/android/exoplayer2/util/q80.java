package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public class q80 implements r80 {
    public int OooO0Oo;
    public int OooO0o0;

    public int OooO00o() {
        return (this.OooO0o0 - this.OooO0Oo) + 1;
    }

    @Override // com.google.android.exoplayer2.util.r80
    public int OooO0o() {
        return this.OooO0o0;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof r80)) {
            return -1;
        }
        r80 r80Var = (r80) obj;
        int start = this.OooO0Oo - r80Var.getStart();
        return start != 0 ? start : this.OooO0o0 - r80Var.OooO0o();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r80)) {
            return false;
        }
        r80 r80Var = (r80) obj;
        return this.OooO0Oo == r80Var.getStart() && this.OooO0o0 == r80Var.OooO0o();
    }

    @Override // com.google.android.exoplayer2.util.r80
    public int getStart() {
        return this.OooO0Oo;
    }

    public int hashCode() {
        return (this.OooO0Oo % 100) + (this.OooO0o0 % 100);
    }

    public String toString() {
        return this.OooO0Oo + ":" + this.OooO0o0;
    }
}
