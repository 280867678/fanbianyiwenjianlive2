package com.ali.auth.third.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.login.LoginComponent;
import com.ali.auth.third.login.task.LoginBySsoTokenTask;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.context.CallbackContext;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LoginActivity extends Activity {
    public static final String TAG = "login.LoginActivity";

    /* renamed from: a  reason: collision with root package name */
    LinearLayout f1103a;

    /* renamed from: com.ali.auth.third.ui.LoginActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        /* renamed from: ًًًٌٍٍَُُِِِّْْٟٜٟٕٖٟٟٟٜٖٟٔٗٛٗٞٞٞٓ٘ٓٗ٘ٞٝ  reason: not valid java name and contains not printable characters */
        private static String m342(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44943));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19317));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58152));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍََََُّّّْْْْٖٜٟٖٓٛٚٗٙٝٔٔ٘ٗٚ٘ٞٔٓٚ٘ٔٙٚ  reason: not valid java name and contains not printable characters */
        private static int m343(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-182773090);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SDKLogger.e(m342("꿣䬚\ue34fﾖ꿡䭛\ue364ﾐ꿨䬜\ue346ﾾ꿬䬁\ue341ﾉ꿦䬁\ue351").intern(), m342("꿬䬙\ue341ﾜ꿤䭕\ue35cﾐ꾯䬑\ue34dﾌ꿻䬇\ue347ﾆ").intern());
            LoginActivity.this.finish();
            LoginStatus.resetLoginFlag();
        }
    }

    static {
        StubApp.interface11(2493);
    }

    /* renamed from: ًًًٌٌٍٍٍَِِّّّّّْْٟٟٟٖٖٜٙٓٛٛٙٚٗٗٙٙٔٞٙٝٝٗ  reason: not valid java name and contains not printable characters */
    private static int m340(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1475579894);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَََُُُّْٖٕٖٕٜٝ٘ٓٗ٘٘ٙٛٞٙٝٙٞٚٔٛٝ٘ٞٝٞٓٝ  reason: not valid java name and contains not printable characters */
    private static String m341(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19444));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44157));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27731));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected void auth() {
        int intExtra = getIntent().getIntExtra(m341("䮘값水ﾖ䮚갢氧ﾆ䮄갘").intern(), 0);
        try {
            if (intExtra == 4) {
                String stringExtra = getIntent().getStringExtra(m341("䮄개氡ﾞ䮙갎").intern());
                Map<String, Object> map = null;
                if (!TextUtils.isEmpty(stringExtra)) {
                    map = JSONUtils.toMap(new JSONObject(stringExtra));
                }
                LoginComponent.INSTANCE.goQrCodeLogin(this, map);
            } else if (intExtra != 5) {
                LoginComponent.INSTANCE.showLogin(this);
            } else {
                new LoginBySsoTokenTask(this, (LoginCallback) CallbackContext.loginCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, getIntent().getStringExtra(m341("䮀값永ﾚ䮚").intern()));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        SDKLogger.d(m341("䮘값水ﾖ䮚걓氟ﾐ䮓갔氽ﾾ䮗갉氺ﾉ䮝갉氪").intern(), m341("䮛갓氒ﾜ䮀갔氥ﾖ䮀간氁ﾚ䮇갈氿ﾋ䯔갏氶ﾎ䮁갘氠ﾋ䮷값氷ﾚ䯔걀汳").intern() + i2 + m341("䯔갏氶ﾌ䮁갑氧ﾼ䮛같氶ￂ").intern() + i3);
        if (!KernelContext.checkServiceValid()) {
            finish();
            return;
        }
        this.f1103a.setClickable(true);
        this.f1103a.setLongClickable(true);
        super.onActivityResult(i2, i3, intent);
        if (CallbackContext.activity == null) {
            CallbackContext.setActivity(this);
        }
        CallbackContext.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!KernelContext.checkServiceValid()) {
            finish();
        }
    }
}
