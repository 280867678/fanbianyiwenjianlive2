package tencent.p020a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: tencent.a0.g */
/* loaded from: classes.dex */
public class StateSet {

    /* renamed from: a */
    public int f5281a;

    /* renamed from: b */
    public SparseArray<C0821a> f5282b = new SparseArray<>();

    /* compiled from: StateSet.java */
    /* renamed from: tencent.a0.g$a */
    /* loaded from: classes.dex */
    public static class C0821a {

        /* renamed from: a */
        public int f5283a;

        /* renamed from: b */
        public ArrayList<C0822b> f5284b = new ArrayList<>();

        /* renamed from: c */
        public int f5285c;

        public C0821a(Context context, XmlPullParser xmlPullParser) {
            this.f5285c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5276v);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f5283a = obtainStyledAttributes.getResourceId(index, this.f5283a);
                } else if (index == 1) {
                    this.f5285c = obtainStyledAttributes.getResourceId(index, this.f5285c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5285c);
                    context.getResources().getResourceName(this.f5285c);
                    "layout".equals(resourceTypeName);
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public int m9927a(float f, float f2) {
            for (int i = 0; i < this.f5284b.size(); i++) {
                if (this.f5284b.get(i).m9926a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* compiled from: StateSet.java */
    /* renamed from: tencent.a0.g$b */
    /* loaded from: classes.dex */
    public static class C0822b {

        /* renamed from: a */
        public float f5286a;

        /* renamed from: b */
        public float f5287b;

        /* renamed from: c */
        public float f5288c;

        /* renamed from: d */
        public float f5289d;

        /* renamed from: e */
        public int f5290e;

        public C0822b(Context context, XmlPullParser xmlPullParser) {
            this.f5286a = Float.NaN;
            this.f5287b = Float.NaN;
            this.f5288c = Float.NaN;
            this.f5289d = Float.NaN;
            this.f5290e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5280z);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f5290e = obtainStyledAttributes.getResourceId(index, this.f5290e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5290e);
                    context.getResources().getResourceName(this.f5290e);
                    "layout".equals(resourceTypeName);
                } else if (index == 1) {
                    this.f5289d = obtainStyledAttributes.getDimension(index, this.f5289d);
                } else if (index == 2) {
                    this.f5287b = obtainStyledAttributes.getDimension(index, this.f5287b);
                } else if (index == 3) {
                    this.f5288c = obtainStyledAttributes.getDimension(index, this.f5288c);
                } else if (index == 4) {
                    this.f5286a = obtainStyledAttributes.getDimension(index, this.f5286a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m9926a(float f, float f2) {
            if (!Float.isNaN(this.f5286a) && f < this.f5286a) {
                return false;
            }
            if (!Float.isNaN(this.f5287b) && f2 < this.f5287b) {
                return false;
            }
            if (Float.isNaN(this.f5288c) || f <= this.f5288c) {
                return Float.isNaN(this.f5289d) || f2 <= this.f5289d;
            }
            return false;
        }
    }

    public StateSet(Context context, XmlPullParser xmlPullParser) {
        boolean z;
        this.f5281a = -1;
        new SparseArray();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5277w);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f5281a = obtainStyledAttributes.getResourceId(index, this.f5281a);
            }
        }
        C0821a aVar = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                z = false;
                                break;
                            }
                            z = true;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        default:
                            z = true;
                            break;
                    }
                    if (z && !z) {
                        if (z) {
                            aVar = new C0821a(context, xmlPullParser);
                            this.f5282b.put(aVar.f5283a, aVar);
                        } else if (!z) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            C0822b bVar = new C0822b(context, xmlPullParser);
                            if (aVar != null) {
                                aVar.f5284b.add(bVar);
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
    public int m9928a(int i, int i2, int i3) {
        int i4;
        C0821a aVar;
        int a;
        float f = i2;
        float f2 = i3;
        if (-1 == i) {
            if (i == -1) {
                aVar = this.f5282b.valueAt(0);
            } else {
                aVar = this.f5282b.get(-1);
            }
            if (aVar == null || -1 == (a = aVar.m9927a(f, f2))) {
                return -1;
            }
            i4 = a == -1 ? aVar.f5285c : aVar.f5284b.get(a).f5290e;
        } else {
            C0821a aVar2 = this.f5282b.get(i);
            if (aVar2 == null) {
                return -1;
            }
            int a2 = aVar2.m9927a(f, f2);
            i4 = a2 == -1 ? aVar2.f5285c : aVar2.f5284b.get(a2).f5290e;
        }
        return i4;
    }
}
