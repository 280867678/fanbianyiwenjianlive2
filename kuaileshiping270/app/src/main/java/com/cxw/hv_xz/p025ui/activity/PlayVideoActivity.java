package com.cxw.hv_xz.p025ui.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.databinding.BasePlayVideoLayoutBinding;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.PlayVideo;
import com.cxw.hv_xz.net.XzViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.o000O00;

/* renamed from: com.cxw.hv_xz.ui.activity.PlayVideoActivity */
/* loaded from: classes5.dex */
public final class PlayVideoActivity extends BaseActivity<XzViewModel, BasePlayVideoLayoutBinding> {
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
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        BasePlayVideoLayoutBinding OooO0Oo = OooO0Oo();
        PlayVideo playVideo = OooO0Oo.OooO0O0;
        StringBuilder sb = new StringBuilder();
        sb.append(C1450h1.OooO0Oo(C1450h1.OooO0O0, "XzCdnHost", null, 2, null));
        String str = (String) C2048xr.OooO0O0(getIntent(), SsManifestParser.StreamIndexParser.KEY_URL, null, 2, null);
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        sb.append(str);
        playVideo.setUp(sb.toString(), str2, 0, JZMediaExo.class);
        RequestManager with = Glide.with((FragmentActivity) this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://api.butavdo.com/");
        String str3 = (String) C2048xr.OooO0O0(getIntent(), "Pic", null, 2, null);
        if (str3 != null) {
            str2 = str3;
        }
        sb2.append(str2);
        with.load(sb2.toString()).into(OooO0Oo.OooO0O0.posterImageView);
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
