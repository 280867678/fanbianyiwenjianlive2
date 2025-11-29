package co.tinode.tindroid.widgets;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.JCUITemplateUtil;

/* loaded from: classes2.dex */
public class WaitView extends LinearLayout {
    public static final String TAG = "co.tinode.tindroid.widgets.WaitView";
    public Context context;
    public int downX;
    public int downY;
    public int lastX;
    public int lastY;
    public LinearLayout layout_root1;
    public OnWaitViewClickListener onWaitViewClickListener;
    public ViewGroup parent;
    public int parentHeight;
    public int parentWidth;
    public TextView tv_num;
    public int upX;
    public int upY;

    /* loaded from: classes2.dex */
    public interface OnWaitViewClickListener {
        void onWaitViewClick();
    }

    public WaitView(Context context) {
        super(context);
        this.downX = 0;
        this.downY = 0;
        this.upX = 0;
        this.upY = 0;
    }

    public WaitView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.downX = 0;
        this.downY = 0;
        this.upX = 0;
        this.upY = 0;
        this.context = context;
        LayoutInflater.from(context).inflate(C1528R.C1532layout.ui_layout_waitview, this);
        this.tv_num = (TextView) findViewById(C1528R.C1531id.tv_num);
        LinearLayout linearLayout = (LinearLayout) findViewById(C1528R.C1531id.layout_root1);
        this.layout_root1 = linearLayout;
        LayerDrawable layerDrawable = (LayerDrawable) linearLayout.getBackground();
        GradientDrawable gradientDrawable = (GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout1);
        GradientDrawable gradientDrawable2 = (GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout2);
        GradientDrawable gradientDrawable3 = (GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout3);
        GradientDrawable gradientDrawable4 = (GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout4);
        GradientDrawable gradientDrawable5 = (GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout5);
        gradientDrawable.setColor(JCUITemplateUtil.getInstance().getThemeColor());
        gradientDrawable.setAlpha(0);
        gradientDrawable2.setColor(JCUITemplateUtil.getInstance().getThemeColor());
        gradientDrawable2.setAlpha(10);
        gradientDrawable3.setColor(JCUITemplateUtil.getInstance().getThemeColor());
        gradientDrawable3.setAlpha(20);
        gradientDrawable4.setColor(JCUITemplateUtil.getInstance().getThemeColor());
        gradientDrawable4.setAlpha(30);
        gradientDrawable5.setColor(JCUITemplateUtil.getInstance().getThemeColor());
        gradientDrawable5.setAlpha(40);
        GradientDrawable gradientDrawable6 = (GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout_white);
        ((GradientDrawable) layerDrawable.findDrawableByLayerId(C1528R.C1531id.layout_yellow)).setColor(JCUITemplateUtil.getInstance().getThemeColor());
        this.tv_num.setText("");
    }

    private void moveHide(int i) {
        if (i >= this.parentWidth / 2) {
            animate().setInterpolator(new DecelerateInterpolator()).setDuration(200L).xBy((this.parentWidth - getWidth()) - getX()).start();
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "x", getX(), 0.0f);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(200L);
        ofFloat.start();
    }

    public OnWaitViewClickListener getOnWaitViewClickListener() {
        return this.onWaitViewClickListener;
    }

    public void hideView() {
        setVisibility(8);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnWaitViewClickListener onWaitViewClickListener;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            ViewParent parent = getParent();
            this.lastX = rawX;
            this.downX = rawX;
            this.lastY = rawY;
            this.downY = rawY;
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                ViewGroup viewGroup = (ViewGroup) parent;
                this.parent = viewGroup;
                this.parentHeight = viewGroup.getHeight();
                this.parentWidth = this.parent.getWidth();
            }
        } else if (action == 1) {
            this.upX = (int) motionEvent.getRawX();
            this.upY = (int) motionEvent.getRawY();
            int abs = Math.abs(Math.abs(this.upX) - Math.abs(this.downX));
            int abs2 = Math.abs(Math.abs(this.upY) - Math.abs(this.downY));
            if (Math.max(abs, abs2) <= 200 && (onWaitViewClickListener = this.onWaitViewClickListener) != null) {
                onWaitViewClickListener.onWaitViewClick();
            }
            if (Math.max(abs, abs2) > 200) {
                moveHide(rawX);
            }
        } else if (action == 2) {
            float x = getX() + (rawX - this.lastX);
            float y = getY() + (rawY - this.lastY);
            float f = 0.0f;
            if (x < 0.0f) {
                x = 0.0f;
            } else if (x > this.parentWidth - getWidth()) {
                x = this.parentWidth - getWidth();
            }
            double applyDimension = TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics());
            if (y >= 0.0f) {
                double d = y;
                double height = this.parentHeight - getHeight();
                Double.isNaN(height);
                Double.isNaN(applyDimension);
                if (d > height - applyDimension) {
                    double height2 = this.parentHeight - getHeight();
                    Double.isNaN(height2);
                    Double.isNaN(applyDimension);
                    d = height2 - applyDimension;
                }
                f = (float) d;
            }
            if (Math.max(Math.abs(Math.abs(this.upX) - Math.abs(this.downX)), Math.abs(Math.abs(this.upY) - Math.abs(this.downY))) >= 200) {
                setX(x);
                setY(f);
                this.lastX = rawX;
                this.lastY = rawY;
            }
        }
        return true;
    }

    public void setOnWaitViewClickListener(OnWaitViewClickListener onWaitViewClickListener) {
        this.onWaitViewClickListener = onWaitViewClickListener;
    }

    public void showView() {
        if (JCUIInterface.getInstance().getJcMyOrderData() == null) {
            hideView();
            return;
        }
        TextView textView = this.tv_num;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(JCUIInterface.getInstance().getJcMyOrderData().getWaitingCount() > 0 ? JCUIInterface.getInstance().getJcMyOrderData().getWaitingCount() : 1);
        textView.setText(sb.toString());
        setVisibility(0);
    }
}
