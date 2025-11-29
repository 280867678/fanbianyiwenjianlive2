package e.t.a.i.k0;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import e.t.a.i.f;
import e.t.a.i.p;
import f.a.a0.e;
import f.a.m;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PlayManager.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public Context f13980a;

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f13981b;

    /* renamed from: c  reason: collision with root package name */
    public IjkVideoView f13982c;

    /* renamed from: d  reason: collision with root package name */
    public RoundRelativeLayout f13983d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f13984e;

    /* renamed from: f  reason: collision with root package name */
    public d f13985f;
    public boolean j;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<Integer> f13986g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    public int[] f13987h = new int[2];

    /* renamed from: i  reason: collision with root package name */
    public int[] f13988i = new int[2];
    public int k = 0;
    public int l = -1;
    public AtomicInteger m = new AtomicInteger(0);
    public AtomicBoolean n = new AtomicBoolean(false);
    public IjkVideoView.j o = new b();

    /* compiled from: PlayManager.java */
    /* loaded from: classes2.dex */
    public class a implements e<Boolean> {
        public a(l lVar) {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            try {
                IjkMediaPlayer.loadLibrariesOnce(null);
                IjkMediaPlayer.native_profileBegin("libfqplayer.so");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: PlayManager.java */
    /* loaded from: classes2.dex */
    public class b extends IjkVideoView.j {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.j, com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i2, int i3) {
            p.b("ijk onError ===> what = " + i2 + ",extra = " + i3);
            if (l.this.m.get() > 3) {
                if (l.this.f13985f != null) {
                    l.this.f13985f.c();
                }
            } else if (l.this.f13985f != null) {
                l.this.f13985f.d();
            }
            l.this.m.incrementAndGet();
            return true;
        }

        @Override // com.slzhibo.library.ui.view.ijkplayer.IjkVideoView.j, com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i2, int i3) {
            p.b("ijk 拉流监听 :" + i2 + ",extra = " + i3);
            if (i2 == 3 || i2 == 10002) {
                if (!l.this.n.get()) {
                    l.this.m.set(0);
                    l.this.o();
                    if (l.this.j && l.this.f13984e != null) {
                        f.a(l.this.f13984e, 800L);
                    }
                    if (l.this.f13985f != null) {
                        l.this.f13985f.e();
                    }
                    l.this.n.set(true);
                }
            } else if (i2 == 701) {
                if (l.this.j) {
                    l.this.c();
                }
                if (l.this.f13985f != null) {
                    l.this.f13985f.b();
                }
            } else if (i2 == 702) {
                l.this.o();
                if (l.this.j && l.this.f13984e != null) {
                    f.a(l.this.f13984e, 800L);
                }
                if (l.this.f13985f != null) {
                    l.this.f13985f.a();
                }
            }
            return true;
        }
    }

    /* compiled from: PlayManager.java */
    /* loaded from: classes2.dex */
    public class c implements e<Boolean> {
        public c(l lVar) {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            try {
                IjkMediaPlayer.native_profileEnd();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* compiled from: PlayManager.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a();

        void a(Bitmap bitmap);

        void b();

        void c();

        void d();

        void e();
    }

    public l(Context context) {
        new AtomicInteger(0);
        this.f13980a = context;
    }

    public void h() {
        d dVar;
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null && (dVar = this.f13985f) != null) {
            dVar.a(ijkVideoView.getShortcut());
        }
    }

    public void i() {
        if (this.f13983d == null) {
            a();
            l();
        }
    }

    public void j() {
        RoundRelativeLayout roundRelativeLayout = this.f13983d;
        if (roundRelativeLayout != null && !a(roundRelativeLayout, this.f13981b)) {
            q();
        }
    }

    public void k() {
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null && ijkVideoView.isPlaying()) {
            this.f13982c.pause();
        }
    }

    public final void l() {
        if (this.f13986g.size() != 0) {
            a(this.f13986g.get(this.k).intValue());
        }
    }

    public void m() {
        a();
        l();
    }

    public void n() {
        p();
        this.f13985f = null;
    }

    public final void o() {
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null) {
            ijkVideoView.setVisibility(0);
        }
    }

    public void p() {
        this.n.set(false);
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null) {
            ijkVideoView.g();
        }
    }

    public void q() {
        ViewParent parent;
        this.n.set(false);
        ImageView imageView = this.f13984e;
        if (imageView != null) {
            a(imageView);
        }
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null) {
            if (this.j && (parent = ijkVideoView.getParent()) != null && (parent instanceof RelativeLayout)) {
                ((RelativeLayout) parent).removeView(this.f13982c);
            }
            this.f13982c.g();
        }
        this.f13985f = null;
        this.f13983d = null;
    }

    public void r() {
        this.n.set(false);
        this.f13982c.setVisibility(8);
        this.f13982c.g();
    }

    public void setOnPlayListener(d dVar) {
        this.f13985f = dVar;
    }

    public void a(ViewGroup viewGroup, String str) {
        this.j = false;
        if (viewGroup != null) {
            d();
            viewGroup.addView(this.f13982c, 0, new ViewGroup.LayoutParams(-1, -1));
            a(str);
        }
    }

    public d b() {
        return this.f13985f;
    }

    public void c(String str) {
        this.n.set(false);
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null) {
            ijkVideoView.a(str);
        }
    }

    public final void d() {
        m.a(true).a(f.a.f0.b.b()).b(f.a.f0.b.b()).b(new a(this));
        this.f13982c = new IjkVideoView(this.f13980a);
        if (!this.j) {
            this.f13982c.setMute(false);
        }
    }

    public void e() {
        q();
        if (this.f13982c != null) {
            m.a(true).a(f.a.f0.b.b()).b(f.a.f0.b.b()).b(new c(this));
        }
    }

    public void f() {
        q();
    }

    public void g() {
        ImageView imageView = this.f13984e;
        if (imageView != null) {
            a(imageView);
        }
        m();
    }

    public void b(String str) {
        this.f13982c.setVisibility(0);
        c(str);
    }

    public final void c() {
        ImageView imageView;
        if (this.j && (imageView = this.f13984e) != null) {
            a(imageView);
        }
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null) {
            ijkVideoView.setVisibility(4);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f13981b = recyclerView;
        this.j = true;
        d();
    }

    public void a(String str) {
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null) {
            ijkVideoView.setOnPlayStateListener(this.o);
            this.f13982c.setVideoPath(str);
            this.f13982c.start();
        }
    }

    public void a(boolean z) {
        IjkVideoView ijkVideoView = this.f13982c;
        if (ijkVideoView != null && z) {
            ijkVideoView.start();
        }
    }

    public final void a(View view) {
        if (view != null) {
            if (view.getAnimation() != null) {
                view.getAnimation().setAnimationListener(null);
            }
            view.clearAnimation();
            view.setVisibility(0);
        }
    }

    public final boolean a(View view, View view2) {
        if (view == null || view2 == null) {
            return false;
        }
        view.getLocationOnScreen(this.f13987h);
        view2.getLocationOnScreen(this.f13988i);
        int[] iArr = this.f13987h;
        int i2 = iArr[1];
        int[] iArr2 = this.f13988i;
        return i2 >= iArr2[1] && iArr[1] <= (iArr2[1] + view2.getHeight()) - view.getHeight();
    }

    public final void a() {
        LiveEntity liveEntity;
        this.k = 0;
        this.f13986g.clear();
        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f13981b.getAdapter();
        int itemCount = baseQuickAdapter.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (a(baseQuickAdapter.getViewByPosition(i2, R$id.sq_root), this.f13981b) && (liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2 - baseQuickAdapter.getHeaderLayoutCount())) != null && liveEntity.isCoverPreview() && i2 >= 0 && !this.f13986g.contains(Integer.valueOf(i2))) {
                this.f13986g.add(Integer.valueOf(i2));
            }
        }
        if (this.f13986g.size() > 1) {
            this.k = NumberUtils.getIntRandom(this.f13986g.size());
        }
    }

    public void a(int i2) {
        if (this.l != i2) {
            q();
            BaseViewHolder baseViewHolder = (BaseViewHolder) this.f13981b.findViewHolderForAdapterPosition(i2);
            if (baseViewHolder != null) {
                BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f13981b.getAdapter();
                LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getData().get(i2 - baseQuickAdapter.getHeaderLayoutCount());
                if (liveEntity != null) {
                    this.l = i2;
                    if (!liveEntity.isCoverPreview()) {
                        m();
                        return;
                    }
                    this.f13983d = (RoundRelativeLayout) baseViewHolder.getView(R$id.sq_root);
                    this.f13984e = (ImageView) baseViewHolder.getView(R$id.iv_cover);
                    IjkVideoView ijkVideoView = this.f13982c;
                    if (ijkVideoView != null) {
                        ijkVideoView.setMute(true);
                        this.f13983d.addView(this.f13982c, 0, new ViewGroup.LayoutParams(-1, -1));
                        a(liveEntity.getDefPullStreamUrlStr());
                    }
                }
            }
        }
    }
}
