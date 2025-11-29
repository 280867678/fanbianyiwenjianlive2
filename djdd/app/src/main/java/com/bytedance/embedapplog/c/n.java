package com.bytedance.embedapplog.c;

import android.content.Context;
import com.bytedance.embed_device_register.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1404e;

    /* renamed from: f  reason: collision with root package name */
    private final h f1405f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Context context, h hVar) {
        super(true, false);
        this.f1404e = context;
        this.f1405f = hVar;
    }

    /* renamed from: ًًٌٌٍٍَََُُِِِّّْٖٜٕٖٖٖٖ٘ٔٓٝ٘ٓٞٙٝٙٝٓٛٔٝٓ  reason: not valid java name and contains not printable characters */
    private static String m647(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61830));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27428));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 636));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍَُُِِّّْٜٜٖٜٕٕٖٜٜٟٚٞٝٛٙٗٔٔٔٞٓٚ٘ٗٚٗٔ  reason: not valid java name and contains not printable characters */
    private static int m648(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1088558044;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        Map<String, String> b2 = b.b(this.f1404e, this.f1405f.x());
        if (b2 == null) {
            return false;
        }
        jSONObject.put(m647("\uf1e9歅ȕﾛ").intern(), new JSONObject(b2));
        return true;
    }
}
