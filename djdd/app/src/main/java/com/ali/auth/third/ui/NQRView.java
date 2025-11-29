package com.ali.auth.third.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.callback.NQrCodeLoginCallback;
import com.ali.auth.third.core.callback.ResultCallback;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.model.KernelMessageConstants;
import com.ali.auth.third.core.model.RpcRequestCallbackWithCode;
import com.ali.auth.third.core.model.RpcResponse;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.core.util.JSONUtils;
import com.ali.auth.third.login.task.LoadQrCodePicTask;
import com.ali.auth.third.login.task.LoginByIVTokenTask;
import com.ali.auth.third.login.task.LoginByQrCodeTask;
import com.ali.auth.third.ui.a;
import com.ali.auth.third.ui.iv.SMSVerificationView;
import com.ali.auth.third.ui.iv.a;
import com.duoduo.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NQRView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private static long f1108a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f1109b;

    /* renamed from: c  reason: collision with root package name */
    private LinearLayout f1110c;

    /* renamed from: d  reason: collision with root package name */
    private LinearLayout f1111d;

    /* renamed from: e  reason: collision with root package name */
    private LinearLayout f1112e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f1113f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f1114g;

    /* renamed from: h  reason: collision with root package name */
    private Button f1115h;

    /* renamed from: i  reason: collision with root package name */
    private LoginCallback f1116i;

    /* renamed from: j  reason: collision with root package name */
    private RelativeLayout f1117j;

    /* renamed from: k  reason: collision with root package name */
    private LinearLayout f1118k;
    private boolean l;
    private NQrCodeLoginCallback m;
    Handler mHandler;

    public NQRView(Context context) {
        this(context, null);
    }

    public NQRView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHandler = new Handler();
        this.l = true;
        this.m = new NQrCodeLoginCallback() { // from class: com.ali.auth.third.ui.NQRView.1
            /* renamed from: ًٌٍٍَََُِِِّّّّْْٖٜٟٕٕٟٖٜٔٓٔٛٞٗٓٞٙ٘ٞٗٚ٘٘  reason: not valid java name and contains not printable characters */
            private static String m352(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19608));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 45308));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13956));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍَُُُُُِِّْٖٕٜٖٕٖٕٟٝٛٓٝ٘ٓٓ٘ٗٚٛٗٝٚٓٔ  reason: not valid java name and contains not printable characters */
            private static int m353(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 587183040;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.core.callback.FailureCallback
            public void onFailure(int i2, String str) {
                NQRView.this.a(R.string.auth_sdk_message_10010_message);
                NQRView.this.f1116i.onFailure(i2, str);
            }

            @Override // com.ali.auth.third.core.callback.NQrCodeLoginCallback
            public void onQrImageLoaded(String str, Bitmap bitmap, NQrCodeLoginCallback.NQrCodeLoginController nQrCodeLoginController) {
                NQRView.this.f1113f.setImageBitmap(bitmap);
                NQRView.this.c();
            }

            @Override // com.ali.auth.third.core.callback.NQrCodeLoginCallback
            public void onQrImageStatusChanged(String str, int i2) {
                NQRView nQRView;
                int i3;
                if (i2 == 4) {
                    return;
                }
                if (i2 != 5) {
                    if (i2 != 6) {
                        NQRView.this.a();
                        nQRView = NQRView.this;
                        i3 = R.string.auth_sdk_message_10010_message;
                    } else {
                        NQRView.this.a();
                        nQRView = NQRView.this;
                        i3 = R.string.auth_sdk_message_qr_expired;
                    }
                    nQRView.a(i3);
                    return;
                }
                NQRView.this.d();
            }

            @Override // com.ali.auth.third.core.callback.LoginCallback
            public void onSuccess(Session session) {
                NQRView.this.a();
                NQRView.this.e();
                NQRView.this.f1116i.onSuccess(session);
            }
        };
        LayoutInflater.from(context).inflate(getLayoutId(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.mHandler != null) {
            this.l = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i2) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.ui.NQRView.11
            /* renamed from: ًًٌٌٍٍَُُُُِّْْْٕٖٜٖٖٕٖٜٕٕٖٕٓٚ٘ٝٝٔٝٛ٘ٙٔٚ  reason: not valid java name and contains not printable characters */
            private static int m356(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-1455419860);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍٍََُّّْْْٖٟٜٖ٘ٝٓٞٞ٘ٝٙٗٛٔٚٙٚٗٚٔٙٔٛٛٙٞ  reason: not valid java name and contains not printable characters */
            private static String m357(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 15855));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 21310));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 1517));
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
                NQRView.this.b();
                NQRView.this.f1109b.setVisibility(8);
                NQRView.this.f1112e.setVisibility(8);
                NQRView.this.f1114g.setText(i2);
                NQRView.this.f1110c.setVisibility(0);
                NQRView.this.f1111d.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3, final NQrCodeLoginCallback nQrCodeLoginCallback) {
        QRView.mLoginCallback = new LoginCallback() { // from class: com.ali.auth.third.ui.NQRView.4
            /* renamed from: ًٌٌٍٍَََُُِِّّّٜٕٜٟٟٜٖٓٙٙ٘ٞٗٓٝ٘٘ٞٔٛٔٝ٘٘ٛ  reason: not valid java name and contains not printable characters */
            private static String m362(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i4 = 0; i4 < charArray.length; i4++) {
                    switch (i4 % 4) {
                        case 0:
                            sb.append((char) (charArray[i4] ^ 58558));
                            break;
                        case 1:
                            sb.append((char) (charArray[i4] ^ 799));
                            break;
                        case 2:
                            sb.append((char) (charArray[i4] ^ 1355));
                            break;
                        default:
                            sb.append((char) (charArray[i4] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌُُُُِِّّّْْٖٟٜٜٕٖٙٗٙٓٝ٘ٚٛٗٞٙٓٗٞٝ٘ٛٞٗ  reason: not valid java name and contains not printable characters */
            private static int m363(int i4) {
                int[] iArr = new int[4];
                iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i4 & ISdkLite.REGION_UNSET;
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    iArr[i5] = iArr[i5] ^ (-246726759);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.core.callback.FailureCallback
            public void onFailure(int i4, String str) {
            }

            @Override // com.ali.auth.third.core.callback.LoginCallback
            public void onSuccess(Session session) {
                NQRView.this.a();
                nQrCodeLoginCallback.onSuccess(session);
            }
        };
        this.f1118k.setVisibility(0);
        this.f1117j.setVisibility(8);
        new LoadQrCodePicTask(new ResultCallback() { // from class: com.ali.auth.third.ui.NQRView.5
            /* renamed from: ًًٌََُُُِِِّْٕٕٜٕٜٖٕٜٖٟٟٟ٘ٝٛٛٚٙٛٝ٘ٙ٘ٞٓ٘ٞ  reason: not valid java name and contains not printable characters */
            private static String m364(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i4 = 0; i4 < charArray.length; i4++) {
                    switch (i4 % 4) {
                        case 0:
                            sb.append((char) (charArray[i4] ^ 34596));
                            break;
                        case 1:
                            sb.append((char) (charArray[i4] ^ 60356));
                            break;
                        case 2:
                            sb.append((char) (charArray[i4] ^ 55297));
                            break;
                        default:
                            sb.append((char) (charArray[i4] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍٍٍَُِّّْٜٜٕٜٕٟٝٔ٘٘ٗٗٙٓٝٚٝٔٛٔٙٔٔٝٓ٘  reason: not valid java name and contains not printable characters */
            private static int m365(int i4) {
                int[] iArr = new int[4];
                iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i4 & ISdkLite.REGION_UNSET;
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    iArr[i5] = iArr[i5] ^ 559272407;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.core.callback.FailureCallback
            public void onFailure(int i4, String str) {
                nQrCodeLoginCallback.onFailure(i4, str);
            }

            @Override // com.ali.auth.third.core.callback.ResultCallback
            public void onSuccess(Object obj) {
                Map map = (Map) obj;
                final String str = (String) map.get(m364("蝅\uebb0").intern());
                HashMap hashMap = new HashMap();
                hashMap.put(m364("蝕\uebb6\ud842ﾐ蝀\ueba1\ud848ﾑ蝂\uebab").intern(), map);
                HashMap hashMap2 = new HashMap();
                hashMap2.put(m364("蝔\ueba5\ud873ﾞ蝉\uebb7").intern(), hashMap);
                final String jSONObject = JSONUtils.toJsonObject(hashMap2).toString();
                nQrCodeLoginCallback.onQrImageLoaded(str, (Bitmap) map.remove(m364("蝍\ueba9\ud860ﾘ蝁\ueb86\ud868ﾋ蝩\ueba5\ud871").intern()), null);
                long unused = NQRView.f1108a = System.currentTimeMillis();
                NQRView.this.mHandler.postDelayed(new Runnable() { // from class: com.ali.auth.third.ui.NQRView.5.1
                    /* renamed from: ًًٌٌٍَََُِّْْٖٜٜٖٕٜٜٟٛ٘ٙٔٓٓ٘ٓٔٛٝٗٞٙٚٚٞٛٗ  reason: not valid java name and contains not printable characters */
                    private static String m366(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i4 = 0; i4 < charArray.length; i4++) {
                            switch (i4 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i4] ^ 46645));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i4] ^ 22572));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i4] ^ 59750));
                                    break;
                                default:
                                    sb.append((char) (charArray[i4] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًًًٌٍٍََََََُُِِّّٟٕٜٕٕٟٟٟٟٝٝٗٗٛٗٞ٘ٝ٘ٗ  reason: not valid java name and contains not printable characters */
                    private static int m367(int i4) {
                        int[] iArr = new int[4];
                        iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i4 & ISdkLite.REGION_UNSET;
                        for (int i5 = 0; i5 < iArr.length; i5++) {
                            iArr[i5] = iArr[i5] ^ 1597255858;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!NQRView.this.l) {
                            AnonymousClass5 r0 = AnonymousClass5.this;
                            NQRView.this.a(str, jSONObject, nQrCodeLoginCallback);
                            NQRView.this.mHandler.postDelayed(this, 2000L);
                        }
                    }
                }, 3000L);
                NQRView.this.l = false;
            }
        }).execute(Integer.valueOf(i2), Integer.valueOf(i3), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String optString = jSONObject.optString(m350("ᾞ⾙赬ﾑᾈ").intern());
            String optString2 = jSONObject.optString(m350("ᾄ⾌赖ﾋᾂ⾑赬ﾑ").intern());
            final String optString3 = jSONObject.optString(m350("ᾁ⾕赮ﾖᾃ⾥赽ﾐᾆ⾟赧").intern());
            if (TextUtils.equals(m350("ᾙ⾈赼ﾚ").intern(), jSONObject.optString(m350("ᾃ⾛赽ﾖᾛ⾟赀ﾉ").intern())) && !TextUtils.isEmpty(optString2)) {
                a.a(optString2, m350("\u1fd5").intern(), new RpcRequestCallbackWithCode() { // from class: com.ali.auth.third.ui.NQRView.8
                    /* renamed from: ًًًٌٌٌٍَِّّّٖٜٟٖٖٕٞٝٞٓٝٞٚٔٙٗٙٔ٘ٛٚٚٔٙٛ٘ٗٙ  reason: not valid java name and contains not printable characters */
                    private static String m372(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 21171));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 26570));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 53785));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًًًٌٍٍَََُّْْْْٖٕٟٜٕٖٖٕٕٕٗٓٝٞٝٗٛٛٓٔٔٛٚٚ  reason: not valid java name and contains not printable characters */
                    private static int m373(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 1701880598;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
                    public void onError(String str2, RpcResponse rpcResponse) {
                        if (rpcResponse != null && rpcResponse.code == 13078) {
                            try {
                                String optString4 = new JSONObject((String) rpcResponse.returnValue).optString(m372("勛枫퉯ﾞ勝枫퉆ﾖ勅枕퉭ﾐ勘枯퉷").intern());
                                LoginByIVTokenTask loginByIVTokenTask = new LoginByIVTokenTask(null, new LoginCallback() { // from class: com.ali.auth.third.ui.NQRView.8.1
                                    /* renamed from: ًٌٍٍٍَُُِِّْْٟٟٜٟٜٖٖٜٖٖٛٔٚٝٛٚٞٙٛٗٗٚٓٓٔٔٛ  reason: not valid java name and contains not printable characters */
                                    private static int m374(int i2) {
                                        int[] iArr = new int[4];
                                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                                        for (int i3 = 0; i3 < iArr.length; i3++) {
                                            iArr[i3] = iArr[i3] ^ 929891238;
                                        }
                                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                                    }

                                    /* renamed from: ًًًٌٌُُُِِّّّْْْٟٟٜٟٕٟٕٜٟٙٝٓ٘٘ٓٓٛ٘ٛٛٛٚ٘ٓ  reason: not valid java name and contains not printable characters */
                                    private static String m375(String str3) {
                                        StringBuilder sb = new StringBuilder();
                                        char[] charArray = str3.toCharArray();
                                        for (int i2 = 0; i2 < charArray.length; i2++) {
                                            switch (i2 % 4) {
                                                case 0:
                                                    sb.append((char) (charArray[i2] ^ 14511));
                                                    break;
                                                case 1:
                                                    sb.append((char) (charArray[i2] ^ 15777));
                                                    break;
                                                case 2:
                                                    sb.append((char) (charArray[i2] ^ 44421));
                                                    break;
                                                default:
                                                    sb.append((char) (charArray[i2] ^ 65535));
                                                    break;
                                            }
                                        }
                                        return sb.toString();
                                    }

                                    @Override // com.ali.auth.third.core.callback.FailureCallback
                                    public void onFailure(int i2, String str3) {
                                        NQRView.this.a(R.string.auth_sdk_message_10010_message);
                                        NQRView.this.f1116i.onFailure(g.REPORT_ABUSE_ID, "");
                                    }

                                    @Override // com.ali.auth.third.core.callback.LoginCallback
                                    public void onSuccess(Session session) {
                                        NQRView.this.e();
                                        NQRView.this.f1116i.onSuccess(session);
                                    }
                                });
                                Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
                                loginByIVTokenTask.executeOnExecutor(executor, optString3, optString, m372("勛枫퉯ﾞ勝枫퉆ﾖ勅枕퉭ﾐ勘枯퉷ￂ").intern() + optString4);
                                return;
                            } catch (Throwable unused) {
                            }
                        }
                        NQRView.this.a(R.string.auth_sdk_message_10010_message);
                        NQRView.this.f1116i.onFailure(1004, "");
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:12:0x0057, code lost:
                        r7 = r4.optJSONArray(m372("勅枫퉵ﾖ勗枫퉭ﾐ勁枆퉰ﾌ勇").intern());
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:13:0x0065, code lost:
                        if (r7 == null) goto L_0x00dd;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
                        if (r7.length() <= 0) goto L_0x00dd;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
                        if (r2 >= r7.length()) goto L_0x00dd;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
                        r3 = r7.optJSONObject(r2).getJSONObject(m372("勅枫퉵ﾊ勖枋퉭ﾋ勁枨퉬ﾋ勖").intern());
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:19:0x0085, code lost:
                        if (r3 == null) goto L_0x00d6;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
                        r2 = new java.util.HashMap();
                        r2.put(m372("勞枥퉻ﾖ募枯").intern(), r3.keys().next());
                        r2.put(m372("勚枼퉆ﾋ勜枡퉼ﾑ").intern(), r1);
                        r2.put(m372("勚枼퉆ﾋ勊枺퉼").intern(), r0);
                        r2.put(m372("勀枩퉼ﾑ勖").intern(), r2);
                        r6.f1138c.showIVPage(r2, r2, r3);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d5, code lost:
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d6, code lost:
                        r2 = r2 + 1;
                     */
                    @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void onSuccess(com.ali.auth.third.core.model.RpcResponse r7) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "劋"
                            java.lang.String r0 = m372(r0)
                            java.lang.String r0 = r0.intern()
                            T r7 = r7.returnValue
                            java.lang.String r7 = (java.lang.String) r7
                            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: all -> 0x00dd
                            r1.<init>(r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = "勃枸퉶ﾛ勆枩퉭ﾌ"
                            java.lang.String r7 = m372(r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = r7.intern()     // Catch: all -> 0x00dd
                            org.json.JSONArray r7 = r1.optJSONArray(r7)     // Catch: all -> 0x00dd
                            java.lang.String r2 = "勛枞퉶ﾔ勖枤"
                            java.lang.String r2 = m372(r2)     // Catch: all -> 0x00dd
                            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00dd
                            java.lang.String r1 = r1.optString(r2)     // Catch: all -> 0x00dd
                            if (r7 == 0) goto L_0x00dd
                            int r2 = r7.length()     // Catch: all -> 0x00dd
                            if (r2 <= 0) goto L_0x00dd
                            r2 = 0
                            r3 = 0
                        L_0x0039:
                            int r4 = r7.length()     // Catch: all -> 0x00dd
                            if (r3 >= r4) goto L_0x00dd
                            org.json.JSONObject r4 = r7.optJSONObject(r3)     // Catch: all -> 0x00dd
                            java.lang.String r5 = "勇枫퉾"
                            java.lang.String r5 = m372(r5)     // Catch: all -> 0x00dd
                            java.lang.String r5 = r5.intern()     // Catch: all -> 0x00dd
                            java.lang.String r5 = r4.optString(r5)     // Catch: all -> 0x00dd
                            boolean r5 = android.text.TextUtils.equals(r0, r5)     // Catch: all -> 0x00dd
                            if (r5 == 0) goto L_0x00d9
                            java.lang.String r7 = "勅枫퉵ﾖ勗枫퉭ﾐ勁枆퉰ﾌ勇"
                            java.lang.String r7 = m372(r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = r7.intern()     // Catch: all -> 0x00dd
                            org.json.JSONArray r7 = r4.optJSONArray(r7)     // Catch: all -> 0x00dd
                            if (r7 == 0) goto L_0x00dd
                            int r3 = r7.length()     // Catch: all -> 0x00dd
                            if (r3 <= 0) goto L_0x00dd
                        L_0x006d:
                            int r3 = r7.length()     // Catch: all -> 0x00dd
                            if (r2 >= r3) goto L_0x00dd
                            org.json.JSONObject r3 = r7.optJSONObject(r2)     // Catch: all -> 0x00dd
                            java.lang.String r4 = "勅枫퉵ﾊ勖枋퉭ﾋ勁枨퉬ﾋ勖"
                            java.lang.String r4 = m372(r4)     // Catch: all -> 0x00dd
                            java.lang.String r4 = r4.intern()     // Catch: all -> 0x00dd
                            org.json.JSONObject r3 = r3.getJSONObject(r4)     // Catch: all -> 0x00dd
                            if (r3 == 0) goto L_0x00d6
                            java.util.Iterator r7 = r3.keys()     // Catch: all -> 0x00dd
                            java.lang.Object r7 = r7.next()     // Catch: all -> 0x00dd
                            java.lang.String r7 = (java.lang.String) r7     // Catch: all -> 0x00dd
                            java.util.HashMap r2 = new java.util.HashMap     // Catch: all -> 0x00dd
                            r2.<init>()     // Catch: all -> 0x00dd
                            java.lang.String r3 = "勞枥퉻ﾖ募枯"
                            java.lang.String r3 = m372(r3)     // Catch: all -> 0x00dd
                            java.lang.String r3 = r3.intern()     // Catch: all -> 0x00dd
                            r2.put(r3, r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = "勚枼퉆ﾋ勜枡퉼ﾑ"
                            java.lang.String r7 = m372(r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = r7.intern()     // Catch: all -> 0x00dd
                            r2.put(r7, r1)     // Catch: all -> 0x00dd
                            java.lang.String r7 = "勚枼퉆ﾋ勊枺퉼"
                            java.lang.String r7 = m372(r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = r7.intern()     // Catch: all -> 0x00dd
                            r2.put(r7, r0)     // Catch: all -> 0x00dd
                            java.lang.String r7 = "勀枩퉼ﾑ勖"
                            java.lang.String r7 = m372(r7)     // Catch: all -> 0x00dd
                            java.lang.String r7 = r7.intern()     // Catch: all -> 0x00dd
                            java.lang.String r0 = r2     // Catch: all -> 0x00dd
                            r2.put(r7, r0)     // Catch: all -> 0x00dd
                            com.ali.auth.third.ui.NQRView r7 = com.ali.auth.third.ui.NQRView.this     // Catch: all -> 0x00dd
                            java.lang.String r0 = r2     // Catch: all -> 0x00dd
                            java.lang.String r1 = r3     // Catch: all -> 0x00dd
                            r7.showIVPage(r2, r0, r1)     // Catch: all -> 0x00dd
                            return
                        L_0x00d6:
                            int r2 = r2 + 1
                            goto L_0x006d
                        L_0x00d9:
                            int r3 = r3 + 1
                            goto L_0x0039
                        L_0x00dd:
                            com.ali.auth.third.ui.NQRView r7 = com.ali.auth.third.ui.NQRView.this
                            int r0 = com.ali.auth.third.ui.R.string.auth_sdk_message_10010_message
                            com.ali.auth.third.ui.NQRView.access$400(r7, r0)
                            com.ali.auth.third.ui.NQRView r7 = com.ali.auth.third.ui.NQRView.this
                            com.ali.auth.third.core.callback.LoginCallback r7 = com.ali.auth.third.ui.NQRView.access$600(r7)
                            r0 = 1001(0x3e9, float:1.403E-42)
                            java.lang.String r1 = ""
                            r7.onFailure(r0, r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.ui.NQRView.AnonymousClass8.onSuccess(com.ali.auth.third.core.model.RpcResponse):void");
                    }

                    @Override // com.ali.auth.third.core.model.RpcRequestCallbackWithCode
                    public void onSystemError(String str2, RpcResponse rpcResponse) {
                        NQRView.this.a(R.string.auth_sdk_message_10010_message);
                        NQRView.this.f1116i.onFailure(g.REPORT_ILLEGAL_ID, "");
                    }
                });
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, String str2, final NQrCodeLoginCallback nQrCodeLoginCallback) {
        new LoginByQrCodeTask(new com.ali.auth.third.ui.context.a() { // from class: com.ali.auth.third.ui.NQRView.6
            /* renamed from: ًٌٌٌٌٍٍٍٍَُّّٖٖٜٜٖٖٖٓٔٗٙٗٗٔٛٚٗٝٗٛٙٗٙٝٛٚٓ  reason: not valid java name and contains not printable characters */
            private static String m368(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19272));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 49050));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 12073));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍَََُُِّّّٕٖٟٟٟٟٟٕٖٙٛٗٓٔٞٗٚٙٚٔٓٙٓٝٗ  reason: not valid java name and contains not printable characters */
            private static int m369(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1697106418;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ali.auth.third.ui.context.a
            public Activity a() {
                return null;
            }

            @Override // com.ali.auth.third.ui.context.a
            public void a(int i2, String str3) {
                if (i2 == 13060) {
                    NQRView.this.a();
                    NQRView.this.a(str3);
                    return;
                }
                nQrCodeLoginCallback.onFailure(i2, str3);
            }

            @Override // com.ali.auth.third.ui.context.a
            public void a(String str3) {
                String intern = m368("䬫뿵⽍ﾚ").intern();
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    if (System.currentTimeMillis() - NQRView.f1108a > 900000) {
                        NQRView.this.a();
                        nQrCodeLoginCallback.onQrImageStatusChanged(str, KernelMessageConstants.QRCODE_CLIENT_EXPIRED);
                    } else {
                        nQrCodeLoginCallback.onQrImageStatusChanged(str, jSONObject.getInt(intern));
                        if (jSONObject.getInt(intern) == 6) {
                            NQRView.this.a();
                        }
                    }
                } catch (JSONException e2) {
                    Log.e(m368("䬆뿋⽻ﾩ䬡뿿⽞").intern(), m368("䬫뿲⽌ﾜ䬣뾺⽘ﾍ䬫뿵⽍ﾚ䭨뿩⽝ﾞ䬼뿯⽚\uffdf䬭뿨⽛ﾐ䬺뾺").intern(), e2);
                }
            }

            @Override // com.ali.auth.third.ui.context.a
            public void b(String str3) {
                nQrCodeLoginCallback.onFailure(1, str3);
            }
        }, true).execute(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f1118k.setVisibility(0);
        this.f1117j.setVisibility(8);
        this.f1117j.removeAllViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.ui.NQRView.10
            /* renamed from: ًٌٍََُِِِْْْْْٕٟٟٜٕٕٟٟٜٖٝٙٚٗٗٛٞٛ٘ٙٝٔٙٚٓ٘  reason: not valid java name and contains not printable characters */
            private static int m354(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 912966324;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٌٌٍٍَََُُِِّّٕٕٖٜٞٓٛٝٚٔ٘ٝٚٞٙٛٝٛٚٓٞٞ  reason: not valid java name and contains not printable characters */
            private static String m355(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 23853));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 54188));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13869));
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
                NQRView.this.b();
                NQRView.this.f1109b.setVisibility(0);
                NQRView.this.f1110c.setVisibility(8);
                NQRView.this.f1112e.setVisibility(8);
                NQRView.this.f1111d.setVisibility(8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.ui.NQRView.2
            /* renamed from: ًًٌٌٍٍٍٍٍَََُُّْْٖٖٔٝ٘ٙٚٝٚٞٔٛ٘ٔٔٛٔٚٙٞٗٚٙ  reason: not valid java name and contains not printable characters */
            private static String m358(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 1356));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 36680));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 1323));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍََََُّّّّْٕٜٜٜٙٛ٘ٔ٘ٗٝٓٝٔٓٔٙٚٓٔٚٚٙٝ  reason: not valid java name and contains not printable characters */
            private static int m359(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1323652290);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                NQRView.this.f1109b.setVisibility(8);
                NQRView.this.f1110c.setVisibility(8);
                NQRView.this.f1111d.setVisibility(8);
                NQRView.this.f1112e.setVisibility(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.ui.NQRView.3
            /* renamed from: ًًٌٌٌٌٍٍٍَُِّّّْْْْْٟٟٖٟٖٟٓٙٝٓٝٚٚٓٞ٘ٓٝٝٛ  reason: not valid java name and contains not printable characters */
            private static String m360(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24523));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 60094));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 47815));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٍٍٍََُُِِِّْْٕٜٖٖٟٟٖٟٜٜٗٔٔٚٞٙٗٝٗٛٞٔٛ٘ٙٗٞ  reason: not valid java name and contains not printable characters */
            private static int m361(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1445821817;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                NQRView.this.b();
                NQRView.this.f1109b.setVisibility(8);
                NQRView.this.f1110c.setVisibility(8);
                NQRView.this.f1112e.setVisibility(8);
                NQRView.this.f1111d.setVisibility(0);
            }
        });
    }

    /* renamed from: ًٌٌٌٌٍٍٍَََََُُِْٕٖٜٖٜٖٜٜٙٓٔٗٗٙٗٝٓٞٓٛٙٔ٘  reason: not valid java name and contains not printable characters */
    private static String m350(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8173));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12282));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36105));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍََُُُِِّّّْْٜٟٟٖٕٙٛ٘ٓٗٗٝٝٓٙ٘ٔٙٔٙ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m351(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1214155832);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected int getLayoutId() {
        return R.layout.ali_auth_nqrview;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        if (this.f1113f != null) {
            this.f1113f = null;
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f1118k = (LinearLayout) findViewById(R.id.ali_auth_nqrview);
        this.f1113f = (ImageView) findViewById(R.id.ali_auth_nqrview_qr_image);
        this.f1115h = (Button) findViewById(R.id.ali_auth_nqrview_error_refresh);
        this.f1109b = (LinearLayout) findViewById(R.id.ali_auth_nqrview_lay_qr);
        this.f1110c = (LinearLayout) findViewById(R.id.ali_auth_nqrview_lay_errortips);
        this.f1112e = (LinearLayout) findViewById(R.id.ali_auth_nqrview_lay_scanedtips);
        this.f1111d = (LinearLayout) findViewById(R.id.ali_auth_nqrview_lay_successedtips);
        this.f1114g = (TextView) findViewById(R.id.ali_auth_nqrview_error_main);
        this.f1115h.setOnClickListener(new View.OnClickListener() { // from class: com.ali.auth.third.ui.NQRView.7
            /* renamed from: ًًًٌٌٌٍٍََََُُُِّّٜٟٟٕٜٜٙٝٞٛٚٔٚٗٔ٘٘ٗٞٙٞٚ  reason: not valid java name and contains not printable characters */
            private static int m370(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1137322095);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍٍََُُِّّٜٜٖٕٜٟٖٟٞٙ٘ٝٔٚٞٚٔٞٛٙٛٛٛٛٗٗ  reason: not valid java name and contains not printable characters */
            private static String m371(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29231));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 38727));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 44087));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NQRView.this.f1110c.setVisibility(8);
                NQRView nQRView = NQRView.this;
                nQRView.a(nQRView.getWidth(), NQRView.this.getHeight(), NQRView.this.m);
            }
        });
        this.f1117j = (RelativeLayout) findViewById(R.id.ali_auth_verify_rl);
    }

    public void setNQrCodeLoginCallback(NQrCodeLoginCallback nQrCodeLoginCallback) {
        if (nQrCodeLoginCallback != null) {
            this.m = nQrCodeLoginCallback;
        }
    }

    public void showIVPage(Map map, final String str, final String str2) {
        this.f1118k.setVisibility(8);
        this.f1117j.setVisibility(0);
        SMSVerificationView sMSVerificationView = a.C0054a.f1157b;
        if (sMSVerificationView == null) {
            sMSVerificationView = new SMSVerificationView(getContext());
        }
        this.f1117j.addView(sMSVerificationView, new FrameLayout.LayoutParams(-1, -1));
        invalidate();
        sMSVerificationView.init(map);
        sMSVerificationView.setResultCallback(new ResultCallback<String>() { // from class: com.ali.auth.third.ui.NQRView.9
            /* renamed from: ًًًٍٍََُِِِّّْْٕٟٟٖٖٜٜٜٜٙٔٝٓٗٞٙٚٝٙٓٞٙٔٞٓ  reason: not valid java name and contains not printable characters */
            private static int m376(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1107413732);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًَُُُُِِِِّْٟٜٟٜٕٕٖٖٚٔ٘ٓٝٝٚٞٓٝٔٞٛٝٛٙٗ٘  reason: not valid java name and contains not printable characters */
            private static String m377(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 48920));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 64040));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51711));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: a */
            public void onSuccess(String str3) {
                LoginByIVTokenTask loginByIVTokenTask = new LoginByIVTokenTask(null, new LoginCallback() { // from class: com.ali.auth.third.ui.NQRView.9.1
                    /* renamed from: ًًًٌٌٌٌٍََََُُُِّْْٕٕٖٟٖٚٓٙٙٓٔٝٞٓ٘ٝٚٚٚٔٝ  reason: not valid java name and contains not printable characters */
                    private static String m378(String str4) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str4.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 6219));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 19017));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 31694));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًًٌٌٌٍَُُِِِِّٖٕٖٕٟٕٕٖٛٙ٘ٙٛٙٓٛٔٗٓٚٞ٘ٚٝ٘ٚ  reason: not valid java name and contains not printable characters */
                    private static int m379(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 312017854;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.ali.auth.third.core.callback.FailureCallback
                    public void onFailure(int i2, String str4) {
                        NQRView.this.a(R.string.auth_sdk_message_10010_message);
                        NQRView.this.f1116i.onFailure(g.REPORT_ABUSE_ID, "");
                    }

                    @Override // com.ali.auth.third.core.callback.LoginCallback
                    public void onSuccess(Session session) {
                        NQRView.this.e();
                        NQRView.this.f1116i.onSuccess(session);
                    }
                });
                Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
                loginByIVTokenTask.executeOnExecutor(executor, str2, str, m377("뽰爫즉ﾞ뽶爫즠ﾖ뽮勺즋ﾐ뽳祉즑ￂ").intern() + str3);
            }

            @Override // com.ali.auth.third.core.callback.FailureCallback
            public void onFailure(int i2, String str3) {
                NQRView.this.a(R.string.auth_sdk_message_10010_message);
                NQRView.this.f1116i.onFailure(i2, str3);
            }
        });
    }

    public void showQR(LoginCallback loginCallback) {
        this.f1116i = loginCallback;
        a(getWidth(), getHeight(), this.m);
    }

    public void showQR(Map<String, String> map, LoginCallback loginCallback) {
        this.f1116i = loginCallback;
        a(Integer.parseInt(map.get(m350("ᾚ⾓赭ﾋᾅ").intern())), Integer.parseInt(map.get(m350("ᾅ⾟赠ﾘᾅ⾎").intern())), this.m);
    }
}
