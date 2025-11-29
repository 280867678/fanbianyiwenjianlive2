package com.googlecode.mp4parser.p249d;

import java.nio.ShortBuffer;

/* renamed from: com.googlecode.mp4parser.d.c */
/* loaded from: classes4.dex */
public class C7458c {

    /* renamed from: a */
    public static final boolean f24924a = false;

    /* renamed from: a */
    public static void m45163a(int i) {
    }

    /* renamed from: a */
    public static void m45162a(String str) {
    }

    /* renamed from: a */
    public static void m45161a(String str, Object... objArr) {
    }

    /* renamed from: b */
    public static void m45157b(String str) {
    }

    /* renamed from: a */
    public static final void m45159a(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (i < 8) {
            int i3 = i2;
            for (int i4 = 0; i4 < 8; i4++) {
                System.out.printf("%3d, ", Integer.valueOf(iArr[i3]));
                i3++;
            }
            System.out.println();
            i++;
            i2 = i3;
        }
    }

    /* renamed from: a */
    public static final void m45158a(short[] sArr) {
        int i = 0;
        int i2 = 0;
        while (i < 8) {
            int i3 = i2;
            for (int i4 = 0; i4 < 8; i4++) {
                System.out.printf("%3d, ", Short.valueOf(sArr[i3]));
                i3++;
            }
            System.out.println();
            i++;
            i2 = i3;
        }
    }

    /* renamed from: a */
    public static final void m45160a(ShortBuffer shortBuffer) {
        for (int i = 0; i < 8; i++) {
            for (int i2 = 0; i2 < 8; i2++) {
                System.out.printf("%3d, ", Short.valueOf(shortBuffer.get()));
            }
            System.out.println();
        }
    }

    /* renamed from: b */
    public static void m45156b(short[] sArr) {
        int i = 0;
        int i2 = 0;
        while (i < 8) {
            int i3 = i2;
            for (int i4 = 0; i4 < 8; i4++) {
                System.out.printf("%3d, ", Short.valueOf(sArr[i3]));
                i3++;
            }
            System.out.println();
            i++;
            i2 = i3;
        }
    }
}
