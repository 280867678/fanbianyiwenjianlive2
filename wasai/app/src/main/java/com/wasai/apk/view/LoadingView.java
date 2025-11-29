package com.wasai.apk.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.wasai.apk.C4605a;

/* loaded from: classes2.dex */
public class LoadingView extends View {

    /* renamed from: f */
    private Handler f23275f;

    /* renamed from: g */
    private int f23276g;

    /* renamed from: a */
    private final int f23270a = 100;

    /* renamed from: b */
    private int f23271b = 8;

    /* renamed from: c */
    private int f23272c = 150;

    /* renamed from: d */
    private int f23273d = this.f23271b * this.f23272c;

    /* renamed from: e */
    private int f23274e = 1;

    /* renamed from: h */
    private int f23277h = 1;

    /* renamed from: i */
    private int f23278i = 1;

    /* renamed from: a */
    static /* synthetic */ int m3652a(LoadingView loadingView) {
        int i = loadingView.f23274e;
        loadingView.f23274e = i + 1;
        return i;
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3653a(context, attributeSet);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f23276g = 0;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = this.f23275f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f23275f = null;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.rotate(this.f23276g);
        this.f23276g %= SpatialRelationUtil.A_CIRCLE_DEGREE;
        setRotation(this.f23276g);
        if (this.f23275f == null) {
            m3654a();
        }
        this.f23275f.sendEmptyMessageDelayed(100, this.f23277h);
    }

    /* renamed from: a */
    private void m3653a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4605a.C4606a.LoadingView);
            this.f23271b = obtainStyledAttributes.getInt(0, this.f23271b);
            this.f23272c = obtainStyledAttributes.getInt(1, this.f23272c);
            obtainStyledAttributes.recycle();
        }
        m3654a();
        int i = this.f23271b;
        this.f23273d = this.f23272c * i;
        this.f23277h = this.f23273d / i;
        this.f23278i = SpatialRelationUtil.A_CIRCLE_DEGREE / i;
    }

    public int getFrameCount() {
        return this.f23271b;
    }

    public void setFrameCount(int i) {
        this.f23271b = i;
    }

    public int getFrameInterval() {
        return this.f23272c;
    }

    public void setFrameInterval(int i) {
        this.f23272c = i;
    }

    /* renamed from: a */
    private void m3654a() {
        this.f23275f = new Handler() { // from class: com.wasai.apk.view.LoadingView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 100) {
                    LoadingView.m3652a(LoadingView.this);
                    LoadingView.this.f23276g += LoadingView.this.f23278i;
                    if (LoadingView.this.f23274e > LoadingView.this.f23271b) {
                        LoadingView.this.f23274e = 1;
                    }
                    LoadingView.this.postInvalidate();
                }
            }
        };
    }
}
