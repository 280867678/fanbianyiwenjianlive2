package com.google.p277a.p280b.p281a;

/* renamed from: com.google.a.b.a.b */
/* loaded from: classes.dex */
public enum Mode {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);
    

    /* renamed from: k */
    private final int[] f15042k;

    /* renamed from: l */
    private final int f15043l;

    Mode(int[] iArr, int i) {
        this.f15042k = iArr;
        this.f15043l = i;
    }

    /* renamed from: a */
    public int m9790a(C3034c cVar) {
        int a = cVar.m9789a();
        return this.f15042k[a <= 9 ? (char) 0 : a <= 26 ? (char) 1 : (char) 2];
    }

    /* renamed from: a */
    public int m9791a() {
        return this.f15043l;
    }
}
