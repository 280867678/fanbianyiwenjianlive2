package com.shuyu.gsyvideoplayer.p325f;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.transitionseverywhere.C6878k;
import java.io.File;
import java.util.Map;

@Deprecated
/* renamed from: com.shuyu.gsyvideoplayer.f.i */
/* loaded from: classes2.dex */
public class ListVideoUtil {

    /* renamed from: c */
    private StandardGSYVideoPlayer f33852c;

    /* renamed from: d */
    private ViewGroup f33853d;

    /* renamed from: e */
    private ViewGroup f33854e;

    /* renamed from: f */
    private ViewGroup.LayoutParams f33855f;

    /* renamed from: g */
    private OrientationUtils f33856g;

    /* renamed from: h */
    private VideoAllCallBack f33857h;

    /* renamed from: i */
    private String f33858i;

    /* renamed from: j */
    private Context f33859j;

    /* renamed from: k */
    private File f33860k;

    /* renamed from: l */
    private String f33861l;

    /* renamed from: m */
    private Map<String, String> f33862m;

    /* renamed from: p */
    private int f33865p;

    /* renamed from: q */
    private boolean f33866q;

    /* renamed from: r */
    private boolean f33867r;

    /* renamed from: s */
    private boolean f33868s;

    /* renamed from: t */
    private boolean f33869t;

    /* renamed from: u */
    private boolean f33870u;

    /* renamed from: x */
    private int[] f33873x;

    /* renamed from: y */
    private int[] f33874y;

    /* renamed from: b */
    private String f33851b = "NULL";

    /* renamed from: n */
    private int f33863n = -1;

    /* renamed from: o */
    private int f33864o = 1;

    /* renamed from: v */
    private boolean f33871v = true;

    /* renamed from: w */
    private boolean f33872w = true;

    /* renamed from: a */
    protected boolean f33850a = true;

    /* renamed from: z */
    private boolean f33875z = true;

    /* renamed from: A */
    private boolean f33847A = true;

    /* renamed from: B */
    private boolean f33848B = true;

    /* renamed from: C */
    private Handler f33849C = new Handler();

    public ListVideoUtil(Context context) {
        this.f33852c = new StandardGSYVideoPlayer(context);
        this.f33859j = context;
    }

    /* renamed from: a */
    public void m5360a(int i, View view, String str, ViewGroup viewGroup, View view2) {
        viewGroup.removeAllViews();
        if (!m5336c(i, str)) {
            view2.setVisibility(0);
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        } else if (!this.f33866q) {
            ViewGroup viewGroup2 = (ViewGroup) this.f33852c.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(this.f33852c);
            view2.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m5359a(int i, String str) {
        this.f33863n = i;
        this.f33851b = str;
    }

    /* renamed from: a */
    public void m5346a(String str) {
        if (m5309m()) {
            m5333d();
        }
        this.f33858i = str;
        this.f33852c.mo5035A();
        this.f33852c.setLooping(this.f33870u);
        this.f33852c.setSpeed(this.f33864o);
        this.f33852c.setNeedShowWifiTip(this.f33850a);
        this.f33852c.setNeedLockFull(this.f33872w);
        this.f33852c.m5003b(str, true, this.f33860k, this.f33862m, this.f33861l);
        if (!TextUtils.isEmpty(this.f33861l)) {
            this.f33852c.getTitleTextView().setText(this.f33861l);
        }
        this.f33852c.getTitleTextView().setVisibility(8);
        this.f33852c.getBackButton().setVisibility(8);
        this.f33852c.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ListVideoUtil.this.m5362a();
            }
        });
        this.f33852c.mo4357U_();
    }

    /* renamed from: a */
    public void m5362a() {
        if (this.f33853d != null) {
            if (!this.f33866q) {
                m5292y();
            } else {
                m5348a((GSYVideoPlayer) this.f33852c);
            }
        }
    }

    /* renamed from: y */
    private void m5292y() {
        this.f33865p = ((Activity) this.f33859j).getWindow().getDecorView().getSystemUiVisibility();
        CommonUtil.m5513a(this.f33859j, this.f33869t, this.f33868s);
        if (this.f33871v) {
            CommonUtil.m5506d(this.f33859j);
        }
        this.f33866q = true;
        ViewGroup viewGroup = (ViewGroup) this.f33852c.getParent();
        this.f33855f = this.f33852c.getLayoutParams();
        if (viewGroup != null) {
            this.f33854e = viewGroup;
            viewGroup.removeView(this.f33852c);
        }
        this.f33852c.setIfCurrentIsFullscreen(true);
        this.f33852c.getFullscreenButton().setImageResource(this.f33852c.getShrinkImageRes());
        this.f33852c.getBackButton().setVisibility(0);
        this.f33856g = new OrientationUtils((Activity) this.f33859j, this.f33852c);
        this.f33856g.m5244a(m5327f());
        this.f33852c.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ListVideoUtil iVar = ListVideoUtil.this;
                iVar.m5348a((GSYVideoPlayer) iVar.f33852c);
            }
        });
        if (!this.f33848B) {
            m5291z();
        } else if (this.f33853d instanceof FrameLayout) {
            m5364A();
        } else {
            m5291z();
        }
    }

    /* renamed from: z */
    private void m5291z() {
        this.f33853d.setBackgroundColor(ViewCompat.f5179s);
        this.f33853d.addView(this.f33852c);
        m5342b(50);
    }

    /* renamed from: A */
    private void m5364A() {
        this.f33873x = new int[2];
        this.f33874y = new int[2];
        m5358a(this.f33859j, this.f33868s, this.f33869t);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this.f33859j);
        frameLayout.setBackgroundColor(ViewCompat.f5179s);
        int[] iArr = this.f33874y;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
        int[] iArr2 = this.f33873x;
        layoutParams2.setMargins(iArr2[0], iArr2[1], 0, 0);
        frameLayout.addView(this.f33852c, layoutParams2);
        this.f33853d.addView(frameLayout, layoutParams);
        this.f33849C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.3
            @Override // java.lang.Runnable
            public void run() {
                C6878k.m4528a(ListVideoUtil.this.f33853d);
                ListVideoUtil iVar = ListVideoUtil.this;
                iVar.m5349a((GSYBaseVideoPlayer) iVar.f33852c);
                ListVideoUtil.this.m5342b(600);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5349a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public void m5363B() {
        this.f33849C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.4
            @Override // java.lang.Runnable
            public void run() {
                ListVideoUtil.this.f33866q = false;
                ListVideoUtil.this.f33853d.removeAllViews();
                if (ListVideoUtil.this.f33852c.getParent() != null) {
                    ((ViewGroup) ListVideoUtil.this.f33852c.getParent()).removeView(ListVideoUtil.this.f33852c);
                }
                ListVideoUtil.this.f33856g.m5244a(false);
                ListVideoUtil.this.f33852c.setIfCurrentIsFullscreen(false);
                ListVideoUtil.this.f33853d.setBackgroundColor(0);
                ListVideoUtil.this.f33854e.addView(ListVideoUtil.this.f33852c, ListVideoUtil.this.f33855f);
                ListVideoUtil.this.f33852c.getFullscreenButton().setImageResource(ListVideoUtil.this.f33852c.getEnlargeImageRes());
                ListVideoUtil.this.f33852c.getBackButton().setVisibility(8);
                ListVideoUtil.this.f33852c.setIfCurrentIsFullscreen(false);
                if (ListVideoUtil.this.f33857h != null) {
                    Debuger.m5499a("onQuitFullscreen");
                    ListVideoUtil.this.f33857h.mo5605e(ListVideoUtil.this.f33858i, ListVideoUtil.this.f33861l, ListVideoUtil.this.f33852c);
                }
                if (ListVideoUtil.this.f33871v) {
                    CommonUtil.m5514a(ListVideoUtil.this.f33859j, ListVideoUtil.this.f33865p);
                }
                CommonUtil.m5508b(ListVideoUtil.this.f33859j, ListVideoUtil.this.f33869t, ListVideoUtil.this.f33868s);
            }
        }, this.f33856g.m5243b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5348a(final GSYVideoPlayer gSYVideoPlayer) {
        if (!this.f33848B || !(this.f33853d instanceof FrameLayout)) {
            m5363B();
            return;
        }
        this.f33849C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.5
            @Override // java.lang.Runnable
            public void run() {
                C6878k.m4528a(ListVideoUtil.this.f33853d);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                layoutParams.setMargins(ListVideoUtil.this.f33873x[0], ListVideoUtil.this.f33873x[1], 0, 0);
                layoutParams.width = ListVideoUtil.this.f33874y[0];
                layoutParams.height = ListVideoUtil.this.f33874y[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                ListVideoUtil.this.f33849C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ListVideoUtil.this.m5363B();
                    }
                }, 400L);
            }
        }, this.f33856g.m5243b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5342b(int i) {
        if (m5324g()) {
            this.f33849C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.6
                @Override // java.lang.Runnable
                public void run() {
                    if (ListVideoUtil.this.f33856g.m5225g() != 1) {
                        ListVideoUtil.this.f33856g.m5249a();
                    }
                }
            }, i);
        }
        this.f33852c.setIfCurrentIsFullscreen(true);
        if (this.f33857h != null) {
            Debuger.m5499a("onEnterFullscreen");
            this.f33857h.mo5608b(this.f33858i, this.f33861l, this.f33852c);
        }
    }

    /* renamed from: a */
    private void m5358a(Context context, boolean z, boolean z2) {
        this.f33854e.getLocationOnScreen(this.f33873x);
        int c = CommonUtil.m5507c(context);
        int a = CommonUtil.m5517a((Activity) context);
        if (z) {
            int[] iArr = this.f33873x;
            iArr[1] = iArr[1] - c;
        }
        if (z2) {
            int[] iArr2 = this.f33873x;
            iArr2[1] = iArr2[1] - a;
        }
        this.f33874y[0] = this.f33854e.getWidth();
        this.f33874y[1] = this.f33854e.getHeight();
    }

    /* renamed from: b */
    private boolean m5341b(int i, String str) {
        return this.f33863n == i && this.f33851b.equals(str);
    }

    /* renamed from: c */
    private boolean m5336c(int i, String str) {
        return m5341b(i, str);
    }

    /* renamed from: b */
    public boolean m5343b() {
        if (this.f33853d.getChildCount() <= 0) {
            return false;
        }
        m5348a((GSYVideoPlayer) this.f33852c);
        return true;
    }

    /* renamed from: c */
    public void m5337c() {
        ViewGroup viewGroup = (ViewGroup) this.f33852c.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f33863n = -1;
        this.f33851b = "NULL";
        OrientationUtils nVar = this.f33856g;
        if (nVar != null) {
            nVar.m5233d();
        }
    }

    /* renamed from: a */
    public void m5357a(Point point, boolean z, boolean z2) {
        if (this.f33852c.getCurrentState() == 2) {
            this.f33852c.mo5080a(point, z, z2);
            this.f33867r = true;
        }
    }

    /* renamed from: d */
    public void m5333d() {
        this.f33867r = false;
        this.f33852c.m5087W();
    }

    /* renamed from: a */
    public void m5356a(ViewGroup viewGroup) {
        this.f33853d = viewGroup;
    }

    /* renamed from: e */
    public boolean m5330e() {
        return this.f33866q;
    }

    /* renamed from: a */
    public void m5344a(boolean z) {
        this.f33847A = z;
    }

    /* renamed from: f */
    public boolean m5327f() {
        return this.f33847A;
    }

    /* renamed from: b */
    public void m5338b(boolean z) {
        this.f33875z = z;
    }

    /* renamed from: g */
    public boolean m5324g() {
        return this.f33875z;
    }

    /* renamed from: c */
    public void m5334c(boolean z) {
        this.f33848B = z;
    }

    /* renamed from: h */
    public boolean m5321h() {
        return this.f33848B;
    }

    /* renamed from: i */
    public boolean m5318i() {
        return this.f33868s;
    }

    /* renamed from: d */
    public void m5331d(boolean z) {
        this.f33868s = z;
    }

    /* renamed from: j */
    public boolean m5315j() {
        return this.f33869t;
    }

    /* renamed from: e */
    public void m5328e(boolean z) {
        this.f33869t = z;
    }

    /* renamed from: a */
    public void m5355a(VideoAllCallBack hVar) {
        this.f33857h = hVar;
        this.f33852c.setVideoAllCallBack(hVar);
    }

    /* renamed from: k */
    public int m5313k() {
        return this.f33863n;
    }

    /* renamed from: l */
    public String m5311l() {
        return this.f33851b;
    }

    /* renamed from: m */
    public boolean m5309m() {
        return this.f33867r;
    }

    /* renamed from: n */
    public boolean m5307n() {
        return this.f33870u;
    }

    /* renamed from: f */
    public void m5325f(boolean z) {
        this.f33870u = z;
    }

    /* renamed from: o */
    public int m5305o() {
        return this.f33852c.getDuration();
    }

    /* renamed from: p */
    public int m5303p() {
        return this.f33864o;
    }

    /* renamed from: a */
    public void m5361a(int i) {
        this.f33864o = i;
    }

    /* renamed from: q */
    public File m5301q() {
        return this.f33860k;
    }

    /* renamed from: a */
    public void m5347a(File file) {
        this.f33860k = file;
    }

    /* renamed from: r */
    public String m5299r() {
        return this.f33861l;
    }

    /* renamed from: b */
    public void m5339b(String str) {
        this.f33861l = str;
    }

    /* renamed from: s */
    public Map<String, String> m5298s() {
        return this.f33862m;
    }

    /* renamed from: a */
    public void m5345a(Map<String, String> map) {
        this.f33862m = map;
    }

    /* renamed from: t */
    public int m5297t() {
        return this.f33852c.getCurrentPositionWhenPlaying();
    }

    /* renamed from: u */
    public StandardGSYVideoPlayer m5296u() {
        return this.f33852c;
    }

    /* renamed from: v */
    public boolean m5295v() {
        return this.f33871v;
    }

    /* renamed from: g */
    public void m5322g(boolean z) {
        this.f33871v = z;
    }

    /* renamed from: w */
    public boolean m5294w() {
        return this.f33872w;
    }

    /* renamed from: h */
    public void m5319h(boolean z) {
        this.f33872w = z;
    }

    /* renamed from: x */
    public boolean m5293x() {
        return this.f33850a;
    }

    /* renamed from: i */
    public void m5316i(boolean z) {
        this.f33850a = z;
    }
}
