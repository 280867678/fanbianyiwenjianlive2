package com.ali.auth.third.login.task;

import android.app.Activity;
import android.text.TextUtils;
import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.message.MessageUtils;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.task.AbsAsyncTask;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.ui.context.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class QrLoginConfirmTask extends AbsAsyncTask<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private a f1085a;

    public QrLoginConfirmTask(a aVar) {
        this.f1085a = aVar;
    }

    /* renamed from: ٌٌَََُُُِّّْٕٕٜٜٜٖٖٖٟٕٟٖ٘ٞٞٚٗٔٔٓٞٗٞٚٙٗٚٗ  reason: not valid java name and contains not printable characters */
    private static String m316(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34545));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 639));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39999));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَََِِِّّْٖٟٜٟٖٟٖٜٕ٘ٚٔٙٛٗٛٞٚٝٝٛٝٛٚٔٞٞ  reason: not valid java name and contains not printable characters */
    private static int m317(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1357924552);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void asyncExecute(String... strArr) {
        Activity a2;
        ResultCode resultCode;
        if (!TextUtils.isEmpty(strArr[0])) {
            try {
                Map map = (Map) JSONUtils.toMap(new JSONObject(strArr[0]).optJSONObject(m316("蚁Ȟ鱍ﾞ蚜Ȍ").intern())).get(m316("蚀ȍ鱼ﾐ蚟ș鱖ﾍ蚜ȶ鱑ﾙ蚞").intern());
                if (map != null) {
                    int intValue = ((Integer) map.get(m316("蚐Ȝ鱋ﾖ蚞ȑ").intern())).intValue();
                    if (intValue == 0) {
                        a2 = this.f1085a.a();
                        resultCode = ResultCode.SUCCESS;
                    } else {
                        if (-1 == intValue) {
                            a2 = this.f1085a.a();
                            resultCode = ResultCode.USER_CANCEL;
                        }
                        this.f1085a.a().finish();
                        return null;
                    }
                    a2.setResult(resultCode.code);
                    this.f1085a.a().finish();
                    return null;
                }
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        a2 = this.f1085a.a();
        resultCode = ResultCode.SUCCESS;
        a2.setResult(resultCode.code);
        this.f1085a.a().finish();
        return null;
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doFinally() {
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        Message createMessage = MessageUtils.createMessage(KernelMessageConstants.GENERIC_SYSTEM_ERROR, th.getMessage());
        SDKLogger.log(m316("蚝Ȑ鱘ﾖ蚟").intern(), createMessage, th);
        this.f1085a.a(createMessage.code, createMessage.message);
    }
}
