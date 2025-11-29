package com.mh.webappStart.view;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.view.ViewConfiguration;

public class MyClickListener implements OnTouchListener {
    private static int timeout = 400;
    private int clickCount = 0;
    private Handler handler;
    private Context mContext;
    private boolean mScrolling;
    private boolean mZooming;
    private MyClickCallBack myClickCallBack;
    private float touchDownX;
    private float touchDownY;

    public interface MyClickCallBack {
        void doubleClick();

        void oneClick();
    }

    public MyClickListener(Context context, MyClickCallBack myClickCallBack) {
        this.mContext = context;
        this.myClickCallBack = myClickCallBack;
        this.handler = new Handler();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view = motionEvent.getAction();
        if (view == null) {
            this.touchDownX = motionEvent.getX();
            this.touchDownY = motionEvent.getY();
            this.mScrolling = false;
            this.mZooming = false;
        } else if (view == 1) {
            this.clickCount += 1;
            this.handler.postDelayed(new Runnable() {
                public void run() {
                    if (MyClickListener.this.clickCount == 1) {
                        if (!(MyClickListener.this.mScrolling || MyClickListener.this.mZooming)) {
                            MyClickListener.this.myClickCallBack.oneClick();
                        }
                    } else if (MyClickListener.this.clickCount == 2) {
                        MyClickListener.this.myClickCallBack.doubleClick();
                    }
                    MyClickListener.this.handler.removeCallbacksAndMessages(null);
                    MyClickListener.this.clickCount = 0;
                    MyClickListener.this.mScrolling = false;
                    MyClickListener.this.mZooming = false;
                }
            }, (long) timeout);
        } else if (view == 2) {
            if (Math.abs(this.touchDownX - motionEvent.getX()) < ((float) ViewConfiguration.get(this.mContext).getScaledTouchSlop())) {
                if (Math.abs(this.touchDownY - motionEvent.getY()) < ((float) ViewConfiguration.get(this.mContext).getScaledTouchSlop())) {
                    this.mScrolling = false;
                    if (Math.abs(this.touchDownX - motionEvent.getX()) < 1101004800) {
                        if (Math.abs(this.touchDownY - motionEvent.getY()) >= 1101004800) {
                            this.mZooming = false;
                        }
                    }
                    this.mZooming = true;
                }
            }
            this.mScrolling = true;
            if (Math.abs(this.touchDownX - motionEvent.getX()) < 1101004800) {
                if (Math.abs(this.touchDownY - motionEvent.getY()) >= 1101004800) {
                    this.mZooming = false;
                }
            }
            this.mZooming = true;
        }
        return false;
    }
}
