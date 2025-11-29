package com.ali.auth.third.login.task;

import android.app.Activity;
import android.webkit.WebView;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.task.TaskWithDialog;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.ui.context.CallbackContext;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class RefreshSidTask extends TaskWithDialog<String, Void, Void> {

    /* renamed from: a  reason: collision with root package name */
    private WebView f1087a;

    public RefreshSidTask(WebView webView) {
        super((Activity) webView.getContext());
        this.f1087a = webView;
    }

    /* renamed from: ًٍٍََُْْْٜٜٕٕٕٟٖٖٜٖٕٟٖٔٚٞٛٔٝٛٗٔٛٛٚٚٚٚٙٙٔ  reason: not valid java name and contains not printable characters */
    private static String m320(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24751));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62086));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41853));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍُِّّّٕٖٟٖٕٕٕٜٕٟٝٚٛٛٚٚٚٞٝٛٔٚٙٗٛٚٚٙٓ  reason: not valid java name and contains not printable characters */
    private static int m321(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1376198451);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Void asyncExecute(String... strArr) {
        if (!KernelContext.credentialService.isSessionValid()) {
            CallbackContext.setActivity(this.activity);
            LoginComponent.INSTANCE.showLogin(this.activity);
        }
        return null;
    }

    @Override // com.ali.auth.third.core.task.AbsAsyncTask
    protected void doWhenException(Throwable th) {
        CommonUtils.toastSystemException();
    }
}
