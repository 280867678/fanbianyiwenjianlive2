package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseStrokeContent implements AnimationListener, KeyPathElementContent, DrawingContent {
    @Nullable
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
    private final List<BaseKeyframeAnimation<?, Float>> dashPatternAnimations;
    @Nullable
    private final BaseKeyframeAnimation<?, Float> dashPatternOffsetAnimation;
    private final float[] dashPatternValues;
    private final BaseLayer layer;
    private final LottieDrawable lottieDrawable;
    private final BaseKeyframeAnimation<?, Integer> opacityAnimation;
    final Paint paint = new Paint(1);
    private final Path path = new Path();
    private final List<PathGroup> pathGroups = new ArrayList();
    private final PathMeasure pm = new PathMeasure();
    private final RectF rect = new RectF();
    private final Path trimPathPath = new Path();
    private final BaseKeyframeAnimation<?, Float> widthAnimation;

    private static final class PathGroup {
        private final List<PathContent> paths;
        @Nullable
        private final TrimPathContent trimPath;

        private PathGroup(@Nullable TrimPathContent trimPathContent) {
            this.paths = new ArrayList();
            this.trimPath = trimPathContent;
        }
    }

    BaseStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Cap cap, Join join, float f, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableFloatValue animatableFloatValue2) {
        Enum enumR;
        this.lottieDrawable = lottieDrawable;
        this.layer = baseLayer;
        this.paint.setStyle(Style.STROKE);
        this.paint.setStrokeCap(cap);
        this.paint.setStrokeJoin(join);
        this.paint.setStrokeMiter(f);
        this.opacityAnimation = animatableIntegerValue.createAnimation();
        this.widthAnimation = animatableFloatValue.createAnimation();
        if (animatableFloatValue2 == null) {
            this.dashPatternOffsetAnimation = null;
        } else {
            this.dashPatternOffsetAnimation = animatableFloatValue2.createAnimation();
        }
        this.dashPatternAnimations = new ArrayList(list.size());
        this.dashPatternValues = new float[list.size()];
        for (enumR = null; enumR < list.size(); enumR++) {
            this.dashPatternAnimations.add(((AnimatableFloatValue) list.get(enumR)).createAnimation());
        }
        baseLayer.addAnimation(this.opacityAnimation);
        baseLayer.addAnimation(this.widthAnimation);
        for (enumR = null; enumR < this.dashPatternAnimations.size(); enumR++) {
            baseLayer.addAnimation((BaseKeyframeAnimation) this.dashPatternAnimations.get(enumR));
        }
        cap = this.dashPatternOffsetAnimation;
        if (cap != null) {
            baseLayer.addAnimation(cap);
        }
        this.opacityAnimation.addUpdateListener(this);
        this.widthAnimation.addUpdateListener(this);
        for (lottieDrawable = null; lottieDrawable < list.size(); lottieDrawable++) {
            ((BaseKeyframeAnimation) this.dashPatternAnimations.get(lottieDrawable)).addUpdateListener(this);
        }
        lottieDrawable = this.dashPatternOffsetAnimation;
        if (lottieDrawable != null) {
            lottieDrawable.addUpdateListener(this);
        }
    }

    public void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    public void setContents(List<Content> list, List<Content> list2) {
        TrimPathContent trimPathContent = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = (Content) list.get(size);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent2 = (TrimPathContent) content;
                if (trimPathContent2.getType() == Type.Individually) {
                    trimPathContent = trimPathContent2;
                }
            }
        }
        if (trimPathContent != null) {
            trimPathContent.addListener(this);
        }
        Object obj = null;
        for (list = list2.size() - 1; list >= null; list--) {
            content = (Content) list2.get(list);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent3 = (TrimPathContent) content;
                if (trimPathContent3.getType() == Type.Individually) {
                    if (obj != null) {
                        this.pathGroups.add(obj);
                    }
                    obj = new PathGroup(trimPathContent3);
                    trimPathContent3.addListener(this);
                }
            }
            if (content instanceof PathContent) {
                if (obj == null) {
                    obj = new PathGroup(trimPathContent);
                }
                obj.paths.add((PathContent) content);
            }
        }
        if (obj != null) {
            this.pathGroups.add(obj);
        }
    }

    public void draw(Canvas canvas, Matrix matrix, int i) {
        String str = "StrokeContent#draw";
        L.beginSection(str);
        int i2 = 0;
        this.paint.setAlpha(MiscUtils.clamp((int) ((((((float) i) / 1132396544) * ((float) ((Integer) this.opacityAnimation.getValue()).intValue())) / 1120403456) * 1132396544), 0, 255));
        this.paint.setStrokeWidth(((Float) this.widthAnimation.getValue()).floatValue() * Utils.getScale(matrix));
        if (this.paint.getStrokeWidth() <= 0) {
            L.endSection(str);
            return;
        }
        applyDashPatternIfNeeded(matrix);
        i = this.colorFilterAnimation;
        if (i != 0) {
            this.paint.setColorFilter((ColorFilter) i.getValue());
        }
        while (i2 < this.pathGroups.size()) {
            PathGroup pathGroup = (PathGroup) this.pathGroups.get(i2);
            if (pathGroup.trimPath != null) {
                applyTrimPath(canvas, pathGroup, matrix);
            } else {
                String str2 = "StrokeContent#buildPath";
                L.beginSection(str2);
                this.path.reset();
                for (int size = pathGroup.paths.size() - 1; size >= 0; size--) {
                    this.path.addPath(((PathContent) pathGroup.paths.get(size)).getPath(), matrix);
                }
                L.endSection(str2);
                i = "StrokeContent#drawPath";
                L.beginSection(i);
                canvas.drawPath(this.path, this.paint);
                L.endSection(i);
            }
            i2++;
        }
        L.endSection(str);
    }

    private void applyTrimPath(Canvas canvas, PathGroup pathGroup, Matrix matrix) {
        String str = "StrokeContent#applyTrimPath";
        L.beginSection(str);
        if (pathGroup.trimPath == null) {
            L.endSection(str);
            return;
        }
        this.path.reset();
        for (int size = pathGroup.paths.size() - 1; size >= 0; size--) {
            this.path.addPath(((PathContent) pathGroup.paths.get(size)).getPath(), matrix);
        }
        this.pm.setPath(this.path, false);
        float length = this.pm.getLength();
        while (this.pm.nextContour()) {
            length += this.pm.getLength();
        }
        float floatValue = (((Float) pathGroup.trimPath.getOffset().getValue()).floatValue() * length) / 360.0f;
        float floatValue2 = ((((Float) pathGroup.trimPath.getStart().getValue()).floatValue() * length) / 100.0f) + floatValue;
        float floatValue3 = ((((Float) pathGroup.trimPath.getEnd().getValue()).floatValue() * length) / 100.0f) + floatValue;
        float f = 0.0f;
        for (int size2 = pathGroup.paths.size() - 1; size2 >= 0; size2--) {
            float f2;
            this.trimPathPath.set(((PathContent) pathGroup.paths.get(size2)).getPath());
            this.trimPathPath.transform(matrix);
            this.pm.setPath(this.trimPathPath, false);
            float length2 = this.pm.getLength();
            float f3 = 1.0f;
            if (floatValue3 > length) {
                f2 = floatValue3 - length;
                if (f2 < f + length2 && f < f2) {
                    Utils.applyTrimPathIfNeeded(this.trimPathPath, floatValue2 > length ? (floatValue2 - length) / length2 : 0.0f, Math.min(f2 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.trimPathPath, this.paint);
                    f += length2;
                }
            }
            f2 = f + length2;
            if (f2 >= floatValue2) {
                if (f <= floatValue3) {
                    if (f2 > floatValue3 || floatValue2 >= f) {
                        float f4 = floatValue2 < f ? 0.0f : (floatValue2 - f) / length2;
                        if (floatValue3 <= f2) {
                            f3 = (floatValue3 - f) / length2;
                        }
                        Utils.applyTrimPathIfNeeded(this.trimPathPath, f4, f3, 0.0f);
                        canvas.drawPath(this.trimPathPath, this.paint);
                    } else {
                        canvas.drawPath(this.trimPathPath, this.paint);
                    }
                }
            }
            f += length2;
        }
        L.endSection(str);
    }

    public void getBounds(RectF rectF, Matrix matrix) {
        String str = "StrokeContent#getBounds";
        L.beginSection(str);
        this.path.reset();
        for (int i = 0; i < this.pathGroups.size(); i++) {
            PathGroup pathGroup = (PathGroup) this.pathGroups.get(i);
            for (int i2 = 0; i2 < pathGroup.paths.size(); i2++) {
                this.path.addPath(((PathContent) pathGroup.paths.get(i2)).getPath(), matrix);
            }
        }
        this.path.computeBounds(this.rect, false);
        matrix = ((Float) this.widthAnimation.getValue()).floatValue();
        RectF rectF2 = this.rect;
        matrix /= 2.0f;
        rectF2.set(rectF2.left - matrix, rectF2.top - matrix, rectF2.right + matrix, rectF2.bottom + matrix);
        rectF.set(this.rect);
        rectF.set(rectF.left - 1065353216, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L.endSection(str);
    }

    private void applyDashPatternIfNeeded(Matrix matrix) {
        String str = "StrokeContent#applyDashPattern";
        L.beginSection(str);
        if (this.dashPatternAnimations.isEmpty()) {
            L.endSection(str);
            return;
        }
        matrix = Utils.getScale(matrix);
        for (int i = 0; i < this.dashPatternAnimations.size(); i++) {
            float[] fArr;
            this.dashPatternValues[i] = ((Float) ((BaseKeyframeAnimation) this.dashPatternAnimations.get(i)).getValue()).floatValue();
            if (i % 2 == 0) {
                fArr = this.dashPatternValues;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                fArr = this.dashPatternValues;
                if (fArr[i] < 0.1f) {
                    fArr[i] = 0.1f;
                }
            }
            fArr = this.dashPatternValues;
            fArr[i] = fArr[i] * matrix;
        }
        matrix = this.dashPatternOffsetAnimation;
        this.paint.setPathEffect(new DashPathEffect(this.dashPatternValues, matrix == null ? null : ((Float) matrix.getValue()).floatValue()));
        L.endSection(str);
    }

    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    @CallSuper
    public <T> void addValueCallback(T t, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.OPACITY) {
            this.opacityAnimation.setValueCallback(lottieValueCallback);
        } else if (t == LottieProperty.STROKE_WIDTH) {
            this.widthAnimation.setValueCallback(lottieValueCallback);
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
