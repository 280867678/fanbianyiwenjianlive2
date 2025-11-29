package tencent.p809za;

import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.statistics.UMErrorCode;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.za.c */
/* loaded from: classes.dex */
public final class Version {

    /* renamed from: e */
    public static final Version[] f27429e = m108a();

    /* renamed from: a */
    public final int f27430a;

    /* renamed from: b */
    public final int[] f27431b;

    /* renamed from: c */
    public final C7200b[] f27432c;

    /* renamed from: d */
    public final int f27433d;

    /* compiled from: Version.java */
    /* renamed from: tencent.za.c$a */
    /* loaded from: classes.dex */
    public static final class C7199a {

        /* renamed from: a */
        public final int f27434a;

        /* renamed from: b */
        public final int f27435b;

        public C7199a(int i, int i2) {
            this.f27434a = i;
            this.f27435b = i2;
        }
    }

    /* compiled from: Version.java */
    /* renamed from: tencent.za.c$b */
    /* loaded from: classes.dex */
    public static final class C7200b {

        /* renamed from: a */
        public final int f27436a;

        /* renamed from: b */
        public final C7199a[] f27437b;

        public C7200b(int i, C7199a... aVarArr) {
            this.f27436a = i;
            this.f27437b = aVarArr;
        }

        /* renamed from: a */
        public int m106a() {
            int i = 0;
            for (C7199a aVar : this.f27437b) {
                i += aVar.f27434a;
            }
            return i;
        }
    }

    public Version(int i, int[] iArr, C7200b... bVarArr) {
        C7199a[] aVarArr;
        this.f27430a = i;
        this.f27431b = iArr;
        this.f27432c = bVarArr;
        int i2 = bVarArr[0].f27436a;
        int i3 = 0;
        for (C7199a aVar : bVarArr[0].f27437b) {
            i3 += (aVar.f27435b + i2) * aVar.f27434a;
        }
        this.f27433d = i3;
    }

    /* renamed from: a */
    public static Version[] m108a() {
        return new Version[]{new Version(1, new int[0], new C7200b(7, new C7199a(1, 19)), new C7200b(10, new C7199a(1, 16)), new C7200b(13, new C7199a(1, 13)), new C7200b(17, new C7199a(1, 9))), new Version(2, new int[]{6, 18}, new C7200b(10, new C7199a(1, 34)), new C7200b(16, new C7199a(1, 28)), new C7200b(22, new C7199a(1, 22)), new C7200b(28, new C7199a(1, 16))), new Version(3, new int[]{6, 22}, new C7200b(15, new C7199a(1, 55)), new C7200b(26, new C7199a(1, 44)), new C7200b(18, new C7199a(2, 17)), new C7200b(22, new C7199a(2, 13))), new Version(4, new int[]{6, 26}, new C7200b(20, new C7199a(1, 80)), new C7200b(18, new C7199a(2, 32)), new C7200b(26, new C7199a(2, 24)), new C7200b(16, new C7199a(4, 9))), new Version(5, new int[]{6, 30}, new C7200b(26, new C7199a(1, 108)), new C7200b(24, new C7199a(2, 43)), new C7200b(18, new C7199a(2, 15), new C7199a(2, 16)), new C7200b(22, new C7199a(2, 11), new C7199a(2, 12))), new Version(6, new int[]{6, 34}, new C7200b(18, new C7199a(2, 68)), new C7200b(16, new C7199a(4, 27)), new C7200b(24, new C7199a(4, 19)), new C7200b(28, new C7199a(4, 15))), new Version(7, new int[]{6, 22, 38}, new C7200b(20, new C7199a(2, 78)), new C7200b(18, new C7199a(4, 31)), new C7200b(18, new C7199a(2, 14), new C7199a(4, 15)), new C7200b(26, new C7199a(4, 13), new C7199a(1, 14))), new Version(8, new int[]{6, 24, 42}, new C7200b(24, new C7199a(2, 97)), new C7200b(22, new C7199a(2, 38), new C7199a(2, 39)), new C7200b(22, new C7199a(4, 18), new C7199a(2, 19)), new C7200b(26, new C7199a(4, 14), new C7199a(2, 15))), new Version(9, new int[]{6, 26, 46}, new C7200b(30, new C7199a(2, 116)), new C7200b(22, new C7199a(3, 36), new C7199a(2, 37)), new C7200b(20, new C7199a(4, 16), new C7199a(4, 17)), new C7200b(24, new C7199a(4, 12), new C7199a(4, 13))), new Version(10, new int[]{6, 28, 50}, new C7200b(18, new C7199a(2, 68), new C7199a(2, 69)), new C7200b(26, new C7199a(4, 43), new C7199a(1, 44)), new C7200b(24, new C7199a(6, 19), new C7199a(2, 20)), new C7200b(28, new C7199a(6, 15), new C7199a(2, 16))), new Version(11, new int[]{6, 30, 54}, new C7200b(20, new C7199a(4, 81)), new C7200b(30, new C7199a(1, 50), new C7199a(4, 51)), new C7200b(28, new C7199a(4, 22), new C7199a(4, 23)), new C7200b(24, new C7199a(3, 12), new C7199a(8, 13))), new Version(12, new int[]{6, 32, 58}, new C7200b(24, new C7199a(2, 92), new C7199a(2, 93)), new C7200b(22, new C7199a(6, 36), new C7199a(2, 37)), new C7200b(26, new C7199a(4, 20), new C7199a(6, 21)), new C7200b(28, new C7199a(7, 14), new C7199a(4, 15))), new Version(13, new int[]{6, 34, 62}, new C7200b(26, new C7199a(4, 107)), new C7200b(22, new C7199a(8, 37), new C7199a(1, 38)), new C7200b(24, new C7199a(8, 20), new C7199a(4, 21)), new C7200b(22, new C7199a(12, 11), new C7199a(4, 12))), new Version(14, new int[]{6, 26, 46, 66}, new C7200b(30, new C7199a(3, 115), new C7199a(1, 116)), new C7200b(24, new C7199a(4, 40), new C7199a(5, 41)), new C7200b(20, new C7199a(11, 16), new C7199a(5, 17)), new C7200b(24, new C7199a(11, 12), new C7199a(5, 13))), new Version(15, new int[]{6, 26, 48, 70}, new C7200b(22, new C7199a(5, 87), new C7199a(1, 88)), new C7200b(24, new C7199a(5, 41), new C7199a(5, 42)), new C7200b(30, new C7199a(5, 24), new C7199a(7, 25)), new C7200b(24, new C7199a(11, 12), new C7199a(7, 13))), new Version(16, new int[]{6, 26, 50, 74}, new C7200b(24, new C7199a(5, 98), new C7199a(1, 99)), new C7200b(28, new C7199a(7, 45), new C7199a(3, 46)), new C7200b(24, new C7199a(15, 19), new C7199a(2, 20)), new C7200b(30, new C7199a(3, 15), new C7199a(13, 16))), new Version(17, new int[]{6, 30, 54, 78}, new C7200b(28, new C7199a(1, 107), new C7199a(5, 108)), new C7200b(28, new C7199a(10, 46), new C7199a(1, 47)), new C7200b(28, new C7199a(1, 22), new C7199a(15, 23)), new C7200b(28, new C7199a(2, 14), new C7199a(17, 15))), new Version(18, new int[]{6, 30, 56, 82}, new C7200b(30, new C7199a(5, 120), new C7199a(1, 121)), new C7200b(26, new C7199a(9, 43), new C7199a(4, 44)), new C7200b(28, new C7199a(17, 22), new C7199a(1, 23)), new C7200b(28, new C7199a(2, 14), new C7199a(19, 15))), new Version(19, new int[]{6, 30, 58, 86}, new C7200b(28, new C7199a(3, UMErrorCode.E_UM_BE_RAW_OVERSIZE), new C7199a(4, UMErrorCode.E_UM_BE_FILE_OVERSIZE)), new C7200b(26, new C7199a(3, 44), new C7199a(11, 45)), new C7200b(26, new C7199a(17, 21), new C7199a(4, 22)), new C7200b(26, new C7199a(9, 13), new C7199a(16, 14))), new Version(20, new int[]{6, 34, 62, 90}, new C7200b(28, new C7199a(3, 107), new C7199a(5, 108)), new C7200b(26, new C7199a(3, 41), new C7199a(13, 42)), new C7200b(30, new C7199a(15, 24), new C7199a(5, 25)), new C7200b(28, new C7199a(15, 15), new C7199a(10, 16))), new Version(21, new int[]{6, 28, 50, 72, 94}, new C7200b(28, new C7199a(4, 116), new C7199a(4, 117)), new C7200b(26, new C7199a(17, 42)), new C7200b(28, new C7199a(17, 22), new C7199a(6, 23)), new C7200b(30, new C7199a(19, 16), new C7199a(6, 17))), new Version(22, new int[]{6, 26, 50, 74, 98}, new C7200b(28, new C7199a(2, UMErrorCode.E_UM_BE_CREATE_FAILED), new C7199a(7, UMErrorCode.E_UM_BE_DEFLATE_FAILED)), new C7200b(28, new C7199a(17, 46)), new C7200b(30, new C7199a(7, 24), new C7199a(16, 25)), new C7200b(24, new C7199a(34, 13))), new Version(23, new int[]{6, 30, 54, 78, 102}, new C7200b(30, new C7199a(4, 121), new C7199a(5, IjkMediaMeta.FF_PROFILE_H264_HIGH_422)), new C7200b(28, new C7199a(4, 47), new C7199a(14, 48)), new C7200b(30, new C7199a(11, 24), new C7199a(14, 25)), new C7200b(30, new C7199a(16, 15), new C7199a(14, 16))), new Version(24, new int[]{6, 28, 54, 80, 106}, new C7200b(30, new C7199a(6, 117), new C7199a(4, 118)), new C7200b(28, new C7199a(6, 45), new C7199a(14, 46)), new C7200b(30, new C7199a(11, 24), new C7199a(16, 25)), new C7200b(30, new C7199a(30, 16), new C7199a(2, 17))), new Version(25, new int[]{6, 32, 58, 84, 110}, new C7200b(26, new C7199a(8, 106), new C7199a(4, 107)), new C7200b(28, new C7199a(8, 47), new C7199a(13, 48)), new C7200b(30, new C7199a(7, 24), new C7199a(22, 25)), new C7200b(30, new C7199a(22, 15), new C7199a(13, 16))), new Version(26, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE}, new C7200b(28, new C7199a(10, UMErrorCode.E_UM_BE_FILE_OVERSIZE), new C7199a(2, 115)), new C7200b(28, new C7199a(19, 46), new C7199a(4, 47)), new C7200b(28, new C7199a(28, 22), new C7199a(6, 23)), new C7200b(30, new C7199a(33, 16), new C7199a(4, 17))), new Version(27, new int[]{6, 34, 62, 90, 118}, new C7200b(30, new C7199a(8, IjkMediaMeta.FF_PROFILE_H264_HIGH_422), new C7199a(4, 123)), new C7200b(28, new C7199a(22, 45), new C7199a(3, 46)), new C7200b(30, new C7199a(8, 23), new C7199a(26, 24)), new C7200b(30, new C7199a(12, 15), new C7199a(28, 16))), new Version(28, new int[]{6, 26, 50, 74, 98, IjkMediaMeta.FF_PROFILE_H264_HIGH_422}, new C7200b(30, new C7199a(3, 117), new C7199a(10, 118)), new C7200b(28, new C7199a(3, 45), new C7199a(23, 46)), new C7200b(30, new C7199a(4, 24), new C7199a(31, 25)), new C7200b(30, new C7199a(11, 15), new C7199a(31, 16))), new Version(29, new int[]{6, 30, 54, 78, 102, 126}, new C7200b(30, new C7199a(7, 116), new C7199a(7, 117)), new C7200b(28, new C7199a(21, 45), new C7199a(7, 46)), new C7200b(30, new C7199a(1, 23), new C7199a(37, 24)), new C7200b(30, new C7199a(19, 15), new C7199a(26, 16))), new Version(30, new int[]{6, 26, 52, 78, 104, 130}, new C7200b(30, new C7199a(5, 115), new C7199a(10, 116)), new C7200b(28, new C7199a(19, 47), new C7199a(10, 48)), new C7200b(30, new C7199a(15, 24), new C7199a(25, 25)), new C7200b(30, new C7199a(23, 15), new C7199a(25, 16))), new Version(31, new int[]{6, 30, 56, 82, 108, 134}, new C7200b(30, new C7199a(13, 115), new C7199a(3, 116)), new C7200b(28, new C7199a(2, 46), new C7199a(29, 47)), new C7200b(30, new C7199a(42, 24), new C7199a(1, 25)), new C7200b(30, new C7199a(23, 15), new C7199a(28, 16))), new Version(32, new int[]{6, 34, 60, 86, UMErrorCode.E_UM_BE_DEFLATE_FAILED, 138}, new C7200b(30, new C7199a(17, 115)), new C7200b(28, new C7199a(10, 46), new C7199a(23, 47)), new C7200b(30, new C7199a(10, 24), new C7199a(35, 25)), new C7200b(30, new C7199a(19, 15), new C7199a(35, 16))), new Version(33, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 142}, new C7200b(30, new C7199a(17, 115), new C7199a(1, 116)), new C7200b(28, new C7199a(14, 46), new C7199a(21, 47)), new C7200b(30, new C7199a(29, 24), new C7199a(19, 25)), new C7200b(30, new C7199a(11, 15), new C7199a(46, 16))), new Version(34, new int[]{6, 34, 62, 90, 118, 146}, new C7200b(30, new C7199a(13, 115), new C7199a(6, 116)), new C7200b(28, new C7199a(14, 46), new C7199a(23, 47)), new C7200b(30, new C7199a(44, 24), new C7199a(7, 25)), new C7200b(30, new C7199a(59, 16), new C7199a(1, 17))), new Version(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C7200b(30, new C7199a(12, 121), new C7199a(7, IjkMediaMeta.FF_PROFILE_H264_HIGH_422)), new C7200b(28, new C7199a(12, 47), new C7199a(26, 48)), new C7200b(30, new C7199a(39, 24), new C7199a(14, 25)), new C7200b(30, new C7199a(22, 15), new C7199a(41, 16))), new Version(36, new int[]{6, 24, 50, 76, 102, RecyclerView.AbstractC0155d0.FLAG_IGNORE, 154}, new C7200b(30, new C7199a(6, 121), new C7199a(14, IjkMediaMeta.FF_PROFILE_H264_HIGH_422)), new C7200b(28, new C7199a(6, 47), new C7199a(34, 48)), new C7200b(30, new C7199a(46, 24), new C7199a(10, 25)), new C7200b(30, new C7199a(2, 15), new C7199a(64, 16))), new Version(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new C7200b(30, new C7199a(17, IjkMediaMeta.FF_PROFILE_H264_HIGH_422), new C7199a(4, 123)), new C7200b(28, new C7199a(29, 46), new C7199a(14, 47)), new C7200b(30, new C7199a(49, 24), new C7199a(10, 25)), new C7200b(30, new C7199a(24, 15), new C7199a(46, 16))), new Version(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new C7200b(30, new C7199a(4, IjkMediaMeta.FF_PROFILE_H264_HIGH_422), new C7199a(18, 123)), new C7200b(28, new C7199a(13, 46), new C7199a(32, 47)), new C7200b(30, new C7199a(48, 24), new C7199a(14, 25)), new C7200b(30, new C7199a(42, 15), new C7199a(32, 16))), new Version(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new C7200b(30, new C7199a(20, 117), new C7199a(4, 118)), new C7200b(28, new C7199a(40, 47), new C7199a(7, 48)), new C7200b(30, new C7199a(43, 24), new C7199a(22, 25)), new C7200b(30, new C7199a(10, 15), new C7199a(67, 16))), new Version(40, new int[]{6, 30, 58, 86, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 142, 170}, new C7200b(30, new C7199a(19, 118), new C7199a(6, 119)), new C7200b(28, new C7199a(18, 47), new C7199a(31, 48)), new C7200b(30, new C7199a(34, 24), new C7199a(34, 25)), new C7200b(30, new C7199a(20, 15), new C7199a(61, 16)))};
    }

    /* renamed from: b */
    public static Version m107b(int i) {
        if (i >= 1 && i <= 40) {
            return f27429e[i - 1];
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        return String.valueOf(this.f27430a);
    }
}
