package com.transitionseverywhere;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import b.b.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: TransitionInflater.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?>[] f9671b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    private static final a<String, Constructor> f9672c = new a<>();

    /* renamed from: a  reason: collision with root package name */
    private Context f9673a;

    private j(Context context) {
        this.f9673a = context;
    }

    public static j a(Context context) {
        return new j(context);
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
                    TypedArray obtainStyledAttributes = this.f9673a.obtainStyledAttributes(attributeSet, R.styleable.TransitionTarget);
                    int resourceId = obtainStyledAttributes.getResourceId(R.styleable.TransitionTarget_targetId, 0);
                    if (resourceId != 0) {
                        transition.a(resourceId);
                    } else {
                        int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.TransitionTarget_excludeId, 0);
                        if (resourceId2 != 0) {
                            transition.b(resourceId2, true);
                        } else {
                            String string = obtainStyledAttributes.getString(R.styleable.TransitionTarget_targetName);
                            if (string != null) {
                                transition.a(string);
                            } else {
                                String string2 = obtainStyledAttributes.getString(R.styleable.TransitionTarget_excludeName);
                                if (string2 != null) {
                                    transition.a(string2, true);
                                } else {
                                    String string3 = obtainStyledAttributes.getString(R.styleable.TransitionTarget_excludeClass);
                                    if (string3 != null) {
                                        try {
                                            transition.b((Class) Class.forName(string3), true);
                                        } catch (ClassNotFoundException e) {
                                            throw new RuntimeException("Could not create " + string3, e);
                                        }
                                    } else {
                                        String string4 = obtainStyledAttributes.getString(R.styleable.TransitionTarget_targetClass);
                                        if (string4 != null) {
                                            transition.a(Class.forName(string4));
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
        XmlResourceParser xml = this.f9673a.getResources().getXml(i);
        try {
            try {
                return a(xml, Xml.asAttributeSet(xml), (Transition) null);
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

    public k a(int i, ViewGroup viewGroup) {
        XmlResourceParser xml = this.f9673a.getResources().getXml(i);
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

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0191, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.transitionseverywhere.Transition a(org.xmlpull.v1.XmlPullParser r8, android.util.AttributeSet r9, com.transitionseverywhere.Transition r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.j.a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, com.transitionseverywhere.Transition):com.transitionseverywhere.Transition");
    }

    private Object a(AttributeSet attributeSet, Class cls, String str) {
        Object newInstance;
        Class<? extends U> asSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue != null) {
            try {
                synchronized (f9672c) {
                    Constructor constructor = f9672c.get(attributeValue);
                    if (constructor == null && (asSubclass = this.f9673a.getClassLoader().loadClass(attributeValue).asSubclass(cls)) != 0) {
                        constructor = asSubclass.getConstructor(f9671b);
                        if (!constructor.isAccessible()) {
                            constructor.setAccessible(true);
                        }
                        f9672c.put(attributeValue, constructor);
                    }
                    newInstance = constructor.newInstance(this.f9673a, attributeSet);
                }
                return newInstance;
            } catch (ClassNotFoundException e) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e);
            } catch (IllegalAccessException e2) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e2);
            } catch (InstantiationException e3) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e3);
            } catch (NoSuchMethodException e4) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e4);
            } catch (InvocationTargetException e5) {
                throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e5);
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
    private com.transitionseverywhere.k a(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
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
            com.transitionseverywhere.k r1 = new com.transitionseverywhere.k
            r1.<init>()
            goto L_0x0005
        L_0x002b:
            java.lang.String r3 = "transition"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x0039
            r4.a(r6, r7, r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.j.a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):com.transitionseverywhere.k");
    }

    private void a(AttributeSet attributeSet, ViewGroup viewGroup, k kVar) throws Resources.NotFoundException {
        Transition a2;
        TypedArray obtainStyledAttributes = this.f9673a.obtainStyledAttributes(attributeSet, R.styleable.TransitionManager);
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.TransitionManager_transition, -1);
        int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.TransitionManager_fromScene, -1);
        h hVar = null;
        h a3 = resourceId2 < 0 ? null : h.a(viewGroup, resourceId2, this.f9673a);
        int resourceId3 = obtainStyledAttributes.getResourceId(R.styleable.TransitionManager_toScene, -1);
        if (resourceId3 >= 0) {
            hVar = h.a(viewGroup, resourceId3, this.f9673a);
        }
        if (resourceId >= 0 && (a2 = a(resourceId)) != null) {
            if (hVar == null) {
                throw new RuntimeException("No toScene for transition ID " + resourceId);
            } else if (a3 == null) {
                kVar.a(hVar, a2);
            } else {
                kVar.a(a3, hVar, a2);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
