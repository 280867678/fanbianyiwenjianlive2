package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.net.sip.SipManager;
import android.net.sip.SipProfile;
import com.yanzhenjie.permission.util.StringUtils;

/* loaded from: classes10.dex */
class SipTest implements PermissionTest {
    private Context mContext;
    private static final String USER = StringUtils.hexToText("5065726D697373696F6E");

    /* renamed from: IP */
    private static final String f4163IP = StringUtils.hexToText("3132372E302E302E31");
    private static final String PASSWORD = StringUtils.textToHex("70617373776F7264");

    /* JADX INFO: Access modifiers changed from: package-private */
    public SipTest(Context context) {
        this.mContext = context;
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        SipManager newInstance;
        if (!SipManager.isApiSupported(this.mContext) || (newInstance = SipManager.newInstance(this.mContext)) == null) {
            return true;
        }
        SipProfile.Builder builder = new SipProfile.Builder(USER, f4163IP);
        builder.setPassword(PASSWORD);
        SipProfile build = builder.build();
        newInstance.open(build);
        newInstance.close(build.getUriString());
        return true;
    }
}
