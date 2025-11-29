package com.bytedance.tea.crash.upload;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: Response.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final int f3574a;

    /* renamed from: b  reason: collision with root package name */
    private String f3575b;

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f3576c;

    public f(int i2) {
        this.f3574a = i2;
    }

    /* renamed from: ًًًًٌٍَََُُُِّّْْٕٜٖٟٕٗٗٔٞٙٔٓٔٞٔٞٓٔٗٚٓٗٗ  reason: not valid java name and contains not printable characters */
    private static int m2553(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1236038379);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُُُُُُِِّْْْْْٜٕٖٟٜٚٔ٘٘ٙٗٔٛٛٝٞٛٗٝٗ  reason: not valid java name and contains not printable characters */
    private static String m2554(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6570));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42237));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4013));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean a() {
        return this.f3574a == 0;
    }

    public f(int i2, Throwable th) {
        this.f3574a = i2;
        if (th != null) {
            this.f3575b = th.getMessage();
        }
    }

    public f(int i2, String str) {
        this.f3574a = i2;
        this.f3575b = str;
    }

    public f(int i2, JSONObject jSONObject) {
        this.f3574a = i2;
        this.f3576c = jSONObject;
    }
}
