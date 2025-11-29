package com.app.hubert.guide.model;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.app.hubert.guide.model.HighLight;
import com.app.hubert.guide.util.LogUtil;
import com.app.hubert.guide.util.ViewUtils;

/* loaded from: classes7.dex */
public class HighlightView implements HighLight {
    private View mHole;
    private HighlightOptions options;
    private int padding;
    private RectF rectF;
    private int round;
    private HighLight.Shape shape;

    public HighlightView(View view, HighLight.Shape shape, int i, int i2) {
        this.mHole = view;
        this.shape = shape;
        this.round = i;
        this.padding = i2;
    }

    public void setOptions(HighlightOptions highlightOptions) {
        this.options = highlightOptions;
    }

    @Override // com.app.hubert.guide.model.HighLight
    public HighLight.Shape getShape() {
        return this.shape;
    }

    @Override // com.app.hubert.guide.model.HighLight
    public int getRound() {
        return this.round;
    }

    @Override // com.app.hubert.guide.model.HighLight
    public HighlightOptions getOptions() {
        return this.options;
    }

    @Override // com.app.hubert.guide.model.HighLight
    public float getRadius() {
        View view = this.mHole;
        if (view != null) {
            return Math.max(view.getWidth() / 2, this.mHole.getHeight() / 2) + this.padding;
        }
        throw new IllegalArgumentException("the highlight view is null!");
    }

    @Override // com.app.hubert.guide.model.HighLight
    public RectF getRectF(View view) {
        if (this.mHole != null) {
            if (this.rectF == null) {
                this.rectF = new RectF();
                Rect locationInView = ViewUtils.getLocationInView(view, this.mHole);
                RectF rectF = this.rectF;
                int i = locationInView.left;
                int i2 = this.padding;
                rectF.left = i - i2;
                rectF.top = locationInView.top - i2;
                rectF.right = locationInView.right + i2;
                rectF.bottom = locationInView.bottom + i2;
                LogUtil.m1760i(this.mHole.getClass().getSimpleName() + "'s location:" + this.rectF);
            }
            return this.rectF;
        }
        throw new IllegalArgumentException("the highlight view is null!");
    }
}
