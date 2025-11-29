package com.bytedance.embedapplog.b;

import android.content.Context;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.d.a;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: d  reason: collision with root package name */
    private boolean f1323d;

    /* renamed from: e  reason: collision with root package name */
    private final i f1324e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, i iVar) {
        super(context);
        this.f1324e = iVar;
    }

    /* renamed from: ًًًًََُُّّّْْْٜٟٖٕٖٜٕٕٖٜٜٝ٘ٓٞٔٙ٘٘ٗٚٗٛٓٗٔ  reason: not valid java name and contains not printable characters */
    private static int m597(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2069935119);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًََََُِِّّّّّّْْٟٕٕٟٜٕٜٛ٘ٙٛٓٔٔٝٓٞٗٗٞٚٔ  reason: not valid java name and contains not printable characters */
    private static String m598(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33811));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59428));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1984));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    long b() {
        return this.f1323d ? Long.MAX_VALUE : 0L;
    }

    @Override // com.bytedance.embedapplog.b.c
    long[] c() {
        return i.f1349f;
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean d() {
        if (this.f1324e.o() != 0) {
            JSONObject a2 = this.f1324e.a();
            if (a2 != null) {
                this.f1323d = a.b(com.bytedance.embedapplog.d.b.a(this.f1325a, this.f1324e.a(), a.a().getActiveUri(), true, AppLog.getIAppParam()), a2);
            } else {
                h.a(null);
            }
        }
        return this.f1323d;
    }

    @Override // com.bytedance.embedapplog.b.c
    String e() {
        return m598("葲\ue847").intern();
    }
}
