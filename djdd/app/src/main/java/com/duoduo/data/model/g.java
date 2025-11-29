package com.duoduo.data.model;

import android.graphics.Bitmap;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.f;
import d.e.b.h.j;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Cover.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public int f3627a;

    /* renamed from: b  reason: collision with root package name */
    public int f3628b;

    /* renamed from: c  reason: collision with root package name */
    public String f3629c;

    /* renamed from: d  reason: collision with root package name */
    public Bitmap f3630d;

    /* renamed from: ًًٌٌٌَُّّْٜٟٖٖٕٖٓٗٔٙٛٛٝٝٞٚٛٔٚٚٛ٘ٝٛٗٞٞٛٝٙ  reason: not valid java name and contains not printable characters */
    private static String m2575(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 990));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12675));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8643));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٍَُِِّّّْٕٖٟٟٕٕٕٗٙٞٔٗ٘ٝٓٗٝٛٙٓٛ٘ٔٓ  reason: not valid java name and contains not printable characters */
    private static int m2576(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1096657558);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return m2575("ϱ\u31e7↩\uffd0ν\u31eb↭\uffd0").intern() + this.f3628b + m2575("ϱ").intern() + this.f3627a + m2575("ϰ\u31e9↳ﾘ").intern();
    }

    public static List<g> a(JSONObject jSONObject) {
        return j.a(jSONObject, m2575("Β\u31ea↰ﾋ").intern(), f.a());
    }
}
