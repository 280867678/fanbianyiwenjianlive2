package com.android.p331dx.rop.code;

import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.rop.code.SourcePosition */
/* loaded from: classes.dex */
public final class SourcePosition {

    /* renamed from: a */
    public static final SourcePosition f10762a = new SourcePosition(null, -1, -1);

    /* renamed from: b */
    public final CstString f10763b;

    /* renamed from: c */
    public final int f10764c;

    /* renamed from: d */
    public final int f10765d;

    public SourcePosition(CstString cstString, int i, int i2) {
        if (i < -1) {
            throw new IllegalArgumentException("address < -1");
        } else if (i2 >= -1) {
            this.f10763b = cstString;
            this.f10764c = i;
            this.f10765d = i2;
        } else {
            throw new IllegalArgumentException("line < -1");
        }
    }

    /* renamed from: a */
    public boolean m33856a(SourcePosition sourcePosition) {
        return this.f10765d == sourcePosition.f10765d;
    }

    /* renamed from: b */
    public boolean m33855b(SourcePosition sourcePosition) {
        CstString cstString;
        CstString cstString2;
        return this.f10765d == sourcePosition.f10765d && ((cstString = this.f10763b) == (cstString2 = sourcePosition.f10763b) || (cstString != null && cstString.equals(cstString2)));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SourcePosition)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        SourcePosition sourcePosition = (SourcePosition) obj;
        return this.f10764c == sourcePosition.f10764c && m33855b(sourcePosition);
    }

    public int hashCode() {
        return this.f10763b.hashCode() + this.f10764c + this.f10765d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(50);
        CstString cstString = this.f10763b;
        if (cstString != null) {
            sb.append(cstString.mo33264c());
            sb.append(":");
        }
        int i = this.f10765d;
        if (i >= 0) {
            sb.append(i);
        }
        sb.append('@');
        int i2 = this.f10764c;
        if (i2 < 0) {
            sb.append("????");
        } else {
            sb.append(Hex.m33308e(i2));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public int m33857a() {
        return this.f10765d;
    }
}
