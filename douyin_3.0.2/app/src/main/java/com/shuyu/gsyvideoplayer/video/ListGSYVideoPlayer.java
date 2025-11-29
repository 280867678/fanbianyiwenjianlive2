package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.p294d.GSYVideoModel;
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
    protected List<GSYVideoModel> f30458f = new ArrayList();

    /* renamed from: g */
    protected int f30459g;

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
    public boolean mo5192a(List<GSYVideoModel> list, boolean z, int i) {
        return mo5190a(list, z, i, (File) null, new HashMap());
    }

    /* renamed from: a */
    public boolean mo5191a(List<GSYVideoModel> list, boolean z, int i, File file) {
        return mo5190a(list, z, i, file, new HashMap());
    }

    /* renamed from: a */
    public boolean mo5190a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map) {
        return mo5189a(list, z, i, file, map, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo5189a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map, boolean z2) {
        this.f30458f = list;
        this.f30459g = i;
        this.f30587bF = map;
        GSYVideoModel bVar = list.get(i);
        boolean a = mo4413a(bVar.m5645a(), z, file, bVar.m5643b(), z2);
        if (!TextUtils.isEmpty(bVar.m5643b())) {
            this.f30530aH.setText(bVar.m5643b());
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4419a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYBaseVideoPlayer;
        ListGSYVideoPlayer listGSYVideoPlayer2 = (ListGSYVideoPlayer) gSYBaseVideoPlayer2;
        listGSYVideoPlayer2.f30459g = listGSYVideoPlayer.f30459g;
        listGSYVideoPlayer2.f30458f = listGSYVideoPlayer.f30458f;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public GSYBaseVideoPlayer mo4423a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a = super.mo4423a(context, z, z2);
        if (a != null) {
            ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) a;
            GSYVideoModel bVar = this.f30458f.get(this.f30459g);
            if (!TextUtils.isEmpty(bVar.m5643b())) {
                listGSYVideoPlayer.f30530aH.setText(bVar.m5643b());
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo5158a(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (gSYVideoPlayer != null) {
            ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYVideoPlayer;
            GSYVideoModel bVar = this.f30458f.get(this.f30459g);
            if (!TextUtils.isEmpty(bVar.m5643b())) {
                this.f30530aH.setText(bVar.m5643b());
            }
        }
        super.mo5158a(view, viewGroup, gSYVideoPlayer);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: t */
    public void mo5080t() {
        m5103aL();
        if (this.f30459g >= this.f30458f.size()) {
            super.mo5080t();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo5081s() {
        if (!m5188z()) {
            super.mo5081s();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: o */
    public void mo5083o() {
        super.mo5083o();
        if (this.f30603bo && this.f30459g < this.f30458f.size()) {
            mo4446a(this.f30523aA, 0);
            if (this.f30523aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f30523aA).m1938b();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: r */
    public void mo5082r() {
        super.mo5082r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: p */
    public void mo4388p() {
        super.mo4388p();
        if (this.f30603bo && this.f30459g < this.f30458f.size()) {
            mo4446a((View) this.f30533aK, 8);
            mo4446a((View) this.f30531aI, 4);
            mo4446a((View) this.f30532aJ, 4);
            mo4446a(this.f30566ay, 8);
            mo4446a(this.f30523aA, 0);
            mo4446a(this.f30534aL, 4);
            mo4446a(this.f30527aE, 8);
            if (this.f30523aA instanceof ENDownloadView) {
                ((ENDownloadView) this.f30523aA).m1938b();
            }
        }
    }

    /* renamed from: z */
    public boolean m5188z() {
        if (this.f30459g >= this.f30458f.size() - 1) {
            return false;
        }
        this.f30459g++;
        GSYVideoModel bVar = this.f30458f.get(this.f30459g);
        this.f30598bj = 0L;
        mo5189a(this.f30458f, this.f30600bl, this.f30459g, null, this.f30587bF, false);
        if (!TextUtils.isEmpty(bVar.m5643b())) {
            this.f30530aH.setText(bVar.m5643b());
        }
        mo4441A();
        return true;
    }
}
