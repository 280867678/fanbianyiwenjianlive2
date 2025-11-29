package master.flame.danmaku.danmaku.p515a;

import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* renamed from: master.flame.danmaku.danmaku.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC19840a {
    protected DanmakuContext mContext;
    private AbstractC19903m mDanmakus;
    protected AbstractC19844b<?> mDataSource;
    protected AbstractC19910n mDisp;
    protected float mDispDensity;
    protected int mDispHeight;
    protected int mDispWidth;
    protected AbstractC19841a mListener;
    protected float mScaledDensity;
    protected C19896f mTimer;

    /* renamed from: master.flame.danmaku.danmaku.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC19841a {
        /* renamed from: a */
        void mo9157a(AbstractC19894d dVar);
    }

    protected abstract AbstractC19903m parse();

    public AbstractC19840a setDisplayer(AbstractC19910n nVar) {
        this.mDisp = nVar;
        this.mDispWidth = nVar.mo8846e();
        this.mDispHeight = nVar.mo8845f();
        this.mDispDensity = nVar.mo8844g();
        this.mScaledDensity = nVar.mo8842i();
        this.mContext.f60740t.m8979a(this.mDispWidth, this.mDispHeight, getViewportSizeFactor());
        this.mContext.f60740t.m8965c();
        return this;
    }

    public AbstractC19910n getDisplayer() {
        return this.mDisp;
    }

    public AbstractC19840a setListener(AbstractC19841a aVar) {
        this.mListener = aVar;
        return this;
    }

    protected float getViewportSizeFactor() {
        return 1.0f / (this.mDispDensity - 0.6f);
    }

    public AbstractC19840a load(AbstractC19844b<?> bVar) {
        this.mDataSource = bVar;
        return this;
    }

    public AbstractC19840a setTimer(C19896f fVar) {
        this.mTimer = fVar;
        return this;
    }

    public C19896f getTimer() {
        return this.mTimer;
    }

    public AbstractC19903m getDanmakus() {
        AbstractC19903m mVar = this.mDanmakus;
        if (mVar != null) {
            return mVar;
        }
        this.mContext.f60740t.m8967b();
        this.mDanmakus = parse();
        releaseDataSource();
        this.mContext.f60740t.m8965c();
        return this.mDanmakus;
    }

    protected void releaseDataSource() {
        AbstractC19844b<?> bVar = this.mDataSource;
        if (bVar != null) {
            bVar.mo9150b();
        }
        this.mDataSource = null;
    }

    public void release() {
        releaseDataSource();
    }

    public AbstractC19840a setConfig(DanmakuContext danmakuContext) {
        this.mContext = danmakuContext;
        return this;
    }
}
