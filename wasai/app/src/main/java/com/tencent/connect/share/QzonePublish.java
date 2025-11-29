package com.tencent.connect.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.p408a.C3976a;
import com.tencent.open.TDialog;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4204d;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4244k;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class QzonePublish extends BaseApi {
    public static final String HULIAN_CALL_BACK = "hulian_call_back";
    public static final String HULIAN_EXTRA_SCENE = "hulian_extra_scene";
    public static final String PUBLISH_TO_QZONE_APP_NAME = "appName";
    public static final String PUBLISH_TO_QZONE_EXTMAP = "extMap";
    public static final String PUBLISH_TO_QZONE_IMAGE_URL = "imageUrl";
    public static final String PUBLISH_TO_QZONE_KEY_TYPE = "req_type";
    public static final String PUBLISH_TO_QZONE_SUMMARY = "summary";
    public static final int PUBLISH_TO_QZONE_TYPE_PUBLISHMOOD = 3;
    public static final int PUBLISH_TO_QZONE_TYPE_PUBLISHVIDEO = 4;
    public static final String PUBLISH_TO_QZONE_VIDEO_DURATION = "videoDuration";
    public static final String PUBLISH_TO_QZONE_VIDEO_PATH = "videoPath";
    public static final String PUBLISH_TO_QZONE_VIDEO_SIZE = "videoSize";

    public QzonePublish(Context context, QQToken qQToken) {
        super(qQToken);
    }

    public void publishToQzone(final Activity activity, final Bundle bundle, final IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.QzonePublish", "publishToQzone() -- start");
        if (bundle == null) {
            iUiListener.onError(new UiError(-6, Constants.MSG_PARAM_NULL_ERROR, null));
            C4195f.m5588e("openSDK_LOG.QzonePublish", "-->publishToQzone, params is null");
            C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, Constants.MSG_PARAM_NULL_ERROR);
        } else if (!C4244k.m5444e(activity)) {
            iUiListener.onError(new UiError(-15, Constants.MSG_PARAM_VERSION_TOO_LOW, null));
            C4195f.m5588e("openSDK_LOG.QzonePublish", "-->publishToQzone, this is not support below qq 5.9.5");
            C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "publicToQzone, this is not support below qq 5.9.5");
            new TDialog(activity, "", m5717a(""), null, this.f18733b).show();
        } else {
            String a = C4244k.m5465a(activity);
            int i = 0;
            if (a == null) {
                a = bundle.getString("appName");
            } else if (a.length() > 20) {
                a = a.substring(0, 20) + "...";
            }
            if (!TextUtils.isEmpty(a)) {
                bundle.putString("appName", a);
            }
            int i2 = bundle.getInt("req_type");
            if (i2 == 3) {
                ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
                if (stringArrayList != null && stringArrayList.size() > 0) {
                    while (i < stringArrayList.size()) {
                        if (!C4244k.m5436h(stringArrayList.get(i))) {
                            stringArrayList.remove(i);
                            i--;
                        }
                        i++;
                    }
                    bundle.putStringArrayList("imageUrl", stringArrayList);
                }
                m5706b(activity, bundle, iUiListener);
                C4195f.m5591c("openSDK_LOG.QzonePublish", "publishToQzone() --end");
            } else if (i2 == 4) {
                final String string = bundle.getString(PUBLISH_TO_QZONE_VIDEO_PATH);
                if (!C4244k.m5436h(string)) {
                    C4195f.m5588e("openSDK_LOG.QzonePublish", "publishToQzone() video url invalid");
                    iUiListener.onError(new UiError(-5, Constants.MSG_PUBLISH_VIDEO_ERROR, null));
                    return;
                }
                MediaPlayer mediaPlayer = new MediaPlayer();
                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tencent.connect.share.QzonePublish.1
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public void onPrepared(MediaPlayer mediaPlayer2) {
                        long length = new File(string).length();
                        int duration = mediaPlayer2.getDuration();
                        bundle.putString(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH, string);
                        bundle.putInt(QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, duration);
                        bundle.putLong(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, length);
                        QzonePublish.this.m5706b(activity, bundle, iUiListener);
                        C4195f.m5591c("openSDK_LOG.QzonePublish", "publishToQzone() --end");
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tencent.connect.share.QzonePublish.2
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public boolean onError(MediaPlayer mediaPlayer2, int i3, int i4) {
                        C4195f.m5588e("openSDK_LOG.QzonePublish", "publishToQzone() mediaplayer onError()");
                        iUiListener.onError(new UiError(-5, Constants.MSG_PUBLISH_VIDEO_ERROR, null));
                        return false;
                    }
                });
                try {
                    mediaPlayer.setDataSource(string);
                    mediaPlayer.prepareAsync();
                } catch (Exception unused) {
                    C4195f.m5588e("openSDK_LOG.QzonePublish", "publishToQzone() exception(s) occurred when preparing mediaplayer");
                    iUiListener.onError(new UiError(-5, Constants.MSG_PUBLISH_VIDEO_ERROR, null));
                }
            } else {
                iUiListener.onError(new UiError(-5, Constants.MSG_SHARE_TYPE_ERROR, null));
                C4195f.m5588e("openSDK_LOG.QzonePublish", "publishToQzone() error--end请选择支持的分享类型");
                C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "publishToQzone() 请选择支持的分享类型");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5706b(Activity activity, Bundle bundle, IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.QzonePublish", "doPublishToQzone() --start");
        StringBuffer stringBuffer = new StringBuffer("mqqapi://qzone/publish?src_type=app&version=1&file_type=news");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("imageUrl");
        String string = bundle.getString("summary");
        int i = bundle.getInt("req_type", 3);
        String string2 = bundle.getString("appName");
        String string3 = bundle.getString(PUBLISH_TO_QZONE_VIDEO_PATH);
        int i2 = bundle.getInt(PUBLISH_TO_QZONE_VIDEO_DURATION);
        long j = bundle.getLong(PUBLISH_TO_QZONE_VIDEO_SIZE);
        String str = "";
        try {
            Bundle bundle2 = bundle.getBundle("extMap");
            if (bundle2 != null) {
                Set<String> keySet = bundle2.keySet();
                JSONObject jSONObject = new JSONObject();
                for (String str2 : keySet) {
                    if (!TextUtils.isEmpty(bundle2.getString(str2))) {
                        jSONObject.put(str2, bundle2.getString(str2));
                    }
                }
                if (jSONObject.length() > 0) {
                    str = jSONObject.toString();
                }
            }
        } catch (Exception e) {
            C4195f.m5593b("openSDK_LOG.QzonePublish", "publishToQzone()  --error parse extmap", e);
        }
        String appId = this.f18733b.getAppId();
        String openId = this.f18733b.getOpenId();
        C4195f.m5597a("openSDK_LOG.QzonePublish", "openId:" + openId);
        String str3 = "";
        if (3 == i && stringArrayList != null) {
            str3 = "7";
            StringBuffer stringBuffer2 = new StringBuffer();
            int size = stringArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                stringBuffer2.append(URLEncoder.encode(stringArrayList.get(i3)));
                if (i3 != size - 1) {
                    stringBuffer2.append(";");
                }
                i3++;
                stringArrayList = stringArrayList;
            }
            stringBuffer.append("&image_url=" + Base64.encodeToString(C4244k.m5435i(stringBuffer2.toString()), 2));
        }
        if (4 == i) {
            str3 = Constants.VIA_SHARE_TYPE_PUBLISHVIDEO;
            stringBuffer.append("&videoPath=" + Base64.encodeToString(C4244k.m5435i(string3), 2));
            stringBuffer.append("&videoDuration=" + Base64.encodeToString(C4244k.m5435i(String.valueOf(i2)), 2));
            stringBuffer.append("&videoSize=" + Base64.encodeToString(C4244k.m5435i(String.valueOf(j)), 2));
        }
        if (!TextUtils.isEmpty(string)) {
            stringBuffer.append("&description=" + Base64.encodeToString(C4244k.m5435i(string), 2));
        }
        if (!TextUtils.isEmpty(appId)) {
            stringBuffer.append("&share_id=" + appId);
        }
        if (!TextUtils.isEmpty(string2)) {
            stringBuffer.append("&app_name=" + Base64.encodeToString(C4244k.m5435i(string2), 2));
        }
        if (!C4244k.m5442e(openId)) {
            stringBuffer.append("&open_id=" + Base64.encodeToString(C4244k.m5435i(openId), 2));
        }
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append("&share_qzone_ext_str=" + Base64.encodeToString(C4244k.m5435i(str), 2));
        }
        stringBuffer.append("&req_type=" + Base64.encodeToString(C4244k.m5435i(String.valueOf(i)), 2));
        C4195f.m5597a("openSDK_LOG.QzonePublish", "doPublishToQzone, url: " + stringBuffer.toString());
        C3976a.m5805a(C4234e.m5503a(), this.f18733b, "requireApi", "shareToNativeQQ");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(stringBuffer.toString()));
        intent.putExtra("pkg_name", activity.getPackageName());
        if (m5719a(intent)) {
            m5723a(activity, Constants.REQUEST_QZONE_SHARE, intent, false);
            C4204d.m5562a().m5561a(0, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "hasActivityForIntent success");
            C4204d.m5562a().m5558a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_SHARE_TO_QZONE, Constants.VIA_REPORT_TYPE_SHARE_TO_QZONE, "3", "1", str3, "0", "1", "0");
        } else {
            C4195f.m5588e("openSDK_LOG.QzonePublish", "doPublishToQzone() target activity not found");
            C4204d.m5562a().m5561a(1, "SHARE_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), String.valueOf(4), Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "hasActivityForIntent fail");
            C4204d.m5562a().m5558a(this.f18733b.getOpenId(), this.f18733b.getAppId(), Constants.VIA_SHARE_TO_QZONE, Constants.VIA_REPORT_TYPE_SHARE_TO_QZONE, "3", "1", str3, "0", "1", "0");
        }
        C4195f.m5591c("openSDK_LOG", "doPublishToQzone() --end");
    }
}
