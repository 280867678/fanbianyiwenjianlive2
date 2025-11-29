package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.shuyu.gsyvideoplayer.p320a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p325f.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes2.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: a */
    protected OrientationUtils f33604a;

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: d */
    public void mo5705d() {
    }

    /* renamed from: h */
    public abstract R m5711h();

    /* renamed from: i */
    public abstract GSYVideoOptionBuilder m5710i();

    /* renamed from: j */
    public abstract boolean m5709j();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: a */
    public void mo5708a() {
        super.mo5708a();
        this.f33604a = new OrientationUtils(this, m5711h());
        this.f33604a.m5244a(false);
        if (m5711h().getFullscreenButton() != null) {
            m5711h().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.GSYBaseADActivityDetail.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GSYBaseADActivityDetail.this.m5712g();
                    GSYBaseADActivityDetail.this.mo5705d();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: b */
    public void mo5707b() {
        super.mo5707b();
        m5710i().m5689a(new GSYSampleCallBack() { // from class: com.shuyu.gsyvideoplayer.GSYBaseADActivityDetail.2
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: f */
            public void mo5604f(String str, Object... objArr) {
                super.mo5604f(str, objArr);
                GSYBaseADActivityDetail.this.f33604a.m5244a(GSYBaseADActivityDetail.this.m5700o());
            }

            /* JADX WARN: Type inference failed for: r1v18, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v9, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: c */
            public void mo5607c(String str, Object... objArr) {
                GSYBaseADActivityDetail.this.m5711h().getCurrentPlayer().mo5035A();
                GSYBaseADActivityDetail.this.m5711h().m5025aD();
                GSYBaseADActivityDetail.this.m5711h().setVisibility(8);
                GSYBaseADActivityDetail.this.m5702m().getCurrentPlayer().mo4999e();
                if (GSYBaseADActivityDetail.this.m5711h().getCurrentPlayer().m5016aN()) {
                    GSYBaseADActivityDetail.this.m5711h().m5122X_();
                    if (!GSYBaseADActivityDetail.this.m5702m().getCurrentPlayer().m5016aN()) {
                        GSYBaseADActivityDetail.this.mo5706c();
                        GSYBaseADActivityDetail.this.m5702m().setSaveBeforeFullSystemUiVisibility(GSYBaseADActivityDetail.this.m5711h().getSaveBeforeFullSystemUiVisibility());
                    }
                }
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            @Override // com.shuyu.gsyvideoplayer.p322c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
            /* renamed from: e */
            public void mo5605e(String str, Object... objArr) {
                if (GSYBaseADActivityDetail.this.f33604a != null) {
                    GSYBaseADActivityDetail.this.f33604a.m5243b();
                }
                if (GSYBaseADActivityDetail.this.m5702m().getCurrentPlayer().m5016aN()) {
                    GSYBaseADActivityDetail.this.m5702m().mo5070x();
                }
            }
        }).m5687a((StandardGSYVideoPlayer) m5711h());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: c */
    public void mo5706c() {
        if (this.f33609d.m5225g() != 1) {
            this.f33609d.m5249a();
        }
        m5702m().mo4350a(this, m5704k(), m5703l());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils nVar = this.f33604a;
        if (nVar != null) {
            nVar.m5243b();
        }
        if (!GSYVideoADManager.m5652a((Context) this)) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        GSYVideoADManager.m5649c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        GSYVideoADManager.m5648d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        GSYVideoADManager.m5650b();
        OrientationUtils nVar = this.f33604a;
        if (nVar != null) {
            nVar.m5233d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f33607b;
        if (!this.f33608c && m5711h().getVisibility() == 0 && m5714e()) {
            this.f33607b = false;
            m5711h().getCurrentPlayer().m5082a(this, configuration, this.f33604a, m5704k(), m5703l());
        }
        super.onConfigurationChanged(configuration);
        this.f33607b = z;
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: f */
    public void mo5604f(String str, Object... objArr) {
        super.mo5604f(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: a */
    public void mo5609a(String str, Object... objArr) {
        super.mo5609a(str, objArr);
        if (m5709j()) {
            m5713f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: b */
    public void mo5608b(String str, Object... objArr) {
        super.mo5608b(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    /* renamed from: e */
    protected boolean m5714e() {
        return (m5711h().getCurrentPlayer().getCurrentState() < 0 || m5711h().getCurrentPlayer().getCurrentState() == 0 || m5711h().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: f */
    public void m5713f() {
        m5711h().setVisibility(0);
        m5711h().mo4357U_();
        if (m5702m().getCurrentPlayer().m5016aN()) {
            m5712g();
            m5711h().setSaveBeforeFullSystemUiVisibility(m5702m().getSaveBeforeFullSystemUiVisibility());
        }
    }

    /* renamed from: g */
    public void m5712g() {
        if (this.f33604a.m5225g() != 1) {
            this.f33604a.m5249a();
        }
        m5711h().mo4350a(this, m5704k(), m5703l());
    }
}
