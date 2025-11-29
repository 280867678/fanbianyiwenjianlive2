package com.bytedance.embedapplog.c;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.embedapplog.util.d;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1403e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Context context) {
        super(true, true);
        this.f1403e = context;
    }

    /* renamed from: ًًًٌَََُِِّّّّّْْْْْٖٟٜٖٟٕٟٖٕٖٗٛٙٝٙٔ٘ٝٔٗ  reason: not valid java name and contains not printable characters */
    private static int m645(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1279203342);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍَُُِِِّّْْْْٜٖٜٜٟٖٚٚٗ٘ٛ٘ٚٞٙٓٛٝٚٚ٘  reason: not valid java name and contains not printable characters */
    private static String m646(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63671));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55464));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11248));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    @SuppressLint({"MissingPermission"})
    public boolean a(JSONObject jSONObject) {
        i.a(jSONObject, m646("\uf8d6\ud8cb\u2b93ﾚ\uf8c4\ud8db").intern(), d.c(this.f1403e));
        return true;
    }
}
