package com.qq.ssw.v2.nidongde.shanque.video;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p191fc.SingleFragmentActivity;
import tencent.p572rl.ShanQueVideoFragment;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueVideosActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.video.ShanQueVideosActivity */
/* loaded from: classes.dex */
public final class ShanQueVideosActivity extends SingleFragmentActivity<ShanQueVideoFragment> {

    /* renamed from: s */
    public static final /* synthetic */ int f2957s = 0;

    /* renamed from: o */
    public Map<Integer, View> f2958o = new LinkedHashMap();

    /* renamed from: p */
    public String f2959p = "";

    /* renamed from: q */
    public String f2960q = "";

    /* renamed from: r */
    public String f2961r = "";

    /* renamed from: D */
    public static final Intent m11460D(Context context, String str, String str2, String str3) {
        C5964j.m2153e(context, UContent.f3484Q);
        C5964j.m2153e(str, "fromTabNav");
        C5964j.m2153e(str2, "requestParam");
        C5964j.m2153e(str3, "title");
        Intent intent = new Intent(context, ShanQueVideosActivity.class);
        intent.putExtra("key_activity_param_1", str2);
        intent.putExtra("key_activity_param_2", str3);
        intent.putExtra("key_activity_param_3", str);
        return intent;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: A */
    public int mo8579A() {
        return R.layout.activity_single_fragment_with_tool_bar;
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        String stringExtra = getIntent().getStringExtra("key_activity_param_1");
        C5964j.m2155c(stringExtra);
        this.f2959p = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_activity_param_3");
        C5964j.m2155c(stringExtra2);
        this.f2960q = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("key_activity_param_2");
        C5964j.m2155c(stringExtra3);
        this.f2961r = stringExtra3;
    }

    /* renamed from: C */
    public View m11461C(int i) {
        Map<Integer, View> map = this.f2958o;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.lsg_bg));
        m11461C(R.id.app_bar).setBackgroundColor(getResources().getColor(R.color.white));
        ((TextView) m11461C(R.id.nav_title)).setTextColor(getResources().getColor(R.color.black));
        ((TextView) m11461C(R.id.nav_title)).setText(this.f2961r);
        ((ImageView) m11461C(R.id.nav_back)).setImageTintList(ColorStateList.valueOf(getResources().getColor(R.color.ym_indicator_color)));
        ((ImageView) m11461C(R.id.nav_back)).setOnClickListener(new View.OnClickListener() { // from class: tencent.rl.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShanQueVideosActivity shanQueVideosActivity = ShanQueVideosActivity.this;
                int i = ShanQueVideosActivity.f2957s;
                C5964j.m2153e(shanQueVideosActivity, "this$0");
                shanQueVideosActivity.finish();
            }
        });
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public ShanQueVideoFragment mo8580z() {
        return ShanQueVideoFragment.m3744p1(this.f2960q, this.f2959p);
    }
}
