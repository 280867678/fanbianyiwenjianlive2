package com.github.ybq.android.spinkit.p184a;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Log;
import android.util.Property;
import android.view.animation.Interpolator;
import com.github.ybq.android.spinkit.p184a.p185a.animationInterpolatorC5846b;
import com.github.ybq.android.spinkit.p186b.AbstractC5864f;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.github.ybq.android.spinkit.a.d */
/* loaded from: classes4.dex */
public class C5853d {

    /* renamed from: a */
    private static final String f16899a = "SpriteAnimatorBuilder";

    /* renamed from: b */
    private AbstractC5864f f16900b;

    /* renamed from: c */
    private Interpolator f16901c;

    /* renamed from: d */
    private int f16902d = -1;

    /* renamed from: e */
    private long f16903e = C6676a.f21793f;

    /* renamed from: f */
    private int f16904f = 0;

    /* renamed from: g */
    private Map<String, C5855b> f16905g = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.ybq.android.spinkit.a.d$b */
    /* loaded from: classes4.dex */
    public class C5855b<T> {

        /* renamed from: b */
        float[] f16907b;

        /* renamed from: c */
        Property f16908c;

        /* renamed from: d */
        T[] f16909d;

        public C5855b(float[] fArr, Property property, T[] tArr) {
            this.f16907b = fArr;
            this.f16908c = property;
            this.f16909d = tArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.ybq.android.spinkit.a.d$c */
    /* loaded from: classes4.dex */
    public class C5856c extends C5855b<Integer> {
        public C5856c(float[] fArr, Property property, Integer[] numArr) {
            super(fArr, property, numArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.ybq.android.spinkit.a.d$a */
    /* loaded from: classes4.dex */
    public class C5854a extends C5855b<Float> {
        public C5854a(float[] fArr, Property property, Float[] fArr2) {
            super(fArr, property, fArr2);
        }
    }

    public C5853d(AbstractC5864f fVar) {
        this.f16900b = fVar;
    }

    /* renamed from: a */
    public C5853d m51392a(float[] fArr, Float... fArr2) {
        m51394a(fArr, AbstractC5864f.f16926k, fArr2);
        return this;
    }

    /* renamed from: a */
    public C5853d m51391a(float[] fArr, Integer... numArr) {
        m51393a(fArr, AbstractC5864f.f16927l, numArr);
        return this;
    }

    /* renamed from: b */
    public C5853d m51389b(float[] fArr, Float... fArr2) {
        m51394a(fArr, AbstractC5864f.f16926k, fArr2);
        return this;
    }

    /* renamed from: c */
    public C5853d m51387c(float[] fArr, Float... fArr2) {
        m51394a(fArr, AbstractC5864f.f16925j, fArr2);
        return this;
    }

    /* renamed from: b */
    public C5853d m51388b(float[] fArr, Integer... numArr) {
        m51393a(fArr, AbstractC5864f.f16917b, numArr);
        return this;
    }

    /* renamed from: c */
    public C5853d m51386c(float[] fArr, Integer... numArr) {
        m51393a(fArr, AbstractC5864f.f16919d, numArr);
        return this;
    }

    /* renamed from: d */
    public C5853d m51384d(float[] fArr, Integer... numArr) {
        m51393a(fArr, AbstractC5864f.f16920e, numArr);
        return this;
    }

    /* renamed from: e */
    public C5853d m51382e(float[] fArr, Integer... numArr) {
        m51393a(fArr, AbstractC5864f.f16921f, numArr);
        return this;
    }

    /* renamed from: f */
    public C5853d m51381f(float[] fArr, Integer... numArr) {
        m51393a(fArr, AbstractC5864f.f16918c, numArr);
        return this;
    }

    /* renamed from: d */
    public C5853d m51385d(float[] fArr, Float... fArr2) {
        m51394a(fArr, AbstractC5864f.f16922g, fArr2);
        return this;
    }

    /* renamed from: e */
    public C5853d m51383e(float[] fArr, Float... fArr2) {
        m51394a(fArr, AbstractC5864f.f16923h, fArr2);
        return this;
    }

    /* renamed from: a */
    private void m51394a(float[] fArr, Property property, Float[] fArr2) {
        m51398a(fArr.length, fArr2.length);
        this.f16905g.put(property.getName(), new C5854a(fArr, property, fArr2));
    }

    /* renamed from: a */
    private void m51393a(float[] fArr, Property property, Integer[] numArr) {
        m51398a(fArr.length, numArr.length);
        this.f16905g.put(property.getName(), new C5856c(fArr, property, numArr));
    }

    /* renamed from: a */
    private void m51398a(int i, int i2) {
        if (i != i2) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* renamed from: a */
    public C5853d m51396a(Interpolator interpolator) {
        this.f16901c = interpolator;
        return this;
    }

    /* renamed from: a */
    public C5853d m51395a(float... fArr) {
        m51396a(animationInterpolatorC5846b.m51415a(fArr));
        return this;
    }

    /* renamed from: a */
    public C5853d m51397a(long j) {
        this.f16903e = j;
        return this;
    }

    /* renamed from: a */
    public C5853d m51399a(int i) {
        this.f16902d = i;
        return this;
    }

    /* renamed from: b */
    public C5853d m51390b(int i) {
        if (i < 0) {
            Log.w(f16899a, "startFrame should always be non-negative");
            i = 0;
        }
        this.f16904f = i;
        return this;
    }

    /* renamed from: a */
    public ObjectAnimator m51400a() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f16905g.size()];
        int i = 0;
        for (Map.Entry<String, C5855b> entry : this.f16905g.entrySet()) {
            C5855b value = entry.getValue();
            Keyframe[] keyframeArr = new Keyframe[value.f16907b.length];
            float[] fArr = value.f16907b;
            int i2 = this.f16904f;
            float f = fArr[i2];
            while (i2 < this.f16904f + value.f16909d.length) {
                int i3 = i2 - this.f16904f;
                int length = i2 % value.f16909d.length;
                float f2 = fArr[length] - f;
                if (f2 < 0.0f) {
                    f2 += fArr[fArr.length - 1];
                }
                if (value instanceof C5856c) {
                    keyframeArr[i3] = Keyframe.ofInt(f2, ((Integer) value.f16909d[length]).intValue());
                } else if (value instanceof C5854a) {
                    keyframeArr[i3] = Keyframe.ofFloat(f2, ((Float) value.f16909d[length]).floatValue());
                } else {
                    keyframeArr[i3] = Keyframe.ofObject(f2, value.f16909d[length]);
                }
                i2++;
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(value.f16908c, keyframeArr);
            i++;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f16900b, propertyValuesHolderArr);
        ofPropertyValuesHolder.setDuration(this.f16903e);
        ofPropertyValuesHolder.setRepeatCount(this.f16902d);
        ofPropertyValuesHolder.setInterpolator(this.f16901c);
        return ofPropertyValuesHolder;
    }
}
