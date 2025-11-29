package com.bytedance.sdk.openadsdk.utils;

import a.b.a.d0;
import a.b.a.g0;
import a.b.a.h0;
import a.b.a.x0;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.d;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i.b;
import com.bytedance.sdk.openadsdk.core.i.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;

/* compiled from: InstallAppUtils.java */
/* loaded from: classes.dex */
public class o {
    @h0
    private static JSONArray b(Context context) {
        try {
            String b2 = d.a(context).b(m2500("\uf3b6⾐遴ﾋ\uf3be⾒遫ﾠ\uf3be⾎遷ﾠ\uf3b6⾐遤ﾍ\uf3ba⾓遢ﾑ\uf3ab⾟遫ﾠ\uf3ac⾊遵ﾖ\uf3b1⾙").intern(), (String) null);
            if (!TextUtils.isEmpty(b2)) {
                return new JSONArray((Collection) a(b2));
            }
        } catch (Throwable th) {
            s.a(m2500("\uf396⾐遴ﾋ\uf3be⾒遫ﾾ\uf3af⾎遒ﾋ\uf3b6⾒遴").intern(), m2500("\uf3b8⾛遳ﾼ\uf3be⾝遯ﾚ\uf396⾐遤ﾍ\uf3ba⾓遢ﾑ\uf3ab⾟遫ﾾ\uf3af⾎遴\uffdf\uf3ba⾌遵ﾐ\uf3ad⿄逧").intern(), th);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @x0
    public static void c(Context context) {
        try {
            List<String> a2 = b.a().a(context);
            if (a2 != null && !a2.isEmpty()) {
                List<String> a3 = a(d.a(context).b(m2500("\uf3b6⾐遴ﾋ\uf3be⾒遫ﾠ\uf3be⾎遷ﾠ\uf3ac⾊遵ﾖ\uf3b1⾙").intern(), (String) null));
                a(context, a(a2));
                if (a3 != null && !a3.isEmpty()) {
                    a2.removeAll(a3);
                }
                b(context, a(a2));
            }
        } catch (Exception e2) {
            s.a(m2500("\uf396⾐遴ﾋ\uf3be⾒遫ﾾ\uf3af⾎遒ﾋ\uf3b6⾒遴").intern(), m2500("\uf3b3⾑遦ﾛ\uf396⾐遤ﾍ\uf3ba⾓遢ﾑ\uf3ab⾷適ﾌ\uf3ab⾟遫ﾓ\uf39e⾎遷ﾌ\uf3ff⾛遵ﾍ\uf3b0⾌逽\uffdf").intern(), e2);
        }
    }

    private static boolean d(Context context) {
        long longValue = d.a(context).b(m2500("\uf3be⾎遷ﾋ\uf3b6⾓遢").intern(), -1L).longValue();
        return longValue == -1 || System.currentTimeMillis() - longValue > 43200000;
    }

    /* renamed from: ًٌٌٌٌٌٌٍََُُِِِّْْٟٕٟٟٜٟٟٖٗٗٝٛٛٞٓٞٗٛٚٝٞٝ  reason: not valid java name and contains not printable characters */
    private static int m2499(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1351099838);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍََُُُِّْٜٖٖٜٖٜٜٕٟٜ٘ٛٙٞٛٙٞٚٞٛٛ٘٘ٛٝ٘ٓٓ  reason: not valid java name and contains not printable characters */
    private static String m2500(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62431));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12286));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36871));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @d0
    @h0
    public static JSONArray a(@g0 final Context context, @g0 ExecutorService executorService) {
        if (!n.h().H() || !h.b().c().alist() || !i.d() || !d(context)) {
            return null;
        }
        executorService.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.o.1
            /* renamed from: ٌٌٌَََّّّْْْْْٜٜٟٖٟٕٖ٘ٙٙٝٛٗٔٙٚٔٔٙٝٛٞٔٞٝٛ  reason: not valid java name and contains not printable characters */
            private static String m2501(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1507));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 26358));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 50673));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٌٍٍٍَُُُِّّّْٟٖٜٕٟٕٖٝٙٔٓٞٓٗٞٙٓٝٙٚ٘  reason: not valid java name and contains not printable characters */
            private static int m2502(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 190290910;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                o.c(context);
            }
        });
        return b(context);
    }

    @x0
    private static void b(Context context, String str) {
        d a2 = d.a(context);
        a2.a(m2500("\uf3b6⾐遴ﾋ\uf3be⾒遫ﾠ\uf3be⾎遷ﾠ\uf3b6⾐遤ﾍ\uf3ba⾓遢ﾑ\uf3ab⾟遫ﾠ\uf3ac⾊遵ﾖ\uf3b1⾙").intern(), str);
        a2.a(m2500("\uf3be⾎遷ﾋ\uf3b6⾓遢").intern(), System.currentTimeMillis());
    }

    @x0
    private static void a(Context context, String str) {
        d.a(context).a(m2500("\uf3b6⾐遴ﾋ\uf3be⾒遫ﾠ\uf3be⾎遷ﾠ\uf3ac⾊遵ﾖ\uf3b1⾙").intern(), str);
    }

    private static List<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(str.split(m2500("\uf3f3").intern()));
    }

    private static String a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(list.get(i2));
            if (i2 != list.size() - 1) {
                sb.append(m2500("\uf3f3").intern());
            }
        }
        return sb.toString().trim();
    }
}
