package com.bytedance.embedapplog.b;

import android.app.Application;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.d.b;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: d  reason: collision with root package name */
    private long f1320d;

    /* renamed from: e  reason: collision with root package name */
    private final h f1321e;

    /* renamed from: f  reason: collision with root package name */
    private final i f1322f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Application application, i iVar, h hVar) {
        super(application);
        this.f1322f = iVar;
        this.f1321e = hVar;
    }

    /* renamed from: ًًٌٍٍٍَُُِِِِّّّّْْْْْْْٖٕٟٖٚٚٝٚٙٓٚٛٝٝٛ٘  reason: not valid java name and contains not printable characters */
    private static String m595(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52422));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37859));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21420));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍَََُّٕٜٟٖٖٖٖٕٕٟٟٕ٘ٗٚٗٛٓ٘ٚٛ٘٘ٝٔٙٔٓٔٚٚ  reason: not valid java name and contains not printable characters */
    private static int m596(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-471155973);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    long b() {
        long P = this.f1321e.P();
        if (P < 600000) {
            P = 600000;
        }
        return this.f1320d + P;
    }

    @Override // com.bytedance.embedapplog.b.c
    long[] c() {
        return i.f1350g;
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean d() {
        JSONObject a2 = this.f1322f.a();
        if (this.f1322f.o() == 0 || a2 == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m595("첮鎆反ﾛ첣鎑").intern(), this.f1322f.a());
        jSONObject.put(m595("첫鎂友ﾖ첥鎼变ﾞ첡").intern(), m595("첵鎐右ﾞ첶鎓右ﾓ첩鎄").intern());
        jSONObject.put(m595("척鎄叉ﾑ척鎗叅ﾒ첣").intern(), currentTimeMillis);
        JSONObject d2 = com.bytedance.embedapplog.d.a.d(b.a(this.f1325a, this.f1322f.a(), com.bytedance.embedapplog.d.a.a().getABConfigUri(), true, AppLog.getIAppParam()), jSONObject);
        if (d2 == null) {
            return false;
        }
        AppLog.getDataObserver().onRemoteAbConfigGet(!com.bytedance.embedapplog.util.i.a(AppLog.getAbConfig(), d2), d2);
        if (com.bytedance.embedapplog.util.h.f1489b) {
            com.bytedance.embedapplog.util.h.a(m595("첡鎆变ﾾ첤鎠參ﾑ철鎊友\uffdf").intern() + d2, null);
        }
        this.f1322f.a(d2);
        this.f1320d = currentTimeMillis;
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    String e() {
        return m595("첧鎁").intern();
    }
}
