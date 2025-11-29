package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.j;
import d.e.b.h.p;
import java.util.List;
import org.json.JSONObject;

/* compiled from: USBGoods.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    public int f3711a;

    /* renamed from: b  reason: collision with root package name */
    public String f3712b;

    /* renamed from: c  reason: collision with root package name */
    public String f3713c;

    /* renamed from: d  reason: collision with root package name */
    public String f3714d;

    /* renamed from: e  reason: collision with root package name */
    public String f3715e;

    /* renamed from: f  reason: collision with root package name */
    public double f3716f;

    public static List<u> a(JSONObject jSONObject) {
        return j.a(jSONObject, m2610("㯨◪\udb85ﾋ").intern(), p.a());
    }

    /* renamed from: ًًًٌٌٍٍٍَُُُِّّْٕٖٖٖٟٟٜٛٓ٘ٔٛٝٙٙٔ٘ٓٛٛٔٓٚٛ  reason: not valid java name and contains not printable characters */
    private static int m2609(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1165300966;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍَُُُِِِِّّْٜٖٟٖٕٜٜٜٙٝٓٛٚٙٝٝٗ٘ٛٝٚٓٓٛٛ  reason: not valid java name and contains not printable characters */
    private static String m2610(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15268));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9603));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56310));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
