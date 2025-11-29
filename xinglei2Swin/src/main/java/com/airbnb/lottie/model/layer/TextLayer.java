package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TextLayer extends BaseLayer {
    @Nullable
    private BaseKeyframeAnimation<Integer, Integer> colorAnimation;
    private final LottieComposition composition;
    private final Map<FontCharacter, List<ContentGroup>> contentsForCharacter = new HashMap();
    private final Paint fillPaint = new Paint(1) {
    };
    private final LottieDrawable lottieDrawable;
    private final Matrix matrix = new Matrix();
    private final RectF rectF = new RectF();
    @Nullable
    private BaseKeyframeAnimation<Integer, Integer> strokeColorAnimation;
    private final Paint strokePaint = new Paint(1) {
    };
    @Nullable
    private BaseKeyframeAnimation<Float, Float> strokeWidthAnimation;
    private final char[] tempCharArray = new char[1];
    private final TextKeyframeAnimation textAnimation;
    @Nullable
    private BaseKeyframeAnimation<Float, Float> trackingAnimation;

    TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.lottieDrawable = lottieDrawable;
        this.composition = layer.getComposition();
        this.textAnimation = layer.getText().createAnimation();
        this.textAnimation.addUpdateListener(this);
        addAnimation(this.textAnimation);
        lottieDrawable = layer.getTextProperties();
        if (lottieDrawable != null) {
            layer = lottieDrawable.color;
            if (layer != null) {
                this.colorAnimation = layer.createAnimation();
                this.colorAnimation.addUpdateListener(this);
                addAnimation(this.colorAnimation);
            }
        }
        if (lottieDrawable != null) {
            layer = lottieDrawable.stroke;
            if (layer != null) {
                this.strokeColorAnimation = layer.createAnimation();
                this.strokeColorAnimation.addUpdateListener(this);
                addAnimation(this.strokeColorAnimation);
            }
        }
        if (lottieDrawable != null) {
            layer = lottieDrawable.strokeWidth;
            if (layer != null) {
                this.strokeWidthAnimation = layer.createAnimation();
                this.strokeWidthAnimation.addUpdateListener(this);
                addAnimation(this.strokeWidthAnimation);
            }
        }
        if (lottieDrawable != null) {
            lottieDrawable = lottieDrawable.tracking;
            if (lottieDrawable != null) {
                this.trackingAnimation = lottieDrawable.createAnimation();
                this.trackingAnimation.addUpdateListener(this);
                addAnimation(this.trackingAnimation);
            }
        }
    }

    void drawLayer(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (this.lottieDrawable.useTextGlyphs() == 0) {
            canvas.setMatrix(matrix);
        }
        DocumentData documentData = (DocumentData) this.textAnimation.getValue();
        Font font = (Font) this.composition.getFonts().get(documentData.fontName);
        if (font == null) {
            canvas.restore();
            return;
        }
        BaseKeyframeAnimation baseKeyframeAnimation = this.colorAnimation;
        if (baseKeyframeAnimation != null) {
            this.fillPaint.setColor(((Integer) baseKeyframeAnimation.getValue()).intValue());
        } else {
            this.fillPaint.setColor(documentData.color);
        }
        baseKeyframeAnimation = this.strokeColorAnimation;
        if (baseKeyframeAnimation != null) {
            this.strokePaint.setColor(((Integer) baseKeyframeAnimation.getValue()).intValue());
        } else {
            this.strokePaint.setColor(documentData.strokeColor);
        }
        int intValue = (((Integer) this.transform.getOpacity().getValue()).intValue() * 255) / 100;
        this.fillPaint.setAlpha(intValue);
        this.strokePaint.setAlpha(intValue);
        baseKeyframeAnimation = this.strokeWidthAnimation;
        if (baseKeyframeAnimation != null) {
            this.strokePaint.setStrokeWidth(((Float) baseKeyframeAnimation.getValue()).floatValue());
        } else {
            float scale = Utils.getScale(matrix);
            Paint paint = this.strokePaint;
            double d = documentData.strokeWidth;
            double dpScale = (double) Utils.dpScale();
            Double.isNaN(dpScale);
            d *= dpScale;
            dpScale = (double) scale;
            Double.isNaN(dpScale);
            paint.setStrokeWidth((float) (d * dpScale));
        }
        if (this.lottieDrawable.useTextGlyphs()) {
            drawTextGlyphs(documentData, matrix, font, canvas);
        } else {
            drawTextWithFont(documentData, font, matrix, canvas);
        }
        canvas.restore();
    }

    private void drawTextGlyphs(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        float f = ((float) documentData.size) / 100.0f;
        float scale = Utils.getScale(matrix);
        String str = documentData.text;
        for (int i = 0; i < str.length(); i++) {
            FontCharacter fontCharacter = (FontCharacter) this.composition.getCharacters().get(FontCharacter.hashFor(str.charAt(i), font.getFamily(), font.getStyle()));
            if (fontCharacter != null) {
                drawCharacterAsGlyph(fontCharacter, matrix, f, documentData, canvas);
                float width = ((((float) fontCharacter.getWidth()) * f) * Utils.dpScale()) * scale;
                float f2 = ((float) documentData.tracking) / 10.0f;
                BaseKeyframeAnimation baseKeyframeAnimation = this.trackingAnimation;
                if (baseKeyframeAnimation != null) {
                    f2 += ((Float) baseKeyframeAnimation.getValue()).floatValue();
                }
                canvas.translate(width + (f2 * scale), 0.0f);
            }
        }
    }

    private void drawTextWithFont(DocumentData documentData, Font font, Matrix matrix, Canvas canvas) {
        matrix = Utils.getScale(matrix);
        font = this.lottieDrawable.getTypeface(font.getFamily(), font.getStyle());
        if (font != null) {
            String str = documentData.text;
            TextDelegate textDelegate = this.lottieDrawable.getTextDelegate();
            if (textDelegate != null) {
                str = textDelegate.getTextInternal(str);
            }
            this.fillPaint.setTypeface(font);
            font = this.fillPaint;
            double d = documentData.size;
            double dpScale = (double) Utils.dpScale();
            Double.isNaN(dpScale);
            font.setTextSize((float) (d * dpScale));
            this.strokePaint.setTypeface(this.fillPaint.getTypeface());
            this.strokePaint.setTextSize(this.fillPaint.getTextSize());
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                drawCharacterFromFont(charAt, documentData, canvas);
                char[] cArr = this.tempCharArray;
                cArr[0] = charAt;
                float measureText = this.fillPaint.measureText(cArr, 0, 1);
                float f = ((float) documentData.tracking) / 10.0f;
                BaseKeyframeAnimation baseKeyframeAnimation = this.trackingAnimation;
                if (baseKeyframeAnimation != null) {
                    f += ((Float) baseKeyframeAnimation.getValue()).floatValue();
                }
                canvas.translate(measureText + (f * matrix), 0.0f);
            }
        }
    }

    private void drawCharacterAsGlyph(FontCharacter fontCharacter, Matrix matrix, float f, DocumentData documentData, Canvas canvas) {
        fontCharacter = getContentsForCharacter(fontCharacter);
        for (int i = 0; i < fontCharacter.size(); i++) {
            Path path = ((ContentGroup) fontCharacter.get(i)).getPath();
            path.computeBounds(this.rectF, false);
            this.matrix.set(matrix);
            this.matrix.preTranslate(0.0f, ((float) (-documentData.baselineShift)) * Utils.dpScale());
            this.matrix.preScale(f, f);
            path.transform(this.matrix);
            if (documentData.strokeOverFill) {
                drawGlyph(path, this.fillPaint, canvas);
                drawGlyph(path, this.strokePaint, canvas);
            } else {
                drawGlyph(path, this.strokePaint, canvas);
                drawGlyph(path, this.fillPaint, canvas);
            }
        }
    }

    private void drawGlyph(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawPath(path, paint);
            }
        }
    }

    private void drawCharacterFromFont(char c, DocumentData documentData, Canvas canvas) {
        char[] cArr = this.tempCharArray;
        cArr[0] = c;
        if (documentData.strokeOverFill != '\u0000') {
            drawCharacter(cArr, this.fillPaint, canvas);
            drawCharacter(this.tempCharArray, this.strokePaint, canvas);
            return;
        }
        drawCharacter(cArr, this.strokePaint, canvas);
        drawCharacter(this.tempCharArray, this.fillPaint, canvas);
    }

    private void drawCharacter(char[] cArr, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() != Style.STROKE || paint.getStrokeWidth() != 0.0f) {
                canvas.drawText(cArr, 0, 1, 0.0f, 0.0f, paint);
            }
        }
    }

    private List<ContentGroup> getContentsForCharacter(FontCharacter fontCharacter) {
        if (this.contentsForCharacter.containsKey(fontCharacter)) {
            return (List) this.contentsForCharacter.get(fontCharacter);
        }
        List shapes = fontCharacter.getShapes();
        int size = shapes.size();
        List<ContentGroup> arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new ContentGroup(this.lottieDrawable, this, (ShapeGroup) shapes.get(i)));
        }
        this.contentsForCharacter.put(fontCharacter, arrayList);
        return arrayList;
    }

    public <T> void addValueCallback(T t, @Nullable LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation baseKeyframeAnimation;
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty.COLOR) {
            baseKeyframeAnimation = this.colorAnimation;
            if (baseKeyframeAnimation != null) {
                baseKeyframeAnimation.setValueCallback(lottieValueCallback);
                return;
            }
        }
        if (t == LottieProperty.STROKE_COLOR) {
            baseKeyframeAnimation = this.strokeColorAnimation;
            if (baseKeyframeAnimation != null) {
                baseKeyframeAnimation.setValueCallback(lottieValueCallback);
                return;
            }
        }
        if (t == LottieProperty.STROKE_WIDTH) {
            baseKeyframeAnimation = this.strokeWidthAnimation;
            if (baseKeyframeAnimation != null) {
                baseKeyframeAnimation.setValueCallback(lottieValueCallback);
                return;
            }
        }
        if (t == LottieProperty.TEXT_TRACKING) {
            t = this.trackingAnimation;
            if (t != null) {
                t.setValueCallback(lottieValueCallback);
            }
        }
    }
}
