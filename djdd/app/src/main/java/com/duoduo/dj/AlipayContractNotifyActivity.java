package com.duoduo.dj;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import d.e.b.f.h;
import d.e.b.f.n;
import d.e.b.g.m;
import i.b.a.c;

/* loaded from: classes.dex */
public class AlipayContractNotifyActivity extends Activity {
    static {
        StubApp.interface11(4865);
    }

    private void a(Intent intent) {
        Uri data;
        if (intent != null) {
            if (m2661("Ꝩཉ씔ﾍꝦཎ씔\uffd1Ꝡཉ씄ﾚꝧན앞ﾞꝪན씙ﾐꝧ༉씦ﾶꝌ\u0f70").intern().equals(intent.getAction()) && (data = intent.getData()) != null) {
                if (m2661("Ꝉཋ씙ﾼꝦཉ씄ﾍꝨང씄").intern().equals(data.getQueryParameter(m2661("Ꝩང씄").intern()))) {
                    a(data);
                }
            }
        }
        finish();
    }

    /* renamed from: ًٌٌٌٌٌٌََََُُِّْْْٕٕٟٜٕٜٟٕٜ٘ٚٚٛٔٗٙٛٓٓٙٓٙ  reason: not valid java name and contains not printable characters */
    private static String m2661(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42761));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3879));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50544));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍُُُِّّْْْْْْٕٖٕٟٟٚٞٗٔٛٛٚٓٚٗٝٛٞٓ٘ٙٛ  reason: not valid java name and contains not printable characters */
    private static int m2662(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 739329847;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    private void a(Uri uri) {
        if (uri != null) {
            m.b();
            boolean z = false;
            if (m2661("Ꜹ").intern().equals(uri.getQueryParameter(m2661("ꝛག씄ﾼꝦགྷ씕").intern()))) {
                String queryParameter = uri.getQueryParameter(m2661("Ᵹཕ씑ﾛꝬླྀ씃ﾋꝨན씅ﾌ").intern());
                if (m2661("ꝝཱུ씱ﾻꝌླྀ씣ﾪꝊཤ씵ﾬꝚ").intern().equals(queryParameter) || m2661("ꝝཱུ씱ﾻꝌླྀ씶ﾶꝇ\u0f6e씣ﾷꝌལ").intern().equals(queryParameter)) {
                    z = true;
                }
            }
            if (z) {
                int parseInt = Integer.parseInt(uri.getQueryParameter(m2661("Ꝇཎ씔").intern()));
                if (parseInt == 0) {
                    n0.c(k0.b(m2662(1211643288)));
                    return;
                } else {
                    c.e().c(new n(h.VipPay, m.k.Ali, true));
                    m.a(5, parseInt, true);
                }
            }
            finish();
        }
    }
}
