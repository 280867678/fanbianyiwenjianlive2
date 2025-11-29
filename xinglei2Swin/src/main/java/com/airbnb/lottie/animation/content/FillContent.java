package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public class FillContent implements DrawingContent, AnimationListener, KeyPathElementContent {
    private final BaseKeyframeAnimation<Integer, Integer> colorAnimation;
    @Nullable
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
    private final BaseLayer layer;
    private final LottieDrawable lottieDrawable;
    private final String name;
    private final BaseKeyframeAnimation<Integer, Integer> opacityAnimation;
    private final Paint paint = new Paint(1);
    private final Path path = new Path();
    private final List<PathContent> paths = new ArrayList();

    public FillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        this.layer = baseLayer;
        this.name = shapeFill.getName();
        this.lottieDrawable = lottieDrawable;
        if (shapeFill.getColor() != null) {
            if (shapeFill.getOpacity() != null) {
                this.path.setFillType(shapeFill.getFillType());
                this.colorAnimation = shapeFill.getColor().createAnimation();
                this.colorAnimation.addUpdateListener(this);
                baseLayer.addAnimation(this.colorAnimation);
                this.opacityAnimation = shapeFill.getOpacity().createAnimation();
                this.opacityAnimation.addUpdateListener(this);
                baseLayer.addAnimation(this.opacityAnimation);
                return;
            }
        }
        this.colorAnimation = null;
        this.opacityAnimation = null;
    }

    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    public void setContents(List<Content> list, List<Content> list2) {
        for (list = null; list < list2.size(); list++) {
            Content content = (Content) list2.get(list);
            if (content instanceof PathContent) {
                this.paths.add((PathContent) content);
            }
        }
    }

    public String getName() {
        return this.name;
    }

    public void draw(Canvas canvas, Matrix matrix, int i) {
        String str = "FillContent#draw";
        L.beginSection(str);
        this.paint.setColor(((Integer) this.colorAnimation.getValue()).intValue());
        int i2 = 0;
        this.paint.setAlpha(MiscUtils.clamp((int) ((((((float) i) / 1132396544) * ((float) ((Integer) this.opacityAnimation.getValue()).intValue())) / 1120403456) * 1132396544), 0, 255));
        i = this.colorFilterAnimation;
        if (i != 0) {
            this.paint.setColorFilter((ColorFilter) i.getValue());
        }
        this.path.reset();
        while (i2 < this.paths.size()) {
            this.path.addPath(((PathContent) this.paths.get(i2)).getPath(), matrix);
            i2++;
        }
        canvas.drawPath(this.path, this.paint);
        L.endSection(str);
    }

    public void getBounds(RectF rectF, Matrix matrix) {
        this.path.reset();
        for (int i = 0; i < this.paths.size(); i++) {
            this.path.addPath(((PathContent) this.paths.get(i)).getPath(), matrix);
        }
        this.path.computeBounds(rectF, false);
        rectF.set(rectF.left - 1065353216, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    public <T> void addValueCallback(T t, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.COLOR) {
            this.colorAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.OPACITY) {
            this.opacityAnimation.setValueCallback(lottieValueCallback);
        } else if (t != LottieProperty.COLOR_FILTER) {
        } else {
            if (lottieValueCallback == null) {
                this.colorFilterAnimation = null;
                return;
            }
            this.colorFilterAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.colorFilterAnimation.addUpdateListener(this);
            this.layer.addAnimation(this.colorFilterAnimation);
        }
    }
}
