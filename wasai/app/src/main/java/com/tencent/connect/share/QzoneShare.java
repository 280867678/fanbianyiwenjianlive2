package com.tencent.connect.share;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.open.TDialog;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4204d;
import com.tencent.open.utils.AbstractC4232c;
import com.tencent.open.utils.C4238h;
import com.tencent.open.utils.C4244k;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.util.ArrayList;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class QzoneShare extends BaseApi {
    public static final String SHARE_TO_QQ_APP_NAME = "appName";
    public static final String SHARE_TO_QQ_AUDIO_URL = "audio_url";
    public static final String SHARE_TO_QQ_EXT_INT = "cflag";
    public static final String SHARE_TO_QQ_EXT_STR = "share_qq_ext_str";
    public static final String SHARE_TO_QQ_IMAGE_LOCAL_URL = "imageLocalUrl";
    public static final String SHARE_TO_QQ_IMAGE_URL = "imageUrl";
    public static final String SHARE_TO_QQ_SITE = "site";
    public static final String SHARE_TO_QQ_SUMMARY = "summary";
    public static final String SHARE_TO_QQ_TARGET_URL = "targetUrl";
    public static final String SHARE_TO_QQ_TITLE = "title";
    public static final String SHARE_TO_QZONE_EXTMAP = "extMap";
    public static final String SHARE_TO_QZONE_KEY_TYPE = "req_type";
    public static final int SHARE_TO_QZONE_TYPE_APP = 6;
    public static final int SHARE_TO_QZONE_TYPE_IMAGE = 5;
    public static final int SHARE_TO_QZONE_TYPE_IMAGE_TEXT = 1;
    public static final int SHARE_TO_QZONE_TYPE_NO_TYPE = 0;
    public String mViaShareQzoneType = "";

    /* renamed from: c */
    private boolean f18761c = true;

    /* renamed from: d */
    private boolean f18762d = false;

    /* renamed from: e */
    private boolean f18763e = false;

    /* renamed from: f */
    private boolean f18764f = false;

    @Override // com.tencent.connect.common.BaseApi
    public void releaseResource() {
    }

    public QzoneShare(Context context, QQToken qQToken) {
        super(qQToken);
    }

    public void shareToQzone(final Activity activity, final Bundle bundle, final IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.QzoneShare", "shareToQzone() -- start");
        if (bundle == null) {
            iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_NULL_ERROR, null));
            C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() params is null");
            C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_NULL_ERROR);
            return;
        }
        String string = bundle.getString("title");
        String string2 = bundle.getString("summary");
        String string3 = bundle.getString("targetUrl");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String a = C4244k.m5465a(activity);
        if (a == null) {
            a = bundle.getString("appName");
        } else if (a.length() > 20) {
            a = a.substring(0, 20) + "...";
        }
        int i = bundle.getInt("req_type");
        if (i != 1) {
            switch (i) {
                case 5:
                    this.mViaShareQzoneType = "2";
                    break;
                case 6:
                    this.mViaShareQzoneType = "4";
                    break;
                default:
                    this.mViaShareQzoneType = "1";
                    break;
            }
        } else {
            this.mViaShareQzoneType = "1";
        }
        if (i != 1) {
            switch (i) {
                case 5:
                    iUiListener.onError(new UiError(-5, Constants.MSG_SHARE_TYPE_ERROR, null));
                    C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() error--end请选择支持的分享类型");
                    C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() 请选择支持的分享类型");
                    return;
                case 6:
                    if (!C4244k.m5438g(activity, "5.0.0")) {
                        string3 = String.format("http://fusion.qq.com/cgi-bin/qzapps/unified_jump?appid=%1$s&from=%2$s&isOpenAppID=1", this.f18733b.getAppId(), "mqq");
                        bundle.putString("targetUrl", string3);
                        break;
                    } else {
                        iUiListener.onError(new UiError(-15, Constants.MSG_PARAM_APPSHARE_TOO_LOW, null));
                        C4195f.m5588e("openSDK_LOG.QzoneShare", "-->shareToQzone, app share is not support below qq5.0.");
                        C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone, app share is not support below qq5.0.");
                        return;
                    }
                default:
                    if (!C4244k.m5442e(string) || !C4244k.m5442e(string2)) {
                        this.f18761c = true;
                    } else if (stringArrayList == null || stringArrayList.size() == 0) {
                        string = "来自" + a + "的分享";
                        this.f18761c = true;
                    } else {
                        this.f18761c = false;
                    }
                    this.f18762d = false;
                    this.f18763e = true;
                    this.f18764f = false;
                    break;
            }
        } else {
            this.f18761c = true;
            this.f18762d = false;
            this.f18763e = true;
            this.f18764f = false;
        }
        if (C4244k.m5454b() || !C4244k.m5438g(activity, "4.5.0")) {
            if (this.f18761c) {
                if (TextUtils.isEmpty(string3)) {
                    iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_TARGETURL_NULL_ERROR, null));
                    C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() targetUrl null error--end");
                    C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_TARGETURL_NULL_ERROR);
                    return;
                } else if (!C4244k.m5437g(string3)) {
                    iUiListener.onError(new UiError(-5, Constants.MSG_PARAM_TARGETURL_ERROR, null));
                    C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() targetUrl error--end");
                    C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_TARGETURL_ERROR);
                    return;
                }
            }
            if (this.f18762d) {
                bundle.putString("title", "");
                bundle.putString("summary", "");
            } else if (!this.f18763e || !C4244k.m5442e(string)) {
                if (!C4244k.m5442e(string) && string.length() > 200) {
                    bundle.putString("title", C4244k.m5460a(string, 200, (String) null, (String) null));
                }
                if (!C4244k.m5442e(string2) && string2.length() > 600) {
                    bundle.putString("summary", C4244k.m5460a(string2, 600, (String) null, (String) null));
                }
            } else {
                iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_TITLE_NULL_ERROR, null));
                C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() title is null--end");
                C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() title is null");
                return;
            }
            if (!TextUtils.isEmpty(a)) {
                bundle.putString("appName", a);
            }
            if (stringArrayList != null && (stringArrayList == null || stringArrayList.size() != 0)) {
                int i2 = 0;
                while (i2 < stringArrayList.size()) {
                    String str = stringArrayList.get(i2);
                    if (!C4244k.m5437g(str) && !C4244k.m5436h(str)) {
                        stringArrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                if (stringArrayList.size() == 0) {
                    iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_FORMAT_ERROR, null));
                    C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() MSG_PARAM_IMAGE_URL_FORMAT_ERROR--end");
                    C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() 非法的图片地址!");
                    return;
                }
                bundle.putStringArrayList("imageUrl", stringArrayList);
            } else if (this.f18764f) {
                iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_ERROR, null));
                C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() imageUrl is null -- end");
                C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone() imageUrl is null");
                return;
            }
            if (!C4244k.m5438g(activity, "4.6.0")) {
                C4195f.m5591c("openSDK_LOG.QzoneShare", "shareToQzone() qqver greater than 4.6.0");
                C4007a.m5702a(activity, stringArrayList, new AbstractC4232c() { // from class: com.tencent.connect.share.QzoneShare.1
                    @Override // com.tencent.open.utils.AbstractC4232c
                    /* renamed from: a */
                    public void mo5507a(int i3, String str2) {
                        iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_FORMAT_ERROR, null));
                    }

                    @Override // com.tencent.open.utils.AbstractC4232c
                    /* renamed from: a */
                    public void mo5506a(int i3, ArrayList<String> arrayList) {
                        if (i3 == 0) {
                            bundle.putStringArrayList("imageUrl", arrayList);
                        }
                        QzoneShare.this.m5704b(activity, bundle, iUiListener);
                    }
                });
            } else if (C4238h.m5474c(activity, "4.2.0") < 0 || C4238h.m5474c(activity, "4.6.0") >= 0) {
                C4195f.m5589d("openSDK_LOG.QzoneShare", "shareToQzone() qqver below 4.2.0, will show download dialog");
                new TDialog(activity, "", m5717a(""), null, this.f18733b).show();
            } else {
                C4195f.m5589d("openSDK_LOG.QzoneShare", "shareToQzone() qqver between 4.2.0 and 4.6.0, will use qqshare");
                QQShare qQShare = new QQShare(activity, this.f18733b);
                if (stringArrayList != null && stringArrayList.size() > 0) {
                    String str2 = stringArrayList.get(0);
                    if (i != 5 || C4244k.m5436h(str2)) {
                        bundle.putString("imageLocalUrl", str2);
                    } else {
                        iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_IMAGE_URL_MUST_BE_LOCAL, null));
                        C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone()手Q版本过低，纯图分享不支持网路图片");
                        C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "shareToQzone()手Q版本过低，纯图分享不支持网路图片");
                        return;
                    }
                }
                if (!C4244k.m5438g(activity, "4.5.0")) {
                    bundle.putInt("cflag", 1);
                }
                qQShare.shareToQQ(activity, bundle, iUiListener);
            }
            C4195f.m5591c("openSDK_LOG.QzoneShare", "shareToQzone() --end");
            return;
        }
        iUiListener.onError(new UiError(-6, Constants.MSG_SHARE_NOSD_ERROR, null));
        C4195f.m5588e("openSDK_LOG.QzoneShare", "shareToQzone() sdcard is null--end");
        C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_SHARE_NOSD_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x036e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5704b(android.app.Activity r25, android.os.Bundle r26, com.tencent.tauth.IUiListener r27) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.connect.share.QzoneShare.m5704b(android.app.Activity, android.os.Bundle, com.tencent.tauth.IUiListener):void");
    }
}
