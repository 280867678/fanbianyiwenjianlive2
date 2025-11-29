package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.shuyu.gsyvideoplayer.p291a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack;
import com.shuyu.gsyvideoplayer.p296f.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes2.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {

    /* renamed from: a */
    protected OrientationUtils f29971a;

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: d */
    public void mo5784d() {
    }

    /* renamed from: h */
    public abstract R m5790h();

    /* renamed from: i */
    public abstract GSYVideoOptionBuilder m5789i();

    /* renamed from: j */
    public abstract boolean m5788j();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: a */
    public void mo5787a() {
        super.mo5787a();
        this.f29971a = new OrientationUtils(this, m5790h());
        this.f29971a.m5323a(false);
        if (m5790h().getFullscreenButton() != null) {
            m5790h().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.GSYBaseADActivityDetail.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GSYBaseADActivityDetail.this.m5791g();
                    GSYBaseADActivityDetail.this.mo5784d();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: b */
    public void mo5786b() {
        super.mo5786b();
        m5789i().m5768a(new GSYSampleCallBack() { // from class: com.shuyu.gsyvideoplayer.GSYBaseADActivityDetail.2
            @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
            /* renamed from: f */
            public void mo5683f(String str, Object... objArr) {
                super.mo5683f(str, objArr);
                GSYBaseADActivityDetail.this.f29971a.m5323a(GSYBaseADActivityDetail.this.m5779o());
            }

            /* JADX WARN: Type inference failed for: r1v18, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v9, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
            /* renamed from: c */
            public void mo5686c(String str, Object... objArr) {
                GSYBaseADActivityDetail.this.m5790h().getCurrentPlayer().mo5118U_();
                GSYBaseADActivityDetail.this.m5790h().m5110aD();
                GSYBaseADActivityDetail.this.m5790h().setVisibility(8);
                GSYBaseADActivityDetail.this.m5781m().getCurrentPlayer().mo5084e();
                if (GSYBaseADActivityDetail.this.m5790h().getCurrentPlayer().m5101aN()) {
                    GSYBaseADActivityDetail.this.m5790h().m5202V_();
                    if (!GSYBaseADActivityDetail.this.m5781m().getCurrentPlayer().m5101aN()) {
                        GSYBaseADActivityDetail.this.mo5785c();
                        GSYBaseADActivityDetail.this.m5781m().setSaveBeforeFullSystemUiVisibility(GSYBaseADActivityDetail.this.m5790h().getSaveBeforeFullSystemUiVisibility());
                    }
                }
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
            @Override // com.shuyu.gsyvideoplayer.p293c.GSYSampleCallBack, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
            /* renamed from: e */
            public void mo5684e(String str, Object... objArr) {
                if (GSYBaseADActivityDetail.this.f29971a != null) {
                    GSYBaseADActivityDetail.this.f29971a.m5322b();
                }
                if (GSYBaseADActivityDetail.this.m5781m().getCurrentPlayer().m5101aN()) {
                    GSYBaseADActivityDetail.this.m5781m().mo5150w();
                }
            }
        }).m5766a((StandardGSYVideoPlayer) m5790h());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    /* renamed from: c */
    public void mo5785c() {
        if (this.f29976d.m5304g() != 1) {
            this.f29976d.m5328a();
        }
        m5781m().mo4423a(this, m5783k(), m5782l());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils nVar = this.f29971a;
        if (nVar != null) {
            nVar.m5322b();
        }
        if (!GSYVideoADManager.m5731a((Context) this)) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        GSYVideoADManager.m5728c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        GSYVideoADManager.m5727d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        GSYVideoADManager.m5729b();
        OrientationUtils nVar = this.f29971a;
        if (nVar != null) {
            nVar.m5312d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.f29974b;
        if (!this.f29975c && m5790h().getVisibility() == 0 && m5793e()) {
            this.f29974b = false;
            m5790h().getCurrentPlayer().m5161a(this, configuration, this.f29971a, m5783k(), m5782l());
        }
        super.onConfigurationChanged(configuration);
        this.f29974b = z;
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: f */
    public void mo5683f(String str, Object... objArr) {
        super.mo5683f(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: a */
    public void mo5688a(String str, Object... objArr) {
        super.mo5688a(str, objArr);
        if (m5788j()) {
            m5792f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: b */
    public void mo5687b(String str, Object... objArr) {
        super.mo5687b(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }

    /* renamed from: e */
    protected boolean m5793e() {
        return (m5790h().getCurrentPlayer().getCurrentState() < 0 || m5790h().getCurrentPlayer().getCurrentState() == 0 || m5790h().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    /* renamed from: f */
    public void m5792f() {
        m5790h().setVisibility(0);
        m5790h().mo4441A();
        if (m5781m().getCurrentPlayer().m5101aN()) {
            m5791g();
            m5790h().setSaveBeforeFullSystemUiVisibility(m5781m().getSaveBeforeFullSystemUiVisibility());
        }
    }

    /* renamed from: g */
    public void m5791g() {
        if (this.f29971a.m5304g() != 1) {
            this.f29971a.m5328a();
        }
        m5790h().mo4423a(this, m5783k(), m5782l());
    }
}
