package com.shuyu.gsyvideoplayer.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.p323d.GSYVideoModel;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class GSYSampleADVideoPlayer extends ListGSYVideoPlayer {

    /* renamed from: a */
    protected View f34081a;

    /* renamed from: b */
    protected ViewGroup f34082b;

    /* renamed from: c */
    protected TextView f34083c;

    /* renamed from: d */
    protected boolean f34084d = false;

    /* renamed from: e */
    protected boolean f34085e = false;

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
    public void mo4351a(Context context) {
        super.mo4351a(context);
        this.f34081a = findViewById(C6705R.C6707id.jump_ad);
        this.f34083c = (TextView) findViewById(C6705R.C6707id.ad_time);
        this.f34082b = (ViewGroup) findViewById(C6705R.C6707id.widget_container);
        View view = this.f34081a;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.GSYSampleADVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GSYSampleADVideoPlayer.this.m5113D();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C6705R.C6708layout.video_layout_sample_ad;
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5112a(List<GSYVideoModel> list, boolean z, int i) {
        return mo5111a(list, z, i, (File) null);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5111a(List<GSYVideoModel> list, boolean z, int i, File file) {
        return mo5110a(list, z, i, file, new HashMap());
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5110a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map) {
        return mo5109a(list, z, i, file, map, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer
    /* renamed from: a */
    public boolean mo5109a(List<GSYVideoModel> list, boolean z, int i, File file, Map<String, String> map, boolean z2) {
        GSYVideoModel bVar = list.get(i);
        if (bVar instanceof C6756a) {
            C6756a aVar = (C6756a) bVar;
            boolean z3 = true;
            if (aVar.m5114d() && i < list.size() - 1) {
                return mo5109a(list, z, i + 1, file, map, z2);
            }
            if (aVar.m5115c() != C6756a.f34088b) {
                z3 = false;
            }
            this.f34084d = z3;
        }
        m5121B();
        return super.mo5109a(list, z, i, file, map, z2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo4998s() {
        super.mo4998s();
        this.f34085e = true;
        m5121B();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    /* renamed from: b */
    protected void mo5098b() {
        if (this.f34199ay != null && (this.f34199ay instanceof ImageView)) {
            ImageView imageView = (ImageView) this.f34199ay;
            if (this.f34223bb == 2) {
                imageView.setImageResource(C6705R.C6706drawable.video_click_pause_selector);
            } else if (this.f34223bb == 7) {
                imageView.setImageResource(C6705R.C6706drawable.video_click_play_selector);
            } else {
                imageView.setImageResource(C6705R.C6706drawable.video_click_play_selector);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: W_ */
    public void mo5058W_() {
        if (!this.f34084d) {
            super.mo5058W_();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5056a(float f, float f2, float f3) {
        if (!this.f34187am || !this.f34084d) {
            super.mo5056a(f, f2, f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo5057a(float f, float f2) {
        if (f > this.f34155W || f2 > this.f34155W) {
            int f3 = CommonUtil.m5504f(getContext());
            if (!this.f34084d || f < this.f34155W || Math.abs(f3 - this.f34180af) <= this.f34176ab) {
                super.mo5057a(f, f2);
                return;
            }
            this.f34187am = true;
            this.f34153U = getCurrentPositionWhenPlaying();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: V_ */
    public void mo5059V_() {
        if (!this.f34187am || !this.f34084d) {
            super.mo5059V_();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: g */
    public void mo4320g() {
        if (!this.f34085e || !this.f34084d) {
            super.mo4320g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: a */
    public void mo4352a(int i, int i2, int i3, int i4) {
        super.mo4352a(i, i2, i3, i4);
        TextView textView = this.f34083c;
        if (textView != null && i3 > 0) {
            textView.setText("" + ((i4 / 1000) - (i3 / 1000)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.ListGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        super.mo4346a(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer;
        GSYSampleADVideoPlayer gSYSampleADVideoPlayer2 = (GSYSampleADVideoPlayer) gSYBaseVideoPlayer2;
        gSYSampleADVideoPlayer2.f34084d = gSYSampleADVideoPlayer.f34084d;
        gSYSampleADVideoPlayer2.f34085e = gSYSampleADVideoPlayer.f34085e;
        gSYSampleADVideoPlayer2.m5121B();
    }

    /* renamed from: B */
    protected void m5121B() {
        View view = this.f34081a;
        int i = 8;
        boolean z = false;
        if (view != null) {
            view.setVisibility((!this.f34085e || !this.f34084d) ? 8 : 0);
        }
        TextView textView = this.f34083c;
        if (textView != null) {
            textView.setVisibility((!this.f34085e || !this.f34084d) ? 8 : 0);
        }
        ViewGroup viewGroup = this.f34082b;
        if (viewGroup != null) {
            if (!this.f34085e || !this.f34084d) {
                i = 0;
            }
            viewGroup.setVisibility(i);
        }
        if (this.f34165aJ != null) {
            this.f34165aJ.setBackgroundColor((!this.f34085e || !this.f34084d) ? getContext().getResources().getColor(C6705R.color.bottom_container_bg) : 0);
        }
        int i2 = 4;
        if (this.f34161aF != null) {
            this.f34161aF.setVisibility((!this.f34085e || !this.f34084d) ? 0 : 4);
        }
        if (this.f34162aG != null) {
            this.f34162aG.setVisibility((!this.f34085e || !this.f34084d) ? 0 : 4);
        }
        if (this.f34157aB != null) {
            SeekBar seekBar = this.f34157aB;
            if (!this.f34085e || !this.f34084d) {
                i2 = 0;
            }
            seekBar.setVisibility(i2);
            SeekBar seekBar2 = this.f34157aB;
            if (!this.f34085e || !this.f34084d) {
                z = true;
            }
            seekBar2.setEnabled(z);
        }
    }

    /* renamed from: a */
    public boolean m5120a(ArrayList<C6756a> arrayList, boolean z, int i) {
        return mo5112a((List<GSYVideoModel>) ((ArrayList) arrayList.clone()), z, i);
    }

    /* renamed from: a */
    public boolean m5119a(ArrayList<C6756a> arrayList, boolean z, int i, File file) {
        return mo5111a((List<GSYVideoModel>) ((ArrayList) arrayList.clone()), z, i, file);
    }

    /* renamed from: a */
    public boolean m5118a(ArrayList<C6756a> arrayList, boolean z, int i, File file, Map<String, String> map) {
        return mo5110a((List<GSYVideoModel>) ((ArrayList) arrayList.clone()), z, i, file, map);
    }

    /* renamed from: com.shuyu.gsyvideoplayer.video.GSYSampleADVideoPlayer$a */
    /* loaded from: classes2.dex */
    public static class C6756a extends GSYVideoModel {

        /* renamed from: a */
        public static int f34087a = 0;

        /* renamed from: b */
        public static int f34088b = 1;

        /* renamed from: c */
        private int f34089c;

        /* renamed from: d */
        private boolean f34090d;

        public C6756a(String str, String str2, int i) {
            this(str, str2, i, false);
        }

        public C6756a(String str, String str2, int i, boolean z) {
            super(str, str2);
            this.f34089c = f34087a;
            this.f34089c = i;
            this.f34090d = z;
        }

        /* renamed from: c */
        public int m5115c() {
            return this.f34089c;
        }

        /* renamed from: a */
        public void m5117a(int i) {
            this.f34089c = i;
        }

        /* renamed from: d */
        public boolean m5114d() {
            return this.f34090d;
        }

        /* renamed from: a */
        public void m5116a(boolean z) {
            this.f34090d = z;
        }
    }
}
