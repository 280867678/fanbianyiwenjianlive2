package com.niming.weipa.p274ui.profile.profile_home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import com.lili.dwalulu.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoInfo2;

/* renamed from: com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity */
/* loaded from: classes2.dex */
public class PersonalHomePageActivity extends BaseActivity {

    /* renamed from: a */
    private PersonalHomePageFragment2 f28316a;

    /* renamed from: b */
    private VideoInfo2 f28317b;
    @BindView(R.id.flPersonalHomePage)
    FrameLayout flPersonalHomePage;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_personal_home_page;
    }

    /* renamed from: a */
    public static void m7324a(Context context, VideoInfo2 videoInfo2) {
        Intent intent = new Intent(context, PersonalHomePageActivity.class);
        intent.putExtra("VideoInfo2", videoInfo2);
        intent.setFlags(335544320);
        context.startActivity(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f28317b = (VideoInfo2) getIntent().getSerializableExtra("VideoInfo2");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        m7325a();
    }

    @Override // com.niming.framework.base.BaseActivity, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        super.onErrorClick(view);
        m7325a();
    }

    /* renamed from: a */
    private void m7325a() {
        m7323a(this.f28317b);
    }

    /* renamed from: a */
    private void m7323a(VideoInfo2 videoInfo2) {
        this.f28316a = PersonalHomePageFragment2.f28349z.m7223a(videoInfo2);
        FragmentTransaction a = getSupportFragmentManager().mo33999a();
        PersonalHomePageFragment2 bVar = this.f28316a;
        a.m33850a(R.id.flPersonalHomePage, bVar, bVar.getClass().getSimpleName()).mo33825h();
    }
}
