package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.a;
import com.bytedance.sdk.openadsdk.utils.h;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.a.f;
import d.k.a.a.a.a.l;
import java.lang.ref.WeakReference;

/* compiled from: LibPermission.java */
/* loaded from: classes.dex */
public class d implements f {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f2956a;

    public d(Context context) {
        this.f2956a = new WeakReference<>(context);
    }

    /* renamed from: ًٌٌٍُُُِِِِّّْٟٜٟٖٕٕٖٕٞٝٙٝٚٞٓٙٝ٘ٚ٘٘ٚٚٗٙٚ  reason: not valid java name and contains not printable characters */
    private static String m1971(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41919));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60950));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13706));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًٍٍََُِِّّْْٜٜٖٖٖٖٖٗ٘ٗٙٚٔ٘ٞٝٛ٘ٓٙٛٔ٘  reason: not valid java name and contains not printable characters */
    private static int m1972(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2140770207);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.k.a.a.a.a.f
    public void a(@g0 Activity activity, int i2, @g0 String[] strArr, @g0 int[] iArr) {
    }

    @Override // d.k.a.a.a.a.f
    public void a(@g0 Activity activity, @g0 final String[] strArr, final l lVar) {
        String intern;
        boolean z;
        TTCustomController c2;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                intern = m1971("ꏞ\uee78㗮ﾍꏐ\uee7f㗮\uffd1ꏏ\uee73㗸ﾒꏖ\uee65㗹ﾖꏐ\uee78㖤ﾨꏭ\uee5f㗞ﾺꏠ\uee53㗒ﾫꏺ\uee44㗄ﾾꏳ\uee49㗙ﾫꏰ\uee44㗋ﾸꏺ").intern();
                if (i2 >= length) {
                    z = false;
                    break;
                } else if (intern.equalsIgnoreCase(strArr[i2])) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z && (c2 = h.b().c()) != null && lVar != null && !c2.isCanUseWriteExternal()) {
                lVar.a(intern);
                return;
            }
        }
        if (Build.VERSION.SDK_INT < 23 || com.ss.android.downloadlib.f.h.a((Context) activity) >= 23) {
            if (strArr != null && strArr.length > 0) {
                long hashCode = hashCode();
                for (String str : strArr) {
                    hashCode += str.hashCode();
                }
                com.bytedance.sdk.openadsdk.utils.h.a(String.valueOf(hashCode), strArr, new h.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.d.1
                    /* renamed from: ًًٌٍٍٍٍِّّّّْٖٖٕٕٕٖٛٝٚٙٛٙٔٓٓٔٚٓٛٔٔٗٛٝٝٛٔ  reason: not valid java name and contains not printable characters */
                    private static int m1973(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-964370841);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًًًًٌٌٌََُُُُِّّّْٜٕٕٕٖٖٟٖٖٞ٘ٓٝٔٚٛٝ٘ٛٔٚ٘  reason: not valid java name and contains not printable characters */
                    private static String m1974(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 61538));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 51479));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 12591));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.h.a
                    public void a() {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.a();
                        }
                        a.a().a(true, strArr);
                    }

                    @Override // com.bytedance.sdk.openadsdk.utils.h.a
                    public void a(String str2) {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.a(str2);
                        }
                        a.a().a(false, new String[]{str2});
                    }
                });
            } else if (lVar != null) {
                lVar.a();
            }
        } else if (lVar != null) {
            lVar.a();
        }
    }

    @Override // d.k.a.a.a.a.f
    public boolean a(@h0 Context context, @g0 String str) {
        TTCustomController c2;
        if (m1971("ꏞ\uee78㗮ﾍꏐ\uee7f㗮\uffd1ꏏ\uee73㗸ﾒꏖ\uee65㗹ﾖꏐ\uee78㖤ﾨꏭ\uee5f㗞ﾺꏠ\uee53㗒ﾫꏺ\uee44㗄ﾾꏳ\uee49㗙ﾫꏰ\uee44㗋ﾸꏺ").intern().equalsIgnoreCase(str) && (c2 = com.bytedance.sdk.openadsdk.core.h.b().c()) != null && !c2.isCanUseWriteExternal()) {
            return false;
        }
        if (context == null) {
            context = n.a();
        }
        return com.bytedance.sdk.openadsdk.core.g.d.a().a(context, str);
    }
}
