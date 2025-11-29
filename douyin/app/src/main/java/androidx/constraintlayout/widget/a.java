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

/* compiled from: ConstraintLayoutStates.java */
/* loaded from: classes.dex */
public class a {
    public static final String h = "ConstraintLayoutStates";
    private static final boolean i = false;

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f578a;

    /* renamed from: b  reason: collision with root package name */
    c f579b;

    /* renamed from: c  reason: collision with root package name */
    int f580c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f581d = -1;
    private SparseArray<C0011a> e = new SparseArray<>();
    private SparseArray<c> f = new SparseArray<>();
    private d g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: androidx.constraintlayout.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0011a {

        /* renamed from: a  reason: collision with root package name */
        int f582a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<b> f583b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        int f584c;

        /* renamed from: d  reason: collision with root package name */
        c f585d;

        public C0011a(Context context, XmlPullParser xmlPullParser) {
            this.f584c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.f582a = obtainStyledAttributes.getResourceId(index, this.f582a);
                } else if (index == R.styleable.State_constraints) {
                    this.f584c = obtainStyledAttributes.getResourceId(index, this.f584c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f584c);
                    context.getResources().getResourceName(this.f584c);
                    if (com.google.android.exoplayer2.text.ttml.b.u.equals(resourceTypeName)) {
                        this.f585d = new c();
                        this.f585d.a(context, this.f584c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f583b.add(bVar);
        }

        public int a(float f, float f2) {
            for (int i = 0; i < this.f583b.size(); i++) {
                if (this.f583b.get(i).a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintLayoutStates.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f586a;

        /* renamed from: b  reason: collision with root package name */
        float f587b;

        /* renamed from: c  reason: collision with root package name */
        float f588c;

        /* renamed from: d  reason: collision with root package name */
        float f589d;
        float e;
        int f;
        c g;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f587b = Float.NaN;
            this.f588c = Float.NaN;
            this.f589d = Float.NaN;
            this.e = Float.NaN;
            this.f = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.f = obtainStyledAttributes.getResourceId(index, this.f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f);
                    context.getResources().getResourceName(this.f);
                    if (com.google.android.exoplayer2.text.ttml.b.u.equals(resourceTypeName)) {
                        this.g = new c();
                        this.g.a(context, this.f);
                    }
                } else if (index == R.styleable.Variant_region_heightLessThan) {
                    this.e = obtainStyledAttributes.getDimension(index, this.e);
                } else if (index == R.styleable.Variant_region_heightMoreThan) {
                    this.f588c = obtainStyledAttributes.getDimension(index, this.f588c);
                } else if (index == R.styleable.Variant_region_widthLessThan) {
                    this.f589d = obtainStyledAttributes.getDimension(index, this.f589d);
                } else if (index == R.styleable.Variant_region_widthMoreThan) {
                    this.f587b = obtainStyledAttributes.getDimension(index, this.f587b);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f, float f2) {
            if (!Float.isNaN(this.f587b) && f < this.f587b) {
                return false;
            }
            if (!Float.isNaN(this.f588c) && f2 < this.f588c) {
                return false;
            }
            if (Float.isNaN(this.f589d) || f <= this.f589d) {
                return Float.isNaN(this.e) || f2 <= this.e;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, ConstraintLayout constraintLayout, int i2) {
        this.f578a = constraintLayout;
        a(context, i2);
    }

    public boolean a(int i2, float f, float f2) {
        int i3 = this.f580c;
        if (i3 != i2) {
            return true;
        }
        C0011a valueAt = i2 == -1 ? this.e.valueAt(0) : this.e.get(i3);
        int i4 = this.f581d;
        return (i4 == -1 || !valueAt.f583b.get(i4).a(f, f2)) && this.f581d != valueAt.a(f, f2);
    }

    public void b(int i2, float f, float f2) {
        c cVar;
        int i3;
        C0011a aVar;
        int a2;
        c cVar2;
        int i4;
        int i5 = this.f580c;
        if (i5 == i2) {
            if (i2 == -1) {
                aVar = this.e.valueAt(0);
            } else {
                aVar = this.e.get(i5);
            }
            int i6 = this.f581d;
            if ((i6 == -1 || !aVar.f583b.get(i6).a(f, f2)) && this.f581d != (a2 = aVar.a(f, f2))) {
                if (a2 == -1) {
                    cVar2 = this.f579b;
                } else {
                    cVar2 = aVar.f583b.get(a2).g;
                }
                if (a2 == -1) {
                    i4 = aVar.f584c;
                } else {
                    i4 = aVar.f583b.get(a2).f;
                }
                if (cVar2 != null) {
                    this.f581d = a2;
                    d dVar = this.g;
                    if (dVar != null) {
                        dVar.b(-1, i4);
                    }
                    cVar2.b(this.f578a);
                    d dVar2 = this.g;
                    if (dVar2 != null) {
                        dVar2.a(-1, i4);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f580c = i2;
        C0011a aVar2 = this.e.get(this.f580c);
        int a3 = aVar2.a(f, f2);
        if (a3 == -1) {
            cVar = aVar2.f585d;
        } else {
            cVar = aVar2.f583b.get(a3).g;
        }
        if (a3 == -1) {
            i3 = aVar2.f584c;
        } else {
            i3 = aVar2.f583b.get(a3).f;
        }
        if (cVar == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i2 + ", dim =" + f + ", " + f2);
            return;
        }
        this.f581d = a3;
        d dVar3 = this.g;
        if (dVar3 != null) {
            dVar3.b(i2, i3);
        }
        cVar.b(this.f578a);
        d dVar4 = this.g;
        if (dVar4 != null) {
            dVar4.a(i2, i3);
        }
    }

    public void a(d dVar) {
        this.g = dVar;
    }

    private void a(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        C0011a aVar = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    char c2 = 65535;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                c2 = 0;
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
                            aVar = new C0011a(context, xml);
                            this.e.put(aVar.f582a, aVar);
                        } else if (c2 == 3) {
                            b bVar = new b(context, xml);
                            if (aVar != null) {
                                aVar.a(bVar);
                            }
                        } else if (c2 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            a(context, xml);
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

    private void a(Context context, XmlPullParser xmlPullParser) {
        c cVar = new c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            if ("id".equals(xmlPullParser.getAttributeName(i2))) {
                String attributeValue = xmlPullParser.getAttributeValue(i2);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue == null || attributeValue.length() <= 1) {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    } else {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    }
                }
                cVar.a(context, xmlPullParser);
                this.f.put(identifier, cVar);
                return;
            }
        }
    }
}
