package com.android.dex;

/* loaded from: classes.dex */
public final class TableOfContents {

    /* renamed from: a */
    public final Section f9145a = new Section(0);

    /* renamed from: b */
    public final Section f9146b = new Section(1);

    /* renamed from: c */
    public final Section f9147c = new Section(2);

    /* renamed from: d */
    public final Section f9148d = new Section(3);

    /* renamed from: e */
    public final Section f9149e = new Section(4);

    /* renamed from: f */
    public final Section f9150f = new Section(5);

    /* renamed from: g */
    public final Section f9151g = new Section(6);

    /* renamed from: h */
    public final Section f9152h = new Section(7);

    /* renamed from: i */
    public final Section f9153i = new Section(8);

    /* renamed from: j */
    public final Section f9154j = new Section(4096);

    /* renamed from: k */
    public final Section f9155k = new Section(4097);

    /* renamed from: l */
    public final Section f9156l = new Section(4098);

    /* renamed from: m */
    public final Section f9157m = new Section(4099);

    /* renamed from: n */
    public final Section f9158n = new Section(8192);

    /* renamed from: o */
    public final Section f9159o = new Section(8193);

    /* renamed from: p */
    public final Section f9160p = new Section(8194);

    /* renamed from: q */
    public final Section f9161q = new Section(8195);

    /* renamed from: r */
    public final Section f9162r = new Section(8196);

    /* renamed from: s */
    public final Section f9163s = new Section(8197);

    /* renamed from: t */
    public final Section f9164t = new Section(8198);

    /* renamed from: u */
    public final Section[] f9165u = {this.f9145a, this.f9146b, this.f9147c, this.f9148d, this.f9149e, this.f9150f, this.f9151g, this.f9154j, this.f9152h, this.f9153i, this.f9155k, this.f9156l, this.f9157m, this.f9158n, this.f9159o, this.f9160p, this.f9161q, this.f9162r, this.f9163s, this.f9164t};

    /* renamed from: v */
    public byte[] f9166v = new byte[20];

    /* loaded from: classes.dex */
    public static class Section implements Comparable<Section> {

        /* renamed from: a */
        public final short f9167a;

        /* renamed from: b */
        public int f9168b = 0;

        /* renamed from: c */
        public int f9169c = -1;

        /* renamed from: d */
        public int f9170d = 0;

        public Section(int i) {
            this.f9167a = (short) i;
        }

        /* renamed from: a */
        public boolean m35152a() {
            return this.f9168b > 0;
        }

        public String toString() {
            return String.format("Section[type=%#x,off=%#x,size=%#x]", Short.valueOf(this.f9167a), Integer.valueOf(this.f9169c), Integer.valueOf(this.f9168b));
        }

        /* renamed from: a */
        public int compareTo(Section section) {
            int i = this.f9169c;
            int i2 = section.f9169c;
            if (i != i2) {
                return i < i2 ? -1 : 1;
            }
            return 0;
        }
    }
}
