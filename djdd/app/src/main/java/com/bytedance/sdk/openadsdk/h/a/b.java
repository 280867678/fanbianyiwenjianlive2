package com.bytedance.sdk.openadsdk.h.a;

import android.content.Context;
import com.bytedance.sdk.openadsdk.h.b.c;
import com.bytedance.sdk.openadsdk.h.e;
import com.bytedance.sdk.openadsdk.h.g.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;

/* compiled from: DiskCache.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    public final File f3162a;

    /* renamed from: ًٌََِْٜٟٜٜٕٖٕٕٖٜٖٚٙٙٚٛٙٞ٘ٗٝ٘ٚٛٛٓٗٚٞٚٝٓٔٙ  reason: not valid java name and contains not printable characters */
    private static int m2125(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1795379437;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌٍٍٍَُُُّّْْْٟٕٜٖٟٟ٘ٗٛ٘ٛٔٙ٘ٓٓٞٝٓٓٗ  reason: not valid java name and contains not printable characters */
    private static String m2126(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2705));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49229));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 185));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        d.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.a.b.1
            /* renamed from: ًًٌٍٍٍٍٍَََِِِّٟٜٖٟٕٜٖٚٗٓٗٔٙٗٓ٘ٛٓٗٚٗٙٝٛٚ  reason: not valid java name and contains not printable characters */
            private static String m2127(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 8777));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 38233));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 24757));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٍٍٍٍَُِِّْٕٖٕٜٟٖٜٜٕٟٖٗ٘ٞٞ٘ٗٓٓٚٙٚٚٞٙ  reason: not valid java name and contains not printable characters */
            private static int m2128(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1055999889;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b();
            }
        });
    }

    public void b() {
        com.bytedance.sdk.openadsdk.h.d.c().d();
        Context a2 = e.a();
        if (a2 != null) {
            c.a(a2).a(1);
        }
        for (File file : this.f3162a.listFiles()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public File c(String str) {
        return e(str);
    }

    @Override // com.bytedance.sdk.openadsdk.h.a.a
    public File d(String str) {
        return e(str);
    }

    File e(String str) {
        return new File(this.f3162a, str);
    }
}
