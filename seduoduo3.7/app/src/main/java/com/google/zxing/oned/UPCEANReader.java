package com.google.zxing.oned;

/* loaded from: classes2.dex */
public abstract class UPCEANReader extends OneDReader {

    /* renamed from: a */
    public static final int[] f28340a = {1, 1, 1};

    /* renamed from: b */
    public static final int[] f28341b = {1, 1, 1, 1, 1};

    /* renamed from: c */
    public static final int[][] f28342c = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};

    /* renamed from: d */
    public static final int[][] f28343d = new int[20];

    /* renamed from: e */
    public final StringBuilder f28344e = new StringBuilder(20);

    /* renamed from: f */
    public final UPCEANExtensionSupport f28345f = new UPCEANExtensionSupport();

    /* renamed from: g */
    public final EANManufacturerOrgSupport f28346g = new EANManufacturerOrgSupport();

    static {
        System.arraycopy(f28342c, 0, f28343d, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr = f28342c[i - 10];
            int[] iArr2 = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                iArr2[i2] = iArr[(iArr.length - i2) - 1];
            }
            f28343d[i] = iArr2;
        }
    }
}
