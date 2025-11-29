package com.shuyu.gsyvideoplayer;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.shuyu.gsyvideoplayer.g.h;
import com.shuyu.gsyvideoplayer.k.n;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;

/* loaded from: classes2.dex */
public abstract class GSYBaseActivityDetail<T extends GSYBaseVideoPlayer> extends AppCompatActivity implements h {
    protected boolean o0;
    protected boolean p0;
    protected n q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseActivityDetail.this.m();
            GSYBaseActivityDetail.this.b();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void a(String str, Object... objArr) {
    }

    public abstract void b();

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void b(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void c(String str, Object... objArr) {
    }

    public abstract boolean c();

    public abstract com.shuyu.gsyvideoplayer.e.a d();

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void d(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void e(String str, Object... objArr) {
    }

    public void f(String str, Object... objArr) {
    }

    public abstract T g();

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void g(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void h(String str, Object... objArr) {
    }

    public boolean h() {
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void i(String str, Object... objArr) {
        n nVar = this.q0;
        if (nVar != null) {
            nVar.a();
        }
    }

    public boolean i() {
        return true;
    }

    public void j() {
        this.q0 = new n(this, g());
        this.q0.d(false);
        if (g().getFullscreenButton() != null) {
            g().getFullscreenButton().setOnClickListener(new a());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void j(String str, Object... objArr) {
    }

    public void k() {
        j();
        d().a(this).a((GSYBaseVideoPlayer) g());
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void k(String str, Object... objArr) {
    }

    public void l(String str, Object... objArr) {
        n nVar = this.q0;
        if (nVar != null) {
            nVar.d(c() && !l());
            this.o0 = true;
            return;
        }
        throw new NullPointerException("initVideo() or initVideoBuilderMode() first");
    }

    public boolean l() {
        return false;
    }

    public void m() {
        if (this.q0.b() != 1) {
            this.q0.j();
        }
        g().a(this, h(), i());
    }

    public void m(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void n(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void o(String str, Object... objArr) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        n nVar = this.q0;
        if (nVar != null) {
            nVar.a();
        }
        if (!d.d(this)) {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.o0 && !this.p0) {
            g().a(this, configuration, this.q0, h(), i());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.o0) {
            g().getCurrentPlayer().G();
        }
        n nVar = this.q0;
        if (nVar != null) {
            nVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        g().getCurrentPlayer().b();
        this.p0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        g().getCurrentPlayer().f();
        this.p0 = false;
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void p(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void q(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void r(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void s(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void t(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void u(String str, Object... objArr) {
    }

    @Override // com.shuyu.gsyvideoplayer.g.h
    public void v(String str, Object... objArr) {
    }
}
