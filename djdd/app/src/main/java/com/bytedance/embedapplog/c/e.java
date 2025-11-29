package com.bytedance.embedapplog.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embed_device_register.b;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e extends c {

    /* renamed from: e  reason: collision with root package name */
    private final h f1379e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context, h hVar) {
        super(true, false);
        this.f1379e = hVar;
    }

    /* renamed from: ًٌٌٌٍٍََُُُُُُِِّْٕٕٖٟٜٔٔٚٔٝٔٚٝٗٓٞٓٞٔٝٓ٘  reason: not valid java name and contains not printable characters */
    private static String m629(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25889));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27424));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2928));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍََُُِِّْْٕٕٟٖٕٕٗٙٔٙٔٔ٘ٓٔ٘ٓٔٔٚٚٔ٘٘٘  reason: not valid java name and contains not printable characters */
    private static int m630(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 168910961;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        String a2 = b.a(this.f1379e.x());
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        jSONObject.put(m629("敂歄ଙﾛ").intern(), a2);
        return true;
    }
}
