package com.niming.weipa.utils;

import android.app.Activity;
import android.os.Bundle;
import com.blankj.utilcode.util.Utils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.p268a.AbstractC4806a;

/* renamed from: com.niming.weipa.utils.o */
/* loaded from: classes2.dex */
public class FireBaseUtil {

    /* renamed from: a */
    public static final String f29162a = "click_event";

    /* renamed from: b */
    public static final String f29163b = "action_event";

    /* renamed from: c */
    public static final String f29164c = "video_event";

    /* renamed from: d */
    public static final String f29165d = "视频播放时长";

    /* renamed from: e */
    private static final FireBaseUtil f29166e = new FireBaseUtil();

    /* renamed from: f */
    private FirebaseAnalytics f29167f;

    private FireBaseUtil() {
        m6402b();
    }

    /* renamed from: a */
    public static FireBaseUtil m6407a() {
        FireBaseUtil oVar = f29166e;
        return oVar == null ? new FireBaseUtil() : oVar;
    }

    /* renamed from: b */
    private void m6402b() {
        this.f29167f = FirebaseAnalytics.getInstance(Utils.m27424a());
        this.f29167f.m14298a(true);
    }

    /* renamed from: a */
    public void m6406a(Activity activity, String str) {
        this.f29167f.setCurrentScreen(activity, str, null);
    }

    /* renamed from: a */
    public void m6404a(String str) {
        Bundle c = m6400c();
        c.putString(f29162a, str);
        m6403a(f29162a, c);
    }

    /* renamed from: b */
    public void m6401b(String str) {
        Bundle c = m6400c();
        c.putString(f29163b, str);
        m6403a(f29163b, c);
    }

    /* renamed from: a */
    public void m6405a(VideoPlayTimeModel videoPlayTimeModel) {
        if (videoPlayTimeModel != null) {
            L.m6387a("reportPlayVideoTime", "time = " + videoPlayTimeModel.getTime());
            L.m6387a("reportPlayVideoTime", "videoId = " + videoPlayTimeModel.getVideoId());
            Bundle c = m6400c();
            c.putString(f29164c, f29165d);
            c.putString("time", videoPlayTimeModel.getTime());
            c.putInt("videoId", videoPlayTimeModel.getVideoId());
            m6403a(f29164c, c);
        }
    }

    /* renamed from: a */
    public void m6403a(String str, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f29167f.m14300a(str, bundle);
    }

    /* renamed from: c */
    public void m6399c(String str) {
        m6403a(str, (Bundle) null);
    }

    /* renamed from: c */
    private Bundle m6400c() {
        Bundle bundle = new Bundle();
        if (((UserInfo2) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26849e, (Class<Object>) UserInfo2.class)) == null) {
            return bundle;
        }
        bundle.putBoolean("isVIP", CommonExt.m6452b().getIs_vip());
        bundle.putString("user_code", CommonExt.m6452b().getCode());
        bundle.putString("user_name", CommonExt.m6452b().getNick());
        return bundle;
    }
}
