package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus.Consumer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

public class DanmakusRetainer {
    private IDanmakusRetainer fbdrInstance = null;
    private IDanmakusRetainer ftdrInstance = null;
    private IDanmakusRetainer lrdrInstance = null;
    private IDanmakusRetainer rldrInstance = null;

    public interface Verifier {
        boolean skipLayout(BaseDanmaku baseDanmaku, float f, int i, boolean z);
    }

    public interface IDanmakusRetainer {
        void clear();

        void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier);
    }

    private static class AlignTopRetainer implements IDanmakusRetainer {
        protected boolean mCancelFixingFlag;
        protected RetainerConsumer mConsumer;
        protected Danmakus mVisibleDanmakus;

        protected class RetainerConsumer extends Consumer<BaseDanmaku, RetainerState> {
            public IDisplayer disp;
            public BaseDanmaku drawItem = null;
            public BaseDanmaku firstItem = null;
            public BaseDanmaku insertItem = null;
            public BaseDanmaku lastItem = null;
            int lines = 0;
            public BaseDanmaku minRightRow = null;
            boolean overwriteInsert = false;
            boolean shown = false;
            boolean willHit = false;

            protected RetainerConsumer() {
            }

            public void before() {
                this.lines = 0;
                this.minRightRow = null;
                this.lastItem = null;
                this.firstItem = null;
                this.insertItem = null;
                this.willHit = false;
                this.shown = false;
                this.overwriteInsert = false;
            }

            public int accept(BaseDanmaku baseDanmaku) {
                if (AlignTopRetainer.this.mCancelFixingFlag) {
                    return 1;
                }
                this.lines++;
                if (baseDanmaku == this.drawItem) {
                    this.insertItem = baseDanmaku;
                    this.lastItem = null;
                    this.shown = true;
                    this.willHit = false;
                    return 1;
                }
                if (this.firstItem == null) {
                    this.firstItem = baseDanmaku;
                }
                if (this.drawItem.paintHeight + baseDanmaku.getTop() > ((float) this.disp.getHeight())) {
                    this.overwriteInsert = true;
                    return 1;
                }
                BaseDanmaku baseDanmaku2 = this.minRightRow;
                if (baseDanmaku2 == null) {
                    this.minRightRow = baseDanmaku;
                } else if (baseDanmaku2.getRight() >= baseDanmaku.getRight()) {
                    this.minRightRow = baseDanmaku;
                }
                IDisplayer iDisplayer = this.disp;
                BaseDanmaku baseDanmaku3 = this.drawItem;
                this.willHit = DanmakuUtils.willHitInDuration(iDisplayer, baseDanmaku, baseDanmaku3, baseDanmaku3.getDuration(), this.drawItem.getTimer().currMillisecond);
                if (this.willHit) {
                    this.lastItem = baseDanmaku;
                    return 0;
                }
                this.insertItem = baseDanmaku;
                return 1;
            }

            public RetainerState result() {
                RetainerState retainerState = new RetainerState();
                retainerState.lines = this.lines;
                retainerState.firstItem = this.firstItem;
                retainerState.insertItem = this.insertItem;
                retainerState.lastItem = this.lastItem;
                retainerState.minRightRow = this.minRightRow;
                retainerState.overwriteInsert = this.overwriteInsert;
                retainerState.shown = this.shown;
                retainerState.willHit = this.willHit;
                return retainerState;
            }
        }

        private AlignTopRetainer() {
            this.mVisibleDanmakus = new Danmakus(1);
            this.mCancelFixingFlag = false;
            this.mConsumer = new RetainerConsumer();
        }

        public void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier) {
            AlignTopRetainer alignTopRetainer = this;
            BaseDanmaku baseDanmaku2 = baseDanmaku;
            IDisplayer iDisplayer2 = iDisplayer;
            Verifier verifier2 = verifier;
            if (!baseDanmaku.isOutside()) {
                float f;
                BaseDanmaku baseDanmaku3;
                boolean z;
                float allMarginTop = (float) iDisplayer.getAllMarginTop();
                boolean isShown = baseDanmaku.isShown();
                int i = 1;
                boolean z2 = false;
                boolean z3 = (isShown || alignTopRetainer.mVisibleDanmakus.isEmpty()) ? false : true;
                int margin = iDisplayer.getMargin();
                if (isShown) {
                    f = allMarginTop;
                    z2 = isShown;
                    baseDanmaku3 = null;
                    z = false;
                    i = 0;
                } else {
                    BaseDanmaku baseDanmaku4;
                    BaseDanmaku baseDanmaku5;
                    BaseDanmaku baseDanmaku6;
                    BaseDanmaku baseDanmaku7;
                    boolean z4;
                    int i2;
                    boolean z5;
                    Object obj;
                    boolean z6;
                    alignTopRetainer.mCancelFixingFlag = false;
                    Consumer consumer = alignTopRetainer.mConsumer;
                    consumer.disp = iDisplayer2;
                    consumer.drawItem = baseDanmaku2;
                    alignTopRetainer.mVisibleDanmakus.forEachSync(consumer);
                    RetainerState result = alignTopRetainer.mConsumer.result();
                    if (result != null) {
                        int i3 = result.lines;
                        baseDanmaku4 = result.insertItem;
                        baseDanmaku5 = result.firstItem;
                        baseDanmaku6 = result.lastItem;
                        baseDanmaku7 = result.minRightRow;
                        boolean z7 = result.overwriteInsert;
                        z4 = result.shown;
                        z = result.willHit;
                        boolean z8 = z7;
                        i2 = i3;
                        isShown = z8;
                    } else {
                        z4 = isShown;
                        z = z3;
                        baseDanmaku4 = null;
                        baseDanmaku5 = baseDanmaku4;
                        baseDanmaku6 = baseDanmaku5;
                        baseDanmaku7 = baseDanmaku6;
                        isShown = false;
                        i2 = 0;
                    }
                    if (baseDanmaku4 != null) {
                        if (baseDanmaku6 != null) {
                            f = baseDanmaku6.getBottom() + ((float) margin);
                        } else {
                            f = baseDanmaku4.getTop();
                        }
                        z5 = z;
                        if (baseDanmaku4 != baseDanmaku2) {
                            baseDanmaku3 = baseDanmaku4;
                            obj = 1;
                            z6 = false;
                            z = obj != null ? isOutVerticalEdge(isShown, baseDanmaku, iDisplayer, f, baseDanmaku5, baseDanmaku6) : false;
                            if (z) {
                                f = (float) iDisplayer.getAllMarginTop();
                                z3 = true;
                            } else {
                                i = baseDanmaku3 != null ? i2 - 1 : i2;
                                z3 = z5;
                            }
                            if (f != ((float) iDisplayer.getAllMarginTop())) {
                                z2 = z6;
                            }
                        }
                    } else if (isShown && baseDanmaku7 != null) {
                        z5 = z;
                        f = baseDanmaku7.getTop();
                        baseDanmaku3 = null;
                        obj = null;
                        z6 = false;
                        if (obj != null) {
                        }
                        if (z) {
                            if (baseDanmaku3 != null) {
                            }
                            z3 = z5;
                        } else {
                            f = (float) iDisplayer.getAllMarginTop();
                            z3 = true;
                        }
                        if (f != ((float) iDisplayer.getAllMarginTop())) {
                            z2 = z6;
                        }
                    } else if (baseDanmaku6 != null) {
                        f = baseDanmaku6.getBottom() + ((float) margin);
                        z6 = z4;
                        obj = 1;
                        z5 = false;
                        baseDanmaku3 = null;
                        if (obj != null) {
                        }
                        if (z) {
                            if (baseDanmaku3 != null) {
                            }
                            z3 = z5;
                        } else {
                            f = (float) iDisplayer.getAllMarginTop();
                            z3 = true;
                        }
                        if (f != ((float) iDisplayer.getAllMarginTop())) {
                            z2 = z6;
                        }
                    } else if (baseDanmaku5 != null) {
                        z5 = z;
                        f = baseDanmaku5.getTop();
                        baseDanmaku3 = baseDanmaku5;
                        obj = 1;
                        z6 = false;
                        if (obj != null) {
                        }
                        if (z) {
                            f = (float) iDisplayer.getAllMarginTop();
                            z3 = true;
                        } else {
                            if (baseDanmaku3 != null) {
                            }
                            z3 = z5;
                        }
                        if (f != ((float) iDisplayer.getAllMarginTop())) {
                            z2 = z6;
                        }
                    } else {
                        z5 = z;
                        f = (float) iDisplayer.getAllMarginTop();
                    }
                    z6 = z4;
                    obj = 1;
                    baseDanmaku3 = null;
                    if (obj != null) {
                    }
                    if (z) {
                        f = (float) iDisplayer.getAllMarginTop();
                        z3 = true;
                    } else {
                        if (baseDanmaku3 != null) {
                        }
                        z3 = z5;
                    }
                    if (f != ((float) iDisplayer.getAllMarginTop())) {
                        z2 = z6;
                    }
                }
                if (verifier2 == null || !verifier2.skipLayout(baseDanmaku2, f, r11, r2)) {
                    if (z) {
                        clear();
                    }
                    baseDanmaku2.layout(iDisplayer2, baseDanmaku.getLeft(), f);
                    if (!z2) {
                        alignTopRetainer.mVisibleDanmakus.removeItem(baseDanmaku3);
                        alignTopRetainer.mVisibleDanmakus.addItem(baseDanmaku2);
                    }
                }
            }
        }

        protected boolean isOutVerticalEdge(boolean z, BaseDanmaku baseDanmaku, IDisplayer iDisplayer, float f, BaseDanmaku baseDanmaku2, BaseDanmaku baseDanmaku3) {
            if (f >= ((float) iDisplayer.getAllMarginTop()) && (baseDanmaku2 == null || baseDanmaku2.getTop() <= null)) {
                if (f + baseDanmaku.paintHeight <= ((float) iDisplayer.getHeight())) {
                    return false;
                }
            }
            return true;
        }

        public void clear() {
            this.mCancelFixingFlag = true;
            this.mVisibleDanmakus.clear();
        }
    }

    private static class FTDanmakusRetainer extends AlignTopRetainer {
        private FTDanmakusRetainer() {
            super();
        }

        protected boolean isOutVerticalEdge(boolean z, BaseDanmaku baseDanmaku, IDisplayer iDisplayer, float f, BaseDanmaku baseDanmaku2, BaseDanmaku baseDanmaku3) {
            return f + baseDanmaku.paintHeight > ((float) iDisplayer.getHeight());
        }
    }

    private static class AlignBottomRetainer extends FTDanmakusRetainer {
        protected RetainerConsumer mConsumer;
        protected Danmakus mVisibleDanmakus;

        protected class RetainerConsumer extends Consumer<BaseDanmaku, RetainerState> {
            public IDisplayer disp;
            public BaseDanmaku drawItem = null;
            public BaseDanmaku firstItem = null;
            int lines = 0;
            public BaseDanmaku removeItem = null;
            float topPos;
            boolean willHit = false;

            protected RetainerConsumer() {
            }

            public void before() {
                this.lines = 0;
                this.firstItem = null;
                this.removeItem = null;
                this.willHit = false;
            }

            public int accept(BaseDanmaku baseDanmaku) {
                if (AlignBottomRetainer.this.mCancelFixingFlag) {
                    return 1;
                }
                this.lines++;
                if (baseDanmaku == this.drawItem) {
                    this.removeItem = null;
                    this.willHit = false;
                    return 1;
                }
                if (this.firstItem == null) {
                    this.firstItem = baseDanmaku;
                    if (this.firstItem.getBottom() != ((float) this.disp.getHeight())) {
                        return 1;
                    }
                }
                if (this.topPos < ((float) this.disp.getAllMarginTop())) {
                    this.removeItem = null;
                    return 1;
                }
                IDisplayer iDisplayer = this.disp;
                BaseDanmaku baseDanmaku2 = this.drawItem;
                this.willHit = DanmakuUtils.willHitInDuration(iDisplayer, baseDanmaku, baseDanmaku2, baseDanmaku2.getDuration(), this.drawItem.getTimer().currMillisecond);
                if (this.willHit) {
                    this.topPos = (baseDanmaku.getTop() - ((float) this.disp.getMargin())) - this.drawItem.paintHeight;
                    return 0;
                }
                this.removeItem = baseDanmaku;
                return 1;
            }

            public RetainerState result() {
                RetainerState retainerState = new RetainerState();
                retainerState.lines = this.lines;
                retainerState.firstItem = this.firstItem;
                retainerState.removeItem = this.removeItem;
                retainerState.willHit = this.willHit;
                return retainerState;
            }
        }

        private AlignBottomRetainer() {
            super();
            this.mConsumer = new RetainerConsumer();
            this.mVisibleDanmakus = new Danmakus(2);
        }

        public void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier) {
            AlignTopRetainer alignTopRetainer = this;
            BaseDanmaku baseDanmaku2 = baseDanmaku;
            IDisplayer iDisplayer2 = iDisplayer;
            Verifier verifier2 = verifier;
            if (!baseDanmaku.isOutside()) {
                boolean z;
                float f;
                BaseDanmaku baseDanmaku3;
                boolean isShown = baseDanmaku.isShown();
                float top = isShown ? baseDanmaku.getTop() : -1.0f;
                boolean z2 = true;
                int i = 0;
                boolean z3 = (isShown || alignTopRetainer.mVisibleDanmakus.isEmpty()) ? false : true;
                if (top < ((float) iDisplayer.getAllMarginTop())) {
                    top = ((float) iDisplayer.getHeight()) - baseDanmaku2.paintHeight;
                }
                if (isShown) {
                    z = isShown;
                    f = top;
                    z2 = z3;
                    baseDanmaku3 = null;
                    isShown = false;
                } else {
                    int i2;
                    boolean z4;
                    BaseDanmaku baseDanmaku4;
                    alignTopRetainer.mCancelFixingFlag = false;
                    Consumer consumer = alignTopRetainer.mConsumer;
                    consumer.topPos = top;
                    consumer.disp = iDisplayer2;
                    consumer.drawItem = baseDanmaku2;
                    alignTopRetainer.mVisibleDanmakus.forEachSync(consumer);
                    RetainerState result = alignTopRetainer.mConsumer.result();
                    f = alignTopRetainer.mConsumer.topPos;
                    if (result != null) {
                        int i3 = result.lines;
                        BaseDanmaku baseDanmaku5 = result.firstItem;
                        BaseDanmaku baseDanmaku6 = result.removeItem;
                        boolean z5 = result.shown;
                        i2 = i3;
                        z4 = result.willHit;
                        baseDanmaku4 = baseDanmaku5;
                        baseDanmaku3 = baseDanmaku6;
                        z = z5;
                    } else {
                        z = isShown;
                        z4 = z3;
                        baseDanmaku4 = null;
                        baseDanmaku3 = baseDanmaku4;
                        i2 = 0;
                    }
                    isShown = isOutVerticalEdge(false, baseDanmaku, iDisplayer, f, baseDanmaku4, null);
                    if (isShown) {
                        f = ((float) iDisplayer.getHeight()) - baseDanmaku2.paintHeight;
                        i = 1;
                    } else {
                        z2 = f >= ((float) iDisplayer.getAllMarginTop()) ? false : z4;
                        i = baseDanmaku3 != null ? i2 - 1 : i2;
                    }
                }
                if (verifier2 == null || !verifier2.skipLayout(baseDanmaku2, f, r12, r11)) {
                    if (isShown) {
                        clear();
                    }
                    baseDanmaku2.layout(iDisplayer2, baseDanmaku.getLeft(), f);
                    if (!z) {
                        alignTopRetainer.mVisibleDanmakus.removeItem(baseDanmaku3);
                        alignTopRetainer.mVisibleDanmakus.addItem(baseDanmaku2);
                    }
                }
            }
        }

        protected boolean isOutVerticalEdge(boolean z, BaseDanmaku baseDanmaku, IDisplayer iDisplayer, float f, BaseDanmaku baseDanmaku2, BaseDanmaku baseDanmaku3) {
            if (f >= ((float) iDisplayer.getAllMarginTop())) {
                if (baseDanmaku2 == null || baseDanmaku2.getBottom() == ((float) iDisplayer.getHeight())) {
                    return false;
                }
            }
            return true;
        }

        public void clear() {
            this.mCancelFixingFlag = true;
            this.mVisibleDanmakus.clear();
        }
    }

    private static class RetainerState {
        public BaseDanmaku firstItem;
        public BaseDanmaku insertItem;
        public BaseDanmaku lastItem;
        public int lines;
        public BaseDanmaku minRightRow;
        public boolean overwriteInsert;
        public BaseDanmaku removeItem;
        public boolean shown;
        public boolean willHit;

        private RetainerState() {
            this.lines = 0;
            this.insertItem = null;
            this.firstItem = null;
            this.lastItem = null;
            this.minRightRow = null;
            this.removeItem = null;
            this.overwriteInsert = false;
            this.shown = false;
            this.willHit = false;
        }
    }

    public DanmakusRetainer(boolean z) {
        alignBottom(z);
    }

    public void alignBottom(boolean z) {
        this.rldrInstance = z ? new AlignBottomRetainer() : new AlignTopRetainer();
        this.lrdrInstance = z ? new AlignBottomRetainer() : new AlignTopRetainer();
        if (!this.ftdrInstance) {
            this.ftdrInstance = new FTDanmakusRetainer();
        }
        if (!this.fbdrInstance) {
            this.fbdrInstance = new AlignBottomRetainer();
        }
    }

    public void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier) {
        int type = baseDanmaku.getType();
        if (type == 1) {
            this.rldrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 4) {
            this.fbdrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 5) {
            this.ftdrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 6) {
            this.lrdrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 7) {
            baseDanmaku.layout(iDisplayer, 0.0f, 0.0f);
        }
    }

    public void clear() {
        IDanmakusRetainer iDanmakusRetainer = this.rldrInstance;
        if (iDanmakusRetainer != null) {
            iDanmakusRetainer.clear();
        }
        iDanmakusRetainer = this.lrdrInstance;
        if (iDanmakusRetainer != null) {
            iDanmakusRetainer.clear();
        }
        iDanmakusRetainer = this.ftdrInstance;
        if (iDanmakusRetainer != null) {
            iDanmakusRetainer.clear();
        }
        iDanmakusRetainer = this.fbdrInstance;
        if (iDanmakusRetainer != null) {
            iDanmakusRetainer.clear();
        }
    }

    public void release() {
        clear();
    }
}
