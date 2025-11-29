package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.widget.RelativeLayout;
import com.slzhibo.library.p018ui.activity.mylive.MyLiveActivity;
import me.pzyhe.gdlrup.R;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class LiveCenterActivity extends MyLiveActivity {

    /* renamed from: H */
    public RelativeLayout f570H;

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: C */
    public void mo17295C() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5084a(true);
        b.m5062g(R.color.white);
        b.m5070c(true);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    @Override // com.slzhibo.library.p018ui.activity.mylive.MyLiveActivity, com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.f570H = (RelativeLayout) findViewById(R.id.rl_auth);
        this.f570H.setVisibility(8);
    }
}
