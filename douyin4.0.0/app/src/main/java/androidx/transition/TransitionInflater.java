package androidx.transition;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.p013b.ArrayMap;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.transition.s */
/* loaded from: classes.dex */
public class TransitionInflater {

    /* renamed from: a */
    private static final Class<?>[] f8865a = {Context.class, AttributeSet.class};

    /* renamed from: b */
    private static final ArrayMap<String, Constructor> f8866b = new ArrayMap<>();

    /* renamed from: c */
    private final Context f8867c;

    private TransitionInflater(@NonNull Context context) {
        this.f8867c = context;
    }

    /* renamed from: a */
    public static TransitionInflater m35406a(Context context) {
        return new TransitionInflater(context);
    }

    /* renamed from: a */
    public Transition m35408a(int i) {
        XmlResourceParser xml = this.f8867c.getResources().getXml(i);
        try {
            try {
                return m35402a(xml, Xml.asAttributeSet(xml), (Transition) null);
            } catch (IOException e) {
                throw new InflateException(xml.getPositionDescription() + ": " + e.getMessage(), e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        } finally {
            xml.close();
        }
    }

    /* renamed from: a */
    public TransitionManager m35407a(int i, ViewGroup viewGroup) {
        XmlResourceParser xml = this.f8867c.getResources().getXml(i);
        try {
            try {
                return m35403a(xml, Xml.asAttributeSet(xml), viewGroup);
            } catch (IOException e) {
                InflateException inflateException = new InflateException(xml.getPositionDescription() + ": " + e.getMessage());
                inflateException.initCause(e);
                throw inflateException;
            } catch (XmlPullParserException e2) {
                InflateException inflateException2 = new InflateException(e2.getMessage());
                inflateException2.initCause(e2);
                throw inflateException2;
            }
        } finally {
            xml.close();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0183, code lost:
        return r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.transition.Transition m35402a(org.xmlpull.v1.XmlPullParser r7, android.util.AttributeSet r8, androidx.transition.Transition r9) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.m35402a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, androidx.transition.Transition):androidx.transition.Transition");
    }

    /* renamed from: a */
    private Object m35405a(AttributeSet attributeSet, Class cls, String str) {
        Object newInstance;
        Class<? extends U> asSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue != null) {
            try {
                synchronized (f8866b) {
                    Constructor constructor = f8866b.get(attributeValue);
                    if (constructor == null && (asSubclass = this.f8867c.getClassLoader().loadClass(attributeValue).asSubclass(cls)) != 0) {
                        constructor = asSubclass.getConstructor(f8865a);
                        constructor.setAccessible(true);
                        f8866b.put(attributeValue, constructor);
                    }
                    newInstance = constructor.newInstance(this.f8867c, attributeSet);
                }
                return newInstance;
            } catch (Exception e) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e);
            }
        } else {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
    }

    /* renamed from: b */
    private void m35401b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (xmlPullParser.getName().equals("target")) {
                    TypedArray obtainStyledAttributes = this.f8867c.obtainStyledAttributes(attributeSet, Styleable.f8830a);
                    int c = TypedArrayUtils.m39575c(obtainStyledAttributes, xmlPullParser, "targetId", 1, 0);
                    if (c != 0) {
                        transition.mo35575b(c);
                    } else {
                        int c2 = TypedArrayUtils.m39575c(obtainStyledAttributes, xmlPullParser, "excludeId", 2, 0);
                        if (c2 != 0) {
                            transition.mo35591a(c2, true);
                        } else {
                            String a = TypedArrayUtils.m39586a(obtainStyledAttributes, xmlPullParser, "targetName", 4);
                            if (a != null) {
                                transition.mo35578a(a);
                            } else {
                                String a2 = TypedArrayUtils.m39586a(obtainStyledAttributes, xmlPullParser, "excludeName", 5);
                                if (a2 != null) {
                                    transition.mo35577a(a2, true);
                                } else {
                                    String a3 = TypedArrayUtils.m39586a(obtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                    if (a3 != null) {
                                        try {
                                            transition.mo35579a((Class) Class.forName(a3), true);
                                        } catch (ClassNotFoundException e) {
                                            obtainStyledAttributes.recycle();
                                            throw new RuntimeException("Could not create " + a3, e);
                                        }
                                    } else {
                                        String a4 = TypedArrayUtils.m39586a(obtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                        if (a4 != null) {
                                            transition.mo35580a(Class.forName(a4));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    obtainStyledAttributes.recycle();
                } else {
                    throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        return r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.transition.TransitionManager m35403a(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r4 = this;
            int r0 = r5.getDepth()
            r1 = 0
        L_0x0005:
            int r2 = r5.next()
            r3 = 3
            if (r2 != r3) goto L_0x0012
            int r3 = r5.getDepth()
            if (r3 <= r0) goto L_0x0054
        L_0x0012:
            r3 = 1
            if (r2 == r3) goto L_0x0054
            r3 = 2
            if (r2 == r3) goto L_0x0019
            goto L_0x0005
        L_0x0019:
            java.lang.String r2 = r5.getName()
            java.lang.String r3 = "transitionManager"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L_0x002b
            androidx.transition.u r1 = new androidx.transition.u
            r1.<init>()
            goto L_0x0005
        L_0x002b:
            java.lang.String r3 = "transition"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x0039
            r4.m35404a(r6, r5, r7, r1)
            goto L_0x0005
        L_0x0039:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unknown scene name: "
            r7.append(r0)
            java.lang.String r5 = r5.getName()
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6.<init>(r5)
            throw r6
        L_0x0054:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.m35403a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):androidx.transition.u");
    }

    /* renamed from: a */
    private void m35404a(AttributeSet attributeSet, XmlPullParser xmlPullParser, ViewGroup viewGroup, TransitionManager uVar) throws Resources.NotFoundException {
        Transition a;
        TypedArray obtainStyledAttributes = this.f8867c.obtainStyledAttributes(attributeSet, Styleable.f8831b);
        int c = TypedArrayUtils.m39575c(obtainStyledAttributes, xmlPullParser, "transition", 2, -1);
        int c2 = TypedArrayUtils.m39575c(obtainStyledAttributes, xmlPullParser, "fromScene", 0, -1);
        Scene oVar = null;
        Scene a2 = c2 < 0 ? null : Scene.m35418a(viewGroup, c2, this.f8867c);
        int c3 = TypedArrayUtils.m39575c(obtainStyledAttributes, xmlPullParser, "toScene", 1, -1);
        if (c3 >= 0) {
            oVar = Scene.m35418a(viewGroup, c3, this.f8867c);
        }
        if (c >= 0 && (a = m35408a(c)) != null) {
            if (oVar == null) {
                throw new RuntimeException("No toScene for transition ID " + c);
            } else if (a2 == null) {
                uVar.m35392a(oVar, a);
            } else {
                uVar.m35391a(a2, oVar, a);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
