package p006b.p059r.p060a.p061a;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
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
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.core.content.p005d.C0484g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p028g.p029d.C1019c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: b.r.a.a.e */
/* loaded from: classes.dex */
public class C1349e {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.r.a.a.e$a */
    /* loaded from: classes.dex */
    public static class C1350a implements TypeEvaluator<C1019c.C1021b[]> {

        /* renamed from: a */
        private C1019c.C1021b[] f6345a;

        C1350a() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C1019c.C1021b[] evaluate(float f, C1019c.C1021b[] c1021bArr, C1019c.C1021b[] c1021bArr2) {
            if (C1019c.m22017b(c1021bArr, c1021bArr2)) {
                if (!C1019c.m22017b(this.f6345a, c1021bArr)) {
                    this.f6345a = C1019c.m22013f(c1021bArr);
                }
                for (int i = 0; i < c1021bArr.length; i++) {
                    this.f6345a[i].m22005d(c1021bArr[i], c1021bArr2[i], f);
                }
                return this.f6345a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    /* renamed from: a */
    private static Animator m20931a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) {
        return m20930b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Animator m20930b(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i, float f) {
        int i2;
        int depth = xmlPullParser.getDepth();
        ValueAnimator valueAnimator = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i2 = 0;
            if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if (name.equals("objectAnimator")) {
                        valueAnimator = m20918n(context, resources, theme, attributeSet, f, xmlPullParser);
                    } else if (name.equals("animator")) {
                        valueAnimator = m20920l(context, resources, theme, attributeSet, null, f, xmlPullParser);
                    } else {
                        if (name.equals("set")) {
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6327h);
                            m20930b(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, C0484g.m24576g(m24572k, xmlPullParser, "ordering", 0, 0), f);
                            m24572k.recycle();
                            valueAnimator = animatorSet2;
                        } else if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                        } else {
                            PropertyValuesHolder[] m20916p = m20916p(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                            if (m20916p != null && (valueAnimator instanceof ValueAnimator)) {
                                valueAnimator.setValues(m20916p);
                            }
                            i2 = 1;
                        }
                        if (animatorSet != null && i2 == 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(valueAnimator);
                        }
                    }
                    if (animatorSet != null) {
                        if (arrayList == null) {
                        }
                        arrayList.add(valueAnimator);
                    }
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorArr[i2] = (Animator) it.next();
                i2++;
            }
            if (i == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return valueAnimator;
    }

    /* renamed from: c */
    private static Keyframe m20929c(Keyframe keyframe, float f) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    /* renamed from: d */
    private static void m20928d(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    /* renamed from: e */
    private static PropertyValuesHolder m20927e(TypedArray typedArray, int i, int i2, int i3, String str) {
        PropertyValuesHolder ofFloat;
        PropertyValuesHolder ofObject;
        TypedValue peekValue = typedArray.peekValue(i2);
        boolean z = peekValue != null;
        int i4 = z ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i3);
        boolean z2 = peekValue2 != null;
        int i5 = z2 ? peekValue2.type : 0;
        if (i == 4) {
            i = ((!z || !m20924h(i4)) && (!z2 || !m20924h(i5))) ? 0 : 3;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i != 2) {
            C1351f m20911a = i == 3 ? C1351f.m20911a() : null;
            if (z3) {
                if (z) {
                    float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                    if (z2) {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                    } else {
                        ofFloat = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    ofFloat = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                }
                propertyValuesHolder = ofFloat;
            } else if (z) {
                int dimension2 = i4 == 5 ? (int) typedArray.getDimension(i2, 0.0f) : m20924h(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
                if (z2) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : m20924h(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else if (z2) {
                propertyValuesHolder = PropertyValuesHolder.ofInt(str, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : m20924h(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
            }
            if (propertyValuesHolder == null || m20911a == null) {
                return propertyValuesHolder;
            }
            propertyValuesHolder.setEvaluator(m20911a);
            return propertyValuesHolder;
        }
        String string = typedArray.getString(i2);
        String string2 = typedArray.getString(i3);
        C1019c.C1021b[] m22015d = C1019c.m22015d(string);
        C1019c.C1021b[] m22015d2 = C1019c.m22015d(string2);
        if (m22015d == null && m22015d2 == null) {
            return null;
        }
        if (m22015d == null) {
            if (m22015d2 == null) {
                return null;
            }
            return PropertyValuesHolder.ofObject(str, new C1350a(), m22015d2);
        }
        C1350a c1350a = new C1350a();
        if (m22015d2 == null) {
            ofObject = PropertyValuesHolder.ofObject(str, c1350a, m22015d);
        } else if (!C1019c.m22017b(m22015d, m22015d2)) {
            throw new InflateException(" Can't morph from " + string + " to " + string2);
        } else {
            ofObject = PropertyValuesHolder.ofObject(str, c1350a, m22015d, m22015d2);
        }
        return ofObject;
    }

    /* renamed from: f */
    private static int m20926f(TypedArray typedArray, int i, int i2) {
        TypedValue peekValue = typedArray.peekValue(i);
        boolean z = true;
        boolean z2 = peekValue != null;
        int i3 = z2 ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i2);
        if (peekValue2 == null) {
            z = false;
        }
        return ((!z2 || !m20924h(i3)) && (!z || !m20924h(z ? peekValue2.type : 0))) ? 0 : 3;
    }

    /* renamed from: g */
    private static int m20925g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6329j);
        int i = 0;
        TypedValue m24571l = C0484g.m24571l(m24572k, xmlPullParser, "value", 0);
        if ((m24571l != null) && m20924h(m24571l.type)) {
            i = 3;
        }
        m24572k.recycle();
        return i;
    }

    /* renamed from: h */
    private static boolean m20924h(int i) {
        return i >= 28 && i <= 31;
    }

    /* renamed from: i */
    public static Animator m20923i(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i) : m20922j(context, context.getResources(), context.getTheme(), i);
    }

    /* renamed from: j */
    public static Animator m20922j(Context context, Resources resources, Resources.Theme theme, int i) {
        return m20921k(context, resources, theme, i, 1.0f);
    }

    /* renamed from: k */
    public static Animator m20921k(Context context, Resources resources, Resources.Theme theme, int i, float f) {
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = resources.getAnimation(i);
                    return m20931a(context, resources, theme, xmlResourceParser, f);
                } catch (XmlPullParserException e) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                    notFoundException.initCause(e);
                    throw notFoundException;
                }
            } catch (IOException e2) {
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

    /* renamed from: l */
    private static ValueAnimator m20920l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) {
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6326g);
        TypedArray m24572k2 = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6330k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m20915q(valueAnimator, m24572k, m24572k2, f, xmlPullParser);
        int m24575h = C0484g.m24575h(m24572k, xmlPullParser, "interpolator", 0, 0);
        if (m24575h > 0) {
            valueAnimator.setInterpolator(C1348d.m20932b(context, m24575h));
        }
        m24572k.recycle();
        if (m24572k2 != null) {
            m24572k2.recycle();
        }
        return valueAnimator;
    }

    /* renamed from: m */
    private static Keyframe m20919m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) {
        TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6329j);
        float m24577f = C0484g.m24577f(m24572k, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue m24571l = C0484g.m24571l(m24572k, xmlPullParser, "value", 0);
        boolean z = m24571l != null;
        if (i == 4) {
            i = (!z || !m20924h(m24571l.type)) ? 0 : 3;
        }
        Keyframe ofInt = z ? i != 0 ? (i == 1 || i == 3) ? Keyframe.ofInt(m24577f, C0484g.m24576g(m24572k, xmlPullParser, "value", 0, 0)) : null : Keyframe.ofFloat(m24577f, C0484g.m24577f(m24572k, xmlPullParser, "value", 0, 0.0f)) : i == 0 ? Keyframe.ofFloat(m24577f) : Keyframe.ofInt(m24577f);
        int m24575h = C0484g.m24575h(m24572k, xmlPullParser, "interpolator", 1, 0);
        if (m24575h > 0) {
            ofInt.setInterpolator(C1348d.m20932b(context, m24575h));
        }
        m24572k.recycle();
        return ofInt;
    }

    /* renamed from: n */
    private static ObjectAnimator m20918n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m20920l(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    /* renamed from: o */
    private static PropertyValuesHolder m20917o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) {
        int size;
        PropertyValuesHolder propertyValuesHolder = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            } else if (xmlPullParser.getName().equals("keyframe")) {
                if (i == 4) {
                    i = m20925g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe m20919m = m20919m(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i, xmlPullParser);
                if (m20919m != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m20919m);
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
                    arrayList.add(arrayList.size(), m20929c(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, m20929c(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i2 = 0; i2 < size; i2++) {
                Keyframe keyframe3 = keyframeArr[i2];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i2 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i3 = size - 1;
                        if (i2 == i3) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i4 = i2;
                            for (int i5 = i2 + 1; i5 < i3 && keyframeArr[i5].getFraction() < 0.0f; i5++) {
                                i4 = i5;
                            }
                            m20928d(keyframeArr, keyframeArr[i4 + 1].getFraction() - keyframeArr[i2 - 1].getFraction(), i2, i4);
                        }
                    }
                }
            }
            propertyValuesHolder = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i == 3) {
                propertyValuesHolder.setEvaluator(C1351f.m20911a());
            }
        }
        return propertyValuesHolder;
    }

    /* renamed from: p */
    private static PropertyValuesHolder[] m20916p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        int i;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType == 2 && xmlPullParser.getName().equals("propertyValuesHolder")) {
                TypedArray m24572k = C0484g.m24572k(resources, theme, attributeSet, C1342a.f6328i);
                String m24574i = C0484g.m24574i(m24572k, xmlPullParser, "propertyName", 3);
                int m24576g = C0484g.m24576g(m24572k, xmlPullParser, "valueType", 2, 4);
                PropertyValuesHolder m20917o = m20917o(context, resources, theme, xmlPullParser, m24574i, m24576g);
                if (m20917o == null) {
                    m20917o = m20927e(m24572k, m24576g, 0, 1, m24574i);
                }
                if (m20917o != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(m20917o);
                }
                m24572k.recycle();
            }
            xmlPullParser.next();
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

    /* renamed from: q */
    private static void m20915q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long m24576g = C0484g.m24576g(typedArray, xmlPullParser, "duration", 1, IjkMediaCodecInfo.RANK_SECURE);
        long m24576g2 = C0484g.m24576g(typedArray, xmlPullParser, "startOffset", 2, 0);
        int m24576g3 = C0484g.m24576g(typedArray, xmlPullParser, "valueType", 7, 4);
        if (C0484g.m24573j(xmlPullParser, "valueFrom") && C0484g.m24573j(xmlPullParser, "valueTo")) {
            if (m24576g3 == 4) {
                m24576g3 = m20926f(typedArray, 5, 6);
            }
            PropertyValuesHolder m20927e = m20927e(typedArray, m24576g3, 5, 6, "");
            if (m20927e != null) {
                valueAnimator.setValues(m20927e);
            }
        }
        valueAnimator.setDuration(m24576g);
        valueAnimator.setStartDelay(m24576g2);
        valueAnimator.setRepeatCount(C0484g.m24576g(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(C0484g.m24576g(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m20914r(valueAnimator, typedArray2, m24576g3, f, xmlPullParser);
        }
    }

    /* renamed from: r */
    private static void m20914r(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String m24574i = C0484g.m24574i(typedArray, xmlPullParser, "pathData", 1);
        if (m24574i == null) {
            objectAnimator.setPropertyName(C0484g.m24574i(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String m24574i2 = C0484g.m24574i(typedArray, xmlPullParser, "propertyXName", 2);
        String m24574i3 = C0484g.m24574i(typedArray, xmlPullParser, "propertyYName", 3);
        if (i != 2) {
        }
        if (m24574i2 != null || m24574i3 != null) {
            m20913s(C1019c.m22014e(m24574i), objectAnimator, f * 0.5f, m24574i2, m24574i3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* renamed from: s */
    private static void m20913s(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        PropertyValuesHolder propertyValuesHolder;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f2 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float f3 = 0.0f;
        do {
            f3 += pathMeasure.getLength();
            arrayList.add(Float.valueOf(f3));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int min = Math.min(100, ((int) (f3 / f)) + 1);
        float[] fArr = new float[min];
        float[] fArr2 = new float[min];
        float[] fArr3 = new float[2];
        float f4 = f3 / (min - 1);
        int i = 0;
        int i2 = 0;
        while (true) {
            propertyValuesHolder = null;
            if (i >= min) {
                break;
            }
            pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i2)).floatValue(), fArr3, null);
            fArr[i] = fArr3[0];
            fArr2[i] = fArr3[1];
            f2 += f4;
            int i3 = i2 + 1;
            if (i3 < arrayList.size() && f2 > ((Float) arrayList.get(i3)).floatValue()) {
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
}
