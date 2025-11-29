package com.cxw.hv_lsj.p014ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_lsj.adapter.HomeVideoLabelAdapter;
import com.cxw.hv_lsj.databinding.LsjActivityPlayVideoBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oOO;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity */
/* loaded from: classes4.dex */
public final class PlayVideoActivity extends BaseActivity<LsjViewModel, LsjActivityPlayVideoBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO00o.OooO0Oo);

    /* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<HomeVideoLabelAdapter> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeVideoLabelAdapter invoke() {
            return new HomeVideoLabelAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.PlayVideoActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                PlayVideoActivity playVideoActivity = PlayVideoActivity.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("LabelName", (String) item)};
                Intent intent = new Intent(playVideoActivity, LabelDetailActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                playVideoActivity.startActivity(intent);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().Oooo0oO().observe(this, new PlayVideoActivity$createObserver$1(this));
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        LsjViewModel OooO0o0 = OooO0o0();
        Integer num = (Integer) C2048xr.OooO0O0(getIntent(), "VodId", null, 2, null);
        OooO0o0.Oooo000(num != null ? num.intValue() : 0);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        OooOOO0().OooooOo(new OooO0O0());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        o000O00.releaseAllVideos();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
    }

    public final HomeVideoLabelAdapter OooOOO0() {
        return (HomeVideoLabelAdapter) this.OooO0oO.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!o000O00.backPress()) {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o000O00.releaseAllVideos();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C1907tw.OooO0o0(intent, "intent");
        super.onNewIntent(intent);
        o000O00.releaseAllVideos();
        OooO0o0().Oooo000(intent.getIntExtra("VodId", 0));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        o000O00.goOnPlayOnPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        o000O00.goOnPlayOnResume();
    }
}
