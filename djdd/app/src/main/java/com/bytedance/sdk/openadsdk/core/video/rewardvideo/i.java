package com.bytedance.sdk.openadsdk.core.video.rewardvideo;

import a.b.a.h0;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SpCache.java */
/* loaded from: classes.dex */
class i {

    /* renamed from: a  reason: collision with root package name */
    private String f2628a;

    /* renamed from: b  reason: collision with root package name */
    private Context f2629b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Context context, String str) {
        this.f2629b = context;
        this.f2628a = TextUtils.isEmpty(str) ? "" : str;
    }

    @h0
    private Context b() {
        Context context = this.f2629b;
        return context == null ? n.a() : context;
    }

    private String c() {
        return this.f2628a + m1756("楺\ue204ꇦﾌ楉\ue20aꇶ").intern();
    }

    private String d() {
        return this.f2628a + m1756("楺\ue204ꇦﾌ楉\ue20aꇶﾠ楕\ue217ꇧﾓ楊\ue204ꇦ").intern();
    }

    @h0
    private SharedPreferences f(String str) {
        try {
            if (b() != null) {
                return b().getSharedPreferences(str, 0);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String g(String str) {
        if (TextUtils.isEmpty(str)) {
            str = m1756("椕").intern();
        }
        return this.f2628a + m1756("楺\ue206ꇣﾜ楍\ue200ꇝ").intern() + str;
    }

    /* renamed from: ًًًٌََُّْْٕٖٟٖٖٕٜٟٜٜٗٚٛٙٗٛٗٔٓٛ٘ٚٗٓٚٗٗٔٛٛ  reason: not valid java name and contains not printable characters */
    private static int m1755(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1004481411;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًًٌُِِِِِّّْٜٕٕٜٕٟٟٟٞ٘٘ٗٛٞٚٙٚٝٓٓٗٝٝٚ  reason: not valid java name and contains not printable characters */
    private static String m1756(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26917));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57957));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41346));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(String str) {
        try {
            boolean b2 = b.b();
            String intern = m1756("楈\ue204ꇶﾚ楗\ue20cꇣﾓ楺\ue201ꇣﾋ楄").intern();
            return b2 ? a.b(g(str), intern, (String) null) : f(g(str)).getString(intern, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @h0
    public AdSlot e(String str) {
        String str2;
        try {
            if (b.b()) {
                str2 = a.b(c(), str, (String) null);
            } else {
                str2 = f(c()).getString(str, null);
            }
            return ac.a(str2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b(String str) {
        long j2 = 0;
        try {
            boolean b2 = b.b();
            String intern = m1756("楆\ue217ꇧﾞ楑\ue200ꇝﾋ楌\ue208ꇧ").intern();
            j2 = b2 ? a.a(g(str), intern, 0L) : f(g(str)).getLong(intern, 0L);
        } catch (Throwable unused) {
        }
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(String str) {
        try {
            boolean b2 = b.b();
            String intern = m1756("楍\ue204ꇱﾠ楕\ue209ꇣﾆ楀\ue201").intern();
            return b2 ? a.a(g(str), intern, true) : f(g(str)).getBoolean(intern, true);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(String str) {
        try {
            if (b.b()) {
                a.a(g(str));
            } else {
                f(g(str)).edit().clear().apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        try {
            boolean b2 = b.b();
            String intern = m1756("楈\ue204ꇶﾚ楗\ue20cꇣﾓ楺\ue201ꇣﾋ楄").intern();
            String intern2 = m1756("楆\ue217ꇧﾞ楑\ue200ꇝﾋ楌\ue208ꇧ").intern();
            String intern3 = m1756("楍\ue204ꇱﾠ楕\ue209ꇣﾆ楀\ue201").intern();
            if (b2) {
                a.a(g(str), intern3, (Boolean) false);
                a.a(g(str), intern2, Long.valueOf(System.currentTimeMillis()));
                a.a(g(str), intern, str2);
                return;
            }
            f(g(str)).edit().putBoolean(intern3, false).putLong(intern2, System.currentTimeMillis()).putString(intern, str2).apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(AdSlot adSlot) {
        if (adSlot != null) {
            try {
                if (!TextUtils.isEmpty(adSlot.getCodeId())) {
                    String a2 = ac.a(adSlot);
                    boolean b2 = b.b();
                    String intern = m1756("楕\ue217ꇧﾓ楊\ue204ꇦﾠ楁\ue204ꇶﾞ").intern();
                    if (b2) {
                        a.a(d(), intern, a2);
                    } else {
                        f(d()).edit().putString(intern, a2).apply();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(AdSlot adSlot) {
        if (adSlot != null) {
            try {
                if (!TextUtils.isEmpty(adSlot.getCodeId())) {
                    String a2 = ac.a(adSlot);
                    if (b.b()) {
                        a.a(c(), adSlot.getCodeId(), a2);
                    } else {
                        f(c()).edit().putString(adSlot.getCodeId(), a2).apply();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @h0
    public AdSlot a() {
        String str;
        try {
            boolean b2 = b.b();
            String intern = m1756("楕\ue217ꇧﾓ楊\ue204ꇦﾠ楁\ue204ꇶﾞ").intern();
            if (b2) {
                str = a.b(d(), intern, (String) null);
                a.a(d());
            } else {
                SharedPreferences f2 = f(d());
                String string = f2.getString(intern, null);
                f2.edit().clear().apply();
                str = string;
            }
            return ac.a(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
