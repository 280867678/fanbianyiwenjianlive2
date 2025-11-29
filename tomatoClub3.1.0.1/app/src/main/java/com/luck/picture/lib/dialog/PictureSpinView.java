package com.luck.picture.lib.dialog;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.luck.picture.lib.R$drawable;

/* loaded from: classes.dex */
public class PictureSpinView extends ImageView implements c {
    private float a;
    private int b;
    private boolean c;
    private Runnable d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PictureSpinView pictureSpinView;
            PictureSpinView.this.a += 30.0f;
            PictureSpinView pictureSpinView2 = PictureSpinView.this;
            pictureSpinView2.a = pictureSpinView2.a < 360.0f ? PictureSpinView.this.a : PictureSpinView.this.a - 360.0f;
            PictureSpinView.this.invalidate();
            if (PictureSpinView.this.c) {
                PictureSpinView.this.postDelayed(this, pictureSpinView.b);
            }
        }
    }

    public PictureSpinView(Context context) {
        super(context);
        a();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        post(this.d);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.c = false;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.rotate(this.a, getWidth() / 2, getHeight() / 2);
        super.onDraw(canvas);
    }

    public void setAnimationSpeed(float f) {
        this.b = (int) (83.0f / f);
    }

    public PictureSpinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        setImageResource(R$drawable.kprogresshud_spinner);
        this.b = 83;
        this.d = new a();
    }
}
