package com.transitionseverywhere;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import androidx.p013b.ArrayMap;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: TransitionInflater.java */
/* renamed from: com.transitionseverywhere.j */
/* loaded from: classes2.dex */
public class C6877j {

    /* renamed from: a */
    private static final Class<?>[] f34713a = {Context.class, AttributeSet.class};

    /* renamed from: b */
    private static final ArrayMap<String, Constructor> f34714b = new ArrayMap<>();

    /* renamed from: c */
    private Context f34715c;

    private C6877j(Context context) {
        this.f34715c = context;
    }

    /* renamed from: a */
    public static C6877j m4537a(Context context) {
        return new C6877j(context);
    }

    /* renamed from: a */
    public Transition m4539a(int i) {
        XmlResourceParser xml = this.f34715c.getResources().getXml(i);
        try {
            try {
                return m4533a(xml, Xml.asAttributeSet(xml), (Transition) null);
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

    /* renamed from: a */
    public C6878k m4538a(int i, ViewGroup viewGroup) {
        XmlResourceParser xml = this.f34715c.getResources().getXml(i);
        try {
            try {
                return m4534a(xml, Xml.asAttributeSet(xml), viewGroup);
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

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0196, code lost:
        return r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.transitionseverywhere.Transition m4533a(org.xmlpull.v1.XmlPullParser r7, android.util.AttributeSet r8, com.transitionseverywhere.Transition r9) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.C6877j.m4533a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, com.transitionseverywhere.Transition):com.transitionseverywhere.Transition");
    }

    /* renamed from: a */
    private Object m4535a(AttributeSet attributeSet, Class cls, String str) {
        Object newInstance;
        Class<? extends U> asSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue != null) {
            try {
                synchronized (f34714b) {
                    Constructor constructor = f34714b.get(attributeValue);
                    if (constructor == null && (asSubclass = this.f34715c.getClassLoader().loadClass(attributeValue).asSubclass(cls)) != 0) {
                        constructor = asSubclass.getConstructor(f34713a);
                        if (!constructor.isAccessible()) {
                            constructor.setAccessible(true);
                        }
                        f34714b.put(attributeValue, constructor);
                    }
                    newInstance = constructor.newInstance(this.f34715c, attributeSet);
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

    /* renamed from: b */
    private void m4532b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (xmlPullParser.getName().equals("target")) {
                    TypedArray obtainStyledAttributes = this.f34715c.obtainStyledAttributes(attributeSet, C6833R.styleable.TransitionTarget);
                    int resourceId = obtainStyledAttributes.getResourceId(C6833R.styleable.TransitionTarget_targetId, 0);
                    if (resourceId != 0) {
                        transition.mo4633c(resourceId);
                    } else {
                        int resourceId2 = obtainStyledAttributes.getResourceId(C6833R.styleable.TransitionTarget_excludeId, 0);
                        if (resourceId2 != 0) {
                            transition.mo4660a(resourceId2, true);
                        } else {
                            String string = obtainStyledAttributes.getString(C6833R.styleable.TransitionTarget_targetName);
                            if (string != null) {
                                transition.mo4648a(string);
                            } else {
                                String string2 = obtainStyledAttributes.getString(C6833R.styleable.TransitionTarget_excludeName);
                                if (string2 != null) {
                                    transition.mo4647a(string2, true);
                                } else {
                                    String string3 = obtainStyledAttributes.getString(C6833R.styleable.TransitionTarget_excludeClass);
                                    if (string3 != null) {
                                        try {
                                            transition.mo4649a((Class) Class.forName(string3), true);
                                        } catch (ClassNotFoundException e) {
                                            throw new RuntimeException("Could not create " + string3, e);
                                        }
                                    } else {
                                        String string4 = obtainStyledAttributes.getString(C6833R.styleable.TransitionTarget_targetClass);
                                        if (string4 != null) {
                                            transition.mo4650a(Class.forName(string4));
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
    private com.transitionseverywhere.C6878k m4534a(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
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
            r4.m4536a(r6, r7, r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.C6877j.m4534a(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):com.transitionseverywhere.k");
    }

    /* renamed from: a */
    private void m4536a(AttributeSet attributeSet, ViewGroup viewGroup, C6878k kVar) throws Resources.NotFoundException {
        Transition a;
        TypedArray obtainStyledAttributes = this.f34715c.obtainStyledAttributes(attributeSet, C6833R.styleable.TransitionManager);
        int resourceId = obtainStyledAttributes.getResourceId(C6833R.styleable.TransitionManager_transition, -1);
        int resourceId2 = obtainStyledAttributes.getResourceId(C6833R.styleable.TransitionManager_fromScene, -1);
        C6875h hVar = null;
        C6875h a2 = resourceId2 < 0 ? null : C6875h.m4549a(viewGroup, resourceId2, this.f34715c);
        int resourceId3 = obtainStyledAttributes.getResourceId(C6833R.styleable.TransitionManager_toScene, -1);
        if (resourceId3 >= 0) {
            hVar = C6875h.m4549a(viewGroup, resourceId3, this.f34715c);
        }
        if (resourceId >= 0 && (a = m4539a(resourceId)) != null) {
            if (hVar == null) {
                throw new RuntimeException("No toScene for transition ID " + resourceId);
            } else if (a2 == null) {
                kVar.m4524a(hVar, a);
            } else {
                kVar.m4523a(a2, hVar, a);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
