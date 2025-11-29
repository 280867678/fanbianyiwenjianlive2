package master.flame.danmaku.p514a;

import android.view.View;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p515a.AbstractC19840a;
import master.flame.danmaku.p514a.HandlerC19818c;

/* renamed from: master.flame.danmaku.a.f */
/* loaded from: classes.dex */
public interface AbstractC19833f {

    /* renamed from: a */
    public static final int f60610a = 0;

    /* renamed from: b */
    public static final int f60611b = 1;

    /* renamed from: c */
    public static final int f60612c = 2;

    /* renamed from: d */
    public static final int f60613d = 3;

    /* renamed from: master.flame.danmaku.a.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC19834a {
        boolean onDanmakuClick(AbstractC19903m mVar);

        boolean onDanmakuLongClick(AbstractC19903m mVar);

        boolean onViewClick(AbstractC19833f fVar);
    }

    /* renamed from: a */
    void mo8789a(long j);

    /* renamed from: a */
    void mo8788a(Long l);

    /* renamed from: a */
    void mo8755a(AbstractC19840a aVar, DanmakuContext danmakuContext);

    /* renamed from: a */
    void mo8787a(AbstractC19894d dVar);

    /* renamed from: a */
    void mo8786a(AbstractC19894d dVar, boolean z);

    /* renamed from: a */
    void mo8784a(boolean z);

    /* renamed from: a */
    boolean mo8791a();

    /* renamed from: b */
    void mo8782b(Long l);

    /* renamed from: b */
    void mo8780b(boolean z);

    /* renamed from: b */
    boolean mo8783b();

    /* renamed from: c */
    void mo8777c(boolean z);

    /* renamed from: c */
    boolean mo8779c();

    /* renamed from: d */
    void mo8776d();

    /* renamed from: e */
    void mo8775e();

    /* renamed from: f */
    void mo8774f();

    /* renamed from: g */
    void mo8773g();

    DanmakuContext getConfig();

    long getCurrentTime();

    AbstractC19903m getCurrentVisibleDanmakus();

    int getHeight();

    AbstractC19834a getOnDanmakuClickListener();

    View getView();

    int getWidth();

    float getXOff();

    float getYOff();

    /* renamed from: h */
    void mo8772h();

    /* renamed from: i */
    void mo8753i();

    boolean isHardwareAccelerated();

    boolean isShown();

    /* renamed from: j */
    void mo8771j();

    /* renamed from: k */
    void mo8770k();

    /* renamed from: l */
    void mo8769l();

    /* renamed from: m */
    long mo8768m();

    /* renamed from: n */
    void mo8767n();

    /* renamed from: o */
    void mo8766o();

    void setCallback(HandlerC19818c.AbstractC19822a aVar);

    void setDrawingThreadType(int i);

    void setOnDanmakuClickListener(AbstractC19834a aVar);

    void setOnDanmakuClickListener(AbstractC19834a aVar, float f, float f2);

    void setVisibility(int i);
}
