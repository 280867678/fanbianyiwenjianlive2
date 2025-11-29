package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class GSYSampleADVideoPlayer extends ListGSYVideoPlayer {
    protected View O2;
    protected ViewGroup P2;
    protected TextView Q2;
    protected boolean R2 = false;
    protected boolean S2 = false;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYSampleADVideoPlayer.this.Q0();
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends com.shuyu.gsyvideoplayer.h.b {
        public static int e = 0;
        public static int f = 1;

        /* renamed from: c  reason: collision with root package name */
        private int f9579c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f9580d;

        public b(String str, String str2, int i) {
            this(str, str2, i, false);
        }

        public void a(int i) {
            this.f9579c = i;
        }

        public int c() {
            return this.f9579c;
        }

        public boolean d() {
            return this.f9580d;
        }

        public b(String str, String str2, int i, boolean z) {
            super(str, str2);
            this.f9579c = e;
            this.f9579c = i;
            this.f9580d = z;
        }

        public void a(boolean z) {
            this.f9580d = z;
        }
    }

    public GSYSampleADVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void P0() {
        View view = this.N1;
        if (view != null && (view instanceof ImageView)) {
            ImageView imageView = (ImageView) view;
            int i = this.x0;
            if (i == 2) {
                imageView.setImageResource(R.drawable.video_click_pause_selector);
            } else if (i == 7) {
                imageView.setImageResource(R.drawable.video_click_play_selector);
            } else {
                imageView.setImageResource(R.drawable.video_click_play_selector);
            }
        }
    }

    protected void R0() {
        View view = this.O2;
        int i = 8;
        boolean z = false;
        if (view != null) {
            view.setVisibility((!this.S2 || !this.R2) ? 8 : 0);
        }
        TextView textView = this.Q2;
        if (textView != null) {
            textView.setVisibility((!this.S2 || !this.R2) ? 8 : 0);
        }
        ViewGroup viewGroup = this.P2;
        if (viewGroup != null) {
            if (!this.S2 || !this.R2) {
                i = 0;
            }
            viewGroup.setVisibility(i);
        }
        if (this.Y1 != null) {
            this.Y1.setBackgroundColor((!this.S2 || !this.R2) ? getContext().getResources().getColor(R.color.bottom_container_bg) : 0);
        }
        TextView textView2 = this.U1;
        int i2 = 4;
        if (textView2 != null) {
            textView2.setVisibility((!this.S2 || !this.R2) ? 0 : 4);
        }
        TextView textView3 = this.V1;
        if (textView3 != null) {
            textView3.setVisibility((!this.S2 || !this.R2) ? 0 : 4);
        }
        SeekBar seekBar = this.Q1;
        if (seekBar != null) {
            if (!this.S2 || !this.R2) {
                i2 = 0;
            }
            seekBar.setVisibility(i2);
            SeekBar seekBar2 = this.Q1;
            if (!this.S2 || !this.R2) {
                z = true;
            }
            seekBar2.setEnabled(z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean a(List<com.shuyu.gsyvideoplayer.h.b> list, boolean z, int i) {
        return a(list, z, i, (File) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        super.b(context);
        this.O2 = findViewById(R.id.jump_ad);
        this.Q2 = (TextView) findViewById(R.id.ad_time);
        this.P2 = (ViewGroup) findViewById(R.id.widget_container);
        View view = this.O2;
        if (view != null) {
            view.setOnClickListener(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void d0() {
        if (!this.S2 || !this.R2) {
            super.d0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.video_layout_sample_ad;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void s0() {
        if (!this.R2) {
            super.s0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void t0() {
        if (!this.B1 || !this.R2) {
            super.t0();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean a(List<com.shuyu.gsyvideoplayer.h.b> list, boolean z, int i, File file) {
        return a(list, z, i, file, new HashMap());
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean a(List<com.shuyu.gsyvideoplayer.h.b> list, boolean z, int i, File file, Map<String, String> map) {
        return a(list, z, i, file, map, true);
    }

    public GSYSampleADVideoPlayer(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    public boolean a(List<com.shuyu.gsyvideoplayer.h.b> list, boolean z, int i, File file, Map<String, String> map, boolean z2) {
        com.shuyu.gsyvideoplayer.h.b bVar = list.get(i);
        if (bVar instanceof b) {
            b bVar2 = (b) bVar;
            boolean z3 = true;
            if (bVar2.d() && i < list.size() - 1) {
                return a(list, z, i + 1, file, map, z2);
            }
            if (bVar2.c() != b.f) {
                z3 = false;
            }
            this.R2 = z3;
        }
        R0();
        return super.a(list, z, i, file, map, z2);
    }

    public GSYSampleADVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void b(float f, float f2) {
        int i = this.o1;
        if (f > i || f2 > i) {
            int d2 = com.shuyu.gsyvideoplayer.k.b.d(getContext());
            if (!this.R2 || f < this.o1 || Math.abs(d2 - this.u1) <= this.q1) {
                super.b(f, f2);
                return;
            }
            this.B1 = true;
            this.m1 = getCurrentPositionWhenPlaying();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void a() {
        super.a();
        this.S2 = true;
        R0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(float f, float f2, float f3) {
        if (!this.B1 || !this.R2) {
            super.a(f, f2, f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void a(int i, int i2, int i3, int i4) {
        super.a(i, i2, i3, i4);
        TextView textView = this.Q2;
        if (textView != null && i3 > 0) {
            textView.setText("" + ((i4 / 1000) - (i3 / 1000)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer;
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer2 = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer2;
        gSYSampleADVideoPlayer2.R2 = gSYSampleADVideoPlayer.R2;
        gSYSampleADVideoPlayer2.S2 = gSYSampleADVideoPlayer.S2;
        gSYSampleADVideoPlayer2.R0();
    }

    public boolean a(ArrayList<b> arrayList, boolean z, int i) {
        return a((List<com.shuyu.gsyvideoplayer.h.b>) ((ArrayList) arrayList.clone()), z, i);
    }

    public boolean a(ArrayList<b> arrayList, boolean z, int i, File file) {
        return a((List<com.shuyu.gsyvideoplayer.h.b>) ((ArrayList) arrayList.clone()), z, i, file);
    }

    public boolean a(ArrayList<b> arrayList, boolean z, int i, File file, Map<String, String> map) {
        return a((List<com.shuyu.gsyvideoplayer.h.b>) ((ArrayList) arrayList.clone()), z, i, file, map);
    }
}
