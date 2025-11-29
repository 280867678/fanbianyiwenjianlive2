package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.net.sip.SipManager;
import android.net.sip.SipProfile;
import android.net.sip.SipProfile.Builder;
import com.jess.arms.utils.PermissionUtil;

class SipTest implements PermissionTest {
    private Context mContext;

    SipTest(Context context) {
        this.mContext = context;
    }

    public boolean test() throws Throwable {
        if (!SipManager.isApiSupported(this.mContext)) {
            return true;
        }
        SipManager newInstance = SipManager.newInstance(this.mContext);
        if (newInstance == null) {
            return true;
        }
        Builder builder = new Builder(PermissionUtil.TAG, "127.0.0.1");
        builder.setPassword("password");
        SipProfile build = builder.build();
        newInstance.open(build);
        newInstance.close(build.getUriString());
        return true;
    }
}
