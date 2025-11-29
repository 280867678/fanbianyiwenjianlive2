package com.duoduo.data.model;

import com.duoduo.util.c;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AudioInfo.java */
/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: f  reason: collision with root package name */
    private static final long f3599f = 2;

    /* renamed from: a  reason: collision with root package name */
    public int f3600a;

    /* renamed from: b  reason: collision with root package name */
    public long f3601b;

    /* renamed from: c  reason: collision with root package name */
    public int f3602c;

    /* renamed from: d  reason: collision with root package name */
    public String f3603d;

    /* renamed from: e  reason: collision with root package name */
    public int f3604e;

    /* renamed from: ًًًًٌٌٍٍٍُُُُِِّْْٖٟٖٖٖٟٖٜٖٜٜٓٝٗٙٙ٘ٔٚٓٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2565(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-905615222);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَََّّّٟٜٖٟٟٖٖٝ٘ٞٝٚٗ٘ٗ٘ٙٚٚٗٓٓ٘ٓٗٞٔٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2566(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 65089));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64734));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41702));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        int i2 = this.f3600a;
        if (i2 != 0) {
            String intern = m2566("\ufe6eﲳꊖￌ﹨").intern();
            if (i2 == 1) {
                return m2566("陆괘㔕狗﹩").intern() + c.b(this.f3601b) + intern;
            } else if (i2 == 2) {
                return m2566("撙ꠟ㔕狗﹩").intern() + c.b(this.f3601b) + intern;
            } else if (i2 != 3) {
                return "";
            } else {
                return m2566("鮡龁㔕狗﹩").intern() + c.b(this.f3601b) + m2566("\ufe6eﲸꊊﾞ︢ﳷ").intern();
            }
        } else {
            return m2566("錀覛㔕狗﹩").intern() + c.b(this.f3601b) + m2566("\ufe6eﲺꊇﾋ﹨").intern();
        }
    }

    public static List<b> a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                b bVar = new b();
                bVar.f3600a = jSONObject.getInt(m2566("︐ﲫꊇﾓ\ufe28ﲪꊟ").intern());
                bVar.f3601b = jSONObject.getInt(m2566("︒ﲷꊜﾚ").intern());
                bVar.f3602c = jSONObject.getInt(m2566("︃ﲷꊒﾍ︠ﲪꊃ").intern());
                String string = jSONObject.getString(m2566("︑ﲿꊒﾗ").intern());
                if (a.IsEncrypt) {
                    bVar.f3603d = com.duoduo.util.s0.c.e(string);
                } else {
                    bVar.f3603d = string;
                }
                arrayList.add(bVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }
}
