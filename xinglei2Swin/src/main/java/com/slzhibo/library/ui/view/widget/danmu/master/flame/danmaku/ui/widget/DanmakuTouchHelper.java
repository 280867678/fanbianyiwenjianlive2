package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.GestureDetector.OnGestureListener;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import android.view.View;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.IDanmakuView.OnDanmakuClickListener;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus.DefaultConsumer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;

public class DanmakuTouchHelper {
    private IDanmakuView danmakuView;
    private RectF mDanmakuBounds;
    private final OnGestureListener mOnGestureListener = new SimpleOnGestureListener() {
        public boolean onDown(MotionEvent motionEvent) {
            if (DanmakuTouchHelper.this.danmakuView == null || DanmakuTouchHelper.this.danmakuView.getOnDanmakuClickListener() == null) {
                return null;
            }
            motionEvent = DanmakuTouchHelper.this;
            motionEvent.mXOff = motionEvent.danmakuView.getXOff();
            motionEvent = DanmakuTouchHelper.this;
            motionEvent.mYOff = motionEvent.danmakuView.getYOff();
            return true;
        }

        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            motionEvent = DanmakuTouchHelper.this.touchHitDanmaku(motionEvent.getX(), motionEvent.getY());
            boolean z = false;
            if (!(motionEvent == null || motionEvent.isEmpty())) {
                z = DanmakuTouchHelper.this.performDanmakuClick(motionEvent, false);
            }
            return !z ? DanmakuTouchHelper.this.performViewClick() : z;
        }

        public void onLongPress(MotionEvent motionEvent) {
            if (DanmakuTouchHelper.this.danmakuView.getOnDanmakuClickListener() != null) {
                DanmakuTouchHelper danmakuTouchHelper = DanmakuTouchHelper.this;
                danmakuTouchHelper.mXOff = danmakuTouchHelper.danmakuView.getXOff();
                danmakuTouchHelper = DanmakuTouchHelper.this;
                danmakuTouchHelper.mYOff = danmakuTouchHelper.danmakuView.getYOff();
                motionEvent = DanmakuTouchHelper.this.touchHitDanmaku(motionEvent.getX(), motionEvent.getY());
                if (!(motionEvent == null || motionEvent.isEmpty())) {
                    DanmakuTouchHelper.this.performDanmakuClick(motionEvent, true);
                }
            }
        }
    };
    private final GestureDetector mTouchDelegate;
    private float mXOff;
    private float mYOff;

    private DanmakuTouchHelper(IDanmakuView iDanmakuView) {
        this.danmakuView = iDanmakuView;
        this.mDanmakuBounds = new RectF();
        this.mTouchDelegate = new GestureDetector(((View) iDanmakuView).getContext(), this.mOnGestureListener);
    }

    public static synchronized DanmakuTouchHelper instance(IDanmakuView iDanmakuView) {
        DanmakuTouchHelper danmakuTouchHelper;
        synchronized (DanmakuTouchHelper.class) {
            danmakuTouchHelper = new DanmakuTouchHelper(iDanmakuView);
        }
        return danmakuTouchHelper;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mTouchDelegate.onTouchEvent(motionEvent);
    }

    private boolean performDanmakuClick(IDanmakus iDanmakus, boolean z) {
        OnDanmakuClickListener onDanmakuClickListener = this.danmakuView.getOnDanmakuClickListener();
        if (onDanmakuClickListener == null) {
            return null;
        }
        if (z) {
            return onDanmakuClickListener.onDanmakuLongClick(iDanmakus);
        }
        return onDanmakuClickListener.onDanmakuClick(iDanmakus);
    }

    private boolean performViewClick() {
        OnDanmakuClickListener onDanmakuClickListener = this.danmakuView.getOnDanmakuClickListener();
        return onDanmakuClickListener != null ? onDanmakuClickListener.onViewClick(this.danmakuView) : false;
    }

    private IDanmakus touchHitDanmaku(final float f, final float f2) {
        final IDanmakus danmakus = new Danmakus();
        this.mDanmakuBounds.setEmpty();
        IDanmakus currentVisibleDanmakus = this.danmakuView.getCurrentVisibleDanmakus();
        if (!(currentVisibleDanmakus == null || currentVisibleDanmakus.isEmpty())) {
            currentVisibleDanmakus.forEachSync(new DefaultConsumer<BaseDanmaku>() {
                public int accept(BaseDanmaku baseDanmaku) {
                    if (baseDanmaku != null) {
                        DanmakuTouchHelper.this.mDanmakuBounds.set(baseDanmaku.getLeft(), baseDanmaku.getTop(), baseDanmaku.getRight(), baseDanmaku.getBottom());
                        if (DanmakuTouchHelper.this.mDanmakuBounds.intersect(f - DanmakuTouchHelper.this.mXOff, f2 - DanmakuTouchHelper.this.mYOff, f + DanmakuTouchHelper.this.mXOff, f2 + DanmakuTouchHelper.this.mYOff)) {
                            danmakus.addItem(baseDanmaku);
                        }
                    }
                    return null;
                }
            });
        }
        return danmakus;
    }
}
