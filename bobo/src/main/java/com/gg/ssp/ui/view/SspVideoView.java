package com.gg.ssp.ui.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.gg.ssp.R;
import com.gg.ssp.a.g;
import com.gg.ssp.a.l;
import com.gg.ssp.config.d;
import com.gg.ssp.config.h;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.ui.widget.SspRoundProgressBar;
import com.gg.ssp.video.a.b;
import com.gg.ssp.video.a.f;
import com.gg.ssp.video.videoview.b.a;
import com.gg.ssp.video.videoview.c.c;
import com.gg.ssp.video.videoview.widget.BaseVideoView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SspVideoView extends FrameLayout implements b, com.gg.ssp.video.videoview.c.b, c {
    private SspEntity.BidsBean A;
    private boolean B;
    private boolean C;
    private Map<String, List<String>> D;
    private BaseVideoView a;
    private ImageView b;
    private ProgressBar c;
    private SspRoundProgressBar d;
    private ImageView e;
    private boolean f;
    private boolean g;
    private f h;
    private boolean i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private int n;
    private boolean o;
    private SspSimpleCallback p;
    private List<View> q;
    private long r;
    private long s;
    private String t;
    private boolean u;
    private int v;
    private int w;
    private boolean x;
    private boolean y;
    private boolean z;

    @Override // com.gg.ssp.video.a.b
    public void a(Throwable th) {
    }

    public SspVideoView(Context context) {
        this(context, null);
    }

    public SspVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SspVideoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.k = false;
        this.l = false;
        this.m = true;
        this.o = false;
        this.x = false;
        m();
    }

    private void m() {
        this.a = new BaseVideoView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.a, layoutParams);
        this.b = new ImageView(getContext());
        this.b.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        addView(this.b, layoutParams2);
        this.c = new ProgressBar(getContext());
        this.c.setIndeterminateDrawable(getResources().getDrawable(R.drawable.ssp_loading_anim));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(g.a(35.0f), g.a(15.0f));
        layoutParams3.gravity = 17;
        addView(this.c, layoutParams3);
        this.d = new SspRoundProgressBar(getContext());
        this.d.setRoundWidth(g.b(3.0f));
        this.d.setMax(70);
        this.d.setVisibility(8);
        int a2 = g.a(45.0f);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(a2, a2);
        layoutParams4.gravity = 17;
        addView(this.d, layoutParams4);
        this.a.setOnErrorEventListener(this);
        this.a.setOnPlayerEventListener(this);
    }

    public void a(View view) {
        if (this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(view);
    }

    public void a() {
        this.g = true;
        this.f = l.a(getContext());
    }

    public void setSspSimpleCallback(SspSimpleCallback sspSimpleCallback) {
        this.p = sspSimpleCallback;
    }

    public void a(String str, long j2) {
        n();
        this.h = d.a().b();
        this.h.a(this, str);
        b(this.h.a(str, j2));
        q();
        List<View> list = this.q;
        if (list != null) {
            for (View view : list) {
                view.setVisibility(8);
            }
        }
    }

    public void setImageUrl(String str) {
        this.t = str;
    }

    @Override // com.gg.ssp.video.a.b
    public void a(File file, String str, int i2) {
        SspRoundProgressBar sspRoundProgressBar = this.d;
        if (sspRoundProgressBar != null) {
            if (!this.u && sspRoundProgressBar.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
            ProgressBar progressBar = this.c;
            if (!(progressBar == null || progressBar.getVisibility() == 8)) {
                this.c.setVisibility(8);
            }
            this.d.setProgress(i2);
        }
    }

    private void n() {
        this.i = false;
        this.k = false;
        this.l = false;
        this.m = true;
        this.o = false;
        this.n = 0;
        this.j = 0;
        this.r = 0;
        this.s = 0;
    }

    private void b(String str) {
        if (!this.g) {
            c(str);
        } else if (this.f) {
            c(str);
        } else if (this.e == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.e = new ImageView(getContext());
            this.e.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setBackgroundResource(R.drawable.ssp_shape_trans_gray_bg);
            this.e.setImageResource(R.drawable.ssp_video_play);
            this.e.setOnClickListener(new d(this, str));
            addView(this.e, layoutParams);
        }
    }

    /* access modifiers changed from: private */
    public void c(String str) {
        ImageView imageView = this.e;
        if (!(imageView == null || imageView.getVisibility() == 8)) {
            this.e.setVisibility(8);
        }
        try {
            a aVar = new a();
            aVar.a(str);
            this.a.setDataSource(aVar);
            this.a.c();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setVolume(boolean z2) {
        a(z2, true);
    }

    public void a(boolean z2, boolean z3) {
        try {
            if (this.a == null) {
                return;
            }
            if (z2) {
                if (this.s == 0) {
                    this.s = System.currentTimeMillis();
                }
                this.a.a(1.0f, 1.0f);
                if (z3 && this.p != null) {
                    this.p.onVideoVolumeUnMute();
                    a("video_unmute");
                    return;
                }
                return;
            }
            if (this.r == 0) {
                this.r = System.currentTimeMillis();
            }
            this.a.a(0.0f, 0.0f);
            if (z3 && this.p != null) {
                this.p.onVideoVolumeMute();
                a("video_mute");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public long getMuteTime() {
        return this.r;
    }

    public long getUnMuteTime() {
        return this.s;
    }

    private void o() {
        this.u = true;
        ProgressBar progressBar = this.c;
        if (!(progressBar == null || progressBar.getVisibility() == 8)) {
            this.c.setVisibility(8);
        }
        SspRoundProgressBar sspRoundProgressBar = this.d;
        if (!(sspRoundProgressBar == null || sspRoundProgressBar.getVisibility() == 8)) {
            this.d.setVisibility(8);
        }
        ImageView imageView = this.b;
        if (imageView != null && imageView.getVisibility() != 8) {
            this.b.setVisibility(8);
        }
    }

    @Override // com.gg.ssp.video.videoview.c.b
    public void a(int i2, Bundle bundle) {
        SspSimpleCallback sspSimpleCallback = this.p;
        if (sspSimpleCallback != null) {
            sspSimpleCallback.onVideoError(i2, bundle.toString());
        }
        BaseVideoView baseVideoView = this.a;
        if (baseVideoView != null) {
            baseVideoView.f();
        }
    }

    @Override // com.gg.ssp.video.videoview.c.c
    public void b(int i2, Bundle bundle) {
        switch (i2) {
            case -99019:
                this.k = true;
                if (!this.l) {
                    int i3 = bundle.getInt("int_arg1");
                    int i4 = bundle.getInt("int_arg2");
                    SspSimpleCallback sspSimpleCallback = this.p;
                    if (sspSimpleCallback != null) {
                        sspSimpleCallback.onVideoCountdown(i3, String.valueOf((i4 - i3) / 1000));
                    }
                    r();
                    return;
                }
                return;
            case -99016:
                p();
                o();
                return;
            case -99015:
                this.k = true;
                o();
                SspSimpleCallback sspSimpleCallback2 = this.p;
                if (sspSimpleCallback2 != null) {
                    sspSimpleCallback2.onVideoStart();
                }
                if (!this.o) {
                    a("video_start_auto");
                    return;
                }
                return;
            case -99006:
            default:
                return;
        }
    }

    private void p() {
        List<View> list = this.q;
        if (list != null) {
            for (View view : list) {
                view.setVisibility(0);
                ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(600L).start();
            }
        }
        SspSimpleCallback sspSimpleCallback = this.p;
        if (sspSimpleCallback != null) {
            sspSimpleCallback.onVideoCompleteGone();
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            if (imageView.getVisibility() != 0) {
                this.b.setVisibility(0);
            }
            q();
        }
        this.l = true;
        SspSimpleCallback sspSimpleCallback2 = this.p;
        if (sspSimpleCallback2 != null) {
            sspSimpleCallback2.onVideoComplete();
            this.p.onVideoReward();
        }
        a("video_over_play");
    }

    private void q() {
        if (!this.B && !TextUtils.isEmpty(this.t)) {
            com.gg.ssp.net.c.a(this.t, this.b);
        }
    }

    public int getDuration() {
        try {
            if (this.a != null) {
                return this.a.getDuration();
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public int getCurDuration() {
        try {
            if (this.a != null) {
                return this.a.getCurrentPosition();
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public boolean b() {
        BaseVideoView baseVideoView = this.a;
        if (baseVideoView != null) {
            return baseVideoView.b();
        }
        return false;
    }

    public boolean c() {
        return this.i;
    }

    public boolean d() {
        return this.l;
    }

    public int getPauseCount() {
        return this.j;
    }

    private int getPauseRepalyTime() {
        return this.w;
    }

    public boolean e() {
        return this.g && !this.f;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (this.k && !this.l) {
            if (i2 == 0) {
                if (this.x) {
                    this.x = false;
                    t();
                }
            } else if (!this.x) {
                this.x = true;
                s();
            }
        }
    }

    public void f() {
        BaseVideoView baseVideoView = this.a;
        if (baseVideoView != null) {
            baseVideoView.g();
        }
    }

    public void g() {
        s();
    }

    public void h() {
        t();
    }

    private void r() {
        if (!this.B && !this.x) {
            if (l()) {
                s();
            } else {
                t();
            }
        }
    }

    private void s() {
        if (this.k && !this.l && !this.y) {
            u();
        }
    }

    private void t() {
        if (this.k && !this.l && !l() && this.y) {
            v();
        }
    }

    private void u() {
        this.y = true;
        BaseVideoView baseVideoView = this.a;
        if (baseVideoView != null && baseVideoView.getState() != 6) {
            if (this.a.a()) {
                this.a.d();
            } else {
                this.a.f();
            }
            this.i = true;
            this.j++;
            if (this.j >= 2) {
                this.j = 2;
            }
            SspSimpleCallback sspSimpleCallback = this.p;
            if (sspSimpleCallback != null) {
                sspSimpleCallback.onVideoPause();
            }
            if (this.n == 1) {
                this.m = false;
            }
            this.n++;
            this.v = getCurDuration() / 1000;
            a("video_pause");
        }
    }

    private void v() {
        this.y = false;
        BaseVideoView baseVideoView = this.a;
        if (baseVideoView != null && baseVideoView.getState() != 6) {
            if (this.a.a()) {
                this.a.e();
            } else {
                this.a.a(getCurDuration());
            }
            this.w = this.v;
        }
    }

    public void i() {
        this.l = true;
        BaseVideoView baseVideoView = this.a;
        if (baseVideoView != null) {
            baseVideoView.h();
        }
        List<View> list = this.q;
        if (list != null) {
            list.clear();
            this.q = null;
        }
        f fVar = this.h;
        if (fVar != null) {
            fVar.a(this);
        }
    }

    public void a(SspEntity.BidsBean bidsBean, boolean z2, boolean z3) {
        this.A = bidsBean;
        this.B = z2;
        this.C = z3;
    }

    /* access modifiers changed from: protected */
    public void a(String str) {
        String str2;
        int i2;
        String str3;
        String str4;
        CharSequence charSequence;
        String str5;
        CharSequence charSequence2;
        String str6;
        CharSequence charSequence3;
        String str7;
        CharSequence charSequence4;
        String str8;
        CharSequence charSequence5;
        String str9;
        CharSequence charSequence6;
        String str10;
        CharSequence charSequence7;
        String str11;
        CharSequence charSequence8;
        String str12;
        CharSequence charSequence9;
        String str13;
        String str14;
        CharSequence charSequence10;
        CharSequence charSequence11;
        com.gg.ssp.a.d.a("===event====" + str);
        try {
            String str15 = "2";
            String str16 = this.B ? str15 : "1";
            int duration = getDuration() / 1000;
            try {
                if (this.D == null && this.A != null) {
                    this.D = d.a(this.A, this.C);
                    if (this.A.getNativeX() != null) {
                        duration = d.b(this.A.getNativeX().getAssets());
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            String valueOf = getCurDuration() != 0 ? String.valueOf(getCurDuration() / 1000) : "0";
            if (this.D != null && this.D.size() > 0) {
                ArrayList arrayList = null;
                List<String> list = this.D.get(str);
                if (list != null && list.size() > 0) {
                    arrayList = new ArrayList();
                    for (String str17 : list) {
                        String replace = str17.replace("__VIDEO_TIME__", String.valueOf(duration)).replace("__SCENE__", str16);
                        if (e()) {
                            str2 = str15;
                        } else {
                            str2 = "1";
                        }
                        String replace2 = replace.replace("__BEAVIOR__", str2).replace("__STATUS__", "0");
                        if ("video_start_auto".equals(str) || "video_start".equals(str)) {
                            str3 = str16;
                            i2 = duration;
                            str4 = replace2.replace("__BEGIN_TIME__", "0").replace("__END_TIME__", "0").replace("__TYPE__", "1").replace("__PLAY_FIRST_FRAME__", "1").replace("__PLAY_LAST_FRAME__", "0");
                            if (this.A != null && !this.z) {
                                this.z = true;
                                SspEntity.BidsBean.NativeBean nativeX = this.A.getNativeX();
                                if (nativeX != null) {
                                    h.a().a(nativeX.getImptrackers());
                                }
                            }
                        } else if ("video_pause".equals(str)) {
                            if (this.m) {
                                str3 = str16;
                                str14 = "0";
                            } else {
                                str14 = String.valueOf(getPauseRepalyTime());
                                str3 = str16;
                            }
                            String valueOf2 = String.valueOf(valueOf);
                            i2 = duration;
                            if (this.m) {
                                charSequence10 = "1";
                            } else {
                                charSequence10 = "0";
                            }
                            String replace3 = replace2.replace("__BEGIN_TIME__", str14).replace("__END_TIME__", valueOf2).replace("__TYPE__", String.valueOf(getPauseCount())).replace("__PLAY_FIRST_FRAME__", charSequence10);
                            if (d()) {
                                charSequence11 = "1";
                            } else {
                                charSequence11 = "0";
                            }
                            str4 = replace3.replace("__PLAY_LAST_FRAME__", charSequence11);
                        } else {
                            str3 = str16;
                            i2 = duration;
                            if ("video_over_play".equals(str)) {
                                if (c()) {
                                    str12 = String.valueOf(getPauseRepalyTime());
                                } else {
                                    str12 = "0";
                                }
                                String valueOf3 = String.valueOf(valueOf);
                                if (c()) {
                                    charSequence9 = "0";
                                } else {
                                    charSequence9 = "1";
                                }
                                String replace4 = replace2.replace("__BEGIN_TIME__", str12).replace("__END_TIME__", valueOf3);
                                if (c()) {
                                    str13 = str15;
                                } else {
                                    str13 = "1";
                                }
                                str4 = replace4.replace("__TYPE__", str13).replace("__PLAY_FIRST_FRAME__", charSequence9).replace("__PLAY_LAST_FRAME__", "1");
                            } else if ("video_close".equals(str)) {
                                if (c()) {
                                    str10 = String.valueOf(getPauseRepalyTime());
                                } else {
                                    str10 = "0";
                                }
                                String valueOf4 = String.valueOf(valueOf);
                                if (c()) {
                                    charSequence7 = "0";
                                } else {
                                    charSequence7 = "1";
                                }
                                String replace5 = replace2.replace("__BEGIN_TIME__", str10).replace("__END_TIME__", valueOf4);
                                if (c()) {
                                    str11 = str15;
                                } else {
                                    str11 = "1";
                                }
                                String replace6 = replace5.replace("__TYPE__", str11).replace("__PLAY_FIRST_FRAME__", charSequence7);
                                if (d()) {
                                    charSequence8 = "1";
                                } else {
                                    charSequence8 = "0";
                                }
                                str4 = replace6.replace("__PLAY_LAST_FRAME__", charSequence8);
                            } else if ("video_mute".equals(str)) {
                                if (c()) {
                                    str8 = String.valueOf(getPauseRepalyTime());
                                } else {
                                    str8 = "0";
                                }
                                if (c()) {
                                    charSequence5 = "0";
                                } else {
                                    charSequence5 = "1";
                                }
                                String replace7 = replace2.replace("__BEGIN_TIME__", str8).replace("__END_TIME__", "0").replace("__STARTTIME__", String.valueOf(getMuteTime()));
                                if (c()) {
                                    str9 = str15;
                                } else {
                                    str9 = "1";
                                }
                                String replace8 = replace7.replace("__TYPE__", str9).replace("__PLAY_FIRST_FRAME__", charSequence5);
                                if (d()) {
                                    charSequence6 = "1";
                                } else {
                                    charSequence6 = "0";
                                }
                                str4 = replace8.replace("__PLAY_LAST_FRAME__", charSequence6);
                            } else if ("video_unmute".equals(str)) {
                                if (c()) {
                                    str6 = String.valueOf(getPauseRepalyTime());
                                } else {
                                    str6 = "0";
                                }
                                if (c()) {
                                    charSequence3 = "0";
                                } else {
                                    charSequence3 = "1";
                                }
                                String replace9 = replace2.replace("__BEGIN_TIME__", str6).replace("__END_TIME__", "0");
                                if (c()) {
                                    str7 = str15;
                                } else {
                                    str7 = "1";
                                }
                                String replace10 = replace9.replace("__TYPE__", str7).replace("__PLAY_FIRST_FRAME__", charSequence3).replace("__STARTTIME__", String.valueOf(getUnMuteTime()));
                                if (d()) {
                                    charSequence4 = "1";
                                } else {
                                    charSequence4 = "0";
                                }
                                str4 = replace10.replace("__PLAY_LAST_FRAME__", charSequence4);
                            } else {
                                if (c()) {
                                    charSequence = "0";
                                } else {
                                    charSequence = "1";
                                }
                                if (c()) {
                                    str5 = str15;
                                } else {
                                    str5 = "1";
                                }
                                String replace11 = replace2.replace("__TYPE__", str5).replace("__PLAY_FIRST_FRAME__", charSequence);
                                if (d()) {
                                    charSequence2 = "1";
                                } else {
                                    charSequence2 = "0";
                                }
                                str4 = replace11.replace("__PLAY_LAST_FRAME__", charSequence2);
                            }
                        }
                        arrayList.add(str4);
                        str15 = str15;
                        str16 = str3;
                        duration = i2;
                    }
                }
                if (!(TextUtils.isEmpty(str) || arrayList == null || arrayList.size() <= 0)) {
                    h.a().a(arrayList);
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void j() {
        a(FreeSpaceBox.TYPE);
    }

    public void k() {
        a("video_close");
    }

    /* access modifiers changed from: protected */
    public boolean l() {
        Rect rect = new Rect();
        boolean globalVisibleRect = getGlobalVisibleRect(rect);
        if (globalVisibleRect) {
            double measuredWidth = (double) getMeasuredWidth();
            Double.isNaN(measuredWidth);
            if (((double) rect.width()) >= measuredWidth * 0.7d) {
                double height = (double) rect.height();
                double measuredHeight = (double) getMeasuredHeight();
                Double.isNaN(measuredHeight);
                if (height >= measuredHeight * 0.7d) {
                    return !globalVisibleRect;
                }
            }
        }
        return true;
    }
}
