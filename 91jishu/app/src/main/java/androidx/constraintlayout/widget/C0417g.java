package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.g */
/* loaded from: classes.dex */
public class C0417g {

    /* renamed from: a */
    int f2608a = -1;

    /* renamed from: b */
    int f2609b = -1;

    /* renamed from: c */
    int f2610c = -1;

    /* renamed from: d */
    private SparseArray<C0418a> f2611d = new SparseArray<>();

    /* renamed from: e */
    private SparseArray<C0408c> f2612e = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.widget.g$a */
    /* loaded from: classes.dex */
    public static class C0418a {

        /* renamed from: a */
        int f2613a;

        /* renamed from: b */
        ArrayList<C0419b> f2614b = new ArrayList<>();

        /* renamed from: c */
        int f2615c;

        /* renamed from: d */
        boolean f2616d;

        public C0418a(Context context, XmlPullParser xmlPullParser) {
            this.f2615c = -1;
            this.f2616d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2580w7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2589x7) {
                    this.f2613a = obtainStyledAttributes.getResourceId(index, this.f2613a);
                } else if (index == C0416f.f2598y7) {
                    this.f2615c = obtainStyledAttributes.getResourceId(index, this.f2615c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2615c);
                    context.getResources().getResourceName(this.f2615c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2616d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m24831a(C0419b c0419b) {
            this.f2614b.add(c0419b);
        }

        /* renamed from: b */
        public int m24830b(float f, float f2) {
            for (int i = 0; i < this.f2614b.size(); i++) {
                if (this.f2614b.get(i).m24829a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.widget.g$b */
    /* loaded from: classes.dex */
    public static class C0419b {

        /* renamed from: a */
        float f2617a;

        /* renamed from: b */
        float f2618b;

        /* renamed from: c */
        float f2619c;

        /* renamed from: d */
        float f2620d;

        /* renamed from: e */
        int f2621e;

        /* renamed from: f */
        boolean f2622f;

        public C0419b(Context context, XmlPullParser xmlPullParser) {
            this.f2617a = Float.NaN;
            this.f2618b = Float.NaN;
            this.f2619c = Float.NaN;
            this.f2620d = Float.NaN;
            this.f2621e = -1;
            this.f2622f = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2410e8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2420f8) {
                    this.f2621e = obtainStyledAttributes.getResourceId(index, this.f2621e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2621e);
                    context.getResources().getResourceName(this.f2621e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2622f = true;
                    }
                } else if (index == C0416f.f2430g8) {
                    this.f2620d = obtainStyledAttributes.getDimension(index, this.f2620d);
                } else if (index == C0416f.f2440h8) {
                    this.f2618b = obtainStyledAttributes.getDimension(index, this.f2618b);
                } else if (index == C0416f.f2450i8) {
                    this.f2619c = obtainStyledAttributes.getDimension(index, this.f2619c);
                } else if (index == C0416f.f2460j8) {
                    this.f2617a = obtainStyledAttributes.getDimension(index, this.f2617a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        boolean m24829a(float f, float f2) {
            if (Float.isNaN(this.f2617a) || f >= this.f2617a) {
                if (!Float.isNaN(this.f2618b) && f2 < this.f2618b) {
                    return false;
                }
                if (!Float.isNaN(this.f2619c) && f > this.f2619c) {
                    return false;
                }
                return Float.isNaN(this.f2620d) || f2 <= this.f2620d;
            }
            return false;
        }
    }

    public C0417g(Context context, XmlPullParser xmlPullParser) {
        m24834b(context, xmlPullParser);
    }

    /* renamed from: b */
    private void m24834b(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2144B7);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0416f.f2153C7) {
                this.f2608a = obtainStyledAttributes.getResourceId(index, this.f2608a);
            }
        }
        obtainStyledAttributes.recycle();
        C0418a c0418a = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    char c = 65535;
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    if (c != 0 && c != 1) {
                        if (c == 2) {
                            c0418a = new C0418a(context, xmlPullParser);
                            this.f2611d.put(c0418a.f2613a, c0418a);
                        } else if (c != 3) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            C0419b c0419b = new C0419b(context, xmlPullParser);
                            if (c0418a != null) {
                                c0418a.m24831a(c0419b);
                            }
                        }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public int m24835a(int i, int i2, float f, float f2) {
        C0418a c0418a = this.f2611d.get(i2);
        if (c0418a == null) {
            return i2;
        }
        if (f == -1.0f || f2 == -1.0f) {
            if (c0418a.f2615c == i) {
                return i;
            }
            Iterator<C0419b> it = c0418a.f2614b.iterator();
            while (it.hasNext()) {
                if (i == it.next().f2621e) {
                    return i;
                }
            }
            return c0418a.f2615c;
        }
        C0419b c0419b = null;
        Iterator<C0419b> it2 = c0418a.f2614b.iterator();
        while (it2.hasNext()) {
            C0419b next = it2.next();
            if (next.m24829a(f, f2)) {
                if (i == next.f2621e) {
                    return i;
                }
                c0419b = next;
            }
        }
        return c0419b != null ? c0419b.f2621e : c0418a.f2615c;
    }

    /* renamed from: c */
    public int m24833c(int i, int i2, int i3) {
        return m24832d(-1, i, i2, i3);
    }

    /* renamed from: d */
    public int m24832d(int i, int i2, float f, float f2) {
        int m24830b;
        if (i == i2) {
            C0418a valueAt = i2 == -1 ? this.f2611d.valueAt(0) : this.f2611d.get(this.f2609b);
            if (valueAt == null) {
                return -1;
            }
            return ((this.f2610c == -1 || !valueAt.f2614b.get(i).m24829a(f, f2)) && i != (m24830b = valueAt.m24830b(f, f2))) ? m24830b == -1 ? valueAt.f2615c : valueAt.f2614b.get(m24830b).f2621e : i;
        }
        C0418a c0418a = this.f2611d.get(i2);
        if (c0418a == null) {
            return -1;
        }
        int m24830b2 = c0418a.m24830b(f, f2);
        return m24830b2 == -1 ? c0418a.f2615c : c0418a.f2614b.get(m24830b2).f2621e;
    }
}
