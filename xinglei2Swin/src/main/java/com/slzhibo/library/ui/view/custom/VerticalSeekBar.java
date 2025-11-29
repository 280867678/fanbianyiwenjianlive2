package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import java.util.ArrayList;
import java.util.List;

public class VerticalSeekBar extends AppCompatSeekBar {
    private List<onSeekSizeChangeListener> listeners = new ArrayList();

    public interface onSeekSizeChangeListener {
        void onSeekProgress(int i);

        void onSeekSizeChangeEnd(int i);

        void onSeekSizeChangeStar(int i);
    }

    public void addOnSeekSizeChangeListener(onSeekSizeChangeListener onseeksizechangelistener) {
        List list = this.listeners;
        if (list != null) {
            list.add(onseeksizechangelistener);
        }
    }

    public VerticalSeekBar(Context context) {
        super(context);
    }

    public VerticalSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VerticalSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i2, i, i4, i3);
    }

    protected synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i2, i);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    protected void onDraw(Canvas canvas) {
        canvas.rotate(-90.0f);
        canvas.translate((float) (-getHeight()), 0.0f);
        super.onDraw(canvas);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        setProgress(getMax() - ((int) ((((float) getMax()) * motionEvent.getY()) / ((float) getHeight()))));
        motionEvent = motionEvent.getAction();
        if (motionEvent == null) {
            motionEvent = this.listeners;
            if (motionEvent != null && motionEvent.size() > null) {
                for (onSeekSizeChangeListener onSeekSizeChangeStar : this.listeners) {
                    onSeekSizeChangeStar.onSeekSizeChangeStar(getProgress());
                }
            }
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        } else if (motionEvent == 1) {
            motionEvent = this.listeners;
            if (motionEvent != null && motionEvent.size() > null) {
                for (onSeekSizeChangeListener onSeekSizeChangeEnd : this.listeners) {
                    onSeekSizeChangeEnd.onSeekSizeChangeEnd(getProgress());
                }
            }
        } else if (motionEvent == 2) {
            motionEvent = this.listeners;
            if (motionEvent != null && motionEvent.size() > null) {
                for (onSeekSizeChangeListener onSeekSizeChangeStar2 : this.listeners) {
                    onSeekSizeChangeStar2.onSeekProgress(getProgress());
                }
            }
            motionEvent = new StringBuilder();
            motionEvent.append(getProgress());
            motionEvent.append("");
            Log.i("Progress", motionEvent.toString());
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        }
        return true;
    }
}
