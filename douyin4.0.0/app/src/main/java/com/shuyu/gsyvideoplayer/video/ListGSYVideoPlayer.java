package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p323d.GSYVideoModel;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import moe.codeest.enviews.ENDownloadView;

/* loaded from: classes2.dex */
public class ListGSYVideoPlayer extends StandardGSYVideoPlayer {

    /* renamed from: f */
    protected List<GSYVideoModel> f34091f = new ArrayList();

    /* renamed from: g */
    protected int f34092g;

    public ListGSYVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public ListGSYVideoPlayer(Context context) {
        super(context);
    }

    public ListGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public boolean mo5112a(List<GSYVideoModel> list, boolean z, int i) {
        return mo5110a(list, z, i, (File) null, new HashMap());
    }

    /* renamed from: a */
    public boolean mo5111a(List<GSYVideoModel> list, boolean z, int i, File file) {
        return mo5110a(list, z, i, file, new HashMap());
    }

    /* renamed from: a */
    public boolean mo5110a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map) {
        return mo5109a(list, z, i, file, map, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo5109a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map, boolean z2) {
        this.f34091f = list;
        this.f34092g = i;
        this.f34220bF = map;
        GSYVideoModel bVar = list.get(i);
        boolean a = mo4340a(bVar.m5566a(), z, file, bVar.m5564b(), z2);
        if (!TextUtils.isEmpty(bVar.m5564b())) {
            this.f34163aH.setText(bVar.m5564b());
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4346a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYBaseVideoPlayer;
        ListGSYVideoPlayer listGSYVideoPlayer2 = (ListGSYVideoPlayer) gSYBaseVideoPlayer2;
        listGSYVideoPlayer2.f34092g = listGSYVideoPlayer.f34092g;
        listGSYVideoPlayer2.f34091f = listGSYVideoPlayer.f34091f;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4350a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4350a(context, z, z2);
        if (a != null) {
            ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) a;
            GSYVideoModel bVar = this.f34091f.get(this.f34092g);
            if (!TextUtils.isEmpty(bVar.m5564b())) {
                listGSYVideoPlayer.f34163aH.setText(bVar.m5564b());
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo5079a(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (gSYVideoPlayer != null) {
            ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYVideoPlayer;
            GSYVideoModel bVar = this.f34091f.get(this.f34092g);
            if (!TextUtils.isEmpty(bVar.m5564b())) {
                this.f34163aH.setText(bVar.m5564b());
            }
        }
        super.mo5079a(view, viewGroup, gSYVideoPlayer);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: u */
    public void mo4996u() {
        m5018aL();
        if (this.f34092g >= this.f34091f.size()) {
            super.mo4996u();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: t */
    public void mo4997t() {
        if (!m5113D()) {
            super.mo4997t();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: C */
    public void mo5034C() {
        super.mo5034C();
        if (this.f34236bo && this.f34092g < this.f34091f.size()) {
            mo5054a(this.f34156aA, 0);
            if (this.f34156aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f34156aA).m1938b();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo4998s() {
        super.mo4998s();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: h */
    public void mo4319h() {
        super.mo4319h();
        if (this.f34236bo && this.f34092g < this.f34091f.size()) {
            mo5054a((View) this.f34166aK, 8);
            mo5054a((View) this.f34164aI, 4);
            mo5054a((View) this.f34165aJ, 4);
            mo5054a(this.f34199ay, 8);
            mo5054a(this.f34156aA, 0);
            mo5054a(this.f34167aL, 4);
            mo5054a(this.f34160aE, 8);
            if (this.f34156aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f34156aA).m1938b();
            }
        }
    }

    /* renamed from: D */
    public boolean m5113D() {
        if (this.f34092g >= this.f34091f.size() - 1) {
            return false;
        }
        this.f34092g++;
        GSYVideoModel bVar = this.f34091f.get(this.f34092g);
        this.f34231bj = 0L;
        mo5109a(this.f34091f, this.f34233bl, this.f34092g, null, this.f34220bF, false);
        if (!TextUtils.isEmpty(bVar.m5564b())) {
            this.f34163aH.setText(bVar.m5564b());
        }
        mo4357U_();
        return true;
    }
}
