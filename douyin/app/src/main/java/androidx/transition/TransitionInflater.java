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
import androidx.core.content.res.g;
import b.b.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.transition.r  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class TransitionInflater {

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?>[] f2055b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    private static final a<String, Constructor> f2056c = new a<>();

    /* renamed from: a  reason: collision with root package name */
    private final Context f2057a;

    private TransitionInflater(@NonNull Context context) {
        this.f2057a = context;
    }

    public static TransitionInflater a(Context context) {
        return new TransitionInflater(context);
    }

    private void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (xmlPullParser.getName().equals("target")) {
                    TypedArray obtainStyledAttributes = this.f2057a.obtainStyledAttributes(attributeSet, q.f2029a);
                    int c2 = g.c(obtainStyledAttributes, xmlPullParser, "targetId", 1, 0);
                    if (c2 != 0) {
                        transition.a(c2);
                    } else {
                        int c3 = g.c(obtainStyledAttributes, xmlPullParser, "excludeId", 2, 0);
                        if (c3 != 0) {
                            transition.b(c3, true);
                        } else {
                            String a2 = g.a(obtainStyledAttributes, xmlPullParser, "targetName", 4);
                            if (a2 != null) {
                                transition.a(a2);
                            } else {
                                String a3 = g.a(obtainStyledAttributes, xmlPullParser, "excludeName", 5);
                                if (a3 != null) {
                                    transition.a(a3, true);
                                } else {
                                    String a4 = g.a(obtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                    if (a4 != null) {
                                        try {
                                            transition.b((Class) Class.forName(a4), true);
                                        } catch (ClassNotFoundException e) {
                                            obtainStyledAttributes.recycle();
                                            throw new RuntimeException("Could not create " + a4, e);
                                        }
                                    } else {
                                        String a5 = g.a(obtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                        if (a5 != null) {
                                            transition.a(Class.forName(a5));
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

    public Transition a(int i) {
        XmlResourceParser xml = this.f2057a.getResources().getXml(i);
        try {
            try {
                return a(xml, Xml.asAttributeSet(xml), (Transition) null);
            } catch (IOException e) {
                throw new InflateException(xml.getPositionDescription() + ": " + e.getMessage(), e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        } finally {
            xml.close();
        }
    }

    public t a(int i, ViewGroup viewGroup) {
        XmlResourceParser xml = this.f2057a.getResources().getXml(i);
        try {
            try {
                return a(xml, Xml.asAttributeSet(xml), viewGroup);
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

    /* JADX WARN: Code restructure failed: missing block: B:80:0x017d, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.transition.Transition a(org.xmlpull.v1.XmlPullParser r8, android.util.AttributeSet r9, androidx.transition.Transition r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, androidx.transition.Transition):androidx.transition.Transition");
    }

    private Object a(AttributeSet attributeSet, Class cls, String str) {
        Object newInstance;
        Class<? extends U> asSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue != null) {
            try {
                synchronized (f2056c) {
                    Constructor constructor = f2056c.get(attributeValue);
                    if (constructor == null && (asSubclass = this.f2057a.getClassLoader().loadClass(attributeValue).asSubclass(cls)) != 0) {
                        constructor = asSubclass.getConstructor(f2055b);
                        constructor.setAccessible(true);
                        f2056c.put(attributeValue, constructor);
                    }
                    newInstance = constructor.newInstance(this.f2057a, attributeSet);
                }
                return newInstance;
            } catch (Exception e) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e);
            }
        } else {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.transition.t a(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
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
            androidx.transition.t r1 = new androidx.transition.t
            r1.<init>()
            goto L_0x0005
        L_0x002b:
            java.lang.String r3 = "transition"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x0039
            r4.a(r6, r5, r7, r1)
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionInflater.a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):androidx.transition.t");
    }

    private void a(AttributeSet attributeSet, XmlPullParser xmlPullParser, ViewGroup viewGroup, t tVar) throws Resources.NotFoundException {
        Transition a2;
        TypedArray obtainStyledAttributes = this.f2057a.obtainStyledAttributes(attributeSet, q.f2030b);
        int c2 = g.c(obtainStyledAttributes, xmlPullParser, "transition", 2, -1);
        int c3 = g.c(obtainStyledAttributes, xmlPullParser, "fromScene", 0, -1);
        o oVar = null;
        o a3 = c3 < 0 ? null : o.a(viewGroup, c3, this.f2057a);
        int c4 = g.c(obtainStyledAttributes, xmlPullParser, "toScene", 1, -1);
        if (c4 >= 0) {
            oVar = o.a(viewGroup, c4, this.f2057a);
        }
        if (c2 >= 0 && (a2 = a(c2)) != null) {
            if (oVar == null) {
                throw new RuntimeException("No toScene for transition ID " + c2);
            } else if (a3 == null) {
                tVar.a(oVar, a2);
            } else {
                tVar.a(a3, oVar, a2);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
