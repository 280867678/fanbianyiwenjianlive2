package com.ali.auth.third.ui.iv;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ali.auth.third.core.callback.ResultCallback;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.ui.R;
import com.ali.auth.third.ui.iv.AliUserSmsCodeView;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;

/* loaded from: classes.dex */
public class SMSVerificationView extends ScrollView implements c {
    public static final String PAGE_NAME = "Page_Reg";
    public static final String TAG = "login.numAuthReg";

    /* renamed from: a  reason: collision with root package name */
    private ResultCallback<String> f1189a;
    protected IVParam mIVParams;
    protected b mPresenter;
    protected CountDownButton mSendSMSCodeBtn;
    protected AliUserSmsCodeView mSmsCodeView;

    public SMSVerificationView(Context context) {
        this(context, null);
    }

    public SMSVerificationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIVParams = new IVParam();
        LayoutInflater.from(context).inflate(getLayoutId(), this);
    }

    /* renamed from: ًًٌٌٍٍََُُِِِّّْْٜٜٜٟٕٟٟٜٖٟٖٖٞ٘ٗٔٝٙ٘ٛٝٓٓ  reason: not valid java name and contains not printable characters */
    private static int m450(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 28114312;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍَُِِّّّْٜٖٜٜٕٜٕٖٕٖٞٗٓٞٗٙٓٝٗٛٓٚٓٚ٘ٔ٘  reason: not valid java name and contains not printable characters */
    private static String m451(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2871));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12423));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6618));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected int getLayoutId() {
        return R.layout.ali_auth_sms_verification;
    }

    public String getPageName() {
        return "";
    }

    public void init(Map<String, Object> map) {
        if (map != null) {
            this.mIVParams.f1184d = (String) map.get(m451("\u0b5aヨᦸﾖ\u0b5bモ").intern());
            this.mIVParams.f1182b = (String) map.get(m451("\u0b5eヱᦅﾋ\u0b58レᦿﾑ").intern());
            this.mIVParams.f1183c = m451("ଏ").intern();
        }
        this.mPresenter = new b(this);
        initViews();
        this.mPresenter.a(this.mIVParams);
    }

    protected void initViews() {
        if (!TextUtils.isEmpty(this.mIVParams.f1184d)) {
            Context context = getContext();
            int i2 = R.string.ali_auth_sms_veri_title;
            StringBuilder sb = new StringBuilder();
            String intern = m451("ଗ").intern();
            sb.append(intern);
            sb.append(this.mIVParams.f1184d);
            sb.append(intern);
            ((TextView) getRootView().findViewById(R.id.ali_auth_mobile_tv)).setText(context.getString(i2, sb.toString()));
        }
        this.mSmsCodeView = (AliUserSmsCodeView) getRootView().findViewById(R.id.ali_auth_sms_code_view);
        this.mSmsCodeView.setOnCompletedListener(new AliUserSmsCodeView.a() { // from class: com.ali.auth.third.ui.iv.SMSVerificationView.1
            /* renamed from: ًًًًًٌٍٍٍٍُِِّْْْْٖٜٜٕٗٛٚٚٓٞٚٝٓٝٞٞٔٔٝٚٞٛ  reason: not valid java name and contains not printable characters */
            private static String m452(String str) {
                StringBuilder sb2 = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb2.append((char) (charArray[i3] ^ 46634));
                            break;
                        case 1:
                            sb2.append((char) (charArray[i3] ^ 1631));
                            break;
                        case 2:
                            sb2.append((char) (charArray[i3] ^ 31321));
                            break;
                        default:
                            sb2.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb2.toString();
            }

            /* renamed from: ًًٍٍََََِّّّْْْْٕٖٟٜٛٗٗٙ٘ٞ٘ٛٝٙٛٔٓٔٔٗ٘ٞٞٝ  reason: not valid java name and contains not printable characters */
            private static int m453(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 916795440;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.ui.iv.AliUserSmsCodeView.a
            public void a(String str) {
                SMSVerificationView.this.submitRegisterForm();
            }
        });
        this.mSmsCodeView.focus();
        this.mSendSMSCodeBtn = (CountDownButton) getRootView().findViewById(R.id.ali_auth_send_smscode_btn);
        this.mSendSMSCodeBtn.setGetCodeTitle(R.string.ali_auth_verification_reGetCode);
        this.mSendSMSCodeBtn.setTickTitleRes(R.string.ali_auth_sms_code_success_hint);
        this.mSendSMSCodeBtn.startCountDown(t.T_MS_MINUTE, 1000L);
        this.mSendSMSCodeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.ali.auth.third.ui.iv.SMSVerificationView.2
            /* renamed from: ًًٍٍُُّّّْْٖٜٕٖٖ٘ٞٝٔٔٞٛٙٛٗٝٔٝٓٝٙٞٚٓٔٔٔٛٛ  reason: not valid java name and contains not printable characters */
            private static int m454(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 2018543815;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍََِِِِِِِّّْْٕٜٟٕٖٖٖٟٖٗ٘ٔٓ٘ٚٞٓ٘ٗٓٞ  reason: not valid java name and contains not printable characters */
            private static String m455(String str) {
                StringBuilder sb2 = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb2.append((char) (charArray[i3] ^ 31436));
                            break;
                        case 1:
                            sb2.append((char) (charArray[i3] ^ 34721));
                            break;
                        case 2:
                            sb2.append((char) (charArray[i3] ^ 40425));
                            break;
                        default:
                            sb2.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb2.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SMSVerificationView.this.sendCodeAction();
            }
        });
    }

    @Override // com.ali.auth.third.ui.iv.c
    public void onSMSSendFail(RpcResponse rpcResponse) {
        AliUserSmsCodeView aliUserSmsCodeView = this.mSmsCodeView;
        if (aliUserSmsCodeView != null) {
            aliUserSmsCodeView.clearText();
        }
    }

    protected void onSendSMSAction() {
        this.mPresenter.a(this.mIVParams);
    }

    @Override // com.ali.auth.third.ui.iv.c
    public void onSendSMSSuccess(long j2) {
        this.mSendSMSCodeBtn.startCountDown(j2, 1000L);
    }

    @Override // com.ali.auth.third.ui.iv.c
    public void onVerifyFail(int i2, String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(R.string.aliuser_network_error);
        }
        Toast.makeText(context, str, 0).show();
    }

    @Override // com.ali.auth.third.ui.iv.c
    public void onVerifySuccess(String str) {
        ResultCallback<String> resultCallback = this.f1189a;
        if (resultCallback != null) {
            resultCallback.onSuccess(str);
        }
    }

    protected void sendCodeAction() {
        AliUserSmsCodeView aliUserSmsCodeView = this.mSmsCodeView;
        if (aliUserSmsCodeView != null) {
            aliUserSmsCodeView.clearText();
        }
        try {
            onSendSMSAction();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setResultCallback(ResultCallback resultCallback) {
        this.f1189a = resultCallback;
    }

    public void submitRegisterForm() {
        AliUserSmsCodeView aliUserSmsCodeView = this.mSmsCodeView;
        if (aliUserSmsCodeView != null) {
            this.mIVParams.f1181a = aliUserSmsCodeView.getText();
            this.mPresenter.b(this.mIVParams);
        }
    }
}
