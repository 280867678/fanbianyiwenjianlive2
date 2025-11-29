package com.shoujiduoduo.dj.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.tencent.mm.sdk.modelbase.BaseReq;
import com.tencent.mm.sdk.modelbase.BaseResp;
import com.tencent.mm.sdk.openapi.IWXAPI;
import com.tencent.mm.sdk.openapi.IWXAPIEventHandler;
import d.e.b.f.h;
import d.e.b.f.n;
import d.e.b.g.m;
import d.e.b.g.q;
import i.b.a.c;

/* loaded from: classes.dex */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    public static boolean IS_USER;
    public static int TRADE_ID;

    /* renamed from: a  reason: collision with root package name */
    private IWXAPI f5564a;

    static {
        StubApp.interface11(5825);
    }

    /* renamed from: ًٌٌٍٍٍََُُِِِّّّْْٖٖٜٜٟٟٜٕٛ٘ٞٓٔٞ٘ٔٗٞ٘٘ٓٓ  reason: not valid java name and contains not printable characters */
    private static String m4686(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23975));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48489));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38686));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍَُُُِْْْٜٕٟٜٟٖٖٜٜٛٝٚٙٝٔٚٙٓٔٙٓٞٚ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m4687(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1787280119;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f5564a.handleIntent(intent, this);
    }

    public void onReq(BaseReq baseReq) {
    }

    public void onResp(BaseResp baseResp) {
        String intern = m4686("己봀靮ﾨ巂봀靦ﾖ巉봻靻ﾌ巒봅靪").intern();
        boolean z = false;
        if (baseResp == null || baseResp.getType() != 5) {
            o0.d(intern, m4686("巰봑靟ﾏ巗봬靳ﾏ巓봐靌ﾚ巔봙").intern());
        } else {
            if (baseResp.errCode == 0) {
                z = true;
            }
            o0.d(intern, m4686("左봙靮ﾯ巆봐靝ﾐ巃봌靁").intern() + baseResp.errCode);
        }
        c.e().c(new n(h.VipPay, m.k.Weixin, z));
        if (z) {
            if (IS_USER) {
                q.k().f8059c.v = 1;
            } else {
                q.b(1);
            }
            c.e().c(new n(h.VipInfoChanged));
            m.a(5, TRADE_ID, IS_USER);
        }
        finish();
    }
}
