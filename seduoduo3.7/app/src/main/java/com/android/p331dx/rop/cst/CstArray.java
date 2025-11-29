package com.android.p331dx.rop.cst;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.rop.cst.CstArray */
/* loaded from: classes.dex */
public class CstArray extends Constant {

    /* renamed from: a */
    public final List f10770a;

    public CstArray(List list) {
        if (list != null) {
            list.m33271p();
            this.f10770a = list;
            return;
        }
        throw new NullPointerException("list == null");
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return this.f10770a.compareTo(((CstArray) constant).f10770a);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10770a.m33321a("{", ", ", "}");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CstArray)) {
            return false;
        }
        return this.f10770a.equals(((CstArray) obj).f10770a);
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "array";
    }

    public int hashCode() {
        return this.f10770a.hashCode();
    }

    /* renamed from: i */
    public List m33841i() {
        return this.f10770a;
    }

    public String toString() {
        return this.f10770a.m33319b("array{", ", ", "}");
    }

    /* renamed from: com.android.dx.rop.cst.CstArray$List */
    /* loaded from: classes.dex */
    public static final class List extends FixedSizeList implements Comparable<List> {
        public List(int i) {
            super(i);
        }

        /* renamed from: a */
        public int compareTo(List list) {
            int size = size();
            int size2 = list.size();
            int i = size < size2 ? size : size2;
            for (int i2 = 0; i2 < i; i2++) {
                int a = ((Constant) m33318c(i2)).compareTo((Constant) list.m33318c(i2));
                if (a != 0) {
                    return a;
                }
            }
            if (size < size2) {
                return -1;
            }
            return size > size2 ? 1 : 0;
        }

        public Constant get(int i) {
            return (Constant) m33318c(i);
        }

        /* renamed from: a */
        public void m33840a(int i, Constant constant) {
            m33322a(i, (Object) constant);
        }
    }
}
