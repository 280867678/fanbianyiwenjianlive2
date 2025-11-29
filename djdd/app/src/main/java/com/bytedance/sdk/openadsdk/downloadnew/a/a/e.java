package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.a.g;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: LibSettings.java */
/* loaded from: classes.dex */
public class e implements g {

    /* renamed from: b  reason: collision with root package name */
    private static boolean f2960b = true;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f2961c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f2962d = true;

    /* renamed from: e  reason: collision with root package name */
    private static String f2963e = "com.oppo.market";

    /* renamed from: f  reason: collision with root package name */
    private static int f2964f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static String f2965g = "com.huawei.appmarket";

    /* renamed from: h  reason: collision with root package name */
    private static int f2966h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static int f2967i = 30;

    /* renamed from: j  reason: collision with root package name */
    private static int f2968j = 10;

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Context> f2969a;

    static {
        b();
    }

    public e(Context context) {
        this.f2969a = new WeakReference<>(context);
        b();
    }

    private static void b() {
        try {
            l h2 = n.h();
            if (h2 != null) {
                f2960b = h2.s();
                f2961c = h2.t();
                f2962d = h2.u();
                f2963e = h2.v();
                f2964f = h2.w();
                f2965g = h2.x();
                f2966h = h2.y();
                f2967i = h2.z();
                f2968j = h2.A();
            }
        } catch (Throwable unused) {
        }
    }

    private JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                int i2 = 0;
                jSONObject2.put(m1975("㭥ợ溘ﾛ㭠Ử溑ﾠ㭹ợ溑ﾚ㭖Ỳ溄ﾐ㭮Ự溓ﾌ㭺Ỡ溗ﾍ㭖Ỵ溟ﾌ㭠Ỡ溚ﾚ").intern(), f2961c ? 1 : 0);
                jSONObject2.put(m1975("㭭ử溁ﾑ㭥ử溗ﾛ㭖Ữ溟ﾝ㭖ự溁ﾖ㭽ỡ溞").intern(), 2);
                jSONObject2.put(m1975("㭭ử溁ﾑ㭥ử溗ﾛ㭖ỡ溙ﾒ㭹Ữ溓ﾋ㭬Ủ溩ﾚ㭿ủ溘ﾋ㭖Ỷ溗ﾘ").intern(), m1975("㭦Ỳ溓ﾑ㭨Ủ溩ﾌ㭭ứ溩ﾛ㭦ỵ溘ﾓ㭦ợ溒ﾠ㭪ử溛ﾏ㭥ủ溂ﾚ㭖Ỷ溗ﾘ").intern());
                jSONObject2.put(m1975("㭠ự溩ﾚ㭧ợ溔ﾓ㭬ờ溅ﾋ㭨Ự溂ﾠ㭠Ử溅ﾋ㭨Ữ溚ﾠ㭨ụ溗ﾖ㭧").intern(), f2966h);
                jSONObject2.put(m1975("㭺Ỷ溗ﾍ㭽ờ溟ﾑ㭺Ỷ溗ﾓ㭥ờ溟ﾑ㭽ủ溄ﾉ㭨Ữ").intern(), f2967i * 1000);
                jSONObject2.put(m1975("㭧ủ溎ﾋ㭖ừ溘ﾌ㭽ợ溚ﾓ㭖ữ溟ﾑ㭖ừ溘ﾋ㭬Ự満ﾞ㭥").intern(), f2968j * 1000);
                String intern = m1975("㭡ử溙ﾔ").intern();
                if (f2962d) {
                    i2 = 1;
                }
                jSONObject2.put(intern, i2);
                jSONObject2.put(m1975("㭡ử溙ﾔ㭖ử溆ﾏ㭦ờ溗ﾍ㭮ẳ").intern(), f2963e);
                jSONObject2.put(m1975("㭡ử溙ﾔ㭖ử溆ﾏ㭦ờ溗ﾍ㭮Ặ").intern(), f2964f);
                jSONObject2.put(m1975("㭡ử溙ﾔ㭖Ừ溃ﾞ㭾ủ溟ﾠ㭨Ự溑ￎ").intern(), f2965g);
                jSONObject2.put(m1975("㭪Ừ溓ﾜ㭢ờ溞ﾖ㭣ợ溕ﾔ").intern(), 1);
                jSONObject2.put(m1975("㭧ủ溓ﾛ㭖ỡ溚ﾚ㭨Ự溩ﾋ㭨ự溝ﾠ㭻ủ溅ﾚ㭽ờ溚ﾖ㭺Ỷ").intern(), d());
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private String d() {
        HashSet hashSet = new HashSet();
        hashSet.add(m1975("㭚ỏ滛ﾼ㬰Ẳ滆ￏ").intern());
        hashSet.add(m1975("㭚ỏ滛ﾾ㬰ẳ滆ￏ").intern());
        hashSet.add(m1975("㭚ỏ滛ﾾ㬰Ằ滆ￏ").intern());
        hashSet.add(m1975("㭚ỏ滛ﾸ㬱Ẻ滃ￏ").intern());
        hashSet.add(m1975("㭑Ằ滆ﾾ").intern());
        String[] s = h.b().s();
        int i2 = 0;
        if (s != null && s.length > 0) {
            for (String str : s) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        if (hashSet.size() > 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                try {
                    String str2 = (String) it.next();
                    if (!TextUtils.isEmpty(str2)) {
                        i2++;
                        if (i2 > 0) {
                            try {
                                sb.append(m1975("㬥").intern());
                            } catch (Throwable unused) {
                            }
                        }
                        sb.append(str2);
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٍٍٍََُِِّٕٖٜٖٖٟٜٟٟٖٖٓٓٞٙٗٛٚٞٔٚ٘ٔ٘  reason: not valid java name and contains not printable characters */
    private static String m1975(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15113));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7810));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28406));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍٍََُُُْْْْٖٖٕٕٖٕٟٓٓٓٓٚٝٚٝٗٚٗٞ٘٘ٔٓٔ  reason: not valid java name and contains not printable characters */
    private static int m1976(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1243664895;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.k.a.a.a.a.g
    public JSONObject a() {
        b();
        return c();
    }
}
