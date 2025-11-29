package com.one.cucumber.p292ui.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.CloseWonderfulDetailEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.CommunitySecondBegNumberListFragment;
import com.one.cucumber.p292ui.main.CommunitySecondLevelStartMovFragment;
import com.one.cucumber.utils.C10633an;
import com.shuyu.gsyvideoplayer.C11665e;
import com.umeng.socialize.UMShareAPI;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.ui.video.CommunitySecondLevelStartMovActivity */
/* loaded from: classes4.dex */
public class CommunitySecondLevelStartMovActivity extends BaseActivity {

    /* renamed from: a */
    public static final long f34794a = 1000;

    /* renamed from: b */
    public static final String f34795b = "community_type";

    /* renamed from: c */
    public static final String f34796c = "beg_number_type";

    /* renamed from: d */
    private static long f34797d;

    /* renamed from: e */
    private Gloading.Holder f34798e;

    /* renamed from: f */
    private UserInfoBean f34799f;

    /* renamed from: g */
    private CommunitySecondLevelStartMovFragment f34800g;

    /* renamed from: h */
    private CommunitySecondBegNumberListFragment f34801h;

    /* renamed from: i */
    private int f34802i;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m37556a(Context context, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f34797d > 1000) {
            f34797d = currentTimeMillis;
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_type", Integer.valueOf(i));
            Intent intent = new Intent();
            intent.setClass(context, CommunitySecondLevelStartMovActivity.class);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setDefaultStatusBarStyle();
        this.f34799f = C10633an.m36595a().m36558l();
        this.f34802i = getIntent().getExtras().getInt("community_type");
        int i = this.f34802i;
        if (i == 5) {
            this.f34801h = CommunitySecondBegNumberListFragment.m39599a();
        } else {
            this.f34800g = CommunitySecondLevelStartMovFragment.m39583a(i, -1);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("community_type", this.f34802i);
        if (this.f34802i == 5) {
            this.f34801h.setArguments(bundle2);
        } else {
            bundle2.putInt(f34796c, -1);
            this.f34800g.setArguments(bundle2);
        }
        C8932e.m41311a("视频详情", C9025c.C9044an.C9049e.f29850a, C9025c.C9044an.C9049e.f29851b);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.video.CommunitySecondLevelStartMovActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (CommunitySecondLevelStartMovActivity.this.f34802i == 5) {
                    CommunitySecondLevelStartMovActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, CommunitySecondLevelStartMovActivity.this.f34801h).commit();
                } else {
                    CommunitySecondLevelStartMovActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, CommunitySecondLevelStartMovActivity.this.f34800g).commit();
                }
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29060au, -99);
        setRequestedOrientation(1);
        if (getWindow() != null) {
            getWindow().addFlags(128);
        }
        C8961a.m41243a().m41238c(C8964d.f29584b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    @TargetApi(19)
    public void onDestroy() {
        super.onDestroy();
        if (getWindow() != null) {
            getWindow().clearFlags(128);
        }
        C11665e.m33025b();
        if (this.f34802i == 5) {
            this.f34801h = null;
        } else {
            this.f34800g = null;
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        EventBus.getDefault().post(new CloseWonderfulDetailEvent(true));
        super.onBackPressed();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.activity_video;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        UMShareAPI.get(this).onActivityResult(i, i2, intent);
    }
}
