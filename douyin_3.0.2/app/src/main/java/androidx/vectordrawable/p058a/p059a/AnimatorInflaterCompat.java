package androidx.vectordrawable.p058a.p059a;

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
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.annotation.AnimatorRes;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.lzy.okgo.model.Progress;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.vectordrawable.a.a.e */
/* loaded from: classes.dex */
public class AnimatorInflaterCompat {

    /* renamed from: a */
    private static final String f7614a = "AnimatorInflater";

    /* renamed from: b */
    private static final int f7615b = 0;

    /* renamed from: c */
    private static final int f7616c = 100;

    /* renamed from: d */
    private static final int f7617d = 0;

    /* renamed from: e */
    private static final int f7618e = 1;

    /* renamed from: f */
    private static final int f7619f = 2;

    /* renamed from: g */
    private static final int f7620g = 3;

    /* renamed from: h */
    private static final int f7621h = 4;

    /* renamed from: i */
    private static final boolean f7622i = false;

    /* renamed from: a */
    private static boolean m31372a(int i) {
        return i >= 28 && i <= 31;
    }

    /* renamed from: a */
    public static Animator m31368a(Context context, @AnimatorRes int i) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 24) {
            return AnimatorInflater.loadAnimator(context, i);
        }
        return m31367a(context, context.getResources(), context.getTheme(), i);
    }

    /* renamed from: a */
    public static Animator m31367a(Context context, Resources resources, Resources.Theme theme, @AnimatorRes int i) throws Resources.NotFoundException {
        return m31366a(context, resources, theme, i, 1.0f);
    }

    /* renamed from: a */
    public static Animator m31366a(Context context, Resources resources, Resources.Theme theme, @AnimatorRes int i, float f) throws Resources.NotFoundException {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                xmlResourceParser = resources.getAnimation(i);
                return m31362a(context, resources, theme, xmlResourceParser, f);
            } catch (IOException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            } catch (XmlPullParserException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatorInflaterCompat.java */
    /* renamed from: androidx.vectordrawable.a.a.e$a */
    /* loaded from: classes.dex */
    public static class C1049a implements TypeEvaluator<PathParser.C0409b[]> {

        /* renamed from: a */
        private PathParser.C0409b[] f7623a;

        C1049a() {
        }

        C1049a(PathParser.C0409b[] bVarArr) {
            this.f7623a = bVarArr;
        }

        /* renamed from: a */
        public PathParser.C0409b[] evaluate(float f, PathParser.C0409b[] bVarArr, PathParser.C0409b[] bVarArr2) {
            if (PathParser.m35733a(bVarArr, bVarArr2)) {
                if (!PathParser.m35733a(this.f7623a, bVarArr)) {
                    this.f7623a = PathParser.m35734a(bVarArr);
                }
                for (int i = 0; i < bVarArr.length; i++) {
                    this.f7623a[i].m35725a(bVarArr[i], bVarArr2[i], f);
                }
                return this.f7623a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    /* renamed from: a */
    private static PropertyValuesHolder m31356a(TypedArray typedArray, int i, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        float f3;
        TypedValue peekValue = typedArray.peekValue(i2);
        boolean z = peekValue != null;
        int i7 = z ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i3);
        boolean z2 = peekValue2 != null;
        int i8 = z2 ? peekValue2.type : 0;
        if (i == 4) {
            i = ((!z || !m31372a(i7)) && (!z2 || !m31372a(i8))) ? 0 : 3;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            PathParser.C0409b[] b = PathParser.m35731b(string);
            PathParser.C0409b[] b2 = PathParser.m35731b(string2);
            if (b == null && b2 == null) {
                return null;
            }
            if (b != null) {
                C1049a aVar = new C1049a();
                if (b2 == null) {
                    return PropertyValuesHolder.ofObject(str, aVar, b);
                }
                if (PathParser.m35733a(b, b2)) {
                    return PropertyValuesHolder.ofObject(str, aVar, b, b2);
                }
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            } else if (b2 != null) {
                return PropertyValuesHolder.ofObject(str, new C1049a(), b2);
            } else {
                return null;
            }
        } else {
            ArgbEvaluator a = i == 3 ? ArgbEvaluator.m31351a() : null;
            if (z3) {
                if (z) {
                    if (i7 == 5) {
                        f2 = typedArray.getDimension(i2, 0.0f);
                    } else {
                        f2 = typedArray.getFloat(i2, 0.0f);
                    }
                    if (z2) {
                        if (i8 == 5) {
                            f3 = typedArray.getDimension(i3, 0.0f);
                        } else {
                            f3 = typedArray.getFloat(i3, 0.0f);
                        }
                        propertyValuesHolder = PropertyValuesHolder.ofFloat(str, f2, f3);
                    } else {
                        propertyValuesHolder = PropertyValuesHolder.ofFloat(str, f2);
                    }
                } else {
                    if (i8 == 5) {
                        f = typedArray.getDimension(i3, 0.0f);
                    } else {
                        f = typedArray.getFloat(i3, 0.0f);
                    }
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(str, f);
                }
            } else if (z) {
                if (i7 == 5) {
                    i5 = (int) typedArray.getDimension(i2, 0.0f);
                } else if (m31372a(i7)) {
                    i5 = typedArray.getColor(i2, 0);
                } else {
                    i5 = typedArray.getInt(i2, 0);
                }
                if (z2) {
                    if (i8 == 5) {
                        i6 = (int) typedArray.getDimension(i3, 0.0f);
                    } else if (m31372a(i8)) {
                        i6 = typedArray.getColor(i3, 0);
                    } else {
                        i6 = typedArray.getInt(i3, 0);
                    }
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, i5, i6);
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, i5);
                }
            } else if (z2) {
                if (i8 == 5) {
                    i4 = (int) typedArray.getDimension(i3, 0.0f);
                } else if (m31372a(i8)) {
                    i4 = typedArray.getColor(i3, 0);
                } else {
                    i4 = typedArray.getInt(i3, 0);
                }
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i4);
            }
            if (propertyValuesHolder == null || a == null) {
                return propertyValuesHolder;
            }
            propertyValuesHolder.setEvaluator(a);
            return propertyValuesHolder;
        }
    }

    /* renamed from: a */
    private static void m31369a(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long a = TypedArrayUtils.m35794a(typedArray, xmlPullParser, "duration", 1, (int) IjkMediaCodecInfo.f34387e);
        long a2 = TypedArrayUtils.m35794a(typedArray, xmlPullParser, ConnectionModel.f25386c, 2, 0);
        int a3 = TypedArrayUtils.m35794a(typedArray, xmlPullParser, "valueType", 7, 4);
        if (TypedArrayUtils.m35791a(xmlPullParser, "valueFrom") && TypedArrayUtils.m35791a(xmlPullParser, "valueTo")) {
            if (a3 == 4) {
                a3 = m31357a(typedArray, 5, 6);
            }
            PropertyValuesHolder a4 = m31356a(typedArray, a3, 5, 6, "");
            if (a4 != null) {
                valueAnimator.setValues(a4);
            }
        }
        valueAnimator.setDuration(a);
        valueAnimator.setStartDelay(a2);
        valueAnimator.setRepeatCount(TypedArrayUtils.m35794a(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(TypedArrayUtils.m35794a(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m31370a(valueAnimator, typedArray2, a3, f, xmlPullParser);
        }
    }

    /* renamed from: a */
    private static void m31370a(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String a = TypedArrayUtils.m35796a(typedArray, xmlPullParser, "pathData", 1);
        if (a != null) {
            String a2 = TypedArrayUtils.m35796a(typedArray, xmlPullParser, "propertyXName", 2);
            String a3 = TypedArrayUtils.m35796a(typedArray, xmlPullParser, "propertyYName", 3);
            if (i != 2) {
            }
            if (a2 == null && a3 == null) {
                throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
            }
            m31355a(PathParser.m35739a(a), objectAnimator, f * 0.5f, a2, a3);
            return;
        }
        objectAnimator.setPropertyName(TypedArrayUtils.m35796a(typedArray, xmlPullParser, "propertyName", 0));
    }

    /* renamed from: a */
    private static void m31355a(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        PropertyValuesHolder propertyValuesHolder;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf(0.0f));
        float f2 = 0.0f;
        do {
            f2 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f2));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f2 / f)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f3 = f2 / (min - 1);
        int i = 0;
        float f4 = 0.0f;
        int i2 = 0;
        while (true) {
            propertyValuesHolder = null;
            if (i >= min) {
                break;
            }
            pathMeasure2.getPosTan(f4 - ((Float) arrayList.get(i2)).floatValue(), fArr3, null);
            fArr[i] = fArr3[0];
            fArr2[i] = fArr3[1];
            f4 += f3;
            int i3 = i2 + 1;
            if (i3 < arrayList.size() && f4 > ((Float) arrayList.get(i3)).floatValue()) {
                pathMeasure2.nextContour();
                i2 = i3;
            }
            i++;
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

    /* renamed from: a */
    private static Animator m31362a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) throws XmlPullParserException, IOException {
        return m31360a(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e1, code lost:
        if (r23 == null) goto L_0x010a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
        if (r13 == null) goto L_0x010a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e5, code lost:
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f3, code lost:
        if (r2.hasNext() == false) goto L_0x0101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f5, code lost:
        r14 = r14 + 1;
        r1[r14] = (android.animation.Animator) r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0101, code lost:
        if (r24 != 0) goto L_0x0107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0103, code lost:
        r23.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0107, code lost:
        r23.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.animation.Animator m31360a(android.content.Context r18, android.content.res.Resources r19, android.content.res.Resources.Theme r20, org.xmlpull.v1.XmlPullParser r21, android.util.AttributeSet r22, android.animation.AnimatorSet r23, int r24, float r25) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.p058a.p059a.AnimatorInflaterCompat.m31360a(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    /* renamed from: a */
    private static PropertyValuesHolder[] m31361a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i;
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
                    TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7544ac);
                    String a2 = TypedArrayUtils.m35796a(a, xmlPullParser, "propertyName", 3);
                    int a3 = TypedArrayUtils.m35794a(a, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder a4 = m31359a(context, resources, theme, xmlPullParser, a2, a3);
                    if (a4 == null) {
                        a4 = m31356a(a, a3, 0, 1, a2);
                    }
                    if (a4 != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(a4);
                    }
                    a.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i = 0; i < size; i++) {
                propertyValuesHolderArr[i] = (PropertyValuesHolder) arrayList.get(i);
            }
        }
        return propertyValuesHolderArr;
    }

    /* renamed from: a */
    private static int m31358a(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7549ah);
        int i = 0;
        TypedValue b = TypedArrayUtils.m35788b(a, xmlPullParser, "value", 0);
        if ((b != null) && m31372a(b.type)) {
            i = 3;
        }
        a.recycle();
        return i;
    }

    /* renamed from: a */
    private static int m31357a(TypedArray typedArray, int i, int i2) {
        TypedValue peekValue = typedArray.peekValue(i);
        boolean z = true;
        boolean z2 = peekValue != null;
        int i3 = z2 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i2);
        if (peekValue2 == null) {
            z = false;
        }
        return ((!z2 || !m31372a(i3)) && (!z || !m31372a(z ? peekValue2.type : 0))) ? 0 : 3;
    }

    /* renamed from: a */
    private static void m31353a(Object[] objArr, String str) {
        if (!(objArr == null || objArr.length == 0)) {
            Log.d(f7614a, str);
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Keyframe keyframe = (Keyframe) objArr[i];
                StringBuilder sb = new StringBuilder();
                sb.append("Keyframe ");
                sb.append(i);
                sb.append(": fraction ");
                sb.append(keyframe.getFraction() < 0.0f ? "null" : Float.valueOf(keyframe.getFraction()));
                sb.append(", , value : ");
                sb.append(keyframe.hasValue() ? keyframe.getValue() : "null");
                Log.d(f7614a, sb.toString());
            }
        }
    }

    /* renamed from: a */
    private static PropertyValuesHolder m31359a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolder = null;
        int i2 = i;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            } else if (xmlPullParser.getName().equals("keyframe")) {
                if (i2 == 4) {
                    i2 = m31358a(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe a = m31364a(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i2, xmlPullParser);
                if (a != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(a);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), m31371a(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, m31371a(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i3 = 0; i3 < size; i3++) {
                Keyframe keyframe3 = keyframeArr[i3];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i3 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i4 = size - 1;
                        if (i3 == i4) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i5 = i3 + 1;
                            int i6 = i3;
                            while (i5 < i4 && keyframeArr[i5].getFraction() < 0.0f) {
                                i5++;
                                i6 = i5;
                            }
                            m31354a(keyframeArr, keyframeArr[i6 + 1].getFraction() - keyframeArr[i3 - 1].getFraction(), i3, i6);
                        }
                    }
                }
            }
            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i2 == 3) {
                propertyValuesHolder.setEvaluator(ArgbEvaluator.m31351a());
            }
        }
        return propertyValuesHolder;
    }

    /* renamed from: a */
    private static Keyframe m31371a(Keyframe keyframe, float f) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f);
        }
        if (keyframe.getType() == Integer.TYPE) {
            return Keyframe.ofInt(f);
        }
        return Keyframe.ofObject(f);
    }

    /* renamed from: a */
    private static void m31354a(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    /* renamed from: a */
    private static Keyframe m31364a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        Keyframe keyframe;
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7549ah);
        float a2 = TypedArrayUtils.m35795a(a, xmlPullParser, Progress.FRACTION, 3, -1.0f);
        TypedValue b = TypedArrayUtils.m35788b(a, xmlPullParser, "value", 0);
        boolean z = b != null;
        if (i == 4) {
            i = (!z || !m31372a(b.type)) ? 0 : 3;
        }
        if (z) {
            if (i != 3) {
                switch (i) {
                    case 0:
                        keyframe = Keyframe.ofFloat(a2, TypedArrayUtils.m35795a(a, xmlPullParser, "value", 0, 0.0f));
                        break;
                    case 1:
                        break;
                    default:
                        keyframe = null;
                        break;
                }
            }
            keyframe = Keyframe.ofInt(a2, TypedArrayUtils.m35794a(a, xmlPullParser, "value", 0, 0));
        } else if (i == 0) {
            keyframe = Keyframe.ofFloat(a2);
        } else {
            keyframe = Keyframe.ofInt(a2);
        }
        int c = TypedArrayUtils.m35785c(a, xmlPullParser, "interpolator", 1, 0);
        if (c > 0) {
            keyframe.setInterpolator(AnimationUtilsCompat.m31374a(context, c));
        }
        a.recycle();
        return keyframe;
    }

    /* renamed from: a */
    private static ObjectAnimator m31365a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m31363a(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    /* renamed from: a */
    private static ValueAnimator m31363a(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
        TypedArray a = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7532R);
        TypedArray a2 = TypedArrayUtils.m35802a(resources, theme, attributeSet, AndroidResources.f7554am);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m31369a(valueAnimator, a, a2, f, xmlPullParser);
        int c = TypedArrayUtils.m35785c(a, xmlPullParser, "interpolator", 0, 0);
        if (c > 0) {
            valueAnimator.setInterpolator(AnimationUtilsCompat.m31374a(context, c));
        }
        a.recycle();
        if (a2 != null) {
            a2.recycle();
        }
        return valueAnimator;
    }

    private AnimatorInflaterCompat() {
    }
}
