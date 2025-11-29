package com.cxw.hv_aq.p006ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.hv_aq.net.AqViewModel;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.o000O00;

/* renamed from: com.cxw.hv_aq.ui.activity.PlayVideoActivity */
/* loaded from: classes3.dex */
public final class PlayVideoActivity extends BaseActivity<AqViewModel, BasePlayVideoLayoutBinding> {
    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.o00O0O();
        oo000o.Oooo00o();
        BasePlayVideoLayoutBinding OooO0Oo = OooO0Oo();
        String str = "";
        OooO0Oo.OooO0O0.setUp((String) C2048xr.OooO0O0(getIntent(), "VideoUrl", null, 2, null), str, 0, JZMediaExo.class);
        OooO0Oo.OooO0O0.seekToInAdvance = 32000L;
        RequestManager with = Glide.with((FragmentActivity) this);
        String str2 = (String) C2048xr.OooO0O0(getIntent(), "VideoPic", null, 2, null);
        if (str2 != null) {
            str = str2;
        }
        with.load(str).into(OooO0Oo.OooO0O0.posterImageView);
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
