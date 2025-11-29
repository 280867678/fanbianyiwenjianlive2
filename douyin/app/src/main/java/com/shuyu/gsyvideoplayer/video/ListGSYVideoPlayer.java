package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.h.b;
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
    protected List<b> M2 = new ArrayList();
    protected int N2;

    public ListGSYVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void F() {
        super.F();
        if (this.K0 && this.N2 < this.M2.size()) {
            a(this.P1, 0);
            View view = this.P1;
            if (view instanceof ENDownloadView) {
                ((ENDownloadView) view).c();
            }
        }
    }

    public boolean Q0() {
        if (this.N2 >= this.M2.size() - 1) {
            return false;
        }
        this.N2++;
        b bVar = this.M2.get(this.N2);
        this.F0 = 0L;
        a(this.M2, this.H0, this.N2, null, this.b1, false);
        if (!TextUtils.isEmpty(bVar.a())) {
            this.W1.setText(bVar.a());
        }
        L();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void T() {
        super.T();
        if (this.K0 && this.N2 < this.M2.size()) {
            a((View) this.Z1, 8);
            a((View) this.X1, 4);
            a((View) this.Y1, 4);
            a(this.N1, 8);
            a(this.P1, 0);
            a(this.a2, 4);
            a(this.T1, 8);
            View view = this.P1;
            if (view instanceof ENDownloadView) {
                ((ENDownloadView) view).c();
            }
        }
    }

    public boolean a(List<b> list, boolean z, int i) {
        return a(list, z, i, (File) null, new HashMap());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void d() {
        H();
        if (this.N2 >= this.M2.size()) {
            super.d();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void g() {
        if (!Q0()) {
            super.g();
        }
    }

    public boolean a(List<b> list, boolean z, int i, File file) {
        return a(list, z, i, file, new HashMap());
    }

    public ListGSYVideoPlayer(Context context) {
        super(context);
    }

    public boolean a(List<b> list, boolean z, int i, File file, Map<String, String> map) {
        return a(list, z, i, file, map, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(List<b> list, boolean z, int i, File file, Map<String, String> map, boolean z2) {
        this.M2 = list;
        this.N2 = i;
        this.b1 = map;
        b bVar = list.get(i);
        boolean a2 = a(bVar.b(), z, file, bVar.a(), z2);
        if (!TextUtils.isEmpty(bVar.a())) {
            this.W1.setText(bVar.a());
        }
        return a2;
    }

    public ListGSYVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYBaseVideoPlayer;
        ListGSYVideoPlayer listGSYVideoPlayer2 = (ListGSYVideoPlayer) gSYBaseVideoPlayer2;
        listGSYVideoPlayer2.N2 = listGSYVideoPlayer.N2;
        listGSYVideoPlayer2.M2 = listGSYVideoPlayer.M2;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public GSYBaseVideoPlayer a(Context context, boolean z, boolean z2) {
        GSYBaseVideoPlayer a2 = super.a(context, z, z2);
        if (a2 != null) {
            ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) a2;
            b bVar = this.M2.get(this.N2);
            if (!TextUtils.isEmpty(bVar.a())) {
                listGSYVideoPlayer.W1.setText(bVar.a());
            }
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void a(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (gSYVideoPlayer != null) {
            ListGSYVideoPlayer listGSYVideoPlayer = (ListGSYVideoPlayer) gSYVideoPlayer;
            b bVar = this.M2.get(this.N2);
            if (!TextUtils.isEmpty(bVar.a())) {
                this.W1.setText(bVar.a());
            }
        }
        super.a(view, viewGroup, gSYVideoPlayer);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void a() {
        super.a();
    }
}
