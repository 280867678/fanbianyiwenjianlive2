package com.ali.auth.third.mtop.rpc;

import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.core.util.ReflectionUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.taobao.tao.remotebusiness.login.IRemoteLogin;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.onLoginListener;

/* loaded from: classes.dex */
public class MtopRemoteLoginImpl implements IRemoteLogin {
    /* renamed from: ًًٌٌٌٍٍِِْْٟٜٜٜٟٖٖٚٙٝٛٓٝٞٝٗٞٙ٘ٛٔٝٞٞ٘ٞ٘٘ٓ  reason: not valid java name and contains not printable characters */
    private static int m328(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-604965104);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍٍُُِِّّْٕٟٖٕٜٟٕٖٟٖٕٝٙ٘ٗ٘٘ٝٓٗٙٓ٘ٚٞ  reason: not valid java name and contains not printable characters */
    private static String m329(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15944));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60870));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40656));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public LoginContext getLoginContext() {
        LoginContext loginContext = new LoginContext();
        try {
            loginContext.nickname = KernelContext.credentialService.getSession().nick;
        } catch (Exception unused) {
        }
        return loginContext;
    }

    public boolean isLogining() {
        try {
            Object invoke = ReflectionUtils.invoke(m329("㸫\ueda9麽\uffd1㸩\uedaa麹\uffd1㸩\uedb3麤ﾗ㹦\uedb2麸ﾖ㸺\ueda2黾ﾓ㸧\ueda1麹ﾑ㹦\uedb3麤ﾖ㸤\uede8麜ﾐ㸯\uedaf麾ﾬ㸼\ueda7麤ﾊ㸻").intern(), m329("㸡\uedb5麜ﾐ㸯\uedaf麾ﾖ㸦\ueda1").intern(), null, Class.forName(m329("㸫\ueda9麽\uffd1㸩\uedaa麹\uffd1㸩\uedb3麤ﾗ㹦\uedb2麸ﾖ㸺\ueda2黾ﾓ㸧\ueda1麹ﾑ㹦\uedb3麤ﾖ㸤\uede8麜ﾐ㸯\uedaf麾ﾬ㸼\ueda7麤ﾊ㸻").intern()).newInstance(), null);
            if (invoke == null || !(invoke instanceof Boolean)) {
                return false;
            }
            return ((Boolean) invoke).booleanValue();
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return false;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    public boolean isSessionValid() {
        return KernelContext.credentialService.isSessionValid();
    }

    public void login(final onLoginListener onloginlistener, boolean z) {
        LoginCallback loginCallback = new LoginCallback() { // from class: com.ali.auth.third.mtop.rpc.MtopRemoteLoginImpl.1
            /* renamed from: ًٌٍٍٍُُُُُِِِِِّٕٟٟٖٖٟٖٚٗٙ٘ٔٛٗٗٚ٘ٔٚٓٝٛٔ٘  reason: not valid java name and contains not printable characters */
            private static String m330(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 17289));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55042));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4872));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٍٍٍَُِّّْٜٜٖٖٖٟٖٖٟٕٕٟٖٖٜٕٜٗٞٔٛٔٓٓٔٛٔ٘ٗٛ  reason: not valid java name and contains not printable characters */
            private static int m331(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1540911123;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.core.callback.FailureCallback
            public void onFailure(int i2, String str) {
                onLoginListener onloginlistener2 = onloginlistener;
                if (onloginlistener2 == null) {
                    return;
                }
                if (i2 == 10003) {
                    onloginlistener2.onLoginCancel();
                } else {
                    onloginlistener2.onLoginFail();
                }
            }

            @Override // com.ali.auth.third.core.callback.LoginCallback
            public void onSuccess(Session session) {
                onLoginListener onloginlistener2 = onloginlistener;
                if (onloginlistener2 != null) {
                    onloginlistener2.onLoginSuccess();
                }
            }
        };
        try {
            ReflectionUtils.invoke(m329("㸫\ueda9麽\uffd1㸩\uedaa麹\uffd1㸩\uedb3麤ﾗ㹦\uedb2麸ﾖ㸺\ueda2黾ﾓ㸧\ueda1麹ﾑ㹦\ued8a麿ﾘ㸡\ueda8麃ﾚ㸺\uedb0麹ﾜ㸭\ued8f麽ﾏ㸤").intern(), m329("㸩\uedb3麤ﾗ").intern(), new String[]{m329("㸫\ueda9麽\uffd1㸩\uedaa麹\uffd1㸩\uedb3麤ﾗ㹦\uedb2麸ﾖ㸺\ueda2黾ﾜ㸧\uedb4麵\uffd1㸫\ueda7麼ﾓ㸪\ueda7麳ﾔ㹦\ued8a麿ﾘ㸡\ueda8麓ﾞ㸤\uedaa麲ﾞ㸫\uedad").intern()}, Class.forName(m329("㸫\ueda9麽\uffd1㸩\uedaa麹\uffd1㸩\uedb3麤ﾗ㹦\uedb2麸ﾖ㸺\ueda2黾ﾓ㸧\ueda1麹ﾑ㹦\ued8a麿ﾘ㸡\ueda8麃ﾚ㸺\uedb0麹ﾜ㸭\ued8f麽ﾏ㸤").intern()).newInstance(), new Object[]{loginCallback});
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (InstantiationException e4) {
            e4.printStackTrace();
        }
    }
}
