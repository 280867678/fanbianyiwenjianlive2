package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WithdrawalRecord.java */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    public int f3728a;

    /* renamed from: b  reason: collision with root package name */
    public int f3729b;

    /* renamed from: c  reason: collision with root package name */
    public int f3730c;

    /* renamed from: d  reason: collision with root package name */
    public String f3731d;

    /* renamed from: e  reason: collision with root package name */
    public String f3732e;

    /* renamed from: f  reason: collision with root package name */
    public String f3733f;

    /* renamed from: g  reason: collision with root package name */
    public String f3734g;

    /* renamed from: h  reason: collision with root package name */
    public int f3735h;

    /* renamed from: i  reason: collision with root package name */
    public int f3736i;

    public static List<w> a(JSONObject jSONObject) {
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            optJSONArray = jSONObject.optJSONArray(m2614("栋準꙰ﾋ").intern());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (optJSONArray == null) {
            return arrayList;
        }
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
            w wVar = new w();
            wVar.f3728a = jSONObject2.optInt(m2614("栆溒Ꙭﾊ栩溋").intern());
            wVar.f3731d = jSONObject2.optString(m2614("栆溜Ꙡﾐ栲溑ꙷﾶ栣").intern());
            wVar.f3732e = jSONObject2.optString(m2614("栆溜Ꙡﾐ栲溑ꙷﾱ栦溒Ꙧ").intern());
            wVar.f3733f = jSONObject2.optString(m2614("栄溍Ꙧﾞ栳溚").intern());
            wVar.f3734g = jSONObject2.optString(m2614("栊溌Ꙥ").intern());
            wVar.f3735h = jSONObject2.optInt(m2614("栓溆꙳ﾚ").intern());
            wVar.f3736i = jSONObject2.optInt(m2614("栔溋Ꙣﾋ栢").intern());
            wVar.f3729b = jSONObject2.optInt(m2614("栕溚Ꙣﾓ栆溒Ꙭﾊ栩溋").intern());
            wVar.f3730c = jSONObject2.optInt(m2614("栏溞ꙭﾛ栫準ꙭﾘ栁溚Ꙧ").intern());
            arrayList.add(wVar);
        }
        return arrayList;
    }

    /* renamed from: ًًًٌٍَََُِّّّْْْْٜٖٜٟٟٟٕٜٚٗٝٚٞٔٓٝٞٛٙٝٙٗٙ  reason: not valid java name and contains not printable characters */
    private static int m2613(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 758390476;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍََِِّّْْٟٜٜٕٜٟٕٕٜٖٗٓٙٝٝٓٗٚٓٔٛ٘ٙٓٙٝٚ  reason: not valid java name and contains not printable characters */
    private static String m2614(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26695));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28415));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42499));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
