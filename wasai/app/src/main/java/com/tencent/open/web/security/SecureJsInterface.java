package com.tencent.open.web.security;

import com.tencent.open.C4183a;
import com.tencent.open.p413a.C4195f;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class SecureJsInterface extends C4183a.C4185b {
    public static boolean isPWDEdit = false;

    /* renamed from: a */
    private String f19028a;

    @Override // com.tencent.open.C4183a.C4185b
    public boolean customCallback() {
        return true;
    }

    public void curPosFromJS(String str) {
        int i;
        C4195f.m5594b("openSDK_LOG.SecureJsInterface", "-->curPosFromJS: " + str);
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException e) {
            C4195f.m5593b("openSDK_LOG.SecureJsInterface", "-->curPosFromJS number format exception.", e);
            i = -1;
        }
        if (i >= 0) {
            boolean z = C4248a.f19031c;
            if (!C4248a.f19030b) {
                this.f19028a = C4248a.f19029a;
                String str2 = this.f19028a;
                JniInterface.insetTextToArray(i, str2, str2.length());
                C4195f.m5597a("openSDK_LOG.SecureJsInterface", "curPosFromJS mKey: " + this.f19028a);
            } else if (Boolean.valueOf(JniInterface.BackSpaceChar(C4248a.f19030b, i)).booleanValue()) {
                C4248a.f19030b = false;
            }
        } else {
            throw new RuntimeException("position is illegal.");
        }
    }

    public void isPasswordEdit(String str) {
        int i;
        C4195f.m5591c("openSDK_LOG.SecureJsInterface", "-->is pswd edit, flag: " + str);
        try {
            i = Integer.parseInt(str);
        } catch (Exception e) {
            C4195f.m5588e("openSDK_LOG.SecureJsInterface", "-->is pswd edit exception: " + e.getMessage());
            i = -1;
        }
        if (i != 0 && i != 1) {
            throw new RuntimeException("is pswd edit flag is illegal.");
        } else if (i == 0) {
            isPWDEdit = false;
        } else if (i == 1) {
            isPWDEdit = true;
        }
    }

    public void clearAllEdit() {
        C4195f.m5591c("openSDK_LOG.SecureJsInterface", "-->clear all edit.");
        try {
            JniInterface.clearAllPWD();
        } catch (Exception e) {
            C4195f.m5588e("openSDK_LOG.SecureJsInterface", "-->clear all edit exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public String getMD5FromNative() {
        C4195f.m5591c("openSDK_LOG.SecureJsInterface", "-->get md5 form native");
        try {
            String pWDKeyToMD5 = JniInterface.getPWDKeyToMD5(null);
            C4195f.m5597a("openSDK_LOG.SecureJsInterface", "-->getMD5FromNative, MD5= " + pWDKeyToMD5);
            return pWDKeyToMD5;
        } catch (Exception e) {
            C4195f.m5588e("openSDK_LOG.SecureJsInterface", "-->get md5 form native exception: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
