package tencent.p087c4;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import tencent.p119d4.KeyFrameInterpolator;
import tencent.p151e4.Sprite;

/* renamed from: tencent.c4.c */
/* loaded from: classes.dex */
public class SpriteAnimatorBuilder {

    /* renamed from: a */
    public Sprite f6497a;

    /* renamed from: b */
    public Interpolator f6498b;

    /* renamed from: c */
    public long f6499c = 2000;

    /* renamed from: d */
    public int f6500d = 0;

    /* renamed from: e */
    public Map<String, C1241b> f6501e = new HashMap();

    /* compiled from: SpriteAnimatorBuilder.java */
    /* renamed from: tencent.c4.c$a */
    /* loaded from: classes.dex */
    public class C1240a extends C1241b<Float> {
        public C1240a(SpriteAnimatorBuilder cVar, float[] fArr, Property property, Float[] fArr2) {
            super(cVar, fArr, property, fArr2);
        }
    }

    /* compiled from: SpriteAnimatorBuilder.java */
    /* renamed from: tencent.c4.c$b */
    /* loaded from: classes.dex */
    public class C1241b<T> {

        /* renamed from: a */
        public float[] f6502a;

        /* renamed from: b */
        public Property f6503b;

        /* renamed from: c */
        public T[] f6504c;

        public C1241b(SpriteAnimatorBuilder cVar, float[] fArr, Property property, T[] tArr) {
            this.f6502a = fArr;
            this.f6503b = property;
            this.f6504c = tArr;
        }
    }

    /* compiled from: SpriteAnimatorBuilder.java */
    /* renamed from: tencent.c4.c$c */
    /* loaded from: classes.dex */
    public class C1242c extends C1241b<Integer> {
        public C1242c(SpriteAnimatorBuilder cVar, float[] fArr, Property property, Integer[] numArr) {
            super(cVar, fArr, property, numArr);
        }
    }

    public SpriteAnimatorBuilder(Sprite fVar) {
        this.f6497a = fVar;
    }

    /* renamed from: a */
    public ObjectAnimator m9527a() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f6501e.size()];
        int i = 0;
        for (Map.Entry<String, C1241b> entry : this.f6501e.entrySet()) {
            C1241b value = entry.getValue();
            float[] fArr = value.f6502a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i2 = this.f6500d;
            float f = fArr[i2];
            while (true) {
                int i3 = this.f6500d;
                Object[] objArr = value.f6504c;
                if (i2 < objArr.length + i3) {
                    int i4 = i2 - i3;
                    int length = i2 % objArr.length;
                    float f2 = fArr[length] - f;
                    if (f2 < 0.0f) {
                        f2 += fArr[fArr.length - 1];
                    }
                    if (value instanceof C1242c) {
                        keyframeArr[i4] = Keyframe.ofInt(f2, ((Integer) objArr[length]).intValue());
                    } else if (value instanceof C1240a) {
                        keyframeArr[i4] = Keyframe.ofFloat(f2, ((Float) objArr[length]).floatValue());
                    } else {
                        keyframeArr[i4] = Keyframe.ofObject(f2, objArr[length]);
                    }
                    i2++;
                }
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(value.f6503b, keyframeArr);
            i++;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f6497a, propertyValuesHolderArr);
        ofPropertyValuesHolder.setDuration(this.f6499c);
        ofPropertyValuesHolder.setRepeatCount(-1);
        ofPropertyValuesHolder.setInterpolator(this.f6498b);
        return ofPropertyValuesHolder;
    }

    /* renamed from: b */
    public SpriteAnimatorBuilder m9526b(float... fArr) {
        KeyFrameInterpolator aVar = new KeyFrameInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f), new float[0]);
        aVar.f7217b = fArr;
        this.f6498b = aVar;
        return this;
    }

    /* renamed from: c */
    public final void m9525c(int i, int i2) {
        if (i != i2) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* renamed from: d */
    public final void m9524d(float[] fArr, Property property, Float[] fArr2) {
        m9525c(fArr.length, fArr2.length);
        this.f6501e.put(property.getName(), new C1240a(this, fArr, property, fArr2));
    }

    /* renamed from: e */
    public final void m9523e(float[] fArr, Property property, Integer[] numArr) {
        m9525c(fArr.length, numArr.length);
        this.f6501e.put(property.getName(), new C1242c(this, fArr, property, numArr));
    }
}
