package com.one.cucumber.p292ui.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.jaeger.library.C7741b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.shuyu.gsyvideoplayer.C11665e;
import com.umeng.socialize.UMShareAPI;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.video.ShortVideoSecondLevelActivity */
/* loaded from: classes4.dex */
public class ShortVideoSecondLevelActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f35057a = "inviteCode";

    /* renamed from: b */
    public static final String f35058b = "videoList";

    /* renamed from: c */
    public static final String f35059c = "playPosition";

    /* renamed from: d */
    public static final String f35060d = "isLoadMore";

    /* renamed from: e */
    public static final String f35061e = "pageNo";

    /* renamed from: f */
    public static final String f35062f = "uploadVideoInfo";

    /* renamed from: g */
    public static final String f35063g = "is_most_player_page";

    /* renamed from: h */
    public static final String f35064h = "is_max_page";

    /* renamed from: j */
    public static final long f35065j = 1000;

    /* renamed from: k */
    private static long f35066k;

    /* renamed from: i */
    ShortVideoSecondLevelFragment f35067i;

    /* renamed from: l */
    private UserInfoBean f35068l;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m37395a(Context context, String str, ArrayList<MyVideoBean> arrayList, int i, boolean z, int i2, MyVideoBean myVideoBean, int i3, boolean z2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35066k > 1000) {
            f35066k = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putString("inviteCode", str);
            bundle.putSerializable(f35058b, arrayList);
            bundle.putInt(f35059c, i);
            bundle.putInt(f35061e, i2);
            bundle.putBoolean(f35060d, z);
            bundle.putSerializable(f35062f, myVideoBean);
            bundle.putInt(f35063g, i3);
            bundle.putBoolean(f35064h, z2);
            Intent intent = new Intent();
            intent.setClass(context, ShortVideoSecondLevelActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m37396a(Context context, String str, ArrayList<MyVideoBean> arrayList, int i, boolean z, int i2, MyVideoBean myVideoBean) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35066k > 1000) {
            f35066k = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putString("inviteCode", str);
            bundle.putSerializable(f35058b, arrayList);
            bundle.putInt(f35059c, i);
            bundle.putInt(f35061e, i2);
            bundle.putBoolean(f35060d, z);
            bundle.putSerializable(f35062f, myVideoBean);
            bundle.putInt(f35063g, 0);
            bundle.putBoolean(f35064h, false);
            Intent intent = new Intent();
            intent.setClass(context, ShortVideoSecondLevelActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m37394a(Context context, ArrayList<MyVideoBean> arrayList) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f35066k > 1000) {
            f35066k = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putString("inviteCode", arrayList.get(0).getUploadInviteCode());
            bundle.putSerializable(f35058b, arrayList);
            bundle.putInt(f35059c, 0);
            bundle.putInt(f35061e, 1);
            bundle.putBoolean(f35060d, false);
            bundle.putSerializable(f35062f, arrayList.get(0));
            bundle.putBoolean(f35063g, false);
            bundle.putBoolean(f35064h, false);
            Intent intent = new Intent();
            intent.setClass(context, ShortVideoSecondLevelActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7741b.m43974d(this, (View) null);
        C7741b.m43971f(this);
        setBlackNavigationBarColor();
        this.f35068l = C10633an.m36595a().m36558l();
        Bundle extras = getIntent().getExtras();
        String string = extras.getString("inviteCode");
        int i = extras.getInt(f35059c);
        boolean z = extras.getBoolean(f35060d);
        int i2 = extras.getInt(f35061e);
        int i3 = extras.getInt(f35063g);
        boolean z2 = extras.getBoolean(f35064h);
        this.f35067i = new ShortVideoSecondLevelFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("inviteCode", string);
        bundle2.putSerializable(f35058b, (ArrayList) getIntent().getSerializableExtra(f35058b));
        bundle2.putInt(f35059c, i);
        bundle2.putInt(f35061e, i2);
        bundle2.putBoolean(f35060d, z);
        bundle2.putSerializable(f35062f, (MyVideoBean) getIntent().getSerializableExtra(f35062f));
        bundle2.putInt(f35063g, i3);
        bundle2.putBoolean(f35064h, z2);
        this.f35067i.setArguments(bundle2);
        C8932e.m41311a("视频详情", C9025c.C9044an.C9049e.f29850a, C9025c.C9044an.C9049e.f29851b);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelActivity.1
            @Override // java.lang.Runnable
            public void run() {
                ShortVideoSecondLevelActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, ShortVideoSecondLevelActivity.this.f35067i).commit();
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29060au, -99);
        setRequestedOrientation(1);
        if (getWindow() != null) {
            getWindow().addFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    @TargetApi(19)
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        C11665e.m33024c();
        C10624ag.m36660a("PAPATTT", "Second,Activity,,,,onBackPressed");
        if (getWindow() != null) {
            getWindow().clearFlags(128);
        }
        C10624ag.m36660a("PAPATTT", "Second,Activity,,,,onBackPressed1");
        ShortVideoSecondLevelFragment shortVideoSecondLevelFragment = this.f35067i;
        if (!(shortVideoSecondLevelFragment == null || shortVideoSecondLevelFragment.f35165a == null)) {
            C10624ag.m36660a("PAPATTT", "Second,Activity,,,fragment.mVideoPlayer2");
            this.f35067i.f35165a.setStartAfterPrepared(false);
            this.f35067i.f35165a.getCurrentPlayer().onVideoPause();
        }
        C11665e.m33025b();
        C10624ag.m36660a("PAPATTT", "Second,Activity,,,,onBackPressed2");
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_short_video_second_level;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        UMShareAPI.get(this).onActivityResult(i, i2, intent);
    }
}
