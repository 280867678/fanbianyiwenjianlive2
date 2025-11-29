package com.vivo.push.p420c;

import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.PushClientManager;
import com.vivo.push.PushClientTask;
import com.vivo.push.PushCommand;
import com.vivo.push.p424g.C4598s;
import com.vivo.push.p424g.RSAUtils;
import com.vivo.push.sdk.PushMessageCallback;
import java.security.PublicKey;

/* renamed from: com.vivo.push.c.af */
/* loaded from: classes2.dex */
public abstract class OnReceiveTask extends PushClientTask {

    /* renamed from: a */
    protected PushMessageCallback f19096a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OnReceiveTask(PushCommand mVar) {
        super(mVar);
    }

    /* renamed from: a */
    public final boolean m5358a(PublicKey publicKey, String str, String str2) {
        if (!PushClientManager.m5098a().m5090b()) {
            C4598s.m5122d("OnVerifyCallBackCommand", "vertify is not support , vertify is ignore");
            return true;
        } else if (publicKey == null) {
            C4598s.m5122d("OnVerifyCallBackCommand", "vertify key is null");
            return false;
        } else if (TextUtils.isEmpty(str)) {
            C4598s.m5122d("OnVerifyCallBackCommand", "contentTag is null");
            return false;
        } else if (!TextUtils.isEmpty(str2)) {
            try {
                C4598s.m5122d("OnVerifyCallBackCommand", str.hashCode() + " = " + str2);
                if (RSAUtils.m5103a(str.getBytes("UTF-8"), publicKey, Base64.decode(str2, 2))) {
                    C4598s.m5122d("OnVerifyCallBackCommand", "vertify id is success");
                    return true;
                }
                C4598s.m5122d("OnVerifyCallBackCommand", "vertify fail srcDigest is ".concat(String.valueOf(str)));
                C4598s.m5124c(this.f19297b, "vertify fail srcDigest is ".concat(String.valueOf(str)));
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                C4598s.m5122d("OnVerifyCallBackCommand", "vertify exception");
                return false;
            }
        } else {
            C4598s.m5122d("OnVerifyCallBackCommand", "vertify id is null");
            return false;
        }
    }
}
