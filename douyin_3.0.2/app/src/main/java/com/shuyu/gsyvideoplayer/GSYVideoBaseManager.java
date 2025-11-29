package com.shuyu.gsyvideoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.p292b.CacheFactory;
import com.shuyu.gsyvideoplayer.p292b.ICacheManager;
import com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p294d.GSYModel;
import com.shuyu.gsyvideoplayer.p294d.VideoOptionModel;
import com.shuyu.gsyvideoplayer.p295e.IPlayerManager;
import com.shuyu.gsyvideoplayer.p295e.PlayerFactory;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.c */
/* loaded from: classes2.dex */
public abstract class GSYVideoBaseManager implements ICacheManager.AbstractC5638a, GSYVideoViewBridge, IMediaPlayer.AbstractC6596a, IMediaPlayer.AbstractC6597b, IMediaPlayer.AbstractC6598c, IMediaPlayer.AbstractC6599d, IMediaPlayer.AbstractC6600e, IMediaPlayer.AbstractC6601f, IMediaPlayer.AbstractC6603h {

    /* renamed from: d */
    public static String f30041d = "GSYVideoBaseManager";

    /* renamed from: e */
    protected static final int f30042e = 0;

    /* renamed from: f */
    protected static final int f30043f = 1;

    /* renamed from: g */
    protected static final int f30044g = 2;

    /* renamed from: h */
    protected static final int f30045h = 3;

    /* renamed from: i */
    protected static final int f30046i = -192;

    /* renamed from: j */
    protected Context f30048j;

    /* renamed from: k */
    protected HandlerC5647a f30049k;

    /* renamed from: l */
    protected Handler f30050l;

    /* renamed from: m */
    protected WeakReference<GSYMediaPlayerListener> f30051m;

    /* renamed from: n */
    protected WeakReference<GSYMediaPlayerListener> f30052n;

    /* renamed from: o */
    protected List<VideoOptionModel> f30053o;

    /* renamed from: q */
    protected IPlayerManager f30055q;

    /* renamed from: r */
    protected ICacheManager f30056r;

    /* renamed from: u */
    protected int f30059u;

    /* renamed from: w */
    protected int f30061w;

    /* renamed from: z */
    protected boolean f30064z;

    /* renamed from: p */
    protected String f30054p = "";

    /* renamed from: s */
    protected int f30057s = 0;

    /* renamed from: t */
    protected int f30058t = 0;

    /* renamed from: v */
    protected int f30060v = -22;

    /* renamed from: x */
    protected int f30062x = 8000;

    /* renamed from: y */
    protected boolean f30063y = false;

    /* renamed from: a */
    private Runnable f30047a = new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.8
        @Override // java.lang.Runnable
        public void run() {
            if (GSYVideoBaseManager.this.f30051m != null) {
                Debuger.m5571c("time out for error listener");
                GSYVideoBaseManager.this.mo5056h().mo4426a(GSYVideoBaseManager.f30046i, GSYVideoBaseManager.f30046i);
            }
        }
    };

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: D */
    public int mo5073D() {
        return 10001;
    }

    /* renamed from: b */
    public void m5702b(Context context) {
        m5707a(context, (File) null, (String) null);
    }

    /* renamed from: a */
    public void m5707a(Context context, @Nullable File file, @Nullable String str) {
        ICacheManager bVar = this.f30056r;
        if (bVar != null) {
            bVar.mo375a(context, file, str);
        } else if (m5693g() != null) {
            m5693g().mo375a(context, file, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m5694e() {
        HandlerThread handlerThread = new HandlerThread(f30041d);
        handlerThread.start();
        this.f30049k = new HandlerC5647a(handlerThread.getLooper());
        this.f30050l = new Handler();
    }

    /* renamed from: f */
    protected IPlayerManager mo4371f() {
        return PlayerFactory.m5624a();
    }

    /* renamed from: g */
    protected ICacheManager m5693g() {
        return CacheFactory.m5726a();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: h */
    public GSYMediaPlayerListener mo5056h() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f30051m;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: i */
    public GSYMediaPlayerListener mo5055i() {
        WeakReference<GSYMediaPlayerListener> weakReference = this.f30052n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5067a(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f30051m = null;
        } else {
            this.f30051m = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo5060b(GSYMediaPlayerListener aVar) {
        if (aVar == null) {
            this.f30052n = null;
        } else {
            this.f30052n = new WeakReference<>(aVar);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5071a(float f, boolean z) {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo398a(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5065a(String str, Map<String, String> map, boolean z, float f, boolean z2, File file) {
        if (!TextUtils.isEmpty(str)) {
            Message message = new Message();
            message.what = 0;
            message.obj = new GSYModel(str, map, z, f, z2, file);
            m5706a(message);
            if (this.f30064z) {
                m5716F();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: j */
    public void mo5054j() {
        Message message = new Message();
        message.what = 2;
        m5706a(message);
        this.f30054p = "";
        this.f30060v = -22;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5068a(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m5695d(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo5061b(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m5706a(message);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6600e
    /* renamed from: a */
    public void mo119a(IMediaPlayer dVar) {
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.1
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5715G();
                if (GSYVideoBaseManager.this.mo5056h() != null) {
                    GSYVideoBaseManager.this.mo5056h().mo5082r();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6597b
    /* renamed from: b */
    public void mo118b(IMediaPlayer dVar) {
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.2
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5715G();
                if (GSYVideoBaseManager.this.mo5056h() != null) {
                    GSYVideoBaseManager.this.mo5056h().mo5081s();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6596a
    /* renamed from: a */
    public void mo117a(IMediaPlayer dVar, final int i) {
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoBaseManager.this.mo5056h() == null) {
                    return;
                }
                if (i > GSYVideoBaseManager.this.f30061w) {
                    GSYVideoBaseManager.this.mo5056h().mo5137a(i);
                } else {
                    GSYVideoBaseManager.this.mo5056h().mo5137a(GSYVideoBaseManager.this.f30061w);
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6601f
    /* renamed from: c */
    public void mo116c(IMediaPlayer dVar) {
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.4
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5715G();
                if (GSYVideoBaseManager.this.mo5056h() != null) {
                    GSYVideoBaseManager.this.mo5056h().mo5079u();
                }
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6598c
    /* renamed from: a */
    public boolean mo114a(IMediaPlayer dVar, final int i, final int i2) {
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.5
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoBaseManager.this.m5715G();
                if (GSYVideoBaseManager.this.mo5056h() != null) {
                    GSYVideoBaseManager.this.mo5056h().mo4426a(i, i2);
                }
            }
        });
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6599d
    /* renamed from: b */
    public boolean mo113b(IMediaPlayer dVar, final int i, final int i2) {
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.6
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoBaseManager.this.f30064z) {
                    int i3 = i;
                    if (i3 == 701) {
                        GSYVideoBaseManager.this.m5716F();
                    } else if (i3 == 702) {
                        GSYVideoBaseManager.this.m5715G();
                    }
                }
                if (GSYVideoBaseManager.this.mo5056h() != null) {
                    GSYVideoBaseManager.this.mo5056h().mo5090b(i, i2);
                }
            }
        });
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.AbstractC6603h
    /* renamed from: a */
    public void mo115a(IMediaPlayer dVar, int i, int i2, int i3, int i4) {
        this.f30057s = dVar.mo127h();
        this.f30058t = dVar.mo126i();
        this.f30050l.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.c.7
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoBaseManager.this.mo5056h() != null) {
                    GSYVideoBaseManager.this.mo5056h().mo5078v();
                }
            }
        });
    }

    @Override // com.shuyu.gsyvideoplayer.p292b.ICacheManager.AbstractC5638a
    /* renamed from: a */
    public void mo5704a(File file, String str, int i) {
        this.f30061w = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: k */
    public int mo5053k() {
        return this.f30059u;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5070a(int i) {
        this.f30059u = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: l */
    public int mo5052l() {
        return this.f30057s;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: m */
    public int mo5051m() {
        return this.f30058t;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo5063b(int i) {
        this.f30058t = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: c */
    public void mo5059c(int i) {
        this.f30057s = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: n */
    public String mo5050n() {
        return this.f30054p;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5066a(String str) {
        this.f30054p = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: o */
    public int mo5049o() {
        return this.f30060v;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: d */
    public void mo5057d(int i) {
        this.f30060v = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: p */
    public boolean mo5048p() {
        ICacheManager bVar = this.f30056r;
        return bVar != null && bVar.mo372b();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public boolean mo5062b(Context context, File file, String str) {
        if (m5693g() != null) {
            return m5693g().mo371b(context, file, str);
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: q */
    public long mo5047q() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo389e();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: c */
    public void mo5058c(Context context, File file, String str) {
        m5707a(context, file, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: r */
    public int mo5046r() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo390d();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: b */
    public void mo5064b(float f, boolean z) {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo392b(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: s */
    public IPlayerManager mo5045s() {
        return this.f30055q;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: t */
    public void mo5044t() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo388f();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: u */
    public void mo5043u() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo387g();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: v */
    public void mo5042v() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo386h();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: w */
    public int mo5041w() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo385i();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: x */
    public int mo5040x() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo384j();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: y */
    public boolean mo5039y() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo383k();
        }
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: a */
    public void mo5069a(long j) {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo397a(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: z */
    public long mo5038z() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo382l();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: A */
    public long mo5076A() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo381m();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: B */
    public int mo5075B() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo380n();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: C */
    public int mo5074C() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo379o();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoViewBridge
    /* renamed from: E */
    public boolean mo5072E() {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            return aVar.mo378p();
        }
        return false;
    }

    /* renamed from: a */
    protected void m5706a(Message message) {
        this.f30049k.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GSYVideoBaseManager.java */
    /* renamed from: com.shuyu.gsyvideoplayer.c$a */
    /* loaded from: classes2.dex */
    public class HandlerC5647a extends Handler {
        HandlerC5647a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    GSYVideoBaseManager.this.m5701b(message);
                    return;
                case 1:
                default:
                    return;
                case 2:
                    if (GSYVideoBaseManager.this.f30055q != null) {
                        GSYVideoBaseManager.this.f30055q.mo391c();
                    }
                    if (GSYVideoBaseManager.this.f30056r != null) {
                        GSYVideoBaseManager.this.f30056r.mo376a();
                    }
                    GSYVideoBaseManager cVar = GSYVideoBaseManager.this;
                    cVar.f30061w = 0;
                    cVar.m5699b(false);
                    GSYVideoBaseManager.this.m5715G();
                    return;
                case 3:
                    GSYVideoBaseManager.this.m5697c(message);
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5701b(Message message) {
        try {
            this.f30057s = 0;
            this.f30058t = 0;
            if (this.f30055q != null) {
                this.f30055q.mo391c();
            }
            this.f30055q = mo4371f();
            this.f30056r = m5693g();
            if (this.f30056r != null) {
                this.f30056r.mo373a(this);
            }
            this.f30055q.mo396a(this.f30048j, message, this.f30053o, this.f30056r);
            m5699b(this.f30063y);
            IMediaPlayer a = this.f30055q.mo399a();
            a.mo145a((IMediaPlayer.AbstractC6597b) this);
            a.mo146a((IMediaPlayer.AbstractC6596a) this);
            a.mo135c(true);
            a.mo142a((IMediaPlayer.AbstractC6600e) this);
            a.mo141a((IMediaPlayer.AbstractC6601f) this);
            a.mo144a((IMediaPlayer.AbstractC6598c) this);
            a.mo143a((IMediaPlayer.AbstractC6599d) this);
            a.mo139a((IMediaPlayer.AbstractC6603h) this);
            a.mo137c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: F */
    protected void m5716F() {
        Debuger.m5571c("startTimeOutBuffer");
        this.f30050l.postDelayed(this.f30047a, this.f30062x);
    }

    /* renamed from: G */
    protected void m5715G() {
        Debuger.m5571c("cancelTimeOutBuffer");
        if (this.f30064z) {
            this.f30050l.removeCallbacks(this.f30047a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m5697c(Message message) {
        IPlayerManager aVar;
        if (message.obj != null && (aVar = this.f30055q) != null) {
            aVar.mo393b();
        }
    }

    /* renamed from: d */
    private void m5695d(Message message) {
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo395a(message);
        }
    }

    /* renamed from: c */
    public void m5698c(Context context) {
        this.f30048j = context.getApplicationContext();
    }

    /* renamed from: d */
    public void m5696d(Context context) {
        this.f30048j = context.getApplicationContext();
    }

    /* renamed from: H */
    public List<VideoOptionModel> m5714H() {
        return this.f30053o;
    }

    /* renamed from: a */
    public void m5703a(List<VideoOptionModel> list) {
        this.f30053o = list;
    }

    /* renamed from: I */
    public boolean m5713I() {
        return this.f30063y;
    }

    /* renamed from: b */
    public void m5699b(boolean z) {
        this.f30063y = z;
        IPlayerManager aVar = this.f30055q;
        if (aVar != null) {
            aVar.mo394a(z);
        }
    }

    /* renamed from: J */
    public int m5712J() {
        return this.f30062x;
    }

    /* renamed from: K */
    public boolean m5711K() {
        return this.f30064z;
    }

    /* renamed from: a */
    public void m5708a(int i, boolean z) {
        this.f30062x = i;
        this.f30064z = z;
    }

    /* renamed from: L */
    public IPlayerManager m5710L() {
        return this.f30055q;
    }

    /* renamed from: M */
    public ICacheManager m5709M() {
        return this.f30056r;
    }
}
