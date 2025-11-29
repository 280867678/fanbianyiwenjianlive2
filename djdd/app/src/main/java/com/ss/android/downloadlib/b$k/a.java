package com.ss.android.downloadlib.b$k;

import android.text.TextUtils;
import android.util.Base64;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.f.h;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.f.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: UploadHelper.java */
/* loaded from: classes.dex */
public class a {

    /* compiled from: UploadHelper.java */
    /* renamed from: com.ss.android.downloadlib.b$k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class RunnableC0126a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map f5618a;

        RunnableC0126a(Map map) {
            this.f5618a = map;
        }

        /* renamed from: ًًٌٍُُِّّّّّْْٜٟٕٜٖٖٕٕٟٕٕٜٕٜٟٓٔٚٚٚٗ٘٘ٙٝ٘  reason: not valid java name and contains not printable characters */
        private static String m4734(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 36633));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16522));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63916));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٍٍَََُِّّّْٖٕٜٜٖٕٚٞٙٝٙ٘ٓٞٓٓ٘ٓٝٗٔٗٞٓٗ  reason: not valid java name and contains not printable characters */
        private static int m4735(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 399210062;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.r.e().a(m4734("轉䃅刺ﾫ").intern(), m4734("轱䃾律ﾏ轪䂰旅\uffd0轺䃸療\uffd1轻䃳律ﾚ载䃫蓼ﾜ轼䂤紐ﾐ轴䂥留ﾊ载䃣律\uffd0轰䃤履ﾏ轼䃩律\uffd0轺䃦暈ﾚ轷䃾旅ﾞ轩䃺旅ﾍ轼䃹柳ﾑ载䂥").intern(), this.f5618a, null);
        }
    }

    public static void a(c cVar, long j2, String str, String str2) {
        String intern = m4733("\ue4f4ʰǂﾍ\ue48cʂǀﾚ\ue4cfʷ").intern();
        if (cVar != null && b.r.e() != null) {
            try {
                HashMap hashMap = new HashMap();
                String str3 = b.r.i().f9609b;
                hashMap.put(m4733("\ue4c7ʱǈﾒ").intern(), str3);
                String valueOf = String.valueOf(System.currentTimeMillis());
                hashMap.put(m4733("\ue4d5ʪǊﾚ\ue4d2ʷǆﾒ\ue4d1").intern(), valueOf);
                hashMap.put(m4733("\ue4d2ʪǀﾑ\ue4c0ʷǒﾍ\ue4c4").intern(), a(str3, valueOf));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(m4733("\ue4c0ʧǸﾖ\ue4c5").intern(), j2);
                jSONObject.put(m4733("\ue4cdʬǀﾠ\ue4c4ʻǓﾍ\ue4c0").intern(), str);
                jSONObject.put(m4733("\ue4c5ʬǐﾑ\ue4cdʬǆﾛ\ue4feʶǕﾓ").intern(), cVar.t0());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m4733("\ue4c0ʳǗﾠ\ue4cfʢǊﾚ").intern(), cVar.s0());
                jSONObject2.put(m4733("\ue4d1ʢǄﾔ\ue4c0ʤǂﾠ\ue4cfʢǊﾚ").intern(), str2);
                jSONObject2.put(m4733("\ue4d1ʢǄﾔ\ue4c0ʤǂﾠ\ue4d2ʪǝﾚ").intern(), cVar.s());
                List<e> b2 = cVar.b();
                if (b2 != null && !b2.isEmpty()) {
                    Iterator<e> it = b2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        e next = it.next();
                        if (TextUtils.equals(next.a(), intern)) {
                            jSONObject2.put(intern, next.b());
                            break;
                        }
                    }
                }
                jSONObject.put(m4733("\ue4d3ʦǖﾊ\ue4c4ʰǓﾠ\ue4c8ʭǁﾐ").intern(), jSONObject2.toString());
                hashMap.put(m4733("\ue4c8ʭǁﾐ").intern(), jSONObject.toString());
                com.ss.android.downloadlib.e.c().a(new RunnableC0126a(hashMap));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: ًٌٍَََُُُُِّْْْٟٕٟٕٕٟٜٖٔٞ٘ٛٚ٘ٝٔٛٛٓٓ٘ٔٝٞٝ  reason: not valid java name and contains not printable characters */
    private static int m4732(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1725715365);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍََُُِِّّْْٕٟٕٕٟٕٖٖٟٟٗٚٙٞٓٝٓٙٙٙٞٚٛٙٝ  reason: not valid java name and contains not printable characters */
    private static String m4733(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58529));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 707));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 423));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static String a(String str, String str2) {
        try {
            return Base64.encodeToString(h.a((str + m4733("\ue4dd").intern() + str2).getBytes(), m4733("\ue494˺Ƒﾙ\ue499˱Ɣﾙ\ue493˻Ɣﾛ\ue495ʢǁ\uffc8\ue492ʦǆﾛ\ue492ʦǆ\uffc9").intern().getBytes(), m4733("\ue4e9ʮǆﾜ\ue4f2ʋǦￎ").intern()), 2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
