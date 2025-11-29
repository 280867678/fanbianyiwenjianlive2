package com.ali.auth.third.core.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class RpcRequest {
    public boolean NEED_ECODE = false;
    public boolean NEED_SESSION = false;
    public ArrayList<String> paramNames = new ArrayList<>();
    public ArrayList<Object> paramValues = new ArrayList<>();
    public String target;
    public String version;

    /* renamed from: ًٍََُِّّْْٕٕٖٟٕٕٜٟٜٟٓٞٞٔٞٓٓٓٔٚٞٙٓٔٚٗٚٗٙٝ  reason: not valid java name and contains not printable characters */
    private static int m84(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1413563155;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍَِِِّّْٕٖٕٟٖٖٜٜٖٖٕٙٚٔٚٙٛٔٓٚٝٗٙٝٞٔٚٚ  reason: not valid java name and contains not printable characters */
    private static String m85(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8566));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 555));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61558));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void addParam(String str, Object obj) {
        this.paramNames.add(str);
        this.paramValues.add(obj);
    }

    public String toString() {
        return m85("ℤɛ\uf015ﾭℓɚ\uf003ﾚ℅ɟ\uf056ﾤℂɊ\uf004ﾘℓɟ\uf04b").intern() + this.target + m85("⅚ȋ\uf000ﾚ℄ɘ\uf01fﾐ℘Ȗ").intern() + this.version + m85("⅚ȋ\uf006ﾞ℄Ɋ\uf01bﾌ⅋").intern() + m85("Å").intern();
    }
}
