package com.ss.android.downloadlib;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.e;
import com.ss.android.downloadlib.f.g;
import com.ss.android.downloadlib.f.h;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.d.a;
import com.ss.android.socialbase.downloader.f.c;
import java.io.File;
import org.json.JSONObject;

/* compiled from: BaseDownloadMonitorListener.java */
/* loaded from: classes.dex */
public class d implements d.j {

    /* renamed from: a  reason: collision with root package name */
    private static String f5714a = "d";

    /* renamed from: ًًًٌٍََُُُِِِّّّْٕٟٖٟٖٖٜ٘ٞٔٝٓ٘ٞٛٚٙ٘ٝٙ٘ٔٚ  reason: not valid java name and contains not printable characters */
    private static int m4810(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-530619891);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍِِّّْْْٟٟٟٜٖٜٖٕٞٞٝٔٞٚ٘ٔٗٚٛٞٛٓٔٚٛٔٗٙ  reason: not valid java name and contains not printable characters */
    private static String m4811(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4310));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 826));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23957));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.appdownloader.d.j
    public void a(c cVar, a aVar, int i2) {
        Exception e2;
        if (cVar != null) {
            String intern = m4811("Ⴓ͂巡ﾍႷ").intern();
            try {
                if (i2 == -1 && aVar != null) {
                    String I0 = cVar.I0();
                    if (!TextUtils.isEmpty(I0)) {
                        long a2 = h.a(new JSONObject(I0), intern);
                        if (a2 > 0) {
                            b.a().a(a2, aVar.a(), h.a(aVar.getMessage(), b.r.h().optInt(m4811("Ⴓ͂巶ﾚႦ͎巼ﾐႸͥ巸ﾌႱͥ巹ﾚႸ͝巡ﾗ").intern(), 170)), cVar.W(), cVar);
                            if (h.a(aVar)) {
                                a(cVar);
                            }
                        }
                    }
                    i.a().a(cVar, aVar, "");
                    String str = f5714a;
                    g.b(str, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚己ﾐႡ͔巹ﾐႷ͞巀ﾍႺ̀嶵").intern() + cVar.t0() + m4811("ჶ͜巴ﾖႺ̚左ﾋႷ͎巠ﾌწ").intern() + aVar.a() + m4811("ჺ̚巳ﾞႿ͖嶵ﾒႳ͉左ﾞႱ͟嶯").intern() + aVar.b(), null);
                } else if (i2 == -3) {
                    g.a(f5714a, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚己ﾐႡ͔巹ﾐႷ͞嶵ﾌႣ͙巶ﾚႥ͉嶵ﾌႢ͛巧ﾋ").intern(), null);
                    if (cVar.x()) {
                        g.a(f5714a, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚己ﾐႡ͔巹ﾐႷ͞嶵ﾌႣ͙巶ﾚႥ͉嶵ﾜႷ͔巆ﾗႹ͍巛ﾐႢ͓巳ﾖႵ͛巡ﾖႹ͔").intern(), null);
                        return;
                    }
                    String I02 = cVar.I0();
                    if (!TextUtils.isEmpty(I02)) {
                        long a3 = h.a(new JSONObject(I02), intern);
                        String str2 = f5714a;
                        g.a(str2, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚己ﾐႡ͔巹ﾐႷ͞嶵ﾌႣ͙巶ﾚႥ͉嶵ﾌႢ͟工\uffdfႣ͈巹ￅჶ").intern() + cVar.t0() + m4811("ჺ̚巴ﾛ႟͞嶯\uffdf").intern() + a3, null);
                        if (a3 > 0) {
                            b.a(cVar, a3);
                            b.a().a(a3);
                            try {
                                a(Long.valueOf(a3), cVar);
                                i.a().a(cVar, "");
                                String str3 = f5714a;
                                g.a(str3, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚己ﾐႡ͔巹ﾐႷ͞嶵ﾌႣ͙巶ﾚႥ͉嶯\uffdf").intern() + cVar.t0(), null);
                            } catch (Exception e3) {
                                e2 = e3;
                                e2.printStackTrace();
                                String str4 = f5714a;
                                g.c(str4, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚巰ﾇႵ͟工ﾋႿ͕巻ￅჶ").intern() + e2.getMessage(), null);
                                return;
                            }
                        }
                    }
                    i.a().a(cVar, "");
                    String str32 = f5714a;
                    g.a(str32, m4811("Ⴙ͔巔ﾏႦ;巺ﾈႸ͖巺ﾞႲͷ巺ﾑႿ͎巺ﾍႅ͟巻ﾛჺ̚己ﾐႡ͔巹ﾐႷ͞嶵ﾌႣ͙巶ﾚႥ͉嶯\uffdf").intern() + cVar.t0(), null);
                }
            } catch (Exception e4) {
                e2 = e4;
            }
        }
    }

    private void a(c cVar) {
        if (b.r.h().optInt(m4811("Ⴓ͂巰ﾜႉ͙巹ﾚႷ͈巊ﾌႦ͛巶ﾚႉ͉巢ﾖႢ͙巽").intern(), 0) != 0) {
            b.j.c.a().a(cVar);
        }
    }

    private void a(Long l, c cVar) {
        String h2 = h.h(b.r.a(), cVar.u0() + File.separator + cVar.r0());
        if (TextUtils.isEmpty(h2)) {
            h2 = "";
        }
        e.c.b().a(l, h2);
    }
}
