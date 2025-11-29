package com.bytedance.embedapplog.b;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.e.b;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends c {

    /* renamed from: g  reason: collision with root package name */
    private static final long[] f1345g = {t.T_MS_MINUTE};

    /* renamed from: d  reason: collision with root package name */
    private final b f1346d;

    /* renamed from: e  reason: collision with root package name */
    private final i f1347e;

    /* renamed from: f  reason: collision with root package name */
    private long f1348f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context, i iVar, b bVar) {
        super(context);
        this.f1346d = bVar;
        this.f1347e = iVar;
    }

    /* renamed from: ًًٌٌٌٍٍٍُُّّْْٕٟٖٜٜٕٟٕٙٚٛٚٙٓٚ٘ٗٞٙٞٔٗٗٞٝ٘  reason: not valid java name and contains not printable characters */
    private static String m609(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64968));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63710));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11173));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَََُُِّْْْٟٖٟٕٜٕٖٟٖٖٕٜٚٗٔٙ٘ٚٙٛٔٗ٘ٗٛٛ  reason: not valid java name and contains not printable characters */
    private static int m610(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-691806800);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean a() {
        return false;
    }

    @Override // com.bytedance.embedapplog.b.c
    long b() {
        return this.f1348f + t.T_MS_MINUTE;
    }

    @Override // com.bytedance.embedapplog.b.c
    long[] c() {
        return f1345g;
    }

    @Override // com.bytedance.embedapplog.b.c
    public boolean d() {
        Bundle a2;
        long currentTimeMillis = System.currentTimeMillis();
        k e2 = e.e();
        if (!(e2 == null || (a2 = e2.a(currentTimeMillis, 50000L)) == null)) {
            AppLog.onEventV3(m609("ﶸ\uf8b2\u2bc4ﾆﶗ\uf8ad\u2bc0ﾌﶻ\uf8b7\u2bcaﾑ").intern(), a2);
            AppLog.flush();
        }
        if (this.f1347e.o() == 0) {
            return false;
        }
        JSONObject b2 = this.f1347e.b();
        if (b2 != null) {
            boolean a3 = this.f1346d.a(b2);
            this.f1348f = System.currentTimeMillis();
            return a3;
        }
        com.bytedance.embedapplog.util.h.a(null);
        return false;
    }

    @Override // com.bytedance.embedapplog.b.c
    String e() {
        return m609("ﶸ").intern();
    }
}
