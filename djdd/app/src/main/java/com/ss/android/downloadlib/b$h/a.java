package com.ss.android.downloadlib.b$h;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.f.h;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AppInfo.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public long f5591a;

    /* renamed from: b  reason: collision with root package name */
    public long f5592b;

    /* renamed from: c  reason: collision with root package name */
    public long f5593c;

    /* renamed from: d  reason: collision with root package name */
    public String f5594d;

    /* renamed from: e  reason: collision with root package name */
    public String f5595e;

    /* renamed from: f  reason: collision with root package name */
    public String f5596f;

    /* renamed from: g  reason: collision with root package name */
    public String f5597g;

    /* renamed from: h  reason: collision with root package name */
    public long f5598h;

    public a() {
    }

    /* renamed from: ٌٌَُُُُِّْْْْْٕٜٕٖٕٕٟٖٜٕٛٞٝٚٗٞٗٞ٘ٔ٘ٞٛٛٓ٘  reason: not valid java name and contains not printable characters */
    private static int m4722(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1753515051);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍََُُِِّّْْٖٕٟٜٖٜٞٓٗٞٙٔٞٛٔٝٓ٘ٞٛٓ  reason: not valid java name and contains not printable characters */
    private static String m4723(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58593));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39549));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32103));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        this.f5598h = System.currentTimeMillis();
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m4723("\ue48c騹紈ﾈ\ue48f騑紈ﾞ\ue485騴紃").intern(), this.f5591a);
            jSONObject.put(m4723("\ue48c騼紃ﾶ\ue485").intern(), this.f5592b);
            jSONObject.put(m4723("\ue48c騸紟ﾋ\ue4b7騜紋ﾊ\ue484").intern(), this.f5593c);
            jSONObject.put(m4723("\ue48c騭紆ﾜ\ue48a騜紀ﾚ\ue4af騜紊ﾚ").intern(), this.f5594d);
            jSONObject.put(m4723("\ue48c騼紗ﾏ\ue4af騜紊ﾚ").intern(), this.f5595e);
            jSONObject.put(m4723("\ue48c騱紈ﾘ\ue4a4騅紓ﾍ\ue480").intern(), this.f5596f);
            jSONObject.put(m4723("\ue48c騻紎ﾓ\ue484騳紆ﾒ\ue484").intern(), this.f5597g);
            jSONObject.put(m4723("\ue48c騩紎ﾒ\ue484騮紓ﾞ\ue48c騍").intern(), this.f5598h);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public a(long j2, long j3, long j4, String str, String str2, String str3, String str4) {
        this.f5591a = j2;
        this.f5592b = j3;
        this.f5593c = j4;
        this.f5594d = str;
        this.f5595e = str2;
        this.f5596f = str3;
        this.f5597g = str4;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        try {
            aVar.f5591a = h.a(jSONObject, m4723("\ue48c騹紈ﾈ\ue48f騑紈ﾞ\ue485騴紃").intern());
            aVar.f5592b = h.a(jSONObject, m4723("\ue48c騼紃ﾶ\ue485").intern());
            aVar.f5593c = h.a(jSONObject, m4723("\ue48c騸紟ﾋ\ue4b7騜紋ﾊ\ue484").intern());
            aVar.f5594d = jSONObject.optString(m4723("\ue48c騭紆ﾜ\ue48a騜紀ﾚ\ue4af騜紊ﾚ").intern());
            aVar.f5595e = jSONObject.optString(m4723("\ue48c騼紗ﾏ\ue4af騜紊ﾚ").intern());
            aVar.f5596f = jSONObject.optString(m4723("\ue48c騱紈ﾘ\ue4a4騅紓ﾍ\ue480").intern());
            aVar.f5597g = jSONObject.optString(m4723("\ue48c騻紎ﾓ\ue484騳紆ﾒ\ue484").intern());
            aVar.f5598h = h.a(jSONObject, m4723("\ue48c騩紎ﾒ\ue484騮紓ﾞ\ue48c騍").intern());
            return aVar;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
