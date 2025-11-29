package com.ali.auth.third.login;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ali.auth.third.core.WebViewProxy;
import com.ali.auth.third.core.broadcast.LoginAction;
import com.ali.auth.third.core.callback.CommonCallback;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.cookies.CookieManagerWrapper;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.core.model.SystemMessageConstants;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.service.impl.CredentialManager;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.login.callback.LogoutCallback;
import com.ali.auth.third.login.task.LoginByReTokenTask;
import com.ali.auth.third.login.task.LogoutTask;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.LoginActivity;
import com.ali.auth.third.ui.context.CallbackContext;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class LoginServiceImpl implements LoginService {

    /* renamed from: a  reason: collision with root package name */
    private transient Pattern[] f1029a;

    /* renamed from: b  reason: collision with root package name */
    private transient Pattern[] f1030b;

    /* loaded from: classes.dex */
    class a extends AsyncTask<Object, Void, Void> {

        /* renamed from: a  reason: collision with root package name */
        CommonCallback f1039a;

        a(CommonCallback commonCallback) {
            this.f1039a = commonCallback;
        }

        /* renamed from: ًًٌٌٌٍَُُُِِّّّْٜٜٖٖٜٕٔٓٛٔٙٝٛٗٞٔٗ٘ٛ٘ٝٔٝٛ  reason: not valid java name and contains not printable characters */
        private static String m252(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16595));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48993));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52329));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٍََُِِّّّّْْٜٜٕٜٟٜٙٙٙٛٓٔٗٚٓٝ٘ٝٓٔٚ٘ٗٔٛٓٓٙ  reason: not valid java name and contains not printable characters */
        private static int m253(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-450288320);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Object... objArr) {
            CookieManagerWrapper.INSTANCE.refreshCookie();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void r1) {
            this.f1039a.onSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, LoginCallback loginCallback) {
        SDKLogger.d(m245("㊃㈳\ue4dfﾖ㊁").intern(), m245("㊎㈩\ue4ccﾗ㋏㈻\ue4d7ﾳ㊀㈻\ue4d1ﾑ").intern());
        CallbackContext.loginCallback = loginCallback;
        Intent intent = new Intent();
        if (activity == null) {
            intent.setClass(KernelContext.getApplicationContext(), LoginActivity.class);
            intent.setFlags(268435456);
            KernelContext.getApplicationContext().startActivity(intent);
            return;
        }
        intent.setClass(activity, LoginActivity.class);
        activity.startActivity(intent);
    }

    private void a(String str, LoginCallback loginCallback) {
        SDKLogger.d(m245("㊃㈳\ue4dfﾖ㊁").intern(), m245("㊈㈳\ue4ebﾌ㊀㈈\ue4d7ﾔ㊊㈲\ue4f4ﾐ㊈㈵\ue4d6\uffdf㊜㈨\ue4d9ﾍ㊛").intern());
        CallbackContext.loginCallback = loginCallback;
        Intent intent = new Intent();
        intent.setClass(KernelContext.getApplicationContext(), LoginActivity.class);
        intent.setFlags(268435456);
        intent.putExtra(m245("㊃㈳\ue4dfﾖ㊁㈃\ue4ccﾆ㊟㈹").intern(), 5);
        intent.putExtra(m245("㊛㈳\ue4d3ﾚ㊁").intern(), str);
        KernelContext.getApplicationContext().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, String> map, LoginCallback loginCallback) {
        SDKLogger.d(m245("㊃㈳\ue4dfﾖ㊁").intern(), m245("㊈㈳\ue4e9ﾍ㊬㈳\ue4dcﾚ㊣㈳\ue4dfﾖ㊁㉼\ue4cbﾋ㊎㈮\ue4cc").intern());
        CallbackContext.loginCallback = loginCallback;
        Intent intent = new Intent();
        intent.setClass(KernelContext.getApplicationContext(), LoginActivity.class);
        intent.setFlags(268435456);
        intent.putExtra(m245("㊃㈳\ue4dfﾖ㊁㈃\ue4ccﾆ㊟㈹").intern(), 4);
        intent.putExtra(m245("㊟㈽\ue4caﾞ㊂㈯").intern(), map == null ? "" : JSONUtils.toJsonObject(map).toString());
        KernelContext.getApplicationContext().startActivity(intent);
    }

    private boolean a(LoginCallback loginCallback) {
        boolean checkServiceValid = KernelContext.checkServiceValid();
        String intern = m245("㊃㈳\ue4dfﾖ㊁").intern();
        if (!checkServiceValid) {
            SDKLogger.d(intern, m245("㊎㈩\ue4ccﾗ㋏㈯\ue4ccﾞ㊛㈵\ue4db\uffdf㊉㈵\ue4ddﾓ㊋㉼\ue4d1ﾌ㋏㈲\ue4cdﾓ㊃").intern());
            if (loginCallback != null) {
                loginCallback.onFailure(SystemMessageConstants.NPE_ERROR, m245("㊡㈩\ue4d4ﾓ㊿㈳\ue4d1ﾑ㊛㈙\ue4c0ﾜ㊊㈬\ue4ccﾖ㊀㈲").intern());
            }
            return false;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(m245("㊘㈵\ue4ccﾗ㊡㈳\ue4f9ﾜ㊛㈵\ue4ceﾖ㊛㈥").intern(), m245("㊛㈮\ue4cdﾚ").intern());
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m245("㊎㈩\ue4ccﾗ").intern().toUpperCase(), hashMap);
        } catch (Exception unused) {
        }
        if (!LoginStatus.compareAndSetLogining(false, true)) {
            SDKLogger.e(intern, m245("㊎㈩\ue4ccﾗ㋏㈯\ue4dcﾔ㋏㈵\ue4cb\uffdf㊣㈳\ue4dfﾖ㊁㈵\ue4d6ﾘ㋃㉼\ue4caﾚ㊛㈩\ue4caﾑ").intern());
            return false;
        } else if (CommonUtils.isNetworkAvailable()) {
            return true;
        } else {
            SDKLogger.d(intern, m245("㊎㈩\ue4ccﾗ㋏㈲\ue4ddﾋ㊘㈳\ue4caﾔ㋏㈲\ue4d7ﾋ㋏㈽\ue4ceﾞ㊆㈰\ue4d9ﾝ㊃㈹").intern());
            loginCallback.onFailure(SystemMessageConstants.NET_WORK_ERROR, ResourceUtils.getString(m245("㊌㈳\ue4d5ﾠ㊛㈽\ue4d7ﾝ㊎㈳\ue4e7ﾋ㊎㈹\ue4e7ﾌ㊋㈷\ue4e7ﾑ㊊㈨\ue4cfﾐ㊝㈷\ue4e7ﾑ㊀㈨\ue4e7ﾞ㊙㈽\ue4d1ﾓ㊎㈾\ue4d4ﾚ㊰㈱\ue4ddﾌ㊜㈽\ue4dfﾚ").intern()));
            LoginStatus.resetLoginFlag();
            return false;
        }
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍٍََََُِّْْْٜٜٕٕٓٚٝٚٛٛٓٞٙٚٝٚٔٛٛٔ  reason: not valid java name and contains not printable characters */
    private static int m244(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 618999657;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍٍُُُُِِِّْْْٜٟٟٜٟٜٖٕٕ٘ٞ٘ٚٚٔٔٓٞ٘ٛٛٛٓ  reason: not valid java name and contains not printable characters */
    private static String m245(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13039));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12892));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58552));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.login.LoginService
    public void auth(final Activity activity, final LoginCallback loginCallback) {
        String intern = m245("㊃㈳\ue4dfﾖ㊁").intern();
        SDKLogger.d(intern, m245("㊎㈩\ue4ccﾗ㋏㈯\ue4ccﾞ㊝㈨").intern());
        if (!a(loginCallback)) {
            SDKLogger.d(intern, m245("㊮㈩\ue4ccﾑ㊪㈲\ue4ceﾍ㊆㈱\ue4ddﾑ㊛㉼\ue4d1ﾑ㊙㈽\ue4d4ﾖ㊋").intern());
        } else if (System.currentTimeMillis() - Constants.mBusyControl >= Constants.mBusyControlThreshold) {
            autoLogin(new LoginCallback() { // from class: com.ali.auth.third.login.LoginServiceImpl.1
                /* renamed from: ًًٌٍََُُُِِّّْٜٟٖٕٖٜٜٗ٘٘ٓٓٚٛ٘٘ٛٛ٘٘ٓ٘٘ٙٓٝ  reason: not valid java name and contains not printable characters */
                private static int m246(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1406137155;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌٌٍٍٍٍٍََََُِِْْٖٜٟٕٖٕٖٙٞٛٙٞٚٚٙٞٓٝٝ٘ٝٛ  reason: not valid java name and contains not printable characters */
                private static String m247(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 11472));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 23437));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 10614));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.ali.auth.third.core.callback.FailureCallback
                public void onFailure(int i2, String str) {
                    LoginServiceImpl.this.a(activity, loginCallback);
                }

                @Override // com.ali.auth.third.core.callback.LoginCallback
                public void onSuccess(Session session) {
                    LoginCallback loginCallback2 = loginCallback;
                    if (loginCallback2 != null) {
                        loginCallback2.onSuccess(LoginServiceImpl.this.getSession());
                    }
                }
            });
        } else if (loginCallback != null) {
            ResultCode resultCode = ResultCode.BUSY_CONTROL;
            loginCallback.onFailure(resultCode.code, resultCode.message);
        }
    }

    @Override // com.ali.auth.third.login.LoginService
    public void auth(LoginCallback loginCallback) {
        auth(null, loginCallback);
    }

    @Override // com.ali.auth.third.login.LoginService
    public void autoLogin(final LoginCallback loginCallback) {
        if (!TextUtils.isEmpty(CredentialManager.INSTANCE.getInternalSession().autoLoginToken) && CredentialManager.INSTANCE.getInternalSession().user != null && !TextUtils.isEmpty(CredentialManager.INSTANCE.getInternalSession().user.userId)) {
            SDKLogger.d(m245("㊃㈳\ue4dfﾖ㊁").intern(), m245("㊎㈩\ue4ccﾗ㋏㈽\ue4cdﾋ㊀㉼\ue4d4ﾐ㊈㈵\ue4d6").intern());
            new LoginByReTokenTask(null, new LoginCallback() { // from class: com.ali.auth.third.login.LoginServiceImpl.3
                /* renamed from: ًًٌٌٍٍَُُُْْٜٟٜٖٕٖٕٜٜٖٖٜٟٚٞٓٞٝٗٝٔٗٓٝٛٓٝٔ  reason: not valid java name and contains not printable characters */
                private static int m250(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1778129008);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٌٌٌٍٍَُُِِِّْٟٟٖٖٕٕٞٛٚٝٓ٘ٛٚٔٔٚٙ٘ٛٛٛٚ٘ٔٔ  reason: not valid java name and contains not printable characters */
                private static String m251(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 29365));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 40436));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 5531));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.ali.auth.third.core.callback.FailureCallback
                public void onFailure(int i2, String str) {
                    SDKLogger.d(m251("狙鶛ᗼﾖ狛").intern(), m251("狔鶁ᗯﾗ犕鶕ᗮﾋ狚鷔ᗷﾐ狒鶝ᗵ\uffdf狆鶁ᗸﾜ狐鶇ᗨ").intern());
                    LoginCallback loginCallback2 = loginCallback;
                    if (loginCallback2 != null) {
                        loginCallback2.onFailure(i2, str);
                    }
                }

                @Override // com.ali.auth.third.core.callback.LoginCallback
                public void onSuccess(Session session) {
                    SDKLogger.d(m251("狙鶛ᗼﾖ狛").intern(), m251("狔鶁ᗯﾗ犕鶕ᗮﾋ狚鷔ᗷﾐ狒鶝ᗵ\uffdf狆鶁ᗸﾜ狐鶇ᗨ").intern());
                    LoginCallback loginCallback2 = loginCallback;
                    if (loginCallback2 != null) {
                        loginCallback2.onSuccess(LoginServiceImpl.this.getSession());
                    }
                    LoginCallback loginCallback3 = CallbackContext.mGlobalLoginCallback;
                    if (loginCallback3 != null) {
                        loginCallback3.onSuccess(LoginServiceImpl.this.getSession());
                    }
                    CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGIN_SUCCESS);
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        } else if (loginCallback != null) {
            loginCallback.onFailure(-1, m245("㊎㈩\ue4ccﾐ㋏㈰\ue4d7ﾘ㊆㈲\ue498ﾋ㊀㈷\ue4ddﾑ㋏㈵\ue4cb\uffdf㊊㈱\ue4c8ﾋ㊖").intern());
        }
    }

    @Override // com.ali.auth.third.login.LoginService
    public boolean checkSessionValid() {
        return com.ali.auth.third.login.a.a.f1042b.isSessionValid();
    }

    @Override // com.ali.auth.third.login.LoginService
    public void clear() {
        CallbackContext.loginCallback = null;
    }

    @Override // com.ali.auth.third.login.LoginService
    public Session getSession() {
        return com.ali.auth.third.login.a.a.f1042b.getSession();
    }

    @Override // com.ali.auth.third.login.LoginService
    public boolean isLoginUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.f1029a == null && !TextUtils.isEmpty(ConfigManager.LOGIN_URLS)) {
            String[] split = ConfigManager.LOGIN_URLS.split(m245("㊴㉰\ue4e5").intern());
            this.f1029a = new Pattern[split.length];
            int length = this.f1029a.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f1029a[i2] = Pattern.compile(split[i2]);
            }
        }
        for (Pattern pattern : this.f1029a) {
            if (pattern.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ali.auth.third.login.LoginService
    public boolean isLogoutUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.f1030b == null && !TextUtils.isEmpty(ConfigManager.LOGOUT_URLS)) {
            String[] split = ConfigManager.LOGOUT_URLS.split(m245("㊴㉰\ue4e5").intern());
            this.f1030b = new Pattern[split.length];
            int length = this.f1030b.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f1030b[i2] = Pattern.compile(split[i2]);
            }
        }
        for (Pattern pattern : this.f1030b) {
            if (pattern.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ali.auth.third.login.LoginService
    public void loginBySsoToken(String str, LoginCallback loginCallback) {
        if (!TextUtils.isEmpty(str)) {
            a(str, loginCallback);
        } else if (loginCallback != null) {
            loginCallback.onFailure(-1, m245("㊜㈯\ue4d7\uffdf㊛㈳\ue4d3ﾚ㊁㉼\ue4d1ﾌ㋏㈹\ue4d5ﾏ㊛㈥").intern());
        }
    }

    @Override // com.ali.auth.third.login.LoginService
    public void logout(Activity activity, LogoutCallback logoutCallback) {
        Constants.mBusyControl = 0L;
        ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m245("㊃㈳\ue4dfﾐ㊚㈨").intern().toUpperCase(), null);
        new LogoutTask(activity, logoutCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // com.ali.auth.third.login.LoginService
    public void logout(LogoutCallback logoutCallback) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(m245("㊘㈵\ue4ccﾗ㊡㈳\ue4f9ﾜ㊛㈵\ue4ceﾖ㊛㈥").intern(), m245("㊛㈮\ue4cdﾚ").intern());
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m245("㊃㈳\ue4dfﾐ㊚㈨").intern().toUpperCase(), hashMap);
        } catch (Exception unused) {
        }
        logout(null, logoutCallback);
    }

    @Override // com.ali.auth.third.login.LoginService
    public void refreshCookie(CommonCallback commonCallback) {
        new a(commonCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }

    @Override // com.ali.auth.third.login.LoginService
    public void setLoginCallback(LoginCallback loginCallback) {
        CallbackContext.mGlobalLoginCallback = loginCallback;
    }

    @Override // com.ali.auth.third.login.LoginService
    public void setWebViewProxy(WebViewProxy webViewProxy) {
        KernelContext.mWebViewProxy = webViewProxy;
    }

    @Override // com.ali.auth.third.login.LoginService
    public void showQrCodeLogin(final Map<String, String> map, final LoginCallback loginCallback) {
        if (a(loginCallback)) {
            autoLogin(new LoginCallback() { // from class: com.ali.auth.third.login.LoginServiceImpl.2
                /* renamed from: ًًًٌٌٌٍٍٍٍََُِِٖٟٟٟٙٛٔٚٓٞٗٗ٘ٓ٘٘ٝٛٓٓ٘ٝٞٝٙ  reason: not valid java name and contains not printable characters */
                private static String m248(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 22678));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 61194));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 20405));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌََُُُُِِِْْْٜٖٖٖٜٖٕٓٔٙٛٓٗٝٛٗٗٓٞٛٛٗٓٛٗٓ  reason: not valid java name and contains not printable characters */
                private static int m249(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1778902492);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.ali.auth.third.core.callback.FailureCallback
                public void onFailure(int i2, String str) {
                    LoginServiceImpl.this.a(map, loginCallback);
                }

                @Override // com.ali.auth.third.core.callback.LoginCallback
                public void onSuccess(Session session) {
                    LoginCallback loginCallback2 = loginCallback;
                    if (loginCallback2 != null) {
                        loginCallback2.onSuccess(LoginServiceImpl.this.getSession());
                    }
                }
            });
        }
    }
}
