package com.ali.auth.third.ui.context;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ali.auth.third.core.context.KernelContext;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d  reason: collision with root package name */
    public WebView f1159d;

    /* renamed from: e  reason: collision with root package name */
    public int f1160e;

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        WebView webView = this.f1159d;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(String str) {
        return str.replace(m424("쨀").intern(), m424("쨀는").intern());
    }

    /* renamed from: ًًًًٌٌٍٍٍٍَُُِِِْْٕٖٜٕٟٜٟ٘ٔٓٛٓٗٞٚٔٝٙ٘ٛٚٛ  reason: not valid java name and contains not printable characters */
    private static String m424(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51804));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45768));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6338));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍٍٍُُُِِِّّْْْٟٕٖٜٕٖٟٕٔ٘ٓ٘ٝٝٞٔ٘ٙٗٔٞٛ  reason: not valid java name and contains not printable characters */
    private static int m425(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1156884432);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Activity a() {
        return (Activity) this.f1159d.getContext();
    }

    public void a(int i2, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m424("쨿늧ᢦﾚ").intern(), i2);
            jSONObject.put(m424("쨱늭ᢱﾌ쨽늯ᢧ").intern(), str);
            b(jSONObject.toString());
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void a(final String str) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.ui.context.a.1
            /* renamed from: ًٌٌٍٍَََُِّّّْٕٟٜٜٕٖٖٜٖٝٛٓٛٛٝٚٙٞٓٞٔٔ٘ٛٚٞ  reason: not valid java name and contains not printable characters */
            private static int m426(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1643043151;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٍٍََََُُُُِّْْْْٜٕٕٕٖٗٓٔٗٓٚ٘ٗٓ٘ٚٓٓٚٝٙٚٗ  reason: not valid java name and contains not printable characters */
            private static String m427(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 20472));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 32928));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 34192));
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
                a.this.d(TextUtils.isEmpty(str) ? String.format(m427("侒胁藦ﾞ例胃藢ﾖ侈胔薪ﾈ侑胎藴ﾐ侏肎藘ﾞ侎胁藾ﾞ侺胒藹ﾛ侟胅薾ﾐ侖胳藥ﾜ供胅藣ﾌ俐肅藣ￖ促").intern(), Integer.valueOf(a.this.f1160e)) : String.format(m427("侒胁藦ﾞ例胃藢ﾖ侈胔薪ﾈ侑胎藴ﾐ侏肎藘ﾞ侎胁藾ﾞ侺胒藹ﾛ侟胅薾ﾐ侖胳藥ﾜ供胅藣ﾌ俐肅藣ￓ俟肅藣\uffd8俑肛").intern(), Integer.valueOf(a.this.f1160e), a.e(str)));
            }
        });
    }

    public void b(final String str) {
        KernelContext.executorService.postUITask(new Runnable() { // from class: com.ali.auth.third.ui.context.a.2
            /* renamed from: ٌٍٍَََُُُّْْْْٟٕٕٟٕٖٕٖٟٙٓ٘ٔٛٓٓٛٞٞ٘ٓٞٝٙٔٚ  reason: not valid java name and contains not printable characters */
            private static String m428(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 41538));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 12540));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 56824));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍَِّْْْٕٖٜٜٕٟٜٔٗٔٝ٘ٞ٘ٛٛٞٓٚ٘ٛٝٛٚٔ٘ٓٙ  reason: not valid java name and contains not printable characters */
            private static int m429(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1998247872);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(TextUtils.isEmpty(str) ? String.format(m428("ꈨゝ\udd8eﾞꈱゟ\udd8aﾖꈲよ\uddc2ﾈꈫを\udd9cﾐꈵヒ\uddb0ﾞꈴゝ\udd96ﾞꈀゎ\udd91ﾛꈥ゙\uddd6ﾐꈬズ\udd99ﾖꈮら\udd8aﾚꉪベ\udd8bￓꉥホ\uddd1ￄ").intern(), Integer.valueOf(a.this.f1160e)) : String.format(m428("ꈨゝ\udd8eﾞꈱゟ\udd8aﾖꈲよ\uddc2ﾈꈫを\udd9cﾐꈵヒ\uddb0ﾞꈴゝ\udd96ﾞꈀゎ\udd91ﾛꈥ゙\uddd6ﾐꈬズ\udd99ﾖꈮら\udd8aﾚꉪベ\udd8bￓꉥベ\udd8b\uffd8ꉫデ").intern(), Integer.valueOf(a.this.f1160e), a.e(str)));
            }
        });
    }
}
