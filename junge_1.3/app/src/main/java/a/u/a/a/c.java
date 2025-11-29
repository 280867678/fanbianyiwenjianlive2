package a.u.a.a;

import a.h.b.g;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.InflateException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class c {

    /* loaded from: classes.dex */
    public static class a implements TypeEvaluator<a.h.d.c[]> {

        /* renamed from: a  reason: collision with root package name */
        public a.h.d.c[] f1491a;

        @Override // android.animation.TypeEvaluator
        public a.h.d.c[] evaluate(float f2, a.h.d.c[] cVarArr, a.h.d.c[] cVarArr2) {
            a.h.d.c[] cVarArr3 = cVarArr;
            a.h.d.c[] cVarArr4 = cVarArr2;
            if (g.d(cVarArr3, cVarArr4)) {
                if (!g.d(this.f1491a, cVarArr3)) {
                    this.f1491a = g.q(cVarArr3);
                }
                for (int i = 0; i < cVarArr3.length; i++) {
                    a.h.d.c cVar = this.f1491a[i];
                    a.h.d.c cVar2 = cVarArr3[i];
                    a.h.d.c cVar3 = cVarArr4[i];
                    cVar.getClass();
                    cVar.f795a = cVar2.f795a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = cVar2.f796b;
                        if (i2 < fArr.length) {
                            cVar.f796b[i2] = (cVar3.f796b[i2] * f2) + ((1.0f - f2) * fArr[i2]);
                            i2++;
                        }
                    }
                }
                return this.f1491a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x034d, code lost:
        if (r27 == null) goto L_0x0377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x034f, code lost:
        if (r13 == null) goto L_0x0377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0351, code lost:
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0360, code lost:
        if (r2.hasNext() == false) goto L_0x036e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0362, code lost:
        r3 = r3 + 1;
        r1[r3] = (android.animation.Animator) r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x036e, code lost:
        if (r28 != 0) goto L_0x0374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0370, code lost:
        r27.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0374, code lost:
        r27.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0377, code lost:
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0326  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.animation.Animator a(android.content.Context r22, android.content.res.Resources r23, android.content.res.Resources.Theme r24, org.xmlpull.v1.XmlPullParser r25, android.util.AttributeSet r26, android.animation.AnimatorSet r27, int r28, float r29) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.u.a.a.c.a(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    public static Keyframe b(Keyframe keyframe, float f2) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f2) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f2) : Keyframe.ofObject(f2);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i, int i2, int i3, String str) {
        PropertyValuesHolder propertyValuesHolder;
        TypedValue peekValue = typedArray.peekValue(i2);
        boolean z = peekValue != null;
        int i4 = z ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i3);
        boolean z2 = peekValue2 != null;
        int i5 = z2 ? peekValue2.type : 0;
        if (i == 4) {
            i = ((!z || !d(i4)) && (!z2 || !d(i5))) ? 0 : 3;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder2 = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            a.h.d.c[] o = g.o(string);
            a.h.d.c[] o2 = g.o(string2);
            if (o == null && o2 == null) {
                return null;
            }
            if (o != null) {
                a aVar = new a();
                if (o2 == null) {
                    propertyValuesHolder = PropertyValuesHolder.ofObject(str, aVar, o);
                } else if (g.d(o, o2)) {
                    propertyValuesHolder = PropertyValuesHolder.ofObject(str, aVar, o, o2);
                } else {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                return propertyValuesHolder;
            } else if (o2 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), o2);
            } else {
                return null;
            }
        } else {
            d dVar = i == 3 ? d.f1492a : null;
            if (z3) {
                if (z) {
                    float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                    if (z2) {
                        propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                    } else {
                        propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                }
            } else if (z) {
                int dimension2 = i4 == 5 ? (int) typedArray.getDimension(i2, 0.0f) : d(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
                if (z2) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, dimension2, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                } else {
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else {
                if (z2) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                }
                if (propertyValuesHolder2 == null && dVar != null) {
                    propertyValuesHolder2.setEvaluator(dVar);
                    return propertyValuesHolder2;
                }
            }
            return propertyValuesHolder2 == null ? propertyValuesHolder2 : propertyValuesHolder2;
        }
    }

    public static boolean d(int i) {
        return i >= 28 && i <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f2, XmlPullParser xmlPullParser) {
        TypedArray typedArray;
        ValueAnimator valueAnimator2;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        PropertyValuesHolder propertyValuesHolder;
        TypedArray j = a.h.c.b.g.j(resources, theme, attributeSet, a.u.a.a.a.f1479g);
        TypedArray j2 = a.h.c.b.g.j(resources, theme, attributeSet, a.u.a.a.a.k);
        ValueAnimator valueAnimator4 = valueAnimator == null ? new ValueAnimator() : valueAnimator;
        int i = 300;
        if (a.h.c.b.g.h(xmlPullParser, "duration")) {
            i = j.getInt(1, 300);
        }
        long j3 = i;
        int i2 = 0;
        long j4 = !a.h.c.b.g.h(xmlPullParser, "startOffset") ? 0 : j.getInt(2, 0);
        int i3 = !a.h.c.b.g.h(xmlPullParser, "valueType") ? 4 : j.getInt(7, 4);
        if (a.h.c.b.g.h(xmlPullParser, "valueFrom") && a.h.c.b.g.h(xmlPullParser, "valueTo")) {
            if (i3 == 4) {
                TypedValue peekValue = j.peekValue(5);
                boolean z = peekValue != null;
                int i4 = z ? peekValue.type : 0;
                TypedValue peekValue2 = j.peekValue(6);
                boolean z2 = peekValue2 != null;
                i3 = ((!z || !d(i4)) && (!z2 || !d(z2 ? peekValue2.type : 0))) ? 0 : 3;
            }
            PropertyValuesHolder c2 = c(j, i3, 5, 6, "");
            if (c2 != null) {
                valueAnimator4.setValues(c2);
            }
        }
        valueAnimator4.setDuration(j3);
        valueAnimator4.setStartDelay(j4);
        valueAnimator4.setRepeatCount(!a.h.c.b.g.h(xmlPullParser, "repeatCount") ? 0 : j.getInt(3, 0));
        valueAnimator4.setRepeatMode(!a.h.c.b.g.h(xmlPullParser, "repeatMode") ? 1 : j.getInt(4, 1));
        if (j2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator4;
            String d2 = a.h.c.b.g.d(j2, xmlPullParser, "pathData", 1);
            if (d2 != null) {
                String d3 = a.h.c.b.g.d(j2, xmlPullParser, "propertyXName", 2);
                String d4 = a.h.c.b.g.d(j2, xmlPullParser, "propertyYName", 3);
                if (d3 == null && d4 == null) {
                    throw new InflateException(j2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path p = g.p(d2);
                float f3 = 0.5f * f2;
                PathMeasure pathMeasure = new PathMeasure(p, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f4 = 0.0f;
                do {
                    f4 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f4));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(p, false);
                int min = Math.min(100, ((int) (f4 / f3)) + 1);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f5 = f4 / (min - 1);
                valueAnimator2 = valueAnimator4;
                typedArray = j;
                int i5 = 0;
                float f6 = 0.0f;
                while (true) {
                    propertyValuesHolder = null;
                    if (i2 >= min) {
                        break;
                    }
                    pathMeasure2.getPosTan(f6 - ((Float) arrayList.get(i5)).floatValue(), fArr3, null);
                    fArr[i2] = fArr3[0];
                    fArr2[i2] = fArr3[1];
                    f6 += f5;
                    int i6 = i5 + 1;
                    if (i6 < arrayList.size() && f6 > ((Float) arrayList.get(i6)).floatValue()) {
                        pathMeasure2.nextContour();
                        i5 = i6;
                    }
                    i2++;
                    min = min;
                }
                PropertyValuesHolder ofFloat = d3 != null ? PropertyValuesHolder.ofFloat(d3, fArr) : null;
                if (d4 != null) {
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(d4, fArr2);
                }
                if (ofFloat == null) {
                    i2 = 0;
                    objectAnimator.setValues(propertyValuesHolder);
                } else {
                    i2 = 0;
                    if (propertyValuesHolder == null) {
                        objectAnimator.setValues(ofFloat);
                    } else {
                        objectAnimator.setValues(ofFloat, propertyValuesHolder);
                    }
                }
            } else {
                valueAnimator2 = valueAnimator4;
                typedArray = j;
                objectAnimator.setPropertyName(a.h.c.b.g.d(j2, xmlPullParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator4;
            typedArray = j;
        }
        if (!a.h.c.b.g.h(xmlPullParser, "interpolator")) {
            typedArray2 = typedArray;
        } else {
            typedArray2 = typedArray;
            i2 = typedArray2.getResourceId(i2, i2);
        }
        if (i2 > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(a.r.a.e(context, i2));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (j2 != null) {
            j2.recycle();
        }
        return valueAnimator3;
    }
}
