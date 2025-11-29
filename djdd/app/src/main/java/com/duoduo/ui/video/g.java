package com.duoduo.ui.video;

import com.duoduo.data.model.c;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.d.v0.a.c.a;

/* compiled from: VideoCommentAdapter.java */
/* loaded from: classes.dex */
class g implements a<Object> {
    /* renamed from: ًًًٌٍٍٍََََُُُِِّْْٖٕٟٖٕ٘ٛٔٚٔٛٔٔ٘ٓٓ٘ٝٝٗٛ  reason: not valid java name and contains not printable characters */
    private static String m3267(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51872));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12718));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60017));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍٍُُُِِِِِِّْٖٖٕٜٜٚٔٔٞٛٓٗٝٔٛٝٗٗٙٙٗ  reason: not valid java name and contains not printable characters */
    private static int m3268(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-636207097);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.e.d.v0.a.c.a
    public int a() {
        return m3268(2013988814);
    }

    @Override // d.e.d.v0.a.c.a
    public boolean a(Object obj, int i2) {
        return obj instanceof c;
    }

    @Override // d.e.d.v0.a.c.a
    public void a(d.e.d.v0.a.c.c cVar, Object obj, int i2) {
        cVar.a(R.id.tv_group_name, ((c) obj).f3606b);
    }
}
