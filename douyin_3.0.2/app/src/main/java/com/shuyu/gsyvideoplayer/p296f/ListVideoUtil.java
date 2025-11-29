package com.shuyu.gsyvideoplayer.p296f;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.transitionseverywhere.C5806k;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@Deprecated
/* renamed from: com.shuyu.gsyvideoplayer.f.i */
/* loaded from: classes2.dex */
public class ListVideoUtil {

    /* renamed from: c */
    private StandardGSYVideoPlayer f30219c;

    /* renamed from: d */
    private ViewGroup f30220d;

    /* renamed from: e */
    private ViewGroup f30221e;

    /* renamed from: f */
    private ViewGroup.LayoutParams f30222f;

    /* renamed from: g */
    private OrientationUtils f30223g;

    /* renamed from: h */
    private VideoAllCallBack f30224h;

    /* renamed from: i */
    private String f30225i;

    /* renamed from: j */
    private Context f30226j;

    /* renamed from: k */
    private File f30227k;

    /* renamed from: l */
    private String f30228l;

    /* renamed from: m */
    private Map<String, String> f30229m;

    /* renamed from: p */
    private int f30232p;

    /* renamed from: q */
    private boolean f30233q;

    /* renamed from: r */
    private boolean f30234r;

    /* renamed from: s */
    private boolean f30235s;

    /* renamed from: t */
    private boolean f30236t;

    /* renamed from: u */
    private boolean f30237u;

    /* renamed from: x */
    private int[] f30240x;

    /* renamed from: y */
    private int[] f30241y;

    /* renamed from: b */
    private String f30218b = "NULL";

    /* renamed from: n */
    private int f30230n = -1;

    /* renamed from: o */
    private int f30231o = 1;

    /* renamed from: v */
    private boolean f30238v = true;

    /* renamed from: w */
    private boolean f30239w = true;

    /* renamed from: a */
    protected boolean f30217a = true;

    /* renamed from: z */
    private boolean f30242z = true;

    /* renamed from: A */
    private boolean f30214A = true;

    /* renamed from: B */
    private boolean f30215B = true;

    /* renamed from: C */
    private Handler f30216C = new Handler();

    public ListVideoUtil(Context context) {
        this.f30219c = new StandardGSYVideoPlayer(context);
        this.f30226j = context;
    }

    /* renamed from: a */
    public void m5439a(int i, View view, String str, ViewGroup viewGroup, View view2) {
        viewGroup.removeAllViews();
        if (!m5415c(i, str)) {
            view2.setVisibility(0);
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        } else if (!this.f30233q) {
            ViewGroup viewGroup2 = (ViewGroup) this.f30219c.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(this.f30219c);
            view2.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m5438a(int i, String str) {
        this.f30230n = i;
        this.f30218b = str;
    }

    /* renamed from: a */
    public void m5425a(String str) {
        if (m5388m()) {
            m5412d();
        }
        this.f30225i = str;
        this.f30219c.mo5118U_();
        this.f30219c.setLooping(this.f30237u);
        this.f30219c.setSpeed(this.f30231o);
        this.f30219c.setNeedShowWifiTip(this.f30217a);
        this.f30219c.setNeedLockFull(this.f30239w);
        this.f30219c.m5088b(str, true, this.f30227k, this.f30229m, this.f30228l);
        if (!TextUtils.isEmpty(this.f30228l)) {
            this.f30219c.getTitleTextView().setText(this.f30228l);
        }
        this.f30219c.getTitleTextView().setVisibility(8);
        this.f30219c.getBackButton().setVisibility(8);
        this.f30219c.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ListVideoUtil.this.m5441a();
            }
        });
        this.f30219c.mo4441A();
    }

    /* renamed from: a */
    public void m5441a() {
        if (this.f30220d != null) {
            if (!this.f30233q) {
                m5371y();
            } else {
                m5427a((GSYVideoPlayer) this.f30219c);
            }
        }
    }

    /* renamed from: y */
    private void m5371y() {
        this.f30232p = ((Activity) this.f30226j).getWindow().getDecorView().getSystemUiVisibility();
        CommonUtil.m5592a(this.f30226j, this.f30236t, this.f30235s);
        if (this.f30238v) {
            CommonUtil.m5585d(this.f30226j);
        }
        this.f30233q = true;
        ViewGroup viewGroup = (ViewGroup) this.f30219c.getParent();
        this.f30222f = this.f30219c.getLayoutParams();
        if (viewGroup != null) {
            this.f30221e = viewGroup;
            viewGroup.removeView(this.f30219c);
        }
        this.f30219c.setIfCurrentIsFullscreen(true);
        this.f30219c.getFullscreenButton().setImageResource(this.f30219c.getShrinkImageRes());
        this.f30219c.getBackButton().setVisibility(0);
        this.f30223g = new OrientationUtils((Activity) this.f30226j, this.f30219c);
        this.f30223g.m5323a(m5406f());
        this.f30219c.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ListVideoUtil iVar = ListVideoUtil.this;
                iVar.m5427a((GSYVideoPlayer) iVar.f30219c);
            }
        });
        if (!this.f30215B) {
            m5370z();
        } else if (this.f30220d instanceof FrameLayout) {
            m5443A();
        } else {
            m5370z();
        }
    }

    /* renamed from: z */
    private void m5370z() {
        this.f30220d.setBackgroundColor(ViewCompat.f3799s);
        this.f30220d.addView(this.f30219c);
        m5421b(50);
    }

    /* renamed from: A */
    private void m5443A() {
        this.f30240x = new int[2];
        this.f30241y = new int[2];
        m5437a(this.f30226j, this.f30235s, this.f30236t);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this.f30226j);
        frameLayout.setBackgroundColor(ViewCompat.f3799s);
        int[] iArr = this.f30241y;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
        int[] iArr2 = this.f30240x;
        layoutParams2.setMargins(iArr2[0], iArr2[1], 0, 0);
        frameLayout.addView(this.f30219c, layoutParams2);
        this.f30220d.addView(frameLayout, layoutParams);
        this.f30216C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.3
            @Override // java.lang.Runnable
            public void run() {
                C5806k.m4612a(ListVideoUtil.this.f30220d);
                ListVideoUtil iVar = ListVideoUtil.this;
                iVar.m5428a((GSYBaseVideoPlayer) iVar.f30219c);
                ListVideoUtil.this.m5421b((int) IjkMediaCodecInfo.f34386d);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5428a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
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
    public void m5442B() {
        this.f30216C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.4
            @Override // java.lang.Runnable
            public void run() {
                ListVideoUtil.this.f30233q = false;
                ListVideoUtil.this.f30220d.removeAllViews();
                if (ListVideoUtil.this.f30219c.getParent() != null) {
                    ((ViewGroup) ListVideoUtil.this.f30219c.getParent()).removeView(ListVideoUtil.this.f30219c);
                }
                ListVideoUtil.this.f30223g.m5323a(false);
                ListVideoUtil.this.f30219c.setIfCurrentIsFullscreen(false);
                ListVideoUtil.this.f30220d.setBackgroundColor(0);
                ListVideoUtil.this.f30221e.addView(ListVideoUtil.this.f30219c, ListVideoUtil.this.f30222f);
                ListVideoUtil.this.f30219c.getFullscreenButton().setImageResource(ListVideoUtil.this.f30219c.getEnlargeImageRes());
                ListVideoUtil.this.f30219c.getBackButton().setVisibility(8);
                ListVideoUtil.this.f30219c.setIfCurrentIsFullscreen(false);
                if (ListVideoUtil.this.f30224h != null) {
                    Debuger.m5578a("onQuitFullscreen");
                    ListVideoUtil.this.f30224h.mo5684e(ListVideoUtil.this.f30225i, ListVideoUtil.this.f30228l, ListVideoUtil.this.f30219c);
                }
                if (ListVideoUtil.this.f30238v) {
                    CommonUtil.m5593a(ListVideoUtil.this.f30226j, ListVideoUtil.this.f30232p);
                }
                CommonUtil.m5587b(ListVideoUtil.this.f30226j, ListVideoUtil.this.f30236t, ListVideoUtil.this.f30235s);
            }
        }, this.f30223g.m5322b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5427a(final GSYVideoPlayer gSYVideoPlayer) {
        if (!this.f30215B || !(this.f30220d instanceof FrameLayout)) {
            m5442B();
            return;
        }
        this.f30216C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.5
            @Override // java.lang.Runnable
            public void run() {
                C5806k.m4612a(ListVideoUtil.this.f30220d);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                layoutParams.setMargins(ListVideoUtil.this.f30240x[0], ListVideoUtil.this.f30240x[1], 0, 0);
                layoutParams.width = ListVideoUtil.this.f30241y[0];
                layoutParams.height = ListVideoUtil.this.f30241y[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                ListVideoUtil.this.f30216C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ListVideoUtil.this.m5442B();
                    }
                }, 400L);
            }
        }, this.f30223g.m5322b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5421b(int i) {
        if (m5403g()) {
            this.f30216C.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.i.6
                @Override // java.lang.Runnable
                public void run() {
                    if (ListVideoUtil.this.f30223g.m5304g() != 1) {
                        ListVideoUtil.this.f30223g.m5328a();
                    }
                }
            }, i);
        }
        this.f30219c.setIfCurrentIsFullscreen(true);
        if (this.f30224h != null) {
            Debuger.m5578a("onEnterFullscreen");
            this.f30224h.mo5687b(this.f30225i, this.f30228l, this.f30219c);
        }
    }

    /* renamed from: a */
    private void m5437a(Context context, boolean z, boolean z2) {
        this.f30221e.getLocationOnScreen(this.f30240x);
        int c = CommonUtil.m5586c(context);
        int a = CommonUtil.m5596a((Activity) context);
        if (z) {
            int[] iArr = this.f30240x;
            iArr[1] = iArr[1] - c;
        }
        if (z2) {
            int[] iArr2 = this.f30240x;
            iArr2[1] = iArr2[1] - a;
        }
        this.f30241y[0] = this.f30221e.getWidth();
        this.f30241y[1] = this.f30221e.getHeight();
    }

    /* renamed from: b */
    private boolean m5420b(int i, String str) {
        return this.f30230n == i && this.f30218b.equals(str);
    }

    /* renamed from: c */
    private boolean m5415c(int i, String str) {
        return m5420b(i, str);
    }

    /* renamed from: b */
    public boolean m5422b() {
        if (this.f30220d.getChildCount() <= 0) {
            return false;
        }
        m5427a((GSYVideoPlayer) this.f30219c);
        return true;
    }

    /* renamed from: c */
    public void m5416c() {
        ViewGroup viewGroup = (ViewGroup) this.f30219c.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f30230n = -1;
        this.f30218b = "NULL";
        OrientationUtils nVar = this.f30223g;
        if (nVar != null) {
            nVar.m5312d();
        }
    }

    /* renamed from: a */
    public void m5436a(Point point, boolean z, boolean z2) {
        if (this.f30219c.getCurrentState() == 2) {
            this.f30219c.mo5159a(point, z, z2);
            this.f30234r = true;
        }
    }

    /* renamed from: d */
    public void m5412d() {
        this.f30234r = false;
        this.f30219c.m5167V();
    }

    /* renamed from: a */
    public void m5435a(ViewGroup viewGroup) {
        this.f30220d = viewGroup;
    }

    /* renamed from: e */
    public boolean m5409e() {
        return this.f30233q;
    }

    /* renamed from: a */
    public void m5423a(boolean z) {
        this.f30214A = z;
    }

    /* renamed from: f */
    public boolean m5406f() {
        return this.f30214A;
    }

    /* renamed from: b */
    public void m5417b(boolean z) {
        this.f30242z = z;
    }

    /* renamed from: g */
    public boolean m5403g() {
        return this.f30242z;
    }

    /* renamed from: c */
    public void m5413c(boolean z) {
        this.f30215B = z;
    }

    /* renamed from: h */
    public boolean m5400h() {
        return this.f30215B;
    }

    /* renamed from: i */
    public boolean m5397i() {
        return this.f30235s;
    }

    /* renamed from: d */
    public void m5410d(boolean z) {
        this.f30235s = z;
    }

    /* renamed from: j */
    public boolean m5394j() {
        return this.f30236t;
    }

    /* renamed from: e */
    public void m5407e(boolean z) {
        this.f30236t = z;
    }

    /* renamed from: a */
    public void m5434a(VideoAllCallBack hVar) {
        this.f30224h = hVar;
        this.f30219c.setVideoAllCallBack(hVar);
    }

    /* renamed from: k */
    public int m5392k() {
        return this.f30230n;
    }

    /* renamed from: l */
    public String m5390l() {
        return this.f30218b;
    }

    /* renamed from: m */
    public boolean m5388m() {
        return this.f30234r;
    }

    /* renamed from: n */
    public boolean m5386n() {
        return this.f30237u;
    }

    /* renamed from: f */
    public void m5404f(boolean z) {
        this.f30237u = z;
    }

    /* renamed from: o */
    public int m5384o() {
        return this.f30219c.getDuration();
    }

    /* renamed from: p */
    public int m5382p() {
        return this.f30231o;
    }

    /* renamed from: a */
    public void m5440a(int i) {
        this.f30231o = i;
    }

    /* renamed from: q */
    public File m5380q() {
        return this.f30227k;
    }

    /* renamed from: a */
    public void m5426a(File file) {
        this.f30227k = file;
    }

    /* renamed from: r */
    public String m5378r() {
        return this.f30228l;
    }

    /* renamed from: b */
    public void m5418b(String str) {
        this.f30228l = str;
    }

    /* renamed from: s */
    public Map<String, String> m5377s() {
        return this.f30229m;
    }

    /* renamed from: a */
    public void m5424a(Map<String, String> map) {
        this.f30229m = map;
    }

    /* renamed from: t */
    public int m5376t() {
        return this.f30219c.getCurrentPositionWhenPlaying();
    }

    /* renamed from: u */
    public StandardGSYVideoPlayer m5375u() {
        return this.f30219c;
    }

    /* renamed from: v */
    public boolean m5374v() {
        return this.f30238v;
    }

    /* renamed from: g */
    public void m5401g(boolean z) {
        this.f30238v = z;
    }

    /* renamed from: w */
    public boolean m5373w() {
        return this.f30239w;
    }

    /* renamed from: h */
    public void m5398h(boolean z) {
        this.f30239w = z;
    }

    /* renamed from: x */
    public boolean m5372x() {
        return this.f30217a;
    }

    /* renamed from: i */
    public void m5395i(boolean z) {
        this.f30217a = z;
    }
}
