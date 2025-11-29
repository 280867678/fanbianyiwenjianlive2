package com.ali.auth.third.login.task;

import com.ali.auth.third.core.callback.ResultCallback;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.rpc.PureHttpConnectionHelper;
import com.ali.auth.third.core.task.AbsAsyncTask;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.login.util.QRCodeUtil;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoadQrCodePicTask extends AbsAsyncTask {

    /* renamed from: a  reason: collision with root package name */
    private ResultCallback f1062a;

    public LoadQrCodePicTask(ResultCallback resultCallback) {
        this.f1062a = resultCallback;
    }

    /* renamed from: ًٍٍََُُُِِّّْْْٖٜٟٟٟٖٕٛٙٙٗٞٗ٘ٛٛٝٓٛٛٛ٘ٝٛٙ  reason: not valid java name and contains not printable characters */
    private static String m286(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5497));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44413));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌَََِِّّّْْْٖٕٕٜٖٜ٘ٞٞٛٝٓٗٔٝٗٙٙٛٗٗٞٝٗٚٓٝ  reason: not valid java name and contains not printable characters */
    private static int m287(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1215693350);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected Object asyncExecute(Object[] objArr) {
        try {
            final HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(PureHttpConnectionHelper.get(ConfigManager.getQrCodeContentUrl));
            JSONUtils.toMap(hashMap, jSONObject);
            int i2 = 480;
            int intValue = (objArr == null || objArr.length < 1) ? 480 : ((Integer) objArr[0]).intValue();
            if (objArr != null && objArr.length >= 2) {
                i2 = ((Integer) objArr[1]).intValue();
            }
            hashMap.put(m286("ᔐᖍ괜ﾘᔜᖢ괔ﾋᔴᖁ괍").intern(), QRCodeUtil.createQRCodeBitmap(jSONObject.getString(m286("ᔌᖒ광").intern()), intValue, i2, (objArr == null || objArr.length < 3) ? null : (String) objArr[2]));
            KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LoadQrCodePicTask.1
                /* renamed from: ًًًٌٌٌٌٍٍٍُُُِِِِّّْْٜٕٕٕٟٜٟٜٜٕٜ٘ٓٓٙٔٙٗٛ  reason: not valid java name and contains not printable characters */
                private static String m288(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i3 = 0; i3 < charArray.length; i3++) {
                        switch (i3 % 4) {
                            case 0:
                                sb.append((char) (charArray[i3] ^ 2015));
                                break;
                            case 1:
                                sb.append((char) (charArray[i3] ^ 42533));
                                break;
                            case 2:
                                sb.append((char) (charArray[i3] ^ 20892));
                                break;
                            default:
                                sb.append((char) (charArray[i3] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٌٍٍَََُُِِِِِّّْْْْْْٕٟٜٕٛ٘ٙ٘ٗٛٓٞٗٚٝ  reason: not valid java name and contains not printable characters */
                private static int m289(int i3) {
                    int[] iArr = new int[4];
                    iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i3 & ISdkLite.REGION_UNSET;
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        iArr[i4] = iArr[i4] ^ 1208669724;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    LoadQrCodePicTask.this.f1062a.onSuccess(hashMap);
                }
            });
            return null;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doFinally() {
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.login.task.LoadQrCodePicTask.2
            /* renamed from: ًٌٌٍٍٍٍِِّّّْْْْٟٜٕٜٟٜٕٕٟٖٟٝ٘ٛٞٔٙٔٙٝٝٚٞٓ  reason: not valid java name and contains not printable characters */
            private static String m290(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 40400));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47202));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 10011));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًٌٌََُِِِّّْٖٖٖٜٕٕٜٖٖٜٖٝ٘ٛٝٛٓٛٚٗ٘ٛٔٗ  reason: not valid java name and contains not printable characters */
            private static int m291(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1162757957);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                LoadQrCodePicTask.this.f1062a.onFailure(0, "");
            }
        });
    }
}
