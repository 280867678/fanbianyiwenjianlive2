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

/* compiled from: StateSet.java */
/* loaded from: classes.dex */
public class e {
    public static final String h = "ConstraintLayoutStates";
    private static final boolean i = false;

    /* renamed from: b  reason: collision with root package name */
    c f619b;

    /* renamed from: a  reason: collision with root package name */
    int f618a = -1;

    /* renamed from: c  reason: collision with root package name */
    int f620c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f621d = -1;
    private SparseArray<a> e = new SparseArray<>();
    private SparseArray<c> f = new SparseArray<>();
    private d g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateSet.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f622a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f623b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f624c;

        /* renamed from: d  reason: collision with root package name */
        boolean f625d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f624c = -1;
            this.f625d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.f622a = obtainStyledAttributes.getResourceId(index, this.f622a);
                } else if (index == R.styleable.State_constraints) {
                    this.f624c = obtainStyledAttributes.getResourceId(index, this.f624c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f624c);
                    context.getResources().getResourceName(this.f624c);
                    if (com.google.android.exoplayer2.text.ttml.b.u.equals(resourceTypeName)) {
                        this.f625d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f623b.add(bVar);
        }

        public int a(float f, float f2) {
            for (int i = 0; i < this.f623b.size(); i++) {
                if (this.f623b.get(i).a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateSet.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f626a;

        /* renamed from: b  reason: collision with root package name */
        float f627b;

        /* renamed from: c  reason: collision with root package name */
        float f628c;

        /* renamed from: d  reason: collision with root package name */
        float f629d;
        float e;
        int f;
        boolean g;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f627b = Float.NaN;
            this.f628c = Float.NaN;
            this.f629d = Float.NaN;
            this.e = Float.NaN;
            this.f = -1;
            this.g = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.f = obtainStyledAttributes.getResourceId(index, this.f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f);
                    context.getResources().getResourceName(this.f);
                    if (com.google.android.exoplayer2.text.ttml.b.u.equals(resourceTypeName)) {
                        this.g = true;
                    }
                } else if (index == R.styleable.Variant_region_heightLessThan) {
                    this.e = obtainStyledAttributes.getDimension(index, this.e);
                } else if (index == R.styleable.Variant_region_heightMoreThan) {
                    this.f628c = obtainStyledAttributes.getDimension(index, this.f628c);
                } else if (index == R.styleable.Variant_region_widthLessThan) {
                    this.f629d = obtainStyledAttributes.getDimension(index, this.f629d);
                } else if (index == R.styleable.Variant_region_widthMoreThan) {
                    this.f627b = obtainStyledAttributes.getDimension(index, this.f627b);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f, float f2) {
            if (!Float.isNaN(this.f627b) && f < this.f627b) {
                return false;
            }
            if (!Float.isNaN(this.f628c) && f2 < this.f628c) {
                return false;
            }
            if (Float.isNaN(this.f629d) || f <= this.f629d) {
                return Float.isNaN(this.e) || f2 <= this.e;
            }
            return false;
        }
    }

    public e(Context context, XmlPullParser xmlPullParser) {
        a(context, xmlPullParser);
    }

    private void a(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.StateSet);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == R.styleable.StateSet_defaultState) {
                this.f618a = obtainStyledAttributes.getResourceId(index, this.f618a);
            }
        }
        obtainStyledAttributes.recycle();
        a aVar = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    char c2 = 65535;
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                c2 = 3;
                                break;
                            }
                            break;
                    }
                    if (!(c2 == 0 || c2 == 1)) {
                        if (c2 == 2) {
                            aVar = new a(context, xmlPullParser);
                            this.e.put(aVar.f622a, aVar);
                        } else if (c2 != 3) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            b bVar = new b(context, xmlPullParser);
                            if (aVar != null) {
                                aVar.a(bVar);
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

    public int b(int i2, int i3, float f, float f2) {
        a aVar;
        int a2;
        if (i2 == i3) {
            if (i3 == -1) {
                aVar = this.e.valueAt(0);
            } else {
                aVar = this.e.get(this.f620c);
            }
            if (aVar == null) {
                return -1;
            }
            return ((this.f621d == -1 || !aVar.f623b.get(i2).a(f, f2)) && i2 != (a2 = aVar.a(f, f2))) ? a2 == -1 ? aVar.f624c : aVar.f623b.get(a2).f : i2;
        }
        a aVar2 = this.e.get(i3);
        if (aVar2 == null) {
            return -1;
        }
        int a3 = aVar2.a(f, f2);
        return a3 == -1 ? aVar2.f624c : aVar2.f623b.get(a3).f;
    }

    public boolean a(int i2, float f, float f2) {
        int i3 = this.f620c;
        if (i3 != i2) {
            return true;
        }
        a valueAt = i2 == -1 ? this.e.valueAt(0) : this.e.get(i3);
        int i4 = this.f621d;
        return (i4 == -1 || !valueAt.f623b.get(i4).a(f, f2)) && this.f621d != valueAt.a(f, f2);
    }

    public void a(d dVar) {
        this.g = dVar;
    }

    public int a(int i2, int i3, int i4) {
        return b(-1, i2, i3, i4);
    }

    public int a(int i2, int i3, float f, float f2) {
        a aVar = this.e.get(i3);
        if (aVar == null) {
            return i3;
        }
        if (f != -1.0f && f2 != -1.0f) {
            b bVar = null;
            Iterator<b> it = aVar.f623b.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if (next.a(f, f2)) {
                    if (i2 == next.f) {
                        return i2;
                    }
                    bVar = next;
                }
            }
            if (bVar != null) {
                return bVar.f;
            }
            return aVar.f624c;
        } else if (aVar.f624c == i2) {
            return i2;
        } else {
            Iterator<b> it2 = aVar.f623b.iterator();
            while (it2.hasNext()) {
                if (i2 == it2.next().f) {
                    return i2;
                }
            }
            return aVar.f624c;
        }
    }
}
