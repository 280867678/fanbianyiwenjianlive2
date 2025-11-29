package com.niming.weipa.utils;

import android.app.Activity;
import android.os.Bundle;
import com.blankj.utilcode.util.g1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.h;
import com.niming.weipa.b.a;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoPlayTimeModel;

/* compiled from: FireBaseUtil.java */
/* loaded from: classes2.dex */
public class q {

    /* renamed from: b  reason: collision with root package name */
    public static final String f9327b = "click_event";

    /* renamed from: c  reason: collision with root package name */
    public static final String f9328c = "action_event";

    /* renamed from: d  reason: collision with root package name */
    public static final String f9329d = "video_event";
    public static final String e = "视频播放时长";
    private static final q f = new q();

    /* renamed from: a  reason: collision with root package name */
    private FirebaseAnalytics f9330a;

    private q() {
        c();
    }

    public static q b() {
        q qVar = f;
        return qVar == null ? new q() : qVar;
    }

    private void c() {
        this.f9330a = FirebaseAnalytics.getInstance(g1.a());
        this.f9330a.a(true);
    }

    public void a(Activity activity, String str) {
        this.f9330a.setCurrentScreen(activity, str, null);
    }

    public void a(VideoPlayTimeModel videoPlayTimeModel) {
        if (videoPlayTimeModel != null) {
            u.a("reportPlayVideoTime", "time = " + videoPlayTimeModel.getTime());
            u.a("reportPlayVideoTime", "videoId = " + videoPlayTimeModel.getVideoId());
            Bundle a2 = a();
            a2.putString(f9329d, e);
            a2.putString("time", videoPlayTimeModel.getTime());
            a2.putInt("videoId", videoPlayTimeModel.getVideoId());
            a(f9329d, a2);
        }
    }

    public void b(String str) {
        Bundle a2 = a();
        a2.putString(f9328c, str);
        a(f9328c, a2);
    }

    public void c(String str) {
        Bundle a2 = a();
        a2.putString(f9327b, str);
        a(f9327b, a2);
    }

    public void a(String str, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.f9330a.a(str, bundle);
    }

    public void a(String str) {
        a(str, (Bundle) null);
    }

    private Bundle a() {
        Bundle bundle = new Bundle();
        if (((UserInfo2) h.a().a(a.e, (Class<Object>) UserInfo2.class)) == null) {
            return bundle;
        }
        bundle.putBoolean("isVIP", j.b().getIs_vip().equals("y"));
        bundle.putString("user_code", j.b().getCode());
        bundle.putString("user_name", j.b().getNick());
        return bundle;
    }
}
