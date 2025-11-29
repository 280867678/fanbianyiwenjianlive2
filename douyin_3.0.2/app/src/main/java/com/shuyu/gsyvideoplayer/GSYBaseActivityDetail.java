package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.p291a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.p296f.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* loaded from: classes2.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements VideoAllCallBack {

    /* renamed from: b */
    protected boolean f29974b;

    /* renamed from: c */
    protected boolean f29975c;

    /* renamed from: d */
    protected OrientationUtils f29976d;

    /* renamed from: b */
    public void mo5687b(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: c */
    public void mo5686c(String str, Object... objArr) {
    }

    /* renamed from: d */
    public abstract void mo5784d();

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: d */
    public void mo5685d(String str, Object... objArr) {
    }

    /* renamed from: f */
    public void mo5683f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: g */
    public void mo5682g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: h */
    public void mo5681h(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: i */
    public void mo5680i(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: j */
    public void mo5679j(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: k */
    public void mo5678k(String str, Object... objArr) {
    }

    /* renamed from: k */
    public boolean m5783k() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: l */
    public void mo5677l(String str, Object... objArr) {
    }

    /* renamed from: l */
    public boolean m5782l() {
        return true;
    }

    /* renamed from: m */
    public abstract T m5781m();

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: m */
    public void mo5676m(String str, Object... objArr) {
    }

    /* renamed from: n */
    public abstract GSYVideoOptionBuilder m5780n();

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: n */
    public void mo5675n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: o */
    public void mo5674o(String str, Object... objArr) {
    }

    /* renamed from: o */
    public abstract boolean m5779o();

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: p */
    public void mo5673p(String str, Object... objArr) {
    }

    /* renamed from: p */
    public boolean m5778p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: q */
    public void mo5672q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: r */
    public void mo5671r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: s */
    public void mo5670s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: t */
    public void mo5669t(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: u */
    public void mo5668u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: v */
    public void mo5667v(String str, Object... objArr) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* renamed from: a */
    public void mo5787a() {
        this.f29976d = new OrientationUtils(this, m5781m());
        this.f29976d.m5323a(false);
        if (m5781m().getFullscreenButton() != null) {
            m5781m().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.GSYBaseActivityDetail.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GSYBaseActivityDetail.this.mo5785c();
                    GSYBaseActivityDetail.this.mo5784d();
                }
            });
        }
    }

    /* renamed from: b */
    public void mo5786b() {
        mo5787a();
        m5780n().m5768a(this).m5765a((GSYBaseVideoPlayer) m5781m());
    }

    /* renamed from: c */
    public void mo5785c() {
        if (this.f29976d.m5304g() != 1) {
            this.f29976d.m5328a();
        }
        m5781m().mo4423a(this, m5783k(), m5782l());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils nVar = this.f29976d;
        if (nVar != null) {
            nVar.m5322b();
        }
        if (!GSYVideoManager.m5664a((Context) this)) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m5781m().getCurrentPlayer().mo4386x();
        this.f29975c = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5781m().getCurrentPlayer().mo5077y();
        this.f29975c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f29974b) {
            m5781m().getCurrentPlayer().mo5118U_();
        }
        OrientationUtils nVar = this.f29976d;
        if (nVar != null) {
            nVar.m5312d();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f29974b && !this.f29975c) {
            m5781m().m5161a(this, configuration, this.f29976d, m5783k(), m5782l());
        }
    }

    /* renamed from: a */
    public void mo5688a(String str, Object... objArr) {
        OrientationUtils nVar = this.f29976d;
        if (nVar != null) {
            nVar.m5323a(m5779o() && !m5778p());
            this.f29974b = true;
            return;
        }
        throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack
    /* renamed from: e */
    public void mo5684e(String str, Object... objArr) {
        OrientationUtils nVar = this.f29976d;
        if (nVar != null) {
            nVar.m5322b();
        }
    }
}
