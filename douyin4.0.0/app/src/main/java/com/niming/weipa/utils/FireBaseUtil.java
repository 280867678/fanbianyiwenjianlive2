package com.niming.weipa.utils;

import android.app.Activity;
import android.os.Bundle;
import com.blankj.utilcode.util.C1973bg;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;
import com.niming.weipa.p292a.AbstractC5211a;

/* renamed from: com.niming.weipa.utils.q */
/* loaded from: classes2.dex */
public class FireBaseUtil {

    /* renamed from: a */
    public static final String f32689a = "click_event";

    /* renamed from: b */
    public static final String f32690b = "action_event";

    /* renamed from: c */
    public static final String f32691c = "video_event";

    /* renamed from: d */
    public static final String f32692d = "视频播放时长";

    /* renamed from: e */
    private static final FireBaseUtil f32693e = new FireBaseUtil();

    /* renamed from: f */
    private FirebaseAnalytics f32694f;

    private FireBaseUtil() {
        m6454b();
    }

    /* renamed from: a */
    public static FireBaseUtil m6459a() {
        FireBaseUtil qVar = f32693e;
        return qVar == null ? new FireBaseUtil() : qVar;
    }

    /* renamed from: b */
    private void m6454b() {
        this.f32694f = FirebaseAnalytics.getInstance(C1973bg.m29992a());
        this.f32694f.m16883a(true);
    }

    /* renamed from: a */
    public void m6458a(Activity activity, String str) {
        this.f32694f.setCurrentScreen(activity, str, null);
    }

    /* renamed from: a */
    public void m6456a(String str) {
        Bundle c = m6452c();
        c.putString(f32689a, str);
        m6455a(f32689a, c);
    }

    /* renamed from: b */
    public void m6453b(String str) {
        Bundle c = m6452c();
        c.putString(f32690b, str);
        m6455a(f32690b, c);
    }

    /* renamed from: a */
    public void m6457a(VideoPlayTimeModel videoPlayTimeModel) {
        if (videoPlayTimeModel != null) {
            L.m6439a("reportPlayVideoTime", "time = " + videoPlayTimeModel.getTime());
            L.m6439a("reportPlayVideoTime", "videoId = " + videoPlayTimeModel.getVideoId());
            Bundle c = m6452c();
            c.putString(f32691c, f32692d);
            c.putString("time", videoPlayTimeModel.getTime());
            c.putInt("videoId", videoPlayTimeModel.getVideoId());
            m6455a(f32691c, c);
        }
    }

    /* renamed from: a */
    public void m6455a(String str, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f32694f.m16885a(str, bundle);
    }

    /* renamed from: c */
    public void m6451c(String str) {
        m6455a(str, (Bundle) null);
    }

    /* renamed from: c */
    private Bundle m6452c() {
        Bundle bundle = new Bundle();
        if (((UserInfo2) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29087e, (Class<Object>) UserInfo2.class)) == null) {
            return bundle;
        }
        bundle.putBoolean("isVIP", CommonExt.m6550a().getIs_vip().equals("y"));
        bundle.putString("user_code", CommonExt.m6550a().getCode());
        bundle.putString("user_name", CommonExt.m6550a().getNick());
        return bundle;
    }
}
