package com.google.zxing.oned;

import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public final class Code39Reader extends OneDReader {

    /* renamed from: a */
    public static final char[] f28306a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".toCharArray();

    /* renamed from: b */
    public static final int[] f28307b = {52, 289, 97, 352, 49, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, 112, 37, 292, 100, 265, 73, TbsListener.ErrorCode.THROWABLE_INITTESRUNTIMEENVIRONMENT, 25, 280, 88, 13, 268, 76, 28, 259, 67, TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, TbsListener.ErrorCode.NEEDDOWNLOAD_6, TbsListener.ErrorCode.INFO_CODE_BASE, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 133, 388, 196, TbsListener.ErrorCode.NEEDDOWNLOAD_9, TbsListener.ErrorCode.STARTDOWNLOAD_9, TbsListener.ErrorCode.STARTDOWNLOAD_3, 138, 42};

    /* renamed from: c */
    public static final int f28308c = f28307b[39];

    /* renamed from: d */
    public final boolean f28309d;

    /* renamed from: e */
    public final boolean f28310e;

    /* renamed from: f */
    public final StringBuilder f28311f;

    /* renamed from: g */
    public final int[] f28312g;

    public Code39Reader() {
        this(false);
    }

    public Code39Reader(boolean z) {
        this(z, false);
    }

    public Code39Reader(boolean z, boolean z2) {
        this.f28309d = z;
        this.f28310e = z2;
        this.f28311f = new StringBuilder(20);
        this.f28312g = new int[9];
    }
}
