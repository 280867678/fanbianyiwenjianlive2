package a.b.m.a;

import a.b.a.b;
import a.b.a.o0;
import a.b.v.d.d;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.support.v4.content.m.h;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: AnimatorInflaterCompat.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f236a = "AnimatorInflater";

    /* renamed from: b  reason: collision with root package name */
    private static final int f237b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f238c = 100;

    /* renamed from: d  reason: collision with root package name */
    private static final int f239d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static final int f240e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f241f = 2;

    /* renamed from: g  reason: collision with root package name */
    private static final int f242g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final int f243h = 4;

    /* renamed from: i  reason: collision with root package name */
    private static final boolean f244i = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatorInflaterCompat.java */
    /* loaded from: classes.dex */
    public static class a implements TypeEvaluator<d.b[]> {

        /* renamed from: a  reason: collision with root package name */
        private d.b[] f245a;

        a() {
        }

        /* renamed from: a */
        public d.b[] evaluate(float f2, d.b[] bVarArr, d.b[] bVarArr2) {
            if (d.a(bVarArr, bVarArr2)) {
                d.b[] bVarArr3 = this.f245a;
                if (bVarArr3 == null || !d.a(bVarArr3, bVarArr)) {
                    this.f245a = d.a(bVarArr);
                }
                for (int i2 = 0; i2 < bVarArr.length; i2++) {
                    this.f245a[i2].a(bVarArr[i2], bVarArr2[i2], f2);
                }
                return this.f245a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }

        a(d.b[] bVarArr) {
            this.f245a = bVarArr;
        }
    }

    private e() {
    }

    public static Animator a(Context context, @b int i2) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 24) {
            return AnimatorInflater.loadAnimator(context, i2);
        }
        return a(context, context.getResources(), context.getTheme(), i2);
    }

    private static boolean a(int i2) {
        return i2 >= 28 && i2 <= 31;
    }

    public static Animator a(Context context, Resources resources, Resources.Theme theme, @b int i2) throws Resources.NotFoundException {
        return a(context, resources, theme, i2, 1.0f);
    }

    public static Animator a(Context context, Resources resources, Resources.Theme theme, @b int i2, float f2) throws Resources.NotFoundException {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i2);
                    return a(context, resources, theme, xmlResourceParser, f2);
                } catch (XmlPullParserException e2) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i2));
                    notFoundException.initCause(e2);
                    throw notFoundException;
                }
            } catch (IOException e3) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i2));
                notFoundException2.initCause(e3);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    private static PropertyValuesHolder a(TypedArray typedArray, int i2, int i3, int i4, String str) {
        int i5;
        int i6;
        int i7;
        float f2;
        float f3;
        float f4;
        PropertyValuesHolder propertyValuesHolder;
        TypedValue peekValue = typedArray.peekValue(i3);
        boolean z = peekValue != null;
        int i8 = z ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i4);
        boolean z2 = peekValue2 != null;
        int i9 = z2 ? peekValue2.type : 0;
        if (i2 == 4) {
            i2 = ((!z || !a(i8)) && (!z2 || !a(i9))) ? 0 : 3;
        }
        boolean z3 = i2 == 0;
        PropertyValuesHolder propertyValuesHolder2 = null;
        if (i2 == 2) {
            String string = typedArray.getString(i3);
            String string2 = typedArray.getString(i4);
            d.b[] a2 = d.a(string);
            d.b[] a3 = d.a(string2);
            if (a2 == null && a3 == null) {
                return null;
            }
            if (a2 != null) {
                a aVar = new a();
                if (a3 == null) {
                    propertyValuesHolder = PropertyValuesHolder.ofObject(str, aVar, a2);
                } else if (d.a(a2, a3)) {
                    propertyValuesHolder = PropertyValuesHolder.ofObject(str, aVar, a2, a3);
                } else {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                return propertyValuesHolder;
            } else if (a3 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), a3);
            } else {
                return null;
            }
        } else {
            f a4 = i2 == 3 ? f.a() : null;
            if (z3) {
                if (z) {
                    if (i8 == 5) {
                        f3 = typedArray.getDimension(i3, CropImageView.DEFAULT_ASPECT_RATIO);
                    } else {
                        f3 = typedArray.getFloat(i3, CropImageView.DEFAULT_ASPECT_RATIO);
                    }
                    if (z2) {
                        if (i9 == 5) {
                            f4 = typedArray.getDimension(i4, CropImageView.DEFAULT_ASPECT_RATIO);
                        } else {
                            f4 = typedArray.getFloat(i4, CropImageView.DEFAULT_ASPECT_RATIO);
                        }
                        propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, f3, f4);
                    } else {
                        propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, f3);
                    }
                } else {
                    if (i9 == 5) {
                        f2 = typedArray.getDimension(i4, CropImageView.DEFAULT_ASPECT_RATIO);
                    } else {
                        f2 = typedArray.getFloat(i4, CropImageView.DEFAULT_ASPECT_RATIO);
                    }
                    propertyValuesHolder2 = PropertyValuesHolder.ofFloat(str, f2);
                }
            } else if (z) {
                if (i8 == 5) {
                    i6 = (int) typedArray.getDimension(i3, CropImageView.DEFAULT_ASPECT_RATIO);
                } else if (a(i8)) {
                    i6 = typedArray.getColor(i3, 0);
                } else {
                    i6 = typedArray.getInt(i3, 0);
                }
                if (z2) {
                    if (i9 == 5) {
                        i7 = (int) typedArray.getDimension(i4, CropImageView.DEFAULT_ASPECT_RATIO);
                    } else if (a(i9)) {
                        i7 = typedArray.getColor(i4, 0);
                    } else {
                        i7 = typedArray.getInt(i4, 0);
                    }
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, i6, i7);
                } else {
                    propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, i6);
                }
            } else if (z2) {
                if (i9 == 5) {
                    i5 = (int) typedArray.getDimension(i4, CropImageView.DEFAULT_ASPECT_RATIO);
                } else if (a(i9)) {
                    i5 = typedArray.getColor(i4, 0);
                } else {
                    i5 = typedArray.getInt(i4, 0);
                }
                propertyValuesHolder2 = PropertyValuesHolder.ofInt(str, i5);
            }
            if (propertyValuesHolder2 == null || a4 == null) {
                return propertyValuesHolder2;
            }
            propertyValuesHolder2.setEvaluator(a4);
            return propertyValuesHolder2;
        }
    }

    private static void a(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f2, XmlPullParser xmlPullParser) {
        long b2 = h.b(typedArray, xmlPullParser, "duration", 1, 300);
        long b3 = h.b(typedArray, xmlPullParser, "startOffset", 2, 0);
        int b4 = h.b(typedArray, xmlPullParser, "valueType", 7, 4);
        if (h.a(xmlPullParser, "valueFrom") && h.a(xmlPullParser, "valueTo")) {
            if (b4 == 4) {
                b4 = a(typedArray, 5, 6);
            }
            PropertyValuesHolder a2 = a(typedArray, b4, 5, 6, "");
            if (a2 != null) {
                valueAnimator.setValues(a2);
            }
        }
        valueAnimator.setDuration(b2);
        valueAnimator.setStartDelay(b3);
        valueAnimator.setRepeatCount(h.b(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(h.b(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            a(valueAnimator, typedArray2, b4, f2, xmlPullParser);
        }
    }

    private static void a(ValueAnimator valueAnimator, TypedArray typedArray, int i2, float f2, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String a2 = h.a(typedArray, xmlPullParser, "pathData", 1);
        if (a2 != null) {
            String a3 = h.a(typedArray, xmlPullParser, "propertyXName", 2);
            String a4 = h.a(typedArray, xmlPullParser, "propertyYName", 3);
            if (i2 != 2) {
            }
            if (a3 == null && a4 == null) {
                throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
            }
            a(d.b(a2), objectAnimator, f2 * 0.5f, a3, a4);
            return;
        }
        objectAnimator.setPropertyName(h.a(typedArray, xmlPullParser, "propertyName", 0));
    }

    private static void a(Path path, ObjectAnimator objectAnimator, float f2, String str, String str2) {
        PropertyValuesHolder propertyValuesHolder;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf((float) CropImageView.DEFAULT_ASPECT_RATIO));
        float f3 = CropImageView.DEFAULT_ASPECT_RATIO;
        do {
            f3 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f3));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f3 / f2)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f4 = f3 / (min - 1);
        int i2 = 0;
        float f5 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i3 = 0;
        while (true) {
            propertyValuesHolder = null;
            if (i2 >= min) {
                break;
            }
            pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i3)).floatValue(), fArr3, null);
            fArr[i2] = fArr3[0];
            fArr2[i2] = fArr3[1];
            f5 += f4;
            int i4 = i3 + 1;
            if (i4 < arrayList.size() && f5 > ((Float) arrayList.get(i4)).floatValue()) {
                pathMeasure2.nextContour();
                i3 = i4;
            }
            i2++;
        }
        PropertyValuesHolder ofFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        if (str2 != null) {
            propertyValuesHolder = PropertyValuesHolder.ofFloat(str2, fArr2);
        }
        if (ofFloat == null) {
            objectAnimator.setValues(propertyValuesHolder);
        } else if (propertyValuesHolder == null) {
            objectAnimator.setValues(ofFloat);
        } else {
            objectAnimator.setValues(ofFloat, propertyValuesHolder);
        }
    }

    private static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f2) throws XmlPullParserException, IOException {
        return a(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.animation.Animator a(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.m.a.e.a(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    private static PropertyValuesHolder[] a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i2;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            } else if (eventType != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.getName().equals("propertyValuesHolder")) {
                    TypedArray a2 = h.a(resources, theme, attributeSet, a.b.m.a.a.STYLEABLE_PROPERTY_VALUES_HOLDER);
                    String a3 = h.a(a2, xmlPullParser, "propertyName", 3);
                    int b2 = h.b(a2, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder a4 = a(context, resources, theme, xmlPullParser, a3, b2);
                    if (a4 == null) {
                        a4 = a(a2, b2, 0, 1, a3);
                    }
                    if (a4 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(a4);
                    }
                    a2.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i2 = 0; i2 < size; i2++) {
                propertyValuesHolderArr[i2] = (PropertyValuesHolder) arrayList.get(i2);
            }
        }
        return propertyValuesHolderArr;
    }

    private static int a(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray a2 = h.a(resources, theme, attributeSet, a.b.m.a.a.STYLEABLE_KEYFRAME);
        int i2 = 0;
        TypedValue b2 = h.b(a2, xmlPullParser, "value", 0);
        if ((b2 != null) && a(b2.type)) {
            i2 = 3;
        }
        a2.recycle();
        return i2;
    }

    private static int a(TypedArray typedArray, int i2, int i3) {
        TypedValue peekValue = typedArray.peekValue(i2);
        boolean z = true;
        boolean z2 = peekValue != null;
        int i4 = z2 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i3);
        if (peekValue2 == null) {
            z = false;
        }
        return ((!z2 || !a(i4)) && (!z || !a(z ? peekValue2.type : 0))) ? 0 : 3;
    }

    private static void a(Object[] objArr, String str) {
        if (!(objArr == null || objArr.length == 0)) {
            Log.d(f236a, str);
            int length = objArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                Keyframe keyframe = (Keyframe) objArr[i2];
                StringBuilder sb = new StringBuilder();
                sb.append("Keyframe ");
                sb.append(i2);
                sb.append(": fraction ");
                Object obj = "null";
                sb.append(keyframe.getFraction() < CropImageView.DEFAULT_ASPECT_RATIO ? obj : Float.valueOf(keyframe.getFraction()));
                sb.append(", ");
                sb.append(", value : ");
                if (keyframe.hasValue()) {
                    obj = keyframe.getValue();
                }
                sb.append(obj);
                Log.d(f236a, sb.toString());
            }
        }
    }

    private static PropertyValuesHolder a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i2) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolder = null;
        int i3 = i2;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            } else if (xmlPullParser.getName().equals("keyframe")) {
                if (i3 == 4) {
                    i3 = a(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe a2 = a(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i3, xmlPullParser);
                if (a2 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(a2);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < CropImageView.DEFAULT_ASPECT_RATIO) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), a(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != CropImageView.DEFAULT_ASPECT_RATIO) {
                if (fraction2 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    keyframe.setFraction(CropImageView.DEFAULT_ASPECT_RATIO);
                } else {
                    arrayList.add(0, a(keyframe, (float) CropImageView.DEFAULT_ASPECT_RATIO));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i4 = 0; i4 < size; i4++) {
                Keyframe keyframe3 = keyframeArr[i4];
                if (keyframe3.getFraction() < CropImageView.DEFAULT_ASPECT_RATIO) {
                    if (i4 == 0) {
                        keyframe3.setFraction(CropImageView.DEFAULT_ASPECT_RATIO);
                    } else {
                        int i5 = size - 1;
                        if (i4 == i5) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i6 = i4 + 1;
                            int i7 = i4;
                            while (i6 < i5 && keyframeArr[i6].getFraction() < CropImageView.DEFAULT_ASPECT_RATIO) {
                                i6++;
                                i7 = i6;
                            }
                            a(keyframeArr, keyframeArr[i7 + 1].getFraction() - keyframeArr[i4 - 1].getFraction(), i4, i7);
                        }
                    }
                }
            }
            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i3 == 3) {
                propertyValuesHolder.setEvaluator(f.a());
            }
        }
        return propertyValuesHolder;
    }

    private static Keyframe a(Keyframe keyframe, float f2) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f2);
        }
        if (keyframe.getType() == Integer.TYPE) {
            return Keyframe.ofInt(f2);
        }
        return Keyframe.ofObject(f2);
    }

    private static void a(Keyframe[] keyframeArr, float f2, int i2, int i3) {
        float f3 = f2 / ((i3 - i2) + 2);
        while (i2 <= i3) {
            keyframeArr[i2].setFraction(keyframeArr[i2 - 1].getFraction() + f3);
            i2++;
        }
    }

    private static Keyframe a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i2, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Keyframe keyframe;
        TypedArray a2 = h.a(resources, theme, attributeSet, a.b.m.a.a.STYLEABLE_KEYFRAME);
        float a3 = h.a(a2, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue b2 = h.b(a2, xmlPullParser, "value", 0);
        boolean z = b2 != null;
        if (i2 == 4) {
            i2 = (!z || !a(b2.type)) ? 0 : 3;
        }
        if (z) {
            if (i2 != 0) {
                keyframe = (i2 == 1 || i2 == 3) ? Keyframe.ofInt(a3, h.b(a2, xmlPullParser, "value", 0, 0)) : null;
            } else {
                keyframe = Keyframe.ofFloat(a3, h.a(a2, xmlPullParser, "value", 0, (float) CropImageView.DEFAULT_ASPECT_RATIO));
            }
        } else if (i2 == 0) {
            keyframe = Keyframe.ofFloat(a3);
        } else {
            keyframe = Keyframe.ofInt(a3);
        }
        int c2 = h.c(a2, xmlPullParser, "interpolator", 1, 0);
        if (c2 > 0) {
            keyframe.setInterpolator(d.a(context, c2));
        }
        a2.recycle();
        return keyframe;
    }

    private static ObjectAnimator a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f2, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        a(context, resources, theme, attributeSet, objectAnimator, f2, xmlPullParser);
        return objectAnimator;
    }

    private static ValueAnimator a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f2, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        TypedArray a2 = h.a(resources, theme, attributeSet, a.b.m.a.a.STYLEABLE_ANIMATOR);
        TypedArray a3 = h.a(resources, theme, attributeSet, a.b.m.a.a.STYLEABLE_PROPERTY_ANIMATOR);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        a(valueAnimator, a2, a3, f2, xmlPullParser);
        int c2 = h.c(a2, xmlPullParser, "interpolator", 0, 0);
        if (c2 > 0) {
            valueAnimator.setInterpolator(d.a(context, c2));
        }
        a2.recycle();
        if (a3 != null) {
            a3.recycle();
        }
        return valueAnimator;
    }
}
