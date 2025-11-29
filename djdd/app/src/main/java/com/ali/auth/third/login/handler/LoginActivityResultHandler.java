package com.ali.auth.third.login.handler;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ali.auth.third.core.broadcast.LoginAction;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.core.model.SystemMessageConstants;
import com.ali.auth.third.core.service.UserTrackerService;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.RequestCode;
import com.ali.auth.third.login.UTConstants;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.login.task.LoginAfterOpenTb;
import com.ali.auth.third.login.task.LoginByIVTokenTask;
import com.ali.auth.third.login.task.RefreshPageAfterOpenTb;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.LoginActivity;
import com.ali.auth.third.ui.context.CallbackContext;
import com.ali.auth.third.ui.support.BaseActivityResultHandler;
import com.ali.auth.third.ui.webview.BaseWebViewActivity;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LoginActivityResultHandler extends BaseActivityResultHandler {
    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, String str, LoginCallback loginCallback) {
        SDKLogger.d(m267("黑鶺㒤ﾖ黓").intern(), m267("黒鶻㒏ﾐ黚鶼㒭ﾬ黈鶶㒠ﾚ黎鶦㓣").intern());
        if (loginCallback != null) {
            loginCallback.onSuccess(a.f1042b.getSession());
            ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(UTConstants.E_H5_LOGIN_SUCCESS, null);
        }
        LoginCallback loginCallback2 = CallbackContext.mGlobalLoginCallback;
        if (loginCallback2 != null) {
            loginCallback2.onSuccess(a.f1042b.getSession());
        }
        CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGIN_SUCCESS);
        if (activity != null && (activity instanceof LoginActivity)) {
            CallbackContext.activity = null;
            activity.finish();
            CallbackContext.loginCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, String str, LoginCallback loginCallback, int i2) {
        UserTrackerService userTrackerService;
        HashMap hashMap;
        String str2;
        UserTrackerService userTrackerService2;
        String str3;
        SDKLogger.d(m267("黑鶺㒤ﾖ黓").intern(), m267("黒鶻㒏ﾐ黚鶼㒭ﾹ黜鶼㒯ﾊ黏鶰㓣").intern());
        if (loginCallback != null) {
            Message createMessage = MessageUtils.createMessage(i2, new Object[0]);
            loginCallback.onFailure(createMessage.code, createMessage.message);
            if (!UTConstants.E_IV_LOGIN_FAILURE.equals(str)) {
                if (i2 == 10003) {
                    userTrackerService2 = (UserTrackerService) KernelContext.getService(UserTrackerService.class);
                    str3 = UTConstants.E_H5_LOGIN_CANCEL;
                } else if (i2 == 10004) {
                    userTrackerService2 = (UserTrackerService) KernelContext.getService(UserTrackerService.class);
                    str3 = UTConstants.E_TB_LOGIN_CANCEL;
                } else {
                    String intern = m267("黐鶰㒰ﾌ黜鶲㒦").intern();
                    String intern2 = m267("點鶺㒧ﾚ").intern();
                    if (i2 == 10005) {
                        hashMap = new HashMap();
                        int i3 = createMessage.code;
                        String str4 = createMessage.message;
                        hashMap.put(intern2, i3 + "");
                        if (!TextUtils.isEmpty(str4)) {
                            hashMap.put(intern, str4);
                        }
                        userTrackerService = (UserTrackerService) KernelContext.getService(UserTrackerService.class);
                        str2 = UTConstants.E_TB_LOGIN_FAILURE;
                    } else {
                        hashMap = new HashMap();
                        int i4 = createMessage.code;
                        String str5 = createMessage.message;
                        hashMap.put(intern2, i4 + "");
                        if (!TextUtils.isEmpty(str5)) {
                            hashMap.put(intern, str5);
                        }
                        userTrackerService = (UserTrackerService) KernelContext.getService(UserTrackerService.class);
                        str2 = UTConstants.E_H5_LOGIN_FAILURE;
                    }
                    userTrackerService.send(str2, hashMap);
                }
                userTrackerService2.send(str3, null);
            }
        }
        if (CallbackContext.mGlobalLoginCallback != null) {
            Message createMessage2 = MessageUtils.createMessage(i2, new Object[0]);
            CallbackContext.mGlobalLoginCallback.onFailure(createMessage2.code, createMessage2.message);
        }
        CommonUtils.sendBroadcast((i2 == 10003 || i2 == 10004) ? LoginAction.NOTIFY_LOGIN_CANCEL : LoginAction.NOTIFY_LOGIN_FAILED);
        if (activity != null && (activity instanceof LoginActivity)) {
            CallbackContext.activity = null;
            activity.finish();
            CallbackContext.loginCallback = null;
        }
    }

    private void a(Intent intent, final LoginCallback loginCallback) {
        SDKLogger.d(m267("黑鶺㒤ﾖ黓").intern(), m267("黕鶴㒭ﾛ黑鶰㒀ﾗ默鶶㒨").intern());
        final WeakReference<Activity> weakReference = CallbackContext.activity;
        if (weakReference == null || weakReference.get() == null || intent == null) {
            KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.handler.LoginActivityResultHandler.3
                /* renamed from: ًًٌٍَََََُُُُِِّّْٖٟٜٜٟٖٜٛٙٙٝٝٚٙٓٛٔٞٔٞٓٔ  reason: not valid java name and contains not printable characters */
                private static String m276(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 34597));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 21705));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 24122));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٌٌٍٍٍََُُُُُِِِِّْْٜٕٟٖٟٗٔ٘ٝٝٞٚٙٙٛٔٙٚٞ  reason: not valid java name and contains not printable characters */
                private static int m277(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-2042702866);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    WeakReference<Activity> weakReference2 = weakReference;
                    CallbackContext.activity = weakReference2;
                    LoginActivityResultHandler.this.a(weakReference2.get(), UTConstants.E_H5_OPERATION_BIND_FAILURE, loginCallback, (int) SystemMessageConstants.USER_CANCEL_CODE);
                    CallbackContext.activity = null;
                }
            });
            return;
        }
        String intern = m267("黉鶺㒨ﾚ黓").intern();
        if (TextUtils.isEmpty(intent.getStringExtra(intern))) {
            KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.handler.LoginActivityResultHandler.1
                /* renamed from: ًًٍََُُِِِّٖٕٜٕٟٜٟٕٟٕٕٔٝٞٗٞٝ٘ٚٙ٘ٔٞٞٗ٘ٓٞٗ  reason: not valid java name and contains not printable characters */
                private static int m268(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-579996752);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٌٌٌٌَََِْْْٜٜٜٟٖٖٟٜٖٟٕٜٜ٘ٚٙٝٛٙٙٗٚٝ٘ٛٗ٘ٔ  reason: not valid java name and contains not printable characters */
                private static String m269(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 23015));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 18822));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 23614));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // java.lang.Runnable
                public void run() {
                    WeakReference<Activity> weakReference2 = weakReference;
                    CallbackContext.activity = weakReference2;
                    LoginActivityResultHandler.this.a(weakReference2.get(), UTConstants.E_IV_LOGIN_FAILURE, loginCallback, (int) SystemMessageConstants.H5_LOGIN_FAILURE);
                    CallbackContext.activity = null;
                }
            });
        } else {
            new LoginByIVTokenTask(weakReference.get(), new LoginCallback() { // from class: com.ali.auth.third.login.handler.LoginActivityResultHandler.2
                /* renamed from: ًًٌٍُِِِِِِّّْْْٜٟٟٜٗٙٚٗٚٞٙٙٙٝٛ٘ٓٛٗٞٞٛٚٗ  reason: not valid java name and contains not printable characters */
                private static String m270(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 16509));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 41441));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 1050));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٌٍٍٍََُُُّّّْْْْٖٜٕٕٟٕٟٜٖٜٕٖٖٜٖٟٗٞ٘ٓٔٓٗٚ  reason: not valid java name and contains not printable characters */
                private static int m271(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 508655723;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.ali.auth.third.core.callback.FailureCallback
                public void onFailure(int i2, String str) {
                    KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.handler.LoginActivityResultHandler.2.1
                        /* renamed from: ًًًٌٌٌٍٍُِِِِّْٕٖٕٕٜٕٜٜٖٙ٘٘ٞ٘٘ٚٛٓٛ٘ٙٓٚٔٗ  reason: not valid java name and contains not printable characters */
                        private static int m272(int i3) {
                            int[] iArr = new int[4];
                            iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i3 & ISdkLite.REGION_UNSET;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                iArr[i4] = iArr[i4] ^ 1325017938;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًًٌٌٍٍٍٍََْٟٜٜٖٟٕٖٖٕٖٚٝٞٚٞٞٚٚٓٓٔٗٓٙٗٝٛٞٚ  reason: not valid java name and contains not printable characters */
                        private static String m273(String str2) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str2.toCharArray();
                            for (int i3 = 0; i3 < charArray.length; i3++) {
                                switch (i3 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i3] ^ 46889));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i3] ^ 24643));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i3] ^ 9310));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i3] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 r0 = AnonymousClass2.this;
                            WeakReference<Activity> weakReference2 = weakReference;
                            CallbackContext.activity = weakReference2;
                            LoginActivityResultHandler.this.a(weakReference2.get(), UTConstants.E_IV_LOGIN_FAILURE, loginCallback, (int) SystemMessageConstants.H5_LOGIN_FAILURE);
                            CallbackContext.activity = null;
                        }
                    });
                }

                @Override // com.ali.auth.third.core.callback.LoginCallback
                public void onSuccess(Session session) {
                    KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.handler.LoginActivityResultHandler.2.2
                        /* renamed from: ًٌٌٌٌٍٍٍََُِّّْْْٟٕٖٖٕٕٖٟٕٗٝٓٙٝ٘ٞٚٛٚٝٞٓٞ  reason: not valid java name and contains not printable characters */
                        private static String m274(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 41278));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 55136));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 21790));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًٌٍٍٍٍٍُُِِِّّّّّٟٖٟٕٖٖٕٜٟٕٞٞٙٓٔٛٔٞٔٛٞٝٙ  reason: not valid java name and contains not printable characters */
                        private static int m275(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1277315319);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 r0 = AnonymousClass2.this;
                            WeakReference<Activity> weakReference2 = weakReference;
                            CallbackContext.activity = weakReference2;
                            LoginActivityResultHandler.this.a(weakReference2.get(), UTConstants.E_H5_LOGIN_SUCCESS, loginCallback);
                            CallbackContext.activity = null;
                        }
                    });
                }
            }).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, intent.getStringExtra(intern), intent.getStringExtra(m267("黎鶶㒦ﾑ默").intern()), intent.getStringExtra(m267("黜鶹㒪ﾊ黎鶰㒱ﾌ黙鶾㒜ﾗ麈鶤㒶ﾚ黏鶬㒰ﾋ黏鶼㒭ﾘ").intern()));
        }
    }

    /* renamed from: ًًًًٌٍٍُُُُِِِّّْْْْٕٕٟٖٜٜٛٝٞٚٔٗٔٗٗ٘ٙٗٛٞ  reason: not valid java name and contains not printable characters */
    private static int m266(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1450276340;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍَََُّّْْْْٖٜٖٕٖٕٕٚ٘ٞٞٝٚٚٝ٘ٛٚٛٙٝٞٓٞٛ  reason: not valid java name and contains not printable characters */
    private static String m267(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40637));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40405));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13507));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.ui.support.BaseActivityResultHandler
    protected void onCallbackContext(int i2, int i3, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView) {
        String str;
        String intern;
        int i4;
        String intern2;
        StringBuilder sb = new StringBuilder();
        sb.append(m267("黒鶻㒀ﾞ黑鶹㒡ﾞ點鶾㒀ﾐ黓鶡㒦ﾇ黉鷵㒱ﾚ黌鶠㒦ﾌ黉鶖㒬ﾛ默鷨").intern());
        sb.append(i2);
        sb.append(m267("麝鶧㒦ﾌ黈鶹㒷ﾼ黒鶱㒦\uffdf麀鷵").intern());
        sb.append(i3);
        sb.append(m267("麝鶴㒶ﾋ黕鶖㒬ﾛ默鷵㓾\uffdf").intern());
        String str2 = "";
        String intern3 = m267("黏鶰㒰ﾊ黑鶡").intern();
        sb.append(intent == null ? str2 : intent.getStringExtra(intern3));
        String sb2 = sb.toString();
        String intern4 = m267("黑鶺㒤ﾖ黓").intern();
        SDKLogger.d(intern4, sb2);
        LoginStatus.resetLoginFlag();
        LoginCallback loginCallback = (LoginCallback) CallbackContext.loginCallback;
        if (i2 != RequestCode.OPEN_H5_LOGIN || loginCallback == null) {
            if (i2 == RequestCode.OPEN_TAOBAO && loginCallback != null) {
                ((UserTrackerService) KernelContext.getService(UserTrackerService.class)).send(m267("黼鶀㒗ﾷ黢鶁㒂ﾰ黿鶔㒌").intern(), null);
                if (i3 != -1 || intent == null) {
                    if (i3 == 0) {
                        i4 = SystemMessageConstants.TAOBAO_CANCEL_CODE;
                        intern2 = m267("黸鶊㒗ﾽ黢鶙㒌ﾸ黴鶛㒜ﾼ黼鶛㒀ﾺ黱").intern();
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(m267("黏鶰㒰ﾊ黑鶡㓣ﾙ黏鶺㒮\uffdf黉鶴㒬ﾝ黜鶺㓣ￅ麝").intern());
                        if (intent != null) {
                            str2 = intent.getStringExtra(intern3);
                        }
                        sb3.append(str2);
                        SDKLogger.d(intern4, sb3.toString());
                        i4 = SystemMessageConstants.TAOBAO_ERROR_CODE;
                        intern2 = m267("黸鶊㒗ﾽ黢鶙㒌ﾸ黴鶛㒜ﾹ黼鶜㒏ﾪ黯鶐").intern();
                    }
                    a(activity, intern2, loginCallback, i4);
                    return;
                }
                new LoginAfterOpenTb(CallbackContext.activity.get(), loginCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, intent.getStringExtra(intern3));
            } else if (i2 != RequestCode.OPEN_QR_LOGIN || loginCallback == null) {
                if (i2 != RequestCode.OPEN_QR_LOGIN_CONFIRM || loginCallback == null) {
                    if (i2 != RequestCode.OPEN_DOUBLE_CHECK) {
                        if (i2 == RequestCode.OPEN_H5_UNBIND) {
                            if (i3 == ResultCode.SUCCESS.code) {
                                a(activity, m267("黸鶊㒋ￊ黢鶀㒍ﾽ黴鶛㒇ﾠ黮鶀㒀ﾼ黸鶆㒐").intern(), loginCallback);
                            } else {
                                a(activity, m267("黸鶊㒋ￊ黢鶀㒍ﾽ黴鶛㒇ﾠ黻鶔㒊ﾳ黨鶇㒆").intern(), loginCallback, SystemMessageConstants.USER_CANCEL_CODE);
                            }
                            CallbackContext.loginCallback = null;
                            return;
                        }
                        return;
                    }
                    a(intent, loginCallback);
                } else if (i3 == ResultCode.SUCCESS.code) {
                    intern = m267("黸鶊㒒ﾭ黢鶙㒌ﾸ黴鶛㒜ﾼ黲鶛㒅ﾶ黯鶘㒜ﾬ黨鶖㒀ﾺ黮鶆").intern();
                    a(activity, intern, loginCallback);
                } else {
                    str = m267("黸鶊㒒ﾭ黢鶙㒌ﾸ黴鶛㒜ﾼ黲鶛㒅ﾶ黯鶘㒜ﾼ黼鶛㒀ﾺ黱").intern();
                    a(activity, str, loginCallback, SystemMessageConstants.USER_CANCEL_CODE);
                }
            } else if (i3 == ResultCode.SUCCESS.code) {
                intern = m267("黸鶊㒒ﾭ黢鶙㒌ﾸ黴鶛㒜ﾬ黨鶖㒀ﾺ黮鶆").intern();
                a(activity, intern, loginCallback);
            } else {
                str = m267("黸鶊㒒ﾭ黢鶖㒂ﾱ黾鶐㒏ﾠ黻鶔㒊ﾳ黨鶇㒆").intern();
                a(activity, str, loginCallback, SystemMessageConstants.USER_CANCEL_CODE);
            }
        } else if (i3 == ResultCode.SUCCESS.code) {
            intern = m267("黸鶊㒋ￊ黢鶙㒌ﾸ黴鶛㒜ﾬ黨鶖㒀ﾺ黮鶆").intern();
            a(activity, intern, loginCallback);
        } else if (i3 != ResultCode.IGNORE.code) {
            if (i3 != ResultCode.CHECK.code) {
                str = m267("黸鶊㒋ￊ黢鶖㒂ﾱ黾鶐㒏ﾠ黻鶔㒊ﾳ黨鶇㒆").intern();
                a(activity, str, loginCallback, SystemMessageConstants.USER_CANCEL_CODE);
            }
            a(intent, loginCallback);
        }
    }

    @Override // com.ali.auth.third.ui.support.BaseActivityResultHandler
    protected void onTaeSDKActivity(int i2, int i3, Intent intent, BaseWebViewActivity baseWebViewActivity, Map<Class<?>, Object> map, WebView webView) {
        ResultCode create;
        StringBuilder sb = new StringBuilder();
        sb.append(m267("黒鶻㒗ﾞ默鶆㒇ﾴ黼鶶㒷ﾖ黋鶼㒷ﾆ麝鶧㒦ﾎ黈鶰㒰ﾋ黾鶺㒧ﾚ麀").intern());
        sb.append(i2);
        sb.append(m267("麝鶧㒦ﾌ黈鶹㒷ﾼ黒鶱㒦\uffdf麀鷵").intern());
        sb.append(i3);
        sb.append(m267("麝鶴㒶ﾋ黕鶖㒬ﾛ默鷵㓾\uffdf").intern());
        String intern = m267("黏鶰㒰ﾊ黑鶡").intern();
        sb.append(intent == null ? "" : intent.getStringExtra(intern));
        String sb2 = sb.toString();
        String intern2 = m267("黑鶺㒤ﾖ黓").intern();
        SDKLogger.d(intern2, sb2);
        LoginCallback loginCallback = (LoginCallback) CallbackContext.loginCallback;
        LoginStatus.resetLoginFlag();
        if (i2 == RequestCode.OPEN_H5_LOGIN) {
            if (i3 == ResultCode.SUCCESS.code) {
                webView.reload();
                return;
            }
            create = ResultCode.create(SystemMessageConstants.USER_CANCEL_CODE, new Object[0]);
        } else if (i2 == RequestCode.OPEN_TAOBAO) {
            if (i3 == -1 && intent != null) {
                new RefreshPageAfterOpenTb(baseWebViewActivity, webView).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, intent.getStringExtra(intern));
                return;
            } else if (i3 == 0) {
                create = ResultCode.create(SystemMessageConstants.USER_CANCEL_CODE, new Object[0]);
            } else {
                SDKLogger.e(intern2, m267("黉鶴㒬ﾝ黜鶺㓣ﾍ默鶡㒶ﾍ黓鷵").intern() + i3);
                LoginComponent.INSTANCE.showH5Login(baseWebViewActivity);
                return;
            }
        } else if (i2 == RequestCode.OPEN_H5_UNBIND) {
            if (i3 == ResultCode.SUCCESS.code) {
                a(baseWebViewActivity, m267("黸鶊㒋ￊ黢鶀㒍ﾽ黴鶛㒇ﾠ黮鶀㒀ﾼ黸鶆㒐").intern(), loginCallback);
            } else {
                a(baseWebViewActivity, m267("黸鶊㒋ￊ黢鶀㒍ﾽ黴鶛㒇ﾠ黻鶔㒊ﾳ黨鶇㒆").intern(), loginCallback, SystemMessageConstants.USER_CANCEL_CODE);
            }
            CallbackContext.loginCallback = null;
            return;
        } else {
            return;
        }
        baseWebViewActivity.setResult(create);
    }
}
