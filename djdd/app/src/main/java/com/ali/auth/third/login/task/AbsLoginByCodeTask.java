package com.ali.auth.third.login.task;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.LoginReturnData;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.task.TaskWithDialog;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.login.RequestCode;
import com.ali.auth.third.login.a.a;
import com.ali.auth.third.ui.LoginWebViewActivity;
import com.ali.auth.third.ui.context.CallbackContext;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class AbsLoginByCodeTask extends TaskWithDialog<String, Void, Void> {
    public AbsLoginByCodeTask(Activity activity) {
        super(activity);
    }

    /* renamed from: ٌٌٌٍَُُُُِِْْْْٜٜٟٜٖٚٗٞٝٚٔٞٚٝٓٝٔٝٛٚٙٓٛٞٛ  reason: not valid java name and contains not printable characters */
    private static String m278(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56935));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10532));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60789));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍََُِّْْْٕٜٖٚٝٛ٘ٝٔٗٛٛٝٚ٘ٔٞٛٚٗٚٚٛٛٛٞ  reason: not valid java name and contains not printable characters */
    private static int m279(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1606020593;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Void asyncExecute(String... strArr) {
        final RpcResponse<LoginReturnData> login = login(strArr);
        if (login == null) {
            return null;
        }
        final int i2 = login.code;
        String intern = m278("\ude26⥆\ued06ﾳ\ude08⥃\ued1cﾑ\ude25⥝\ued36ﾐ\ude03⥁\ued21ﾞ\ude14⥏").intern();
        SDKLogger.d(intern, m278("\ude06⥗\ued0cﾑ\ude04⥡\ued0dﾚ\ude04⥑\ued01ﾚ\ude47⥇\ued1aﾛ\ude02⤄\ued48\uffdf").intern() + i2);
        try {
            if (i2 == 3000) {
                if (login.returnValue != null) {
                    a.f1042b.refreshWhenLogin(login.returnValue);
                }
                KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.AbsLoginByCodeTask.1
                    /* renamed from: ًًًٍََََََِِْْٕٕٕٟٟٟٜٕٟٔٛٗ٘ٓٝٛٚٗٔٙٗٓٗٔٗٞ  reason: not valid java name and contains not printable characters */
                    private static String m280(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 19334));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 33674));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 12484));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٌٍٍَُُِِِّّّّٖٟٜٜٜٕٓٙٓ٘ٞٙٚٗٔٗٔٔٗٙٔٗٔ  reason: not valid java name and contains not printable characters */
                    private static int m281(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ (-1543672973);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AbsLoginByCodeTask.this.doWhenResultOk();
                    }
                });
            } else if (i2 == 13060) {
                String str = login.returnValue.h5Url;
                SDKLogger.d(intern, m278("\ude06⥗\ued0cﾑ\ude04⥡\ued0dﾚ\ude04⥑\ued01ﾚ\ude47⥀\ued1aﾊ\ude05⥈\ued10ﾼ\ude0f⥁\ued16ﾔ\ude32⥖\ued19\uffdf\ude5a⤄").intern() + str);
                if (!TextUtils.isEmpty(str)) {
                    Activity activity = this.activity;
                    CallbackContext.setActivity(activity);
                    Intent intent = new Intent(activity, LoginWebViewActivity.class);
                    intent.putExtra(m278("\ude12⥖\ued19").intern(), str);
                    intent.putExtra(m278("\ude13⥋\ued1eﾚ\ude09").intern(), login.returnValue.token);
                    intent.putExtra(m278("\ude14⥇\ued10ﾑ\ude02").intern(), login.returnValue.scene);
                    LoginWebViewActivity.token = login.returnValue.token;
                    LoginWebViewActivity.scene = login.returnValue.scene;
                    this.activity.startActivityForResult(intent, RequestCode.OPEN_DOUBLE_CHECK);
                }
            } else {
                KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.AbsLoginByCodeTask.2
                    /* renamed from: ًًًٌٍٍَُُُِّْْٕٕٟٟٟٕٟٟٗٗٓٚٗٛٓ٘ٝٛٙٗٞٙٔٝٛٔ  reason: not valid java name and contains not printable characters */
                    private static String m282(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i3 = 0; i3 < charArray.length; i3++) {
                            switch (i3 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i3] ^ 11001));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i3] ^ 18724));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i3] ^ 25329));
                                    break;
                                default:
                                    sb.append((char) (charArray[i3] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًٌٌٍٍُُُِِِّّْٜٖٖٕٖٖٝٓٔٗٔٔٚٙ٘ٔٓٛٔٓٓٛٙ٘ٛ٘  reason: not valid java name and contains not printable characters */
                    private static int m283(int i3) {
                        int[] iArr = new int[4];
                        iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i3 & ISdkLite.REGION_UNSET;
                        for (int i4 = 0; i4 < iArr.length; i4++) {
                            iArr[i4] = iArr[i4] ^ 1062284801;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Message createMessage = MessageUtils.createMessage(15, m282("⪕䥋抖ﾖ⪗").intern(), m282("⪚䥋投ﾚ⫙").intern() + i2 + m282("⫙").intern() + login.message);
                        SDKLogger.d(m282("⪸䥆抂ﾳ⪖䥃折ﾑ⪻䥝抲ﾐ⪝䥁报ﾞ⪊䥏").intern(), createMessage.toString());
                        AbsLoginByCodeTask.this.doWhenResultFail(createMessage.code, createMessage.message);
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    protected abstract void doWhenResultFail(int i2, String str);

    protected abstract void doWhenResultOk();

    protected abstract RpcResponse<LoginReturnData> login(String[] strArr);
}
