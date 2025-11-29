package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.p321b.CacheFactory;
import com.shuyu.gsyvideoplayer.p321b.ICacheManager;
import com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p323d.GSYModel;
import com.shuyu.gsyvideoplayer.p323d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p324e.IPlayerManager;
import com.shuyu.gsyvideoplayer.p324e.PlayerFactory;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.c */
/* loaded from: classes2.dex */
public abstract class GSYVideoBaseManager implements ICacheManager.AbstractC6710a, GSYVideoViewBridge, IMediaPlayer.AbstractC7664a, IMediaPlayer.AbstractC7665b, IMediaPlayer.AbstractC7666c, IMediaPlayer.AbstractC7667d, IMediaPlayer.AbstractC7668e, IMediaPlayer.AbstractC7669f, IMediaPlayer.AbstractC7671h {

    /* renamed from: d */
    public static String f33674d = "GSYVideoBaseManager";

    /* renamed from: e */
    protected static final int f33675e = 0;

    /* renamed from: f */
    protected static final int f33676f = 1;

    /* renamed from: g */
    protected static final int f33677g = 2;

    /* renamed from: h */
    protected static final int f33678h = 3;

    /* renamed from: i */
    protected static final int f33679i = -192;

    /* renamed from: j */
    protected Context f33681j;

    /* renamed from: k */
    protected HandlerC6719a f33682k;

    /* renamed from: l */
    protected Handler f33683l;

    /* renamed from: m */
    protected WeakReference<GSYMediaPlayerListener> f33684m;

    /* renamed from: n */
    protected WeakReference<GSYMediaPlayerListener> f33685n;

    /* renamed from: o */
    protected List<VideoOptionModel> f33686o;

    /* renamed from: q */
    protected IPlayerManager f33688q;

    /* renamed from: r */
    protected ICacheManager f33689r;

    /* renamed from: u */
    protected int f33692u;

    /* renamed from: w */
    protected int f33694w;

    /* renamed from: z */
    protected boolean f33697z;

    /* renamed from: p */
    protected String f33687p = "";

    /* renamed from: s */
    protected int f33690s = 0;

    /* renamed from: t */
    protected int f33691t = 0;

    /* renamed from: v */
    protected int f33693v = -22;

    /* renamed from: x */
    protected int f33695x = 8000;

    /* renamed from: y */
    protected boolean f33696y = false;

    /* renamed from: a */
    private Runnable f33680a = new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.8
        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.f33684m != null) {
                Debuger.m5492c("time out for error listener");
                GSYVideoBaseManager.this.mo4972h().mo4353a(GSYVideoBaseManager.f33679i, GSYVideoBaseManager.f33679i);
            }
        }
    };

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: D */
    public int mo4989D() {
        return 10001;
    }

    /* renamed from: b */
    public void m5623b(Context context) {
        m5628a(context, (File) null, (String) null);
    }

    /* renamed from: a */
    public void m5628a(Context context, @Nullable File file, @Nullable String str) {
        ICacheManager bVar = this.f33689r;
        if (bVar != null) {
            bVar.mo375a(context, file, str);
        } else if (m5614g() != null) {
            m5614g().mo375a(context, file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m5615e() {
        HandlerThread handlerThread = new HandlerThread(f33674d);
        handlerThread.start();
        this.f33682k = new HandlerC6719a(handlerThread.getLooper());
        this.f33683l = new Handler();
    }

    /* renamed from: f */
    protected IPlayerManager mo4298f() {
        return PlayerFactory.m5545a();
    }

    /* renamed from: g */
    protected ICacheManager m5614g() {
        return CacheFactory.m5647a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: h */
    public GSYMediaPlayerListener mo4972h() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f33684m;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: i */
    public GSYMediaPlayerListener mo4971i() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f33685n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4983a(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f33684m = null;
        } else {
            this.f33684m = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo4976b(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f33685n = null;
        } else {
            this.f33685n = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4987a(float f, boolean z) {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo398a(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4981a(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new GSYModel(str, map, z, f, z2, file);
            m5627a(message);
            if (this.f33697z) {
                m5637F();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: j */
    public void mo4970j() {
        Message message = new Message();
        message.what = 2;
        m5627a(message);
        this.f33687p = "";
        this.f33693v = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4984a(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m5616d(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo4977b(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m5627a(message);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7668e
    /* renamed from: a */
    public void mo119a(IMediaPlayer dVar) {
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.1
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5636G();
                if (GSYVideoBaseManager.this.mo4972h() != null) {
                    GSYVideoBaseManager.this.mo4972h().mo4998s();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7665b
    /* renamed from: b */
    public void mo118b(IMediaPlayer dVar) {
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.2
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5636G();
                if (GSYVideoBaseManager.this.mo4972h() != null) {
                    GSYVideoBaseManager.this.mo4972h().mo4997t();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7664a
    /* renamed from: a */
    public void mo117a(IMediaPlayer dVar, final int i) {
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoBaseManager.this.mo4972h() == null) {
                    return;
                }
                if (i > GSYVideoBaseManager.this.f33694w) {
                    GSYVideoBaseManager.this.mo4972h().mo5036b(i);
                } else {
                    GSYVideoBaseManager.this.mo4972h().mo5036b(GSYVideoBaseManager.this.f33694w);
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7669f
    /* renamed from: c */
    public void mo116c(IMediaPlayer dVar) {
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.4
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5636G();
                if (GSYVideoBaseManager.this.mo4972h() != null) {
                    GSYVideoBaseManager.this.mo4972h().mo4995v();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7666c
    /* renamed from: a */
    public boolean mo114a(IMediaPlayer dVar, final int i, final int i2) {
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.5
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5636G();
                if (GSYVideoBaseManager.this.mo4972h() != null) {
                    GSYVideoBaseManager.this.mo4972h().mo4353a(i, i2);
                }
            }
        });
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7667d
    /* renamed from: b */
    public boolean mo113b(IMediaPlayer dVar, final int i, final int i2) {
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.6
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoBaseManager.this.f33697z) {
                    int i3 = i;
                    if (i3 == 701) {
                        GSYVideoBaseManager.this.m5637F();
                    } else if (i3 == 702) {
                        GSYVideoBaseManager.this.m5636G();
                    }
                }
                if (GSYVideoBaseManager.this.mo4972h() != null) {
                    GSYVideoBaseManager.this.mo4972h().mo5005b(i, i2);
                }
            }
        });
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC7671h
    /* renamed from: a */
    public void mo115a(IMediaPlayer dVar, int i, int i2, int i3, int i4) {
        this.f33690s = dVar.mo127h();
        this.f33691t = dVar.mo126i();
        this.f33683l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.7
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoBaseManager.this.mo4972h() != null) {
                    GSYVideoBaseManager.this.mo4972h().mo4994w();
                }
            }
        });
    }

    @Override // com.shuyu.gsyvideoplayer.p321b.ICacheManager.AbstractC6710a
    /* renamed from: a */
    public void mo5625a(File file, String str, int i) {
        this.f33694w = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: k */
    public int mo4969k() {
        return this.f33692u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4986a(int i) {
        this.f33692u = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: l */
    public int mo4968l() {
        return this.f33690s;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: m */
    public int mo4967m() {
        return this.f33691t;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo4979b(int i) {
        this.f33691t = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: c */
    public void mo4975c(int i) {
        this.f33690s = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: n */
    public String mo4966n() {
        return this.f33687p;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4982a(String str) {
        this.f33687p = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: o */
    public int mo4965o() {
        return this.f33693v;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: d */
    public void mo4973d(int i) {
        this.f33693v = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: p */
    public boolean mo4964p() {
        ICacheManager bVar = this.f33689r;
        return bVar != null && bVar.mo372b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public boolean mo4978b(Context context, File file, String str) {
        if (m5614g() != null) {
            return m5614g().mo371b(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: q */
    public long mo4963q() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo389e();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: c */
    public void mo4974c(Context context, File file, String str) {
        m5628a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: r */
    public int mo4962r() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo390d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo4980b(float f, boolean z) {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo392b(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: s */
    public IPlayerManager mo4961s() {
        return this.f33688q;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: t */
    public void mo4960t() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo388f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: u */
    public void mo4959u() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo387g();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: v */
    public void mo4958v() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo386h();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: w */
    public int mo4957w() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo385i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: x */
    public int mo4956x() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo384j();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: y */
    public boolean mo4955y() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo383k();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo4985a(long j) {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo397a(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: z */
    public long mo4954z() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo382l();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: A */
    public long mo4992A() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo381m();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: B */
    public int mo4991B() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo380n();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: C */
    public int mo4990C() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo379o();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: E */
    public boolean mo4988E() {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            return aVar.mo378p();
        }
        return false;
    }

    /* renamed from: a */
    protected void m5627a(Message message) {
        this.f33682k.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: com.shuyu.gsyvideoplayer.c$a */
    /* loaded from: classes2.dex */
    public class HandlerC6719a extends Handler {
        HandlerC6719a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    GSYVideoBaseManager.this.m5622b(message);
                    return;
                case 1:
                default:
                    return;
                case 2:
                    if (GSYVideoBaseManager.this.f33688q != null) {
                        GSYVideoBaseManager.this.f33688q.mo391c();
                    }
                    if (GSYVideoBaseManager.this.f33689r != null) {
                        GSYVideoBaseManager.this.f33689r.mo376a();
                    }
                    GSYVideoBaseManager cVar = GSYVideoBaseManager.this;
                    cVar.f33694w = 0;
                    cVar.m5620b(false);
                    GSYVideoBaseManager.this.m5636G();
                    return;
                case 3:
                    GSYVideoBaseManager.this.m5618c(message);
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5622b(Message message) {
        try {
            this.f33690s = 0;
            this.f33691t = 0;
            if (this.f33688q != null) {
                this.f33688q.mo391c();
            }
            this.f33688q = mo4298f();
            this.f33689r = m5614g();
            if (this.f33689r != null) {
                this.f33689r.mo373a(this);
            }
            this.f33688q.mo396a(this.f33681j, message, this.f33686o, this.f33689r);
            m5620b(this.f33696y);
            IMediaPlayer a = this.f33688q.mo399a();
            a.mo145a((IMediaPlayer.AbstractC7665b) this);
            a.mo146a((IMediaPlayer.AbstractC7664a) this);
            a.mo135c(true);
            a.mo142a((IMediaPlayer.AbstractC7668e) this);
            a.mo141a((IMediaPlayer.AbstractC7669f) this);
            a.mo144a((IMediaPlayer.AbstractC7666c) this);
            a.mo143a((IMediaPlayer.AbstractC7667d) this);
            a.mo139a((IMediaPlayer.AbstractC7671h) this);
            a.mo137c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: F */
    protected void m5637F() {
        Debuger.m5492c("startTimeOutBuffer");
        this.f33683l.postDelayed(this.f33680a, this.f33695x);
    }

    /* renamed from: G */
    protected void m5636G() {
        Debuger.m5492c("cancelTimeOutBuffer");
        if (this.f33697z) {
            this.f33683l.removeCallbacks(this.f33680a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m5618c(Message message) {
        IPlayerManager aVar;
        if (message.obj != null && (aVar = this.f33688q) != null) {
            aVar.mo393b();
        }
    }

    /* renamed from: d */
    private void m5616d(Message message) {
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo395a(message);
        }
    }

    /* renamed from: c */
    public void m5619c(Context context) {
        this.f33681j = context.getApplicationContext();
    }

    /* renamed from: d */
    public void m5617d(Context context) {
        this.f33681j = context.getApplicationContext();
    }

    /* renamed from: H */
    public List<VideoOptionModel> m5635H() {
        return this.f33686o;
    }

    /* renamed from: a */
    public void m5624a(List<VideoOptionModel> list) {
        this.f33686o = list;
    }

    /* renamed from: I */
    public boolean m5634I() {
        return this.f33696y;
    }

    /* renamed from: b */
    public void m5620b(boolean z) {
        this.f33696y = z;
        IPlayerManager aVar = this.f33688q;
        if (aVar != null) {
            aVar.mo394a(z);
        }
    }

    /* renamed from: J */
    public int m5633J() {
        return this.f33695x;
    }

    /* renamed from: K */
    public boolean m5632K() {
        return this.f33697z;
    }

    /* renamed from: a */
    public void m5629a(int i, boolean z) {
        this.f33695x = i;
        this.f33697z = z;
    }

    /* renamed from: L */
    public IPlayerManager m5631L() {
        return this.f33688q;
    }

    /* renamed from: M */
    public ICacheManager m5630M() {
        return this.f33689r;
    }
}
