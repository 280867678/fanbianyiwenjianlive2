package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.p294d.GSYVideoModel;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class GSYSampleADVideoPlayer extends ListGSYVideoPlayer {

    /* renamed from: a */
    protected View f30448a;

    /* renamed from: b */
    protected ViewGroup f30449b;

    /* renamed from: c */
    protected TextView f30450c;

    /* renamed from: d */
    protected boolean f30451d = false;

    /* renamed from: e */
    protected boolean f30452e = false;

    public GSYSampleADVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public GSYSampleADVideoPlayer(Context context) {
        super(context);
    }

    public GSYSampleADVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4424a(Context context) {
        super.mo4424a(context);
        this.f30448a = findViewById(C5633R.C5635id.jump_ad);
        this.f30450c = (TextView) findViewById(C5633R.C5635id.ad_time);
        this.f30449b = (ViewGroup) findViewById(C5633R.C5635id.widget_container);
        View view = this.f30448a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.GSYSampleADVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GSYSampleADVideoPlayer.this.m5188z();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5633R.C5636layout.video_layout_sample_ad;
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5192a(List<GSYVideoModel> list, boolean z, int i) {
        return mo5191a(list, z, i, (File) null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5191a(List<GSYVideoModel> list, boolean z, int i, File file) {
        return mo5190a(list, z, i, file, new HashMap());
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5190a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map) {
        return mo5189a(list, z, i, file, map, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5189a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map, boolean z2) {
        GSYVideoModel bVar = list.get(i);
        if (bVar instanceof C5684a) {
            C5684a aVar = (C5684a) bVar;
            boolean z3 = true;
            if (aVar.m5193d() && i < list.size() - 1) {
                return mo5189a(list, z, i + 1, file, map, z2);
            }
            if (aVar.m5194c() != C5684a.f30455b) {
                z3 = false;
            }
            this.f30451d = z3;
        }
        m5197n();
        return super.mo5189a(list, z, i, file, map, z2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: r */
    public void mo5082r() {
        super.mo5082r();
        this.f30452e = true;
        m5197n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    public void mo5177b() {
        if (this.f30566ay != null && (this.f30566ay instanceof ImageView)) {
            ImageView imageView = (ImageView) this.f30566ay;
            if (this.f30590bb == 2) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_pause_selector);
            } else if (this.f30590bb == 7) {
                imageView.setImageResource(C5633R.C5634drawable.video_click_play_selector);
            } else {
                imageView.setImageResource(C5633R.C5634drawable.video_click_play_selector);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: T_ */
    public void mo4448T_() {
        if (!this.f30451d) {
            super.mo4448T_();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5138a(float f, float f2, float f3) {
        if (!this.f30554am || !this.f30451d) {
            super.mo5138a(f, f2, f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5139a(float f, float f2) {
        if (f > this.f30522W || f2 > this.f30522W) {
            int f3 = CommonUtil.m5583f(getContext());
            if (!this.f30451d || f < this.f30522W || Math.abs(f3 - this.f30547af) <= this.f30543ab) {
                super.mo5139a(f, f2);
                return;
            }
            this.f30554am = true;
            this.f30520U = getCurrentPositionWhenPlaying();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: S_ */
    public void mo5140S_() {
        if (!this.f30554am || !this.f30451d) {
            super.mo5140S_();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4393g() {
        if (!this.f30452e || !this.f30451d) {
            super.mo4393g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4425a(int i, int i2, int i3, int i4) {
        super.mo4425a(i, i2, i3, i4);
        TextView textView = this.f30450c;
        if (textView != null && i3 > 0) {
            textView.setText("" + ((i4 / 1000) - (i3 / 1000)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4419a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer;
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer2 = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer2;
        gSYSampleADVideoPlayer2.f30451d = gSYSampleADVideoPlayer.f30451d;
        gSYSampleADVideoPlayer2.f30452e = gSYSampleADVideoPlayer.f30452e;
        gSYSampleADVideoPlayer2.m5197n();
    }

    /* renamed from: n */
    protected void m5197n() {
        View view = this.f30448a;
        int i = 8;
        boolean z = false;
        if (view != null) {
            view.setVisibility((!this.f30452e || !this.f30451d) ? 8 : 0);
        }
        TextView textView = this.f30450c;
        if (textView != null) {
            textView.setVisibility((!this.f30452e || !this.f30451d) ? 8 : 0);
        }
        ViewGroup viewGroup = this.f30449b;
        if (viewGroup != null) {
            if (!this.f30452e || !this.f30451d) {
                i = 0;
            }
            viewGroup.setVisibility(i);
        }
        if (this.f30532aJ != null) {
            this.f30532aJ.setBackgroundColor((!this.f30452e || !this.f30451d) ? getContext().getResources().getColor(C5633R.color.bottom_container_bg) : 0);
        }
        int i2 = 4;
        if (this.f30528aF != null) {
            this.f30528aF.setVisibility((!this.f30452e || !this.f30451d) ? 0 : 4);
        }
        if (this.f30529aG != null) {
            this.f30529aG.setVisibility((!this.f30452e || !this.f30451d) ? 0 : 4);
        }
        if (this.f30524aB != null) {
            SeekBar seekBar = this.f30524aB;
            if (!this.f30452e || !this.f30451d) {
                i2 = 0;
            }
            seekBar.setVisibility(i2);
            SeekBar seekBar2 = this.f30524aB;
            if (!this.f30452e || !this.f30451d) {
                z = true;
            }
            seekBar2.setEnabled(z);
        }
    }

    /* renamed from: a */
    public boolean m5200a(ArrayList<C5684a> arrayList, boolean z, int i) {
        return mo5192a((List<GSYVideoModel>) ((ArrayList) arrayList.clone()), z, i);
    }

    /* renamed from: a */
    public boolean m5199a(ArrayList<C5684a> arrayList, boolean z, int i, File file) {
        return mo5191a((List<GSYVideoModel>) ((ArrayList) arrayList.clone()), z, i, file);
    }

    /* renamed from: a */
    public boolean m5198a(ArrayList<C5684a> arrayList, boolean z, int i, File file, Map<String, String> map) {
        return mo5190a((List<GSYVideoModel>) ((ArrayList) arrayList.clone()), z, i, file, map);
    }

    /* renamed from: com.shuyu.gsyvideoplayer.video.GSYSampleADVideoPlayer$a */
    /* loaded from: classes2.dex */
    public static class C5684a extends GSYVideoModel {

        /* renamed from: a */
        public static int f30454a = 0;

        /* renamed from: b */
        public static int f30455b = 1;

        /* renamed from: c */
        private int f30456c;

        /* renamed from: d */
        private boolean f30457d;

        public C5684a(String str, String str2, int i) {
            this(str, str2, i, false);
        }

        public C5684a(String str, String str2, int i, boolean z) {
            super(str, str2);
            this.f30456c = f30454a;
            this.f30456c = i;
            this.f30457d = z;
        }

        /* renamed from: c */
        public int m5194c() {
            return this.f30456c;
        }

        /* renamed from: a */
        public void m5196a(int i) {
            this.f30456c = i;
        }

        /* renamed from: d */
        public boolean m5193d() {
            return this.f30457d;
        }

        /* renamed from: a */
        public void m5195a(boolean z) {
            this.f30457d = z;
        }
    }
}
