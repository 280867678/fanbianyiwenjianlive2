package com.github.ybq.android.spinkit.animation;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Log;
import android.util.Property;
import android.view.animation.Interpolator;
import com.github.ybq.android.spinkit.animation.interpolator.KeyFrameInterpolator;
import com.github.ybq.android.spinkit.sprite.Sprite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class SpriteAnimatorBuilder {

    /* renamed from: a */
    public Sprite f13248a;

    /* renamed from: b */
    public Interpolator f13249b;

    /* renamed from: c */
    public int f13250c = -1;

    /* renamed from: d */
    public long f13251d = 2000;

    /* renamed from: e */
    public int f13252e = 0;

    /* renamed from: f */
    public Map<String, FrameData> f13253f = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class FloatFrameData extends FrameData<Float> {
        public FloatFrameData(float[] fArr, Property property, Float[] fArr2) {
            super(fArr, property, fArr2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class FrameData<T> {

        /* renamed from: a */
        public float[] f13254a;

        /* renamed from: b */
        public Property f13255b;

        /* renamed from: c */
        public T[] f13256c;

        public FrameData(float[] fArr, Property property, T[] tArr) {
            this.f13254a = fArr;
            this.f13255b = property;
            this.f13256c = tArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class IntFrameData extends FrameData<Integer> {
        public IntFrameData(float[] fArr, Property property, Integer[] numArr) {
            super(fArr, property, numArr);
        }
    }

    public SpriteAnimatorBuilder(Sprite sprite) {
        this.f13248a = sprite;
    }

    /* renamed from: a */
    public SpriteAnimatorBuilder m31266a(float[] fArr, Float... fArr2) {
        m31268a(fArr, Sprite.f13274k, fArr2);
        return this;
    }

    /* renamed from: b */
    public SpriteAnimatorBuilder m31264b(float[] fArr, Float... fArr2) {
        m31268a(fArr, Sprite.f13273j, fArr2);
        return this;
    }

    /* renamed from: c */
    public SpriteAnimatorBuilder m31261c(float[] fArr, Integer... numArr) {
        m31267a(fArr, Sprite.f13265b, numArr);
        return this;
    }

    /* renamed from: d */
    public SpriteAnimatorBuilder m31259d(float[] fArr, Integer... numArr) {
        m31267a(fArr, Sprite.f13267d, numArr);
        return this;
    }

    /* renamed from: a */
    public SpriteAnimatorBuilder m31265a(float[] fArr, Integer... numArr) {
        m31267a(fArr, Sprite.f13275l, numArr);
        return this;
    }

    /* renamed from: b */
    public SpriteAnimatorBuilder m31263b(float[] fArr, Integer... numArr) {
        m31267a(fArr, Sprite.f13266c, numArr);
        return this;
    }

    /* renamed from: c */
    public SpriteAnimatorBuilder m31262c(float[] fArr, Float... fArr2) {
        m31268a(fArr, Sprite.f13270g, fArr2);
        return this;
    }

    /* renamed from: d */
    public SpriteAnimatorBuilder m31260d(float[] fArr, Float... fArr2) {
        m31268a(fArr, Sprite.f13271h, fArr2);
        return this;
    }

    /* renamed from: a */
    public final void m31268a(float[] fArr, Property property, Float[] fArr2) {
        m31272a(fArr.length, fArr2.length);
        this.f13253f.put(property.getName(), new FloatFrameData(fArr, property, fArr2));
    }

    /* renamed from: a */
    public final void m31267a(float[] fArr, Property property, Integer[] numArr) {
        m31272a(fArr.length, numArr.length);
        this.f13253f.put(property.getName(), new IntFrameData(fArr, property, numArr));
    }

    /* renamed from: a */
    public final void m31272a(int i, int i2) {
        if (i != i2) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* renamed from: a */
    public SpriteAnimatorBuilder m31270a(Interpolator interpolator) {
        this.f13249b = interpolator;
        return this;
    }

    /* renamed from: a */
    public SpriteAnimatorBuilder m31269a(float... fArr) {
        m31270a(KeyFrameInterpolator.m31256a(fArr));
        return this;
    }

    /* renamed from: a */
    public SpriteAnimatorBuilder m31271a(long j) {
        this.f13251d = j;
        return this;
    }

    /* renamed from: a */
    public SpriteAnimatorBuilder m31273a(int i) {
        if (i < 0) {
            Log.w("SpriteAnimatorBuilder", "startFrame should always be non-negative");
            i = 0;
        }
        this.f13252e = i;
        return this;
    }

    /* renamed from: a */
    public ObjectAnimator m31274a() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f13253f.size()];
        int i = 0;
        for (Map.Entry<String, FrameData> entry : this.f13253f.entrySet()) {
            FrameData value = entry.getValue();
            float[] fArr = value.f13254a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i2 = this.f13252e;
            float f = fArr[i2];
            while (true) {
                int i3 = this.f13252e;
                T[] tArr = value.f13256c;
                if (i2 < tArr.length + i3) {
                    int i4 = i2 - i3;
                    int length = i2 % tArr.length;
                    float f2 = fArr[length] - f;
                    if (f2 < 0.0f) {
                        f2 += fArr[fArr.length - 1];
                    }
                    if (value instanceof IntFrameData) {
                        keyframeArr[i4] = Keyframe.ofInt(f2, ((Integer) value.f13256c[length]).intValue());
                    } else if (value instanceof FloatFrameData) {
                        keyframeArr[i4] = Keyframe.ofFloat(f2, ((Float) value.f13256c[length]).floatValue());
                    } else {
                        keyframeArr[i4] = Keyframe.ofObject(f2, value.f13256c[length]);
                    }
                    i2++;
                }
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(value.f13255b, keyframeArr);
            i++;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f13248a, propertyValuesHolderArr);
        ofPropertyValuesHolder.setDuration(this.f13251d);
        ofPropertyValuesHolder.setRepeatCount(this.f13250c);
        ofPropertyValuesHolder.setInterpolator(this.f13249b);
        return ofPropertyValuesHolder;
    }
}
