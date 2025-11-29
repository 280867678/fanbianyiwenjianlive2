package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.os.Handler;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHandler.Callback;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AlphaValue;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;

public class FakeDanmakuView extends DanmakuView implements Callback {
    private long mBeginTimeMills;
    private Bitmap mBufferBitmap;
    private Canvas mBufferCanvas;
    private long mEndTimeMills;
    private long mExpectBeginMills = 0;
    private long mFrameIntervalMills = 16;
    private int mHeight = 0;
    private boolean mIsRelease;
    private OnFrameAvailableListener mOnFrameAvailableListener;
    private DanmakuTimer mOuterTimer;
    private int mRetryCount = 0;
    private float mScale = 1.0f;
    private DanmakuTimer mTimer;
    private int mWidth = 0;

    private class CustomParser extends BaseDanmakuParser {
        private final long edTime;
        private final BaseDanmakuParser mBaseParser;
        private float mDispScaleX;
        private float mDispScaleY;
        private int mViewWidth;
        private final long stTime;

        public CustomParser(BaseDanmakuParser baseDanmakuParser, long j, long j2) {
            this.mBaseParser = baseDanmakuParser;
            this.stTime = j;
            this.edTime = j2;
        }

        protected com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus parse() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r0 = new com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
            r0.<init>();
            r1 = r6.mBaseParser;	 Catch:{ Exception -> 0x0014 }
            r1 = r1.getDanmakus();	 Catch:{ Exception -> 0x0014 }
            r2 = r6.stTime;	 Catch:{ Exception -> 0x0014 }
            r4 = r6.edTime;	 Catch:{ Exception -> 0x0014 }
            r1 = r1.subnew(r2, r4);	 Catch:{ Exception -> 0x0014 }
            goto L_0x001a;
        L_0x0014:
            r1 = r6.mBaseParser;
            r1 = r1.getDanmakus();
        L_0x001a:
            if (r1 != 0) goto L_0x001d;
        L_0x001c:
            return r0;
        L_0x001d:
            r2 = new com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$CustomParser$1;
            r2.<init>(r0);
            r1.forEach(r2);
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView.CustomParser.parse():com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus");
        }

        public BaseDanmakuParser setDisplayer(IDisplayer iDisplayer) {
            super.setDisplayer(iDisplayer);
            BaseDanmakuParser baseDanmakuParser = this.mBaseParser;
            if (baseDanmakuParser != null) {
                if (baseDanmakuParser.getDisplayer() != null) {
                    this.mDispScaleX = ((float) this.mDispWidth) / ((float) this.mBaseParser.getDisplayer().getWidth());
                    this.mDispScaleY = ((float) this.mDispHeight) / ((float) this.mBaseParser.getDisplayer().getHeight());
                    if (this.mViewWidth <= 1) {
                        this.mViewWidth = iDisplayer.getWidth();
                    }
                }
            }
            return this;
        }

        protected float getViewportSizeFactor() {
            return (((float) this.mContext.mDanmakuFactory.MAX_DANMAKU_DURATION) * 1.1f) / (((float) (((long) this.mViewWidth) * DanmakuFactory.COMMON_DANMAKU_DURATION)) / 682.0f);
        }
    }

    public interface OnFrameAvailableListener {
        void onConfig(DanmakuContext danmakuContext);

        void onFailed(int i, String str);

        void onFrameAvailable(long j, Bitmap bitmap);

        void onFramesFinished(long j);
    }

    public void danmakuShown(BaseDanmaku baseDanmaku) {
    }

    public void drawingFinished() {
    }

    public boolean isShown() {
        return true;
    }

    public boolean isViewReady() {
        return true;
    }

    protected void onDraw(Canvas canvas) {
    }

    public void prepared() {
    }

    public FakeDanmakuView(Context context) {
        super(context);
    }

    public FakeDanmakuView(Context context, int i, int i2, float f) {
        super(context);
        this.mWidth = i;
        this.mHeight = i2;
        this.mScale = f;
        initBufferCanvas(i, i2);
    }

    public void initBufferCanvas(int i, int i2) {
        this.mBufferBitmap = Bitmap.createBitmap(i, i2, Config.ARGB_8888);
        this.mBufferCanvas = new Canvas(this.mBufferBitmap);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long drawDanmakus() {
        /*
        r10 = this;
        r0 = r10.mIsRelease;
        r1 = 0;
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        return r1;
    L_0x0007:
        r0 = r10.mBufferCanvas;
        if (r0 != 0) goto L_0x000c;
    L_0x000b:
        return r1;
    L_0x000c:
        r3 = r10.mBufferBitmap;
        if (r3 == 0) goto L_0x00b5;
    L_0x0010:
        r4 = r3.isRecycled();
        if (r4 == 0) goto L_0x0018;
    L_0x0016:
        goto L_0x00b5;
    L_0x0018:
        r1 = 0;
        r3.eraseColor(r1);
        r2 = r10.mClearFlag;
        if (r2 == 0) goto L_0x0026;
    L_0x0020:
        com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DrawHelper.clearCanvas(r0);
        r10.mClearFlag = r1;
        goto L_0x002f;
    L_0x0026:
        r2 = r10.handler;
        if (r2 == 0) goto L_0x002f;
    L_0x002a:
        r2 = r10.handler;
        r2.draw(r0);
    L_0x002f:
        r0 = r10.mOnFrameAvailableListener;
        if (r0 == 0) goto L_0x00b0;
    L_0x0033:
        r2 = r10.mOuterTimer;
        r4 = r2.currMillisecond;
        r6 = r10.mExpectBeginMills;	 Catch:{ Exception -> 0x007f }
        r8 = r10.mFrameIntervalMills;	 Catch:{ Exception -> 0x007f }
        r6 = r6 - r8;
        r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));
        if (r2 < 0) goto L_0x0067;
    L_0x0040:
        r2 = r10.mScale;	 Catch:{ Exception -> 0x007f }
        r6 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r7 = 1;
        r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1));
        if (r2 != 0) goto L_0x004b;
    L_0x0049:
        r7 = 0;
        goto L_0x005f;
    L_0x004b:
        r2 = r10.mWidth;	 Catch:{ Exception -> 0x007f }
        r2 = (float) r2;	 Catch:{ Exception -> 0x007f }
        r6 = r10.mScale;	 Catch:{ Exception -> 0x007f }
        r2 = r2 * r6;
        r2 = (int) r2;	 Catch:{ Exception -> 0x007f }
        r6 = r10.mHeight;	 Catch:{ Exception -> 0x007f }
        r6 = (float) r6;	 Catch:{ Exception -> 0x007f }
        r8 = r10.mScale;	 Catch:{ Exception -> 0x007f }
        r6 = r6 * r8;
        r6 = (int) r6;	 Catch:{ Exception -> 0x007f }
        r3 = android.graphics.Bitmap.createScaledBitmap(r3, r2, r6, r7);	 Catch:{ Exception -> 0x007f }
    L_0x005f:
        r0.onFrameAvailable(r4, r3);	 Catch:{ Exception -> 0x007f }
        if (r7 == 0) goto L_0x0067;
    L_0x0064:
        r3.recycle();	 Catch:{ Exception -> 0x007f }
    L_0x0067:
        r2 = r10.mEndTimeMills;
        r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r6 < 0) goto L_0x00b0;
    L_0x006d:
        r10.release();
        r2 = r10.mTimer;
        if (r2 == 0) goto L_0x0079;
    L_0x0074:
        r6 = r10.mEndTimeMills;
        r2.update(r6);
    L_0x0079:
        r0.onFramesFinished(r4);
        goto L_0x00b0;
    L_0x007d:
        r1 = move-exception;
        goto L_0x009a;
    L_0x007f:
        r2 = move-exception;
        r10.release();	 Catch:{ all -> 0x007d }
        r3 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        r2 = r2.getMessage();	 Catch:{ all -> 0x007d }
        r0.onFailed(r3, r2);	 Catch:{ all -> 0x007d }
        r2 = r10.mEndTimeMills;
        r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r6 < 0) goto L_0x00b0;
    L_0x0092:
        r10.release();
        r2 = r10.mTimer;
        if (r2 == 0) goto L_0x0079;
    L_0x0099:
        goto L_0x0074;
    L_0x009a:
        r2 = r10.mEndTimeMills;
        r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r6 < 0) goto L_0x00af;
    L_0x00a0:
        r10.release();
        r2 = r10.mTimer;
        if (r2 == 0) goto L_0x00ac;
    L_0x00a7:
        r6 = r10.mEndTimeMills;
        r2.update(r6);
    L_0x00ac:
        r0.onFramesFinished(r4);
    L_0x00af:
        throw r1;
    L_0x00b0:
        r10.mRequestRender = r1;
        r0 = 2;
        return r0;
    L_0x00b5:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView.drawDanmakus():long");
    }

    public void release() {
        this.mIsRelease = true;
        super.release();
        this.mBufferBitmap = null;
    }

    public int getViewWidth() {
        return this.mWidth;
    }

    public int getViewHeight() {
        return this.mHeight;
    }

    public void prepare(BaseDanmakuParser baseDanmakuParser, DanmakuContext danmakuContext) {
        BaseDanmakuParser customParser = new CustomParser(baseDanmakuParser, this.mBeginTimeMills, this.mEndTimeMills);
        try {
            baseDanmakuParser = (DanmakuContext) danmakuContext.clone();
            baseDanmakuParser.resetContext();
            baseDanmakuParser.transparency = AlphaValue.MAX;
            baseDanmakuParser.setDanmakuTransparency(((float) danmakuContext.transparency) / ((float) AlphaValue.MAX));
            baseDanmakuParser.mGlobalFlagValues.FILTER_RESET_FLAG = danmakuContext.mGlobalFlagValues.FILTER_RESET_FLAG;
            baseDanmakuParser.setDanmakuSync(null);
            baseDanmakuParser.unregisterAllConfigChangedCallbacks();
            baseDanmakuParser.mGlobalFlagValues.updateAll();
        } catch (BaseDanmakuParser baseDanmakuParser2) {
            baseDanmakuParser2.printStackTrace();
            baseDanmakuParser2 = danmakuContext;
        }
        baseDanmakuParser2.updateMethod = (byte) 1;
        OnFrameAvailableListener onFrameAvailableListener = this.mOnFrameAvailableListener;
        if (onFrameAvailableListener != null) {
            onFrameAvailableListener.onConfig(baseDanmakuParser2);
        }
        super.prepare(customParser, baseDanmakuParser2);
        this.handler.setIdleSleep(false);
        this.handler.enableNonBlockMode(true);
    }

    public void setTimeRange(long j, long j2) {
        this.mExpectBeginMills = j;
        this.mBeginTimeMills = Math.max(0, j - 30000);
        this.mEndTimeMills = j2;
    }

    public void setOnFrameAvailableListener(OnFrameAvailableListener onFrameAvailableListener) {
        this.mOnFrameAvailableListener = onFrameAvailableListener;
    }

    public void getFrameAtTime(final int i) {
        int i2 = this.mRetryCount;
        this.mRetryCount = i2 + 1;
        if (i2 > 5) {
            release();
            i = this.mOnFrameAvailableListener;
            if (i != 0) {
                i.onFailed(100, "not prepared");
            }
        } else if (isPrepared()) {
            this.mFrameIntervalMills = (long) (1000 / i);
            setCallback(this);
            long max = Math.max(0, this.mExpectBeginMills - ((getConfig().mDanmakuFactory.MAX_DANMAKU_DURATION * 3) / 2));
            this.mOuterTimer = new DanmakuTimer(max);
            start(max);
        } else {
            Handler handler = this.handler;
            if (handler != null) {
                handler.postDelayed(new Runnable() {
                    public void run() {
                        FakeDanmakuView.this.getFrameAtTime(i);
                    }
                }, 1000);
            }
        }
    }

    public void updateTimer(DanmakuTimer danmakuTimer) {
        this.mTimer = danmakuTimer;
        danmakuTimer.update(this.mOuterTimer.currMillisecond);
        this.mOuterTimer.add(this.mFrameIntervalMills);
        danmakuTimer.add(this.mFrameIntervalMills);
    }
}
