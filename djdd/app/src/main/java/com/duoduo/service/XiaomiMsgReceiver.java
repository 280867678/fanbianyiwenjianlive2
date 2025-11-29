package com.duoduo.service;

import android.content.Context;
import android.text.TextUtils;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import com.xiaomi.mipush.sdk.l;
import com.xiaomi.mipush.sdk.m;
import java.util.List;

/* loaded from: classes.dex */
public class XiaomiMsgReceiver extends PushMessageReceiver {
    private static final String TAG = "XiaomiMsgReceiver";
    private String mAlias;
    private String mEndTime;
    private String mMessage;
    private String mRegId;
    private String mStartTime;
    private String mTopic;

    /* renamed from: ًًًًٌٍٍٍٍٍَََُُِِِِّْٜٜٕٟٜٝٝٙٛٝ٘ٝٔٛ٘ٛٝٙٛ  reason: not valid java name and contains not printable characters */
    private static String m3121(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6888));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45180));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27037));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌََُُِِِِّْْٖٜٟٕٕٓٝٛٙٔٚٚٔٔٓٞٔٔٔ٘٘ٛٔ  reason: not valid java name and contains not printable characters */
    private static int m3122(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-625073091);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void onCommandResult(Context context, l lVar) {
        String b2 = lVar.b();
        List c2 = lVar.c();
        String str = null;
        String str2 = (c2 == null || c2.size() <= 0) ? null : (String) c2.get(0);
        if (c2 != null && c2.size() > 1) {
            str = (String) c2.get(1);
        }
        boolean equals = m3121("\u1a9a뀙槺ﾖ\u1a9b뀈槸ﾍ").intern().equals(b2);
        String intern = m3121("\u1ab0뀕槼ﾐ᪅뀕槐ﾌ\u1a8f뀮槸ﾜ\u1a8d뀕槫ﾚ\u1a9a").intern();
        if (equals) {
            if (lVar.e() == 0) {
                this.mRegId = str2;
                a.c(intern, this.mRegId);
            }
        } else if (m3121("\u1a9b뀙槩ￒ᪉뀐槴ﾞ\u1a9b").intern().equals(b2)) {
            if (lVar.e() == 0) {
                this.mAlias = str2;
            }
        } else if (m3121("\u1a9d뀒槮ﾚ\u1a9c끑槼ﾓ᪁뀝槮").intern().equals(b2)) {
            if (lVar.e() == 0) {
                this.mAlias = str2;
            }
        } else if (m3121("\u1a9b뀉槿ﾌ\u1a8b뀎槴ﾝ\u1a8d끑槩ﾐ᪘뀕槾").intern().equals(b2)) {
            if (lVar.e() == 0) {
                this.mTopic = str2;
            }
        } else if (m3121("\u1a9d뀒槮ﾊ\u1a8a뀏槾ﾖ\u1a8a뀙榰ﾋ᪇뀌槴ﾜ").intern().equals(b2)) {
            if (lVar.e() == 0) {
                this.mTopic = str2;
            }
        } else if (m3121("᪉뀟槾ﾚ᪘뀈榰ﾋ᪁뀑槸").intern().equals(b2) && lVar.e() == 0) {
            this.mStartTime = str2;
            this.mEndTime = str;
            a.c(intern, this.mStartTime + this.mEndTime);
        }
    }

    public void onNotificationMessageArrived(Context context, m mVar) {
        this.mMessage = mVar.c();
        if (!TextUtils.isEmpty(mVar.l())) {
            this.mTopic = mVar.l();
        } else if (!TextUtils.isEmpty(mVar.a())) {
            this.mAlias = mVar.a();
        }
    }

    public void onNotificationMessageClicked(Context context, m mVar) {
        this.mMessage = mVar.c();
        if (!TextUtils.isEmpty(mVar.l())) {
            this.mTopic = mVar.l();
        } else if (!TextUtils.isEmpty(mVar.a())) {
            this.mAlias = mVar.a();
        }
    }

    public void onReceivePassThroughMessage(Context context, m mVar) {
        this.mMessage = mVar.c();
        if (!TextUtils.isEmpty(mVar.l())) {
            this.mTopic = mVar.l();
        } else if (!TextUtils.isEmpty(mVar.a())) {
            this.mAlias = mVar.a();
        }
        a.c(m3121("\u1ab0뀕槼ﾐ᪅뀕槐ﾌ\u1a8f뀮槸ﾜ\u1a8d뀕槫ﾚ\u1a9a").intern(), this.mMessage + this.mTopic + this.mAlias);
    }

    public void onReceiveRegisterResult(Context context, l lVar) {
        String b2 = lVar.b();
        List c2 = lVar.c();
        String str = (c2 == null || c2.size() <= 0) ? null : (String) c2.get(0);
        if (m3121("\u1a9a뀙槺ﾖ\u1a9b뀈槸ﾍ").intern().equals(b2) && lVar.e() == 0) {
            this.mRegId = str;
        }
    }
}
