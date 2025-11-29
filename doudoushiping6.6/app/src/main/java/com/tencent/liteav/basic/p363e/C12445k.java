package com.tencent.liteav.basic.p363e;

/* renamed from: com.tencent.liteav.basic.e.k */
/* loaded from: classes5.dex */
public class C12445k {

    /* renamed from: a */
    public static final float[] f42668a = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: b */
    public static final float[] f42669b = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};

    /* renamed from: c */
    public static final float[] f42670c = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: d */
    public static final float[] f42671d = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: e */
    public static final float[] f42672e = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: a */
    private static float m29994a(float f) {
        return f == 0.0f ? 1.0f : 0.0f;
    }

    /* renamed from: com.tencent.liteav.basic.e.k$1 */
    /* loaded from: classes5.dex */
    static /* synthetic */ class C124461 {

        /* renamed from: a */
        static final /* synthetic */ int[] f42673a = new int[EnumC12444j.values().length];

        static {
            try {
                f42673a[EnumC12444j.ROTATION_90.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42673a[EnumC12444j.ROTATION_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42673a[EnumC12444j.ROTATION_270.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42673a[EnumC12444j.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static float[] m29993a(EnumC12444j jVar, boolean z, boolean z2) {
        float[] fArr;
        int i = C124461.f42673a[jVar.ordinal()];
        if (i == 1) {
            fArr = (float[]) f42669b.clone();
        } else if (i == 2) {
            fArr = (float[]) f42670c.clone();
        } else if (i != 3) {
            fArr = (float[]) f42668a.clone();
        } else {
            fArr = (float[]) f42671d.clone();
        }
        if (z) {
            fArr = new float[]{m29994a(fArr[0]), fArr[1], m29994a(fArr[2]), fArr[3], m29994a(fArr[4]), fArr[5], m29994a(fArr[6]), fArr[7]};
        }
        return z2 ? new float[]{fArr[0], m29994a(fArr[1]), fArr[2], m29994a(fArr[3]), fArr[4], m29994a(fArr[5]), fArr[6], m29994a(fArr[7])} : fArr;
    }
}
