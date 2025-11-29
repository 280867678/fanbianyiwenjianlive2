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
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.CloseWonderfulDetailEvent;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.shuyu.gsyvideoplayer.C11665e;
import com.umeng.socialize.UMShareAPI;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.video.CommunityDetailActivity */
/* loaded from: classes4.dex */
public class CommunityDetailActivity extends BaseActivity {

    /* renamed from: a */
    public static final long f34562a = 1000;

    /* renamed from: b */
    public static final String f34563b = "community_info";

    /* renamed from: c */
    public static final String f34564c = "community_id";

    /* renamed from: d */
    public static final String f34565d = "community_type";

    /* renamed from: e */
    public static final String f34566e = "community_graphic_or_gif";

    /* renamed from: f */
    public static final String f34567f = "community_address";

    /* renamed from: g */
    private static long f34568g;

    /* renamed from: h */
    private Gloading.Holder f34569h;

    /* renamed from: i */
    private UserInfoBean f34570i;

    /* renamed from: j */
    private CommunityDetailFragment f34571j;

    /* renamed from: k */
    private CommunityBegNumberDetailFragment f34572k;

    /* renamed from: l */
    private int f34573l;

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: a */
    public static void m37705a(Context context, CommunityBean communityBean) {
        SquareDetailActivity.m38010a(context, communityBean.getId());
    }

    /* renamed from: a */
    public static void m37706a(Context context, int i, int i2, ArrayList<String> arrayList) {
        SquareDetailActivity.m38010a(context, i);
    }

    /* renamed from: a */
    public static void m37707a(Context context, int i, int i2, AddressBean addressBean) {
        SquareDetailActivity.m38010a(context, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setDefaultStatusBarStyle();
        C8967c.m41225a(C8987b.C9017f.C9018a.f29719e);
        this.f34570i = C10633an.m36595a().m36558l();
        Bundle extras = getIntent().getExtras();
        int i = extras.getInt(f34564c);
        this.f34573l = extras.getInt("community_type");
        int i2 = this.f34573l;
        if (i2 == 5 || i2 == 4) {
            this.f34572k = new CommunityBegNumberDetailFragment();
        } else {
            this.f34571j = new CommunityDetailFragment();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f34564c, i);
        bundle2.putInt("community_type", this.f34573l);
        int i3 = this.f34573l;
        if (i3 == 7 || i3 == 5) {
            bundle2.putParcelable(f34563b, (AddressBean) extras.getParcelable(f34567f));
        } else {
            bundle2.putStringArrayList(f34566e, extras.getStringArrayList(f34566e));
        }
        int i4 = this.f34573l;
        if (i4 == 5 || i4 == 4) {
            this.f34572k.setArguments(bundle2);
        } else {
            this.f34571j.setArguments(bundle2);
        }
        C8932e.m41311a("视频详情", C9025c.C9044an.C9049e.f29850a, C9025c.C9044an.C9049e.f29851b);
        new Handler().post(new Runnable() { // from class: com.one.cucumber.ui.video.CommunityDetailActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (CommunityDetailActivity.this.f34573l == 5 || CommunityDetailActivity.this.f34573l == 4) {
                    CommunityDetailActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, CommunityDetailActivity.this.f34572k).commit();
                } else {
                    CommunityDetailActivity.this.getSupportFragmentManager().beginTransaction().replace(C8607R.C8610id.video_fragment_contrain, CommunityDetailActivity.this.f34571j).commit();
                }
            }
        });
        C10633an.m36595a().m36584a(C8911g.f29060au, -99);
        setRequestedOrientation(1);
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
        C10624ag.m36660a("jinmu", "VideoActivity,onDestroy");
        C11665e.m33025b();
        int i = this.f34573l;
        if (i == 4 || i == 5) {
            CommunityBegNumberDetailFragment communityBegNumberDetailFragment = this.f34572k;
            if (!(communityBegNumberDetailFragment == null || communityBegNumberDetailFragment.m37736k() == null)) {
                this.f34572k.m37736k().releaseListener();
            }
        } else {
            CommunityDetailFragment communityDetailFragment = this.f34571j;
            if (!(communityDetailFragment == null || communityDetailFragment.m37583l() == null)) {
                this.f34571j.m37583l().releaseListener();
            }
        }
        this.f34572k = null;
        this.f34571j = null;
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onBackPressed() {
        int i = this.f34573l;
        if (i == 4 || i == 5) {
            CommunityBegNumberDetailFragment communityBegNumberDetailFragment = this.f34572k;
            if (communityBegNumberDetailFragment == null || communityBegNumberDetailFragment.mo36858a()) {
                return;
            }
            if (!this.f34572k.m37738j().getIsFullScreen() || this.f34572k.m37736k() == null || this.f34572k.m37736k().getScreenType() != 0) {
                EventBus.getDefault().post(new CloseWonderfulDetailEvent(true));
                C10624ag.m36660a("jinmu", "VideoActivity,onBackPressed");
                this.f34572k.m37738j().getCurrentPlayer().onVideoPause();
                this.f34572k.m37738j().setVideoAllCallBack(null);
                this.f34572k.m37734l();
            } else {
                this.f34572k.m37736k().setScreenType(1);
                setRequestedOrientation(1);
                C11665e.m33029a((Context) this);
                return;
            }
        } else {
            CommunityDetailFragment communityDetailFragment = this.f34571j;
            if (communityDetailFragment == null || communityDetailFragment.mo36858a()) {
                return;
            }
            if (!this.f34571j.m37585k().getIsFullScreen() || this.f34571j.m37583l() == null || this.f34571j.m37583l().getScreenType() != 0) {
                EventBus.getDefault().post(new CloseWonderfulDetailEvent(true));
                C10624ag.m36660a("jinmu", "VideoActivity,onBackPressed");
                this.f34571j.m37585k().getCurrentPlayer().onVideoPause();
                this.f34571j.m37585k().setVideoAllCallBack(null);
                this.f34571j.m37581m();
            } else {
                this.f34571j.m37583l().setScreenType(1);
                setRequestedOrientation(1);
                C11665e.m33029a((Context) this);
                return;
            }
        }
        C10624ag.m36660a("jinmu", "VideoActivity,onBackPressed1");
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
