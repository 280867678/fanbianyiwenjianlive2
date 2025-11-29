package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.view.View;
import com.shuyu.gsyvideoplayer.k.n;
import com.shuyu.gsyvideoplayer.video.GSYADVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

/* loaded from: classes2.dex */
public abstract class GSYBaseADActivityDetail<T extends GSYBaseVideoPlayer, R extends GSYADVideoPlayer> extends GSYBaseActivityDetail<T> {
    protected n r0;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseADActivityDetail.this.r();
            GSYBaseADActivityDetail.this.b();
        }
    }

    /* loaded from: classes2.dex */
    class b extends com.shuyu.gsyvideoplayer.g.b {
        b() {
        }

        /* JADX WARN: Type inference failed for: r1v18, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r1v23, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r1v9, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void d(String str, Object... objArr) {
            GSYBaseADActivityDetail.this.o().getCurrentPlayer().G();
            GSYBaseADActivityDetail.this.o().E();
            GSYBaseADActivityDetail.this.o().setVisibility(8);
            GSYBaseADActivityDetail.this.g().getCurrentPlayer().J();
            if (GSYBaseADActivityDetail.this.o().getCurrentPlayer().s()) {
                GSYBaseADActivityDetail.this.o().R0();
                if (!GSYBaseADActivityDetail.this.g().getCurrentPlayer().s()) {
                    GSYBaseADActivityDetail.this.m();
                    GSYBaseADActivityDetail.this.g().setSaveBeforeFullSystemUiVisibility(GSYBaseADActivityDetail.this.o().getSaveBeforeFullSystemUiVisibility());
                }
            }
        }

        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void f(String str, Object... objArr) {
            super.f(str, objArr);
            GSYBaseADActivityDetail gSYBaseADActivityDetail = GSYBaseADActivityDetail.this;
            gSYBaseADActivityDetail.r0.d(gSYBaseADActivityDetail.c());
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        /* JADX WARN: Type inference failed for: r1v8, types: [com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer] */
        @Override // com.shuyu.gsyvideoplayer.g.b, com.shuyu.gsyvideoplayer.g.h
        public void i(String str, Object... objArr) {
            n nVar = GSYBaseADActivityDetail.this.r0;
            if (nVar != null) {
                nVar.a();
            }
            if (GSYBaseADActivityDetail.this.g().getCurrentPlayer().s()) {
                GSYBaseADActivityDetail.this.g().e();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    public void b() {
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.g.h
    public void f(String str, Object... objArr) {
        super.f(str, objArr);
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    public void j() {
        super.j();
        this.r0 = new n(this, o());
        this.r0.d(false);
        if (o().getFullscreenButton() != null) {
            o().getFullscreenButton().setOnClickListener(new a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    public void k() {
        super.k();
        n().a(new b()).a((StandardGSYVideoPlayer) o());
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.g.h
    public void l(String str, Object... objArr) {
        super.l(str, objArr);
        if (q()) {
            s();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail
    public void m() {
        if (this.q0.b() != 1) {
            this.q0.j();
        }
        g().a(this, h(), i());
    }

    public abstract com.shuyu.gsyvideoplayer.e.a n();

    public abstract R o();

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        n nVar = this.r0;
        if (nVar != null) {
            nVar.a();
        }
        if (!com.shuyu.gsyvideoplayer.b.d(this)) {
            super.onBackPressed();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        boolean z = this.o0;
        if (!this.p0 && o().getVisibility() == 0 && p()) {
            this.o0 = false;
            o().getCurrentPlayer().a(this, configuration, this.r0, h(), i());
        }
        super.onConfigurationChanged(configuration);
        this.o0 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.shuyu.gsyvideoplayer.b.C();
        n nVar = this.r0;
        if (nVar != null) {
            nVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.shuyu.gsyvideoplayer.b.A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.shuyu.gsyvideoplayer.b.B();
    }

    protected boolean p() {
        return (o().getCurrentPlayer().getCurrentState() < 0 || o().getCurrentPlayer().getCurrentState() == 0 || o().getCurrentPlayer().getCurrentState() == 6) ? false : true;
    }

    public abstract boolean q();

    public void r() {
        if (this.r0.b() != 1) {
            this.r0.j();
        }
        o().a(this, h(), i());
    }

    public void s() {
        o().setVisibility(0);
        o().L();
        if (g().getCurrentPlayer().s()) {
            r();
            o().setSaveBeforeFullSystemUiVisibility(g().getSaveBeforeFullSystemUiVisibility());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.GSYBaseActivityDetail, com.shuyu.gsyvideoplayer.g.h
    public void m(String str, Object... objArr) {
        super.m(str, objArr);
        ((GSYVideoPlayer) objArr[1]).getBackButton().setVisibility(8);
    }
}
