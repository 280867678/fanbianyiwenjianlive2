package com.ss.android.downloadlib.f;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b$h.b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DownloadDataAdapterUtils.java */
/* loaded from: classes.dex */
public class c {
    public static String a(String str, long j2, int i2, String str2, boolean z, JSONObject jSONObject, String str3, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(m4847("\u0de1\uda84桞ﾍ\u0de5").intern(), str);
            jSONObject3.put(m4847("\u0de1\uda84桞ﾠෲ\uda9d框ﾊ\u0de1").intern(), j2);
            jSONObject3.put(m4847("෴\uda93桙ﾖ\u0df0\uda95桅ﾑ").intern(), i2);
            jSONObject3.put(m4847("\u0de8\uda93桍ﾠ\u0de1\uda84桞ﾍ\u0de5").intern(), str2);
            jSONObject3.put(m4847("\u0ded\uda8f桵ﾚ\u0dea\uda9d案ﾓ\u0de1\udaa3案ﾞ\u0de7\uda97桎ﾖ\u0de5\uda90桅ﾘ").intern(), z);
            if (jSONObject != null) {
                jSONObject3.put(m4847("\u0de1\uda84桞ﾍ\u0de5\udaa3桀ﾌ\u0deb\uda92").intern(), jSONObject.toString());
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject3.put(m4847("\u0dea\uda93桞ﾖ\u0de2\uda95桉ﾞ\u0df0\uda95桅ﾑෛ\uda96桟ﾒ෴\udaa3桟ﾍ\u0de8").intern(), str3);
            }
            if (jSONObject2 != null) {
                jSONObject3.put(m4847("\u0de0\uda93桝ﾑ\u0de8\uda93桋ﾛෛ\uda8f桏ﾋ\u0df0\uda95桄ﾘ\u0df7\udaa3桀ﾌ\u0deb\uda92").intern(), jSONObject2.toString());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject3.toString();
    }

    /* renamed from: ًًٌٍٍٍََََُُُِِِِّّّْٕٖٟٟٖٜٙٓٔٛٗٗ٘ٔٓٛٗٛٗ  reason: not valid java name and contains not printable characters */
    private static int m4846(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-71306542);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٍٍٍٍََََِِِِّّْٜٜٖٕٟٞٗٓٓٛٛٓٞٝٓ٘ٙٚٓٙٞٞٓٗٝ  reason: not valid java name and contains not printable characters */
    private static String m4847(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3460));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56060));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26666));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static b a(com.ss.android.socialbase.downloader.f.c cVar) {
        Exception e2;
        String I0 = cVar.I0();
        String str = "";
        long j2 = 0;
        boolean z = false;
        try {
        } catch (Exception e3) {
            e2 = e3;
            j2 = 0;
        }
        if (!TextUtils.isEmpty(I0)) {
            JSONObject jSONObject = new JSONObject(I0);
            j2 = h.a(jSONObject, m4847("\u0de1\uda84桞ﾍ\u0de5").intern());
            try {
                str = jSONObject.optString(m4847("\u0de8\uda93桍ﾠ\u0de1\uda84桞ﾍ\u0de5").intern());
                z = jSONObject.optBoolean(m4847("\u0ded\uda8f桵ﾚ\u0dea\uda9d案ﾓ\u0de1\udaa3案ﾞ\u0de7\uda97桎ﾖ\u0de5\uda90桅ﾘ").intern());
                j2 = h.a(jSONObject, m4847("\u0de1\uda84桞ﾠෲ\uda9d框ﾊ\u0de1").intern());
            } catch (Exception e4) {
                e2 = e4;
                e2.printStackTrace();
                return new b.a().a(j2).a(str).a(z).b(j2).a();
            }
            return new b.a().a(j2).a(str).a(z).b(j2).a();
        }
        j2 = 0;
        return new b.a().a(j2).a(str).a(z).b(j2).a();
    }
}
