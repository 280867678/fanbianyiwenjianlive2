package defpackage;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Log;
import android.util.Property;
import android.view.animation.Interpolator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: SpriteAnimatorBuilder.java */
/* renamed from: r9  reason: default package */
/* loaded from: classes.dex */
public class r9 {
    private da a;
    private Interpolator b;
    private int c = -1;
    private long d = 2000;
    private int e = 0;
    private Map<String, b> f = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SpriteAnimatorBuilder.java */
    /* renamed from: r9$a */
    /* loaded from: classes.dex */
    public class a extends b<Float> {
        public a(r9 r9Var, float[] fArr, Property property, Float[] fArr2) {
            super(r9Var, fArr, property, fArr2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SpriteAnimatorBuilder.java */
    /* renamed from: r9$b */
    /* loaded from: classes.dex */
    public class b<T> {
        float[] a;
        Property b;
        T[] c;

        public b(r9 r9Var, float[] fArr, Property property, T[] tArr) {
            this.a = fArr;
            this.b = property;
            this.c = tArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SpriteAnimatorBuilder.java */
    /* renamed from: r9$c */
    /* loaded from: classes.dex */
    public class c extends b<Integer> {
        public c(r9 r9Var, float[] fArr, Property property, Integer[] numArr) {
            super(r9Var, fArr, property, numArr);
        }
    }

    public r9(da daVar) {
        this.a = daVar;
    }

    public r9 a(float[] fArr, Float... fArr2) {
        a(fArr, da.z, fArr2);
        return this;
    }

    public r9 b(float[] fArr, Float... fArr2) {
        a(fArr, da.y, fArr2);
        return this;
    }

    public r9 c(float[] fArr, Integer... numArr) {
        a(fArr, da.t, numArr);
        return this;
    }

    public r9 d(float[] fArr, Integer... numArr) {
        a(fArr, da.v, numArr);
        return this;
    }

    public r9 a(float[] fArr, Integer... numArr) {
        a(fArr, da.A, numArr);
        return this;
    }

    public r9 b(float[] fArr, Integer... numArr) {
        a(fArr, da.u, numArr);
        return this;
    }

    public r9 c(float[] fArr, Float... fArr2) {
        a(fArr, da.w, fArr2);
        return this;
    }

    public r9 d(float[] fArr, Float... fArr2) {
        a(fArr, da.x, fArr2);
        return this;
    }

    private void a(float[] fArr, Property property, Float[] fArr2) {
        a(fArr.length, fArr2.length);
        this.f.put(property.getName(), new a(this, fArr, property, fArr2));
    }

    private void a(float[] fArr, Property property, Integer[] numArr) {
        a(fArr.length, numArr.length);
        this.f.put(property.getName(), new c(this, fArr, property, numArr));
    }

    private void a(int i, int i2) {
        if (i != i2) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public r9 a(Interpolator interpolator) {
        this.b = interpolator;
        return this;
    }

    public r9 a(float... fArr) {
        a(t9.b(fArr));
        return this;
    }

    public r9 a(long j) {
        this.d = j;
        return this;
    }

    public r9 a(int i) {
        if (i < 0) {
            Log.w("SpriteAnimatorBuilder", "startFrame should always be non-negative");
            i = 0;
        }
        this.e = i;
        return this;
    }

    public ObjectAnimator a() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f.size()];
        int i = 0;
        for (Map.Entry<String, b> entry : this.f.entrySet()) {
            b value = entry.getValue();
            float[] fArr = value.a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i2 = this.e;
            float f = fArr[i2];
            while (true) {
                int i3 = this.e;
                T[] tArr = value.c;
                if (i2 < tArr.length + i3) {
                    int i4 = i2 - i3;
                    int length = i2 % tArr.length;
                    float f2 = fArr[length] - f;
                    if (f2 < 0.0f) {
                        f2 += fArr[fArr.length - 1];
                    }
                    if (value instanceof c) {
                        keyframeArr[i4] = Keyframe.ofInt(f2, ((Integer) value.c[length]).intValue());
                    } else if (value instanceof a) {
                        keyframeArr[i4] = Keyframe.ofFloat(f2, ((Float) value.c[length]).floatValue());
                    } else {
                        keyframeArr[i4] = Keyframe.ofObject(f2, value.c[length]);
                    }
                    i2++;
                }
            }
            propertyValuesHolderArr[i] = PropertyValuesHolder.ofKeyframe(value.b, keyframeArr);
            i++;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.a, propertyValuesHolderArr);
        ofPropertyValuesHolder.setDuration(this.d);
        ofPropertyValuesHolder.setRepeatCount(this.c);
        ofPropertyValuesHolder.setInterpolator(this.b);
        return ofPropertyValuesHolder;
    }
}
