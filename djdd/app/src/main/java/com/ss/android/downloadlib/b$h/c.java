package com.ss.android.downloadlib.b$h;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: DownloadFinishInfo.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private Long f5607a;

    /* renamed from: b  reason: collision with root package name */
    private String f5608b;

    public c() {
        this.f5607a = 0L;
        this.f5608b = "";
    }

    /* renamed from: ًًًٌٌٌٍٍَََُُِّٖٟٕٟٕٖٕٚٝٚٛٚٓٝٚٔٓٗٚٚٚٛٝٓٝ  reason: not valid java name and contains not printable characters */
    private static String m4728(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22348));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57567));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36067));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍََُُِِّّّْْْٟٖٜٕٟٕٖٜٔٛٔٞٚ٘ٗٚ٘ٛٛ٘٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m4729(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-705624485);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m4728("圡\ue09e貇ﾶ在").intern(), this.f5607a);
            jSONObject.put(m4728("圡\ue08f貂ﾜ圧\ue0be貄ﾚ圂\ue0be貎ﾚ").intern(), this.f5608b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String b() {
        return this.f5608b;
    }

    public Long c() {
        return this.f5607a;
    }

    public c(Long l, String str) {
        this.f5607a = l;
        this.f5608b = str;
    }

    public void a(JSONObject jSONObject) {
        try {
            this.f5607a = Long.valueOf(jSONObject.optLong(m4728("圡\ue09e貇ﾶ在").intern()));
            this.f5608b = jSONObject.optString(m4728("圡\ue08f貂ﾜ圧\ue0be貄ﾚ圂\ue0be貎ﾚ").intern());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(String str) {
        this.f5608b = str;
    }
}
