package com.ali.auth.third.login.task;

import android.app.Activity;
import android.text.TextUtils;
import com.ali.auth.third.core.broadcast.LoginAction;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.service.MemberExecutorService;
import com.ali.auth.third.core.service.impl.CredentialManager;
import com.ali.auth.third.core.task.TaskWithDialog;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.login.callback.LogoutCallback;
import com.ali.auth.third.login.util.LoginStatus;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class LogoutTask extends TaskWithDialog<Void, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private LogoutCallback f1083a;

    public LogoutTask(Activity activity, LogoutCallback logoutCallback) {
        super(activity);
        this.f1083a = logoutCallback;
    }

    /* renamed from: ًًٍََََََََِِّّّْْٕٜٟٕٕٟٝٔٛٗٞٔٔٓٓٔٓ٘ٙٗٚٛ  reason: not valid java name and contains not printable characters */
    private static int m312(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-955705290);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍََََِّْْٜٕٜٖٜٜٜٕٞٛٓٞٚٝٝٛٙٚٓٞٛٙٓٞٔ  reason: not valid java name and contains not printable characters */
    private static String m313(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19659));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46115));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21651));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void asyncExecute(Void... voidArr) {
        ResultCode logout;
        MemberExecutorService memberExecutorService;
        Runnable runnable;
        try {
            try {
                String intern = m313("䲧둌哴ﾐ䲾둗咳ﾋ䲪두哸").intern();
                SDKLogger.e(intern, m313("䲢둍哧ﾐ䳫둏哼ﾘ䲤둖哧\uffdf").intern() + CredentialManager.INSTANCE.getInternalSession().toString());
                if (!TextUtils.isEmpty(CredentialManager.INSTANCE.getInternalSession().user.userId)) {
                    LoginComponent loginComponent = LoginComponent.INSTANCE;
                    LoginComponent.logout();
                }
                LoginStatus.resetLoginFlag();
                logout = a.f1042b.logout();
            } catch (Exception e2) {
                e2.printStackTrace();
                LoginStatus.resetLoginFlag();
                logout = a.f1042b.logout();
                if (ResultCode.SUCCESS.equals(logout)) {
                    a.f1044d.logout();
                    CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGOUT);
                    memberExecutorService = KernelContext.executorService;
                    runnable = new Runnable() { // from class: com.ali.auth.third.login.task.LogoutTask.1
                        /* renamed from: ًٍٍٍٍََُِِّّْْٖٜٜٕٜٖٕٖٕٟٛٙ٘ٙٚٗٙٓٗٞٚٞ٘ٝٞٛ  reason: not valid java name and contains not printable characters */
                        private static String m314(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 27924));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 22240));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 57536));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًٌٌٍٍٍُُِّّّٕٖٟٜٛٛٚٓٝٞٓٓٞ٘ٚٝٗٔٔٔٔٛٔٓٗٝٙ  reason: not valid java name and contains not printable characters */
                        private static int m315(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-651176734);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            LogoutTask.this.f1083a.onSuccess();
                        }
                    };
                }
            }
            if (ResultCode.SUCCESS.equals(logout)) {
                a.f1044d.logout();
                CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGOUT);
                memberExecutorService = KernelContext.executorService;
                runnable = new Runnable() { // from class: com.ali.auth.third.login.task.LogoutTask.1
                    /* renamed from: ًٍٍٍٍََُِِّّْْٖٜٜٕٜٖٕٖٕٟٛٙ٘ٙٚٗٙٓٗٞٚٞ٘ٝٞٛ  reason: not valid java name and contains not printable characters */
                    private static String m314(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 27924));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 22240));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 57536));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٍٍٍُُِّّّٕٖٟٜٛٛٚٓٝٞٓٓٞ٘ٚٝٗٔٔٔٔٛٔٓٗٝٙ  reason: not valid java name and contains not printable characters */
                    private static int m315(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-651176734);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        LogoutTask.this.f1083a.onSuccess();
                    }
                };
                memberExecutorService.postUITask(runnable);
                return null;
            }
            CommonUtils.onFailure(this.f1083a, logout);
            return null;
        } catch (Throwable th) {
            LoginStatus.resetLoginFlag();
            ResultCode logout2 = a.f1042b.logout();
            if (ResultCode.SUCCESS.equals(logout2)) {
                a.f1044d.logout();
                CommonUtils.sendBroadcast(LoginAction.NOTIFY_LOGOUT);
                KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LogoutTask.1
                    /* renamed from: ًٍٍٍٍََُِِّّْْٖٜٜٕٜٖٕٖٕٟٛٙ٘ٙٚٗٙٓٗٞٚٞ٘ٝٞٛ  reason: not valid java name and contains not printable characters */
                    private static String m314(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 27924));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 22240));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 57536));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٍٍٍُُِّّّٕٖٟٜٛٛٚٓٝٞٓٓٞ٘ٚٝٗٔٔٔٔٛٔٓٗٝٙ  reason: not valid java name and contains not printable characters */
                    private static int m315(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-651176734);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        LogoutTask.this.f1083a.onSuccess();
                    }
                });
            } else {
                CommonUtils.onFailure(this.f1083a, logout2);
            }
            throw th;
        }
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        CommonUtils.onFailure(this.f1083a, ResultCode.create(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage()));
    }
}
