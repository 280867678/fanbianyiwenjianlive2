package com.google.p277a.p280b.p281a;

import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import io.agora.rtc.Constants;

/* compiled from: Version.java */
/* renamed from: com.google.a.b.a.c */
/* loaded from: classes.dex */
public final class C3034c {

    /* renamed from: a */
    private static final int[] f15044a = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: b */
    private static final C3034c[] f15045b = m9784d();

    /* renamed from: c */
    private final int f15046c;

    /* renamed from: d */
    private final int[] f15047d;

    /* renamed from: e */
    private final C3036b[] f15048e;

    /* renamed from: f */
    private final int f15049f;

    private C3034c(int i, int[] iArr, C3036b... bVarArr) {
        C3035a[] d;
        this.f15046c = i;
        this.f15047d = iArr;
        this.f15048e = bVarArr;
        int a = bVarArr[0].m9781a();
        int i2 = 0;
        for (C3035a aVar : bVarArr[0].m9778d()) {
            i2 += aVar.m9783a() * (aVar.m9782b() + a);
        }
        this.f15049f = i2;
    }

    /* renamed from: a */
    public int m9789a() {
        return this.f15046c;
    }

    /* renamed from: b */
    public int m9786b() {
        return this.f15049f;
    }

    /* renamed from: c */
    public int m9785c() {
        return (this.f15046c * 4) + 17;
    }

    /* renamed from: a */
    public C3036b m9787a(ErrorCorrectionLevel aVar) {
        return this.f15048e[aVar.ordinal()];
    }

    /* renamed from: a */
    public static C3034c m9788a(int i) {
        if (i > 0 && i <= 40) {
            return f15045b[i - 1];
        }
        throw new IllegalArgumentException();
    }

    /* compiled from: Version.java */
    /* renamed from: com.google.a.b.a.c$b */
    /* loaded from: classes.dex */
    public static final class C3036b {

        /* renamed from: a */
        private final int f15052a;

        /* renamed from: b */
        private final C3035a[] f15053b;

        C3036b(int i, C3035a... aVarArr) {
            this.f15052a = i;
            this.f15053b = aVarArr;
        }

        /* renamed from: a */
        public int m9781a() {
            return this.f15052a;
        }

        /* renamed from: b */
        public int m9780b() {
            int i = 0;
            for (C3035a aVar : this.f15053b) {
                i += aVar.m9783a();
            }
            return i;
        }

        /* renamed from: c */
        public int m9779c() {
            return this.f15052a * m9780b();
        }

        /* renamed from: d */
        public C3035a[] m9778d() {
            return this.f15053b;
        }
    }

    /* compiled from: Version.java */
    /* renamed from: com.google.a.b.a.c$a */
    /* loaded from: classes.dex */
    public static final class C3035a {

        /* renamed from: a */
        private final int f15050a;

        /* renamed from: b */
        private final int f15051b;

        C3035a(int i, int i2) {
            this.f15050a = i;
            this.f15051b = i2;
        }

        /* renamed from: a */
        public int m9783a() {
            return this.f15050a;
        }

        /* renamed from: b */
        public int m9782b() {
            return this.f15051b;
        }
    }

    public String toString() {
        return String.valueOf(this.f15046c);
    }

    /* renamed from: d */
    private static C3034c[] m9784d() {
        return new C3034c[]{new C3034c(1, new int[0], new C3036b(7, new C3035a(1, 19)), new C3036b(10, new C3035a(1, 16)), new C3036b(13, new C3035a(1, 13)), new C3036b(17, new C3035a(1, 9))), new C3034c(2, new int[]{6, 18}, new C3036b(10, new C3035a(1, 34)), new C3036b(16, new C3035a(1, 28)), new C3036b(22, new C3035a(1, 22)), new C3036b(28, new C3035a(1, 16))), new C3034c(3, new int[]{6, 22}, new C3036b(15, new C3035a(1, 55)), new C3036b(26, new C3035a(1, 44)), new C3036b(18, new C3035a(2, 17)), new C3036b(22, new C3035a(2, 13))), new C3034c(4, new int[]{6, 26}, new C3036b(20, new C3035a(1, 80)), new C3036b(18, new C3035a(2, 32)), new C3036b(26, new C3035a(2, 24)), new C3036b(16, new C3035a(4, 9))), new C3034c(5, new int[]{6, 30}, new C3036b(26, new C3035a(1, 108)), new C3036b(24, new C3035a(2, 43)), new C3036b(18, new C3035a(2, 15), new C3035a(2, 16)), new C3036b(22, new C3035a(2, 11), new C3035a(2, 12))), new C3034c(6, new int[]{6, 34}, new C3036b(18, new C3035a(2, 68)), new C3036b(16, new C3035a(4, 27)), new C3036b(24, new C3035a(4, 19)), new C3036b(28, new C3035a(4, 15))), new C3034c(7, new int[]{6, 22, 38}, new C3036b(20, new C3035a(2, 78)), new C3036b(18, new C3035a(4, 31)), new C3036b(18, new C3035a(2, 14), new C3035a(4, 15)), new C3036b(26, new C3035a(4, 13), new C3035a(1, 14))), new C3034c(8, new int[]{6, 24, 42}, new C3036b(24, new C3035a(2, 97)), new C3036b(22, new C3035a(2, 38), new C3035a(2, 39)), new C3036b(22, new C3035a(4, 18), new C3035a(2, 19)), new C3036b(26, new C3035a(4, 14), new C3035a(2, 15))), new C3034c(9, new int[]{6, 26, 46}, new C3036b(30, new C3035a(2, 116)), new C3036b(22, new C3035a(3, 36), new C3035a(2, 37)), new C3036b(20, new C3035a(4, 16), new C3035a(4, 17)), new C3036b(24, new C3035a(4, 12), new C3035a(4, 13))), new C3034c(10, new int[]{6, 28, 50}, new C3036b(18, new C3035a(2, 68), new C3035a(2, 69)), new C3036b(26, new C3035a(4, 43), new C3035a(1, 44)), new C3036b(24, new C3035a(6, 19), new C3035a(2, 20)), new C3036b(28, new C3035a(6, 15), new C3035a(2, 16))), new C3034c(11, new int[]{6, 30, 54}, new C3036b(20, new C3035a(4, 81)), new C3036b(30, new C3035a(1, 50), new C3035a(4, 51)), new C3036b(28, new C3035a(4, 22), new C3035a(4, 23)), new C3036b(24, new C3035a(3, 12), new C3035a(8, 13))), new C3034c(12, new int[]{6, 32, 58}, new C3036b(24, new C3035a(2, 92), new C3035a(2, 93)), new C3036b(22, new C3035a(6, 36), new C3035a(2, 37)), new C3036b(26, new C3035a(4, 20), new C3035a(6, 21)), new C3036b(28, new C3035a(7, 14), new C3035a(4, 15))), new C3034c(13, new int[]{6, 34, 62}, new C3036b(26, new C3035a(4, 107)), new C3036b(22, new C3035a(8, 37), new C3035a(1, 38)), new C3036b(24, new C3035a(8, 20), new C3035a(4, 21)), new C3036b(22, new C3035a(12, 11), new C3035a(4, 12))), new C3034c(14, new int[]{6, 26, 46, 66}, new C3036b(30, new C3035a(3, 115), new C3035a(1, 116)), new C3036b(24, new C3035a(4, 40), new C3035a(5, 41)), new C3036b(20, new C3035a(11, 16), new C3035a(5, 17)), new C3036b(24, new C3035a(11, 12), new C3035a(5, 13))), new C3034c(15, new int[]{6, 26, 48, 70}, new C3036b(22, new C3035a(5, 87), new C3035a(1, 88)), new C3036b(24, new C3035a(5, 41), new C3035a(5, 42)), new C3036b(30, new C3035a(5, 24), new C3035a(7, 25)), new C3036b(24, new C3035a(11, 12), new C3035a(7, 13))), new C3034c(16, new int[]{6, 26, 50, 74}, new C3036b(24, new C3035a(5, 98), new C3035a(1, 99)), new C3036b(28, new C3035a(7, 45), new C3035a(3, 46)), new C3036b(24, new C3035a(15, 19), new C3035a(2, 20)), new C3036b(30, new C3035a(3, 15), new C3035a(13, 16))), new C3034c(17, new int[]{6, 30, 54, 78}, new C3036b(28, new C3035a(1, 107), new C3035a(5, 108)), new C3036b(28, new C3035a(10, 46), new C3035a(1, 47)), new C3036b(28, new C3035a(1, 22), new C3035a(15, 23)), new C3036b(28, new C3035a(2, 14), new C3035a(17, 15))), new C3034c(18, new int[]{6, 30, 56, 82}, new C3036b(30, new C3035a(5, 120), new C3035a(1, 121)), new C3036b(26, new C3035a(9, 43), new C3035a(4, 44)), new C3036b(28, new C3035a(17, 22), new C3035a(1, 23)), new C3036b(28, new C3035a(2, 14), new C3035a(19, 15))), new C3034c(19, new int[]{6, 30, 58, 86}, new C3036b(28, new C3035a(3, 113), new C3035a(4, 114)), new C3036b(26, new C3035a(3, 44), new C3035a(11, 45)), new C3036b(26, new C3035a(17, 21), new C3035a(4, 22)), new C3036b(26, new C3035a(9, 13), new C3035a(16, 14))), new C3034c(20, new int[]{6, 34, 62, 90}, new C3036b(28, new C3035a(3, 107), new C3035a(5, 108)), new C3036b(26, new C3035a(3, 41), new C3035a(13, 42)), new C3036b(30, new C3035a(15, 24), new C3035a(5, 25)), new C3036b(28, new C3035a(15, 15), new C3035a(10, 16))), new C3034c(21, new int[]{6, 28, 50, 72, 94}, new C3036b(28, new C3035a(4, 116), new C3035a(4, 117)), new C3036b(26, new C3035a(17, 42)), new C3036b(28, new C3035a(17, 22), new C3035a(6, 23)), new C3036b(30, new C3035a(19, 16), new C3035a(6, 17))), new C3034c(22, new int[]{6, 26, 50, 74, 98}, new C3036b(28, new C3035a(2, 111), new C3035a(7, 112)), new C3036b(28, new C3035a(17, 46)), new C3036b(30, new C3035a(7, 24), new C3035a(16, 25)), new C3036b(24, new C3035a(34, 13))), new C3034c(23, new int[]{6, 30, 54, 78, 102}, new C3036b(30, new C3035a(4, 121), new C3035a(5, 122)), new C3036b(28, new C3035a(4, 47), new C3035a(14, 48)), new C3036b(30, new C3035a(11, 24), new C3035a(14, 25)), new C3036b(30, new C3035a(16, 15), new C3035a(14, 16))), new C3034c(24, new int[]{6, 28, 54, 80, 106}, new C3036b(30, new C3035a(6, 117), new C3035a(4, 118)), new C3036b(28, new C3035a(6, 45), new C3035a(14, 46)), new C3036b(30, new C3035a(11, 24), new C3035a(16, 25)), new C3036b(30, new C3035a(30, 16), new C3035a(2, 17))), new C3034c(25, new int[]{6, 32, 58, 84, 110}, new C3036b(26, new C3035a(8, 106), new C3035a(4, 107)), new C3036b(28, new C3035a(8, 47), new C3035a(13, 48)), new C3036b(30, new C3035a(7, 24), new C3035a(22, 25)), new C3036b(30, new C3035a(22, 15), new C3035a(13, 16))), new C3034c(26, new int[]{6, 30, 58, 86, 114}, new C3036b(28, new C3035a(10, 114), new C3035a(2, 115)), new C3036b(28, new C3035a(19, 46), new C3035a(4, 47)), new C3036b(28, new C3035a(28, 22), new C3035a(6, 23)), new C3036b(30, new C3035a(33, 16), new C3035a(4, 17))), new C3034c(27, new int[]{6, 34, 62, 90, 118}, new C3036b(30, new C3035a(8, 122), new C3035a(4, 123)), new C3036b(28, new C3035a(22, 45), new C3035a(3, 46)), new C3036b(30, new C3035a(8, 23), new C3035a(26, 24)), new C3036b(30, new C3035a(12, 15), new C3035a(28, 16))), new C3034c(28, new int[]{6, 26, 50, 74, 98, 122}, new C3036b(30, new C3035a(3, 117), new C3035a(10, 118)), new C3036b(28, new C3035a(3, 45), new C3035a(23, 46)), new C3036b(30, new C3035a(4, 24), new C3035a(31, 25)), new C3036b(30, new C3035a(11, 15), new C3035a(31, 16))), new C3034c(29, new int[]{6, 30, 54, 78, 102, Constants.ERR_WATERMARK_PNG}, new C3036b(30, new C3035a(7, 116), new C3035a(7, 117)), new C3036b(28, new C3035a(21, 45), new C3035a(7, 46)), new C3036b(30, new C3035a(1, 23), new C3035a(37, 24)), new C3036b(30, new C3035a(19, 15), new C3035a(26, 16))), new C3034c(30, new int[]{6, 26, 52, 78, 104, 130}, new C3036b(30, new C3035a(5, 115), new C3035a(10, 116)), new C3036b(28, new C3035a(19, 47), new C3035a(10, 48)), new C3036b(30, new C3035a(15, 24), new C3035a(25, 25)), new C3036b(30, new C3035a(23, 15), new C3035a(25, 16))), new C3034c(31, new int[]{6, 30, 56, 82, 108, 134}, new C3036b(30, new C3035a(13, 115), new C3035a(3, 116)), new C3036b(28, new C3035a(2, 46), new C3035a(29, 47)), new C3036b(30, new C3035a(42, 24), new C3035a(1, 25)), new C3036b(30, new C3035a(23, 15), new C3035a(28, 16))), new C3034c(32, new int[]{6, 34, 60, 86, 112, 138}, new C3036b(30, new C3035a(17, 115)), new C3036b(28, new C3035a(10, 46), new C3035a(23, 47)), new C3036b(30, new C3035a(10, 24), new C3035a(35, 25)), new C3036b(30, new C3035a(19, 15), new C3035a(35, 16))), new C3034c(33, new int[]{6, 30, 58, 86, 114, 142}, new C3036b(30, new C3035a(17, 115), new C3035a(1, 116)), new C3036b(28, new C3035a(14, 46), new C3035a(21, 47)), new C3036b(30, new C3035a(29, 24), new C3035a(19, 25)), new C3036b(30, new C3035a(11, 15), new C3035a(46, 16))), new C3034c(34, new int[]{6, 34, 62, 90, 118, 146}, new C3036b(30, new C3035a(13, 115), new C3035a(6, 116)), new C3036b(28, new C3035a(14, 46), new C3035a(23, 47)), new C3036b(30, new C3035a(44, 24), new C3035a(7, 25)), new C3036b(30, new C3035a(59, 16), new C3035a(1, 17))), new C3034c(35, new int[]{6, 30, 54, 78, 102, Constants.ERR_WATERMARK_PNG, 150}, new C3036b(30, new C3035a(12, 121), new C3035a(7, 122)), new C3036b(28, new C3035a(12, 47), new C3035a(26, 48)), new C3036b(30, new C3035a(39, 24), new C3035a(14, 25)), new C3036b(30, new C3035a(22, 15), new C3035a(41, 16))), new C3034c(36, new int[]{6, 24, 50, 76, 102, 128, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR}, new C3036b(30, new C3035a(6, 121), new C3035a(14, 122)), new C3036b(28, new C3035a(6, 47), new C3035a(34, 48)), new C3036b(30, new C3035a(46, 24), new C3035a(10, 25)), new C3036b(30, new C3035a(2, 15), new C3035a(64, 16))), new C3034c(37, new int[]{6, 28, 54, 80, 106, MessageInfo.MSG_TYPE_CUSTOM_ANCHOR_CALL, 158}, new C3036b(30, new C3035a(17, 122), new C3035a(4, 123)), new C3036b(28, new C3035a(29, 46), new C3035a(14, 47)), new C3036b(30, new C3035a(49, 24), new C3035a(10, 25)), new C3036b(30, new C3035a(24, 15), new C3035a(46, 16))), new C3034c(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new C3036b(30, new C3035a(4, 122), new C3035a(18, 123)), new C3036b(28, new C3035a(13, 46), new C3035a(32, 47)), new C3036b(30, new C3035a(48, 24), new C3035a(14, 25)), new C3036b(30, new C3035a(42, 15), new C3035a(32, 16))), new C3034c(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new C3036b(30, new C3035a(20, 117), new C3035a(4, 118)), new C3036b(28, new C3035a(40, 47), new C3035a(7, 48)), new C3036b(30, new C3035a(43, 24), new C3035a(22, 25)), new C3036b(30, new C3035a(10, 15), new C3035a(67, 16))), new C3034c(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C3036b(30, new C3035a(19, 118), new C3035a(6, 119)), new C3036b(28, new C3035a(18, 47), new C3035a(31, 48)), new C3036b(30, new C3035a(34, 24), new C3035a(34, 25)), new C3036b(30, new C3035a(20, 15), new C3035a(61, 16)))};
    }
}
