package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.b */
/* loaded from: classes.dex */
public class C0405b {

    /* renamed from: a */
    private final ConstraintLayout f2007a;

    /* renamed from: b */
    C0408c f2008b;

    /* renamed from: c */
    int f2009c = -1;

    /* renamed from: d */
    int f2010d = -1;

    /* renamed from: e */
    private SparseArray<C0406a> f2011e = new SparseArray<>();

    /* renamed from: f */
    private SparseArray<C0408c> f2012f = new SparseArray<>();

    /* renamed from: g */
    private AbstractC0414d f2013g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.widget.b$a */
    /* loaded from: classes.dex */
    public static class C0406a {

        /* renamed from: a */
        int f2014a;

        /* renamed from: b */
        ArrayList<C0407b> f2015b = new ArrayList<>();

        /* renamed from: c */
        int f2016c;

        /* renamed from: d */
        C0408c f2017d;

        public C0406a(Context context, XmlPullParser xmlPullParser) {
            this.f2016c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2580w7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2589x7) {
                    this.f2014a = obtainStyledAttributes.getResourceId(index, this.f2014a);
                } else if (index == C0416f.f2598y7) {
                    this.f2016c = obtainStyledAttributes.getResourceId(index, this.f2016c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2016c);
                    context.getResources().getResourceName(this.f2016c);
                    if ("layout".equals(resourceTypeName)) {
                        C0408c c0408c = new C0408c();
                        this.f2017d = c0408c;
                        c0408c.m25904i(context, this.f2016c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m25919a(C0407b c0407b) {
            this.f2015b.add(c0407b);
        }

        /* renamed from: b */
        public int m25918b(float f, float f2) {
            for (int i = 0; i < this.f2015b.size(); i++) {
                if (this.f2015b.get(i).m25917a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.widget.b$b */
    /* loaded from: classes.dex */
    public static class C0407b {

        /* renamed from: a */
        float f2018a;

        /* renamed from: b */
        float f2019b;

        /* renamed from: c */
        float f2020c;

        /* renamed from: d */
        float f2021d;

        /* renamed from: e */
        int f2022e;

        /* renamed from: f */
        C0408c f2023f;

        public C0407b(Context context, XmlPullParser xmlPullParser) {
            this.f2018a = Float.NaN;
            this.f2019b = Float.NaN;
            this.f2020c = Float.NaN;
            this.f2021d = Float.NaN;
            this.f2022e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2410e8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2420f8) {
                    this.f2022e = obtainStyledAttributes.getResourceId(index, this.f2022e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2022e);
                    context.getResources().getResourceName(this.f2022e);
                    if ("layout".equals(resourceTypeName)) {
                        C0408c c0408c = new C0408c();
                        this.f2023f = c0408c;
                        c0408c.m25904i(context, this.f2022e);
                    }
                } else if (index == C0416f.f2430g8) {
                    this.f2021d = obtainStyledAttributes.getDimension(index, this.f2021d);
                } else if (index == C0416f.f2440h8) {
                    this.f2019b = obtainStyledAttributes.getDimension(index, this.f2019b);
                } else if (index == C0416f.f2450i8) {
                    this.f2020c = obtainStyledAttributes.getDimension(index, this.f2020c);
                } else if (index == C0416f.f2460j8) {
                    this.f2018a = obtainStyledAttributes.getDimension(index, this.f2018a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        boolean m25917a(float f, float f2) {
            if (Float.isNaN(this.f2018a) || f >= this.f2018a) {
                if (!Float.isNaN(this.f2019b) && f2 < this.f2019b) {
                    return false;
                }
                if (!Float.isNaN(this.f2020c) && f > this.f2020c) {
                    return false;
                }
                return Float.isNaN(this.f2021d) || f2 <= this.f2021d;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0405b(Context context, ConstraintLayout constraintLayout, int i) {
        this.f2007a = constraintLayout;
        m25923a(context, i);
    }

    /* renamed from: a */
    private void m25923a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        C0406a c0406a = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                    continue;
                } else if (eventType != 2) {
                    continue;
                } else {
                    String name = xml.getName();
                    char c = 65535;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c = 0;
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
                            c0406a = new C0406a(context, xml);
                            this.f2011e.put(c0406a.f2014a, c0406a);
                            continue;
                        } else if (c == 3) {
                            C0407b c0407b = new C0407b(context, xml);
                            if (c0406a != null) {
                                c0406a.m25919a(c0407b);
                                continue;
                            } else {
                                continue;
                            }
                        } else if (c != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            continue;
                        } else {
                            m25922b(context, xml);
                            continue;
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m25922b(Context context, XmlPullParser xmlPullParser) {
        C0408c c0408c = new C0408c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c0408c.m25889x(context, xmlPullParser);
                this.f2012f.put(identifier, c0408c);
                return;
            }
        }
    }

    /* renamed from: c */
    public void m25921c(AbstractC0414d abstractC0414d) {
    }

    /* renamed from: d */
    public void m25920d(int i, float f, float f2) {
        int m25918b;
        int i2 = this.f2009c;
        if (i2 == i) {
            C0406a valueAt = i == -1 ? this.f2011e.valueAt(0) : this.f2011e.get(i2);
            int i3 = this.f2010d;
            if ((i3 != -1 && valueAt.f2015b.get(i3).m25917a(f, f2)) || this.f2010d == (m25918b = valueAt.m25918b(f, f2))) {
                return;
            }
            C0408c c0408c = m25918b == -1 ? this.f2008b : valueAt.f2015b.get(m25918b).f2023f;
            if (m25918b != -1) {
                int i4 = valueAt.f2015b.get(m25918b).f2022e;
            }
            if (c0408c == null) {
                return;
            }
            this.f2010d = m25918b;
            if (this.f2013g != null) {
                throw null;
            }
            c0408c.m25909d(this.f2007a);
            if (this.f2013g != null) {
                throw null;
            }
            return;
        }
        this.f2009c = i;
        C0406a c0406a = this.f2011e.get(i);
        int m25918b2 = c0406a.m25918b(f, f2);
        C0408c c0408c2 = m25918b2 == -1 ? c0406a.f2017d : c0406a.f2015b.get(m25918b2).f2023f;
        if (m25918b2 != -1) {
            int i5 = c0406a.f2015b.get(m25918b2).f2022e;
        }
        if (c0408c2 != null) {
            this.f2010d = m25918b2;
            if (this.f2013g != null) {
                throw null;
            }
            c0408c2.m25909d(this.f2007a);
            if (this.f2013g != null) {
                throw null;
            }
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =" + f + ", " + f2);
    }
}
