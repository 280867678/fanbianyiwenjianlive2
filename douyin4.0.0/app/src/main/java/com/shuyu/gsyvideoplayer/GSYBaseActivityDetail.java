package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.p320a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.p325f.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* loaded from: classes2.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements VideoAllCallBack {

    /* renamed from: b */
    protected boolean f33607b;

    /* renamed from: c */
    protected boolean f33608c;

    /* renamed from: d */
    protected OrientationUtils f33609d;

    /* renamed from: b */
    public void mo5608b(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: c */
    public void mo5607c(String str, Object... objArr) {
    }

    /* renamed from: d */
    public abstract void mo5705d();

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: d */
    public void mo5606d(String str, Object... objArr) {
    }

    /* renamed from: f */
    public void mo5604f(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: g */
    public void mo5603g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: h */
    public void mo5602h(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: i */
    public void mo5601i(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: j */
    public void mo5600j(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: k */
    public void mo5599k(String str, Object... objArr) {
    }

    /* renamed from: k */
    public boolean m5704k() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: l */
    public void mo5598l(String str, Object... objArr) {
    }

    /* renamed from: l */
    public boolean m5703l() {
        return true;
    }

    /* renamed from: m */
    public abstract T m5702m();

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: m */
    public void mo5597m(String str, Object... objArr) {
    }

    /* renamed from: n */
    public abstract GSYVideoOptionBuilder m5701n();

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: n */
    public void mo5596n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: o */
    public void mo5595o(String str, Object... objArr) {
    }

    /* renamed from: o */
    public abstract boolean m5700o();

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: p */
    public void mo5594p(String str, Object... objArr) {
    }

    /* renamed from: p */
    public boolean m5699p() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: q */
    public void mo5593q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: r */
    public void mo5592r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: s */
    public void mo5591s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: t */
    public void mo5590t(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: u */
    public void mo5589u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: v */
    public void mo5588v(String str, Object... objArr) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* renamed from: a */
    public void mo5708a() {
        this.f33609d = new OrientationUtils(this, m5702m());
        this.f33609d.m5244a(false);
        if (m5702m().getFullscreenButton() != null) {
            m5702m().getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.GSYBaseActivityDetail.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GSYBaseActivityDetail.this.mo5706c();
                    GSYBaseActivityDetail.this.mo5705d();
                }
            });
        }
    }

    /* renamed from: b */
    public void mo5707b() {
        mo5708a();
        m5701n().m5689a(this).m5686a((GSYBaseVideoPlayer) m5702m());
    }

    /* renamed from: c */
    public void mo5706c() {
        if (this.f33609d.m5225g() != 1) {
            this.f33609d.m5249a();
        }
        m5702m().mo4350a(this, m5704k(), m5703l());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils nVar = this.f33609d;
        if (nVar != null) {
            nVar.m5243b();
        }
        if (!GSYVideoManager.m5585a((Context) this)) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m5702m().getCurrentPlayer().mo4312y();
        this.f33608c = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5702m().getCurrentPlayer().mo4993z();
        this.f33608c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f33607b) {
            m5702m().getCurrentPlayer().mo5035A();
        }
        OrientationUtils nVar = this.f33609d;
        if (nVar != null) {
            nVar.m5233d();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f33607b && !this.f33608c) {
            m5702m().m5082a(this, configuration, this.f33609d, m5704k(), m5703l());
        }
    }

    /* renamed from: a */
    public void mo5609a(String str, Object... objArr) {
        OrientationUtils nVar = this.f33609d;
        if (nVar != null) {
            nVar.m5244a(m5700o() && !m5699p());
            this.f33607b = true;
            return;
        }
        throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack
    /* renamed from: e */
    public void mo5605e(String str, Object... objArr) {
        OrientationUtils nVar = this.f33609d;
        if (nVar != null) {
            nVar.m5243b();
        }
    }
}
