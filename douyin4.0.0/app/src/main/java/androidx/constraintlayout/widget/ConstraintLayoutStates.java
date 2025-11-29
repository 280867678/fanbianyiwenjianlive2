package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.widget.a */
/* loaded from: classes.dex */
public class ConstraintLayoutStates {

    /* renamed from: a */
    public static final String f3661a = "ConstraintLayoutStates";

    /* renamed from: e */
    private static final boolean f3662e = false;

    /* renamed from: b */
    ConstraintSet f3663b;

    /* renamed from: f */
    private final ConstraintLayout f3666f;

    /* renamed from: c */
    int f3664c = -1;

    /* renamed from: d */
    int f3665d = -1;

    /* renamed from: g */
    private SparseArray<C0420a> f3667g = new SparseArray<>();

    /* renamed from: h */
    private SparseArray<ConstraintSet> f3668h = new SparseArray<>();

    /* renamed from: i */
    private ConstraintsChangedListener f3669i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintLayoutStates(Context context, ConstraintLayout constraintLayout, int i) {
        this.f3666f = constraintLayout;
        m40652a(context, i);
    }

    /* renamed from: a */
    public boolean m40653a(int i, float f, float f2) {
        int i2 = this.f3664c;
        if (i2 != i) {
            return true;
        }
        C0420a valueAt = i == -1 ? this.f3667g.valueAt(0) : this.f3667g.get(i2);
        return (this.f3665d == -1 || !valueAt.f3671b.get(this.f3665d).m40646a(f, f2)) && this.f3665d != valueAt.m40648a(f, f2);
    }

    /* renamed from: b */
    public void m40649b(int i, float f, float f2) {
        ConstraintSet cVar;
        int i2;
        C0420a aVar;
        int a;
        ConstraintSet cVar2;
        int i3;
        int i4 = this.f3664c;
        if (i4 == i) {
            if (i == -1) {
                aVar = this.f3667g.valueAt(0);
            } else {
                aVar = this.f3667g.get(i4);
            }
            if ((this.f3665d == -1 || !aVar.f3671b.get(this.f3665d).m40646a(f, f2)) && this.f3665d != (a = aVar.m40648a(f, f2))) {
                if (a == -1) {
                    cVar2 = this.f3663b;
                } else {
                    cVar2 = aVar.f3671b.get(a).f3680g;
                }
                if (a == -1) {
                    i3 = aVar.f3672c;
                } else {
                    i3 = aVar.f3671b.get(a).f3679f;
                }
                if (cVar2 != null) {
                    this.f3665d = a;
                    ConstraintsChangedListener dVar = this.f3669i;
                    if (dVar != null) {
                        dVar.m40452a(-1, i3);
                    }
                    cVar2.m40534c(this.f3666f);
                    ConstraintsChangedListener dVar2 = this.f3669i;
                    if (dVar2 != null) {
                        dVar2.m40451b(-1, i3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f3664c = i;
        C0420a aVar2 = this.f3667g.get(this.f3664c);
        int a2 = aVar2.m40648a(f, f2);
        if (a2 == -1) {
            cVar = aVar2.f3673d;
        } else {
            cVar = aVar2.f3671b.get(a2).f3680g;
        }
        if (a2 == -1) {
            i2 = aVar2.f3672c;
        } else {
            i2 = aVar2.f3671b.get(a2).f3679f;
        }
        if (cVar == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =" + f + ", " + f2);
            return;
        }
        this.f3665d = a2;
        ConstraintsChangedListener dVar3 = this.f3669i;
        if (dVar3 != null) {
            dVar3.m40452a(i, i2);
        }
        cVar.m40534c(this.f3666f);
        ConstraintsChangedListener dVar4 = this.f3669i;
        if (dVar4 != null) {
            dVar4.m40451b(i, i2);
        }
    }

    /* renamed from: a */
    public void m40650a(ConstraintsChangedListener dVar) {
        this.f3669i = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: androidx.constraintlayout.widget.a$a */
    /* loaded from: classes.dex */
    public static class C0420a {

        /* renamed from: a */
        int f3670a;

        /* renamed from: b */
        ArrayList<C0421b> f3671b = new ArrayList<>();

        /* renamed from: c */
        int f3672c;

        /* renamed from: d */
        ConstraintSet f3673d;

        public C0420a(Context context, XmlPullParser xmlPullParser) {
            this.f3672c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.State_android_id) {
                    this.f3670a = obtainStyledAttributes.getResourceId(index, this.f3670a);
                } else if (index == C0416R.styleable.State_constraints) {
                    this.f3672c = obtainStyledAttributes.getResourceId(index, this.f3672c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3672c);
                    context.getResources().getResourceName(this.f3672c);
                    if (TtmlNode.f19469j.equals(resourceTypeName)) {
                        this.f3673d = new ConstraintSet();
                        this.f3673d.m40577a(context, this.f3672c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m40647a(C0421b bVar) {
            this.f3671b.add(bVar);
        }

        /* renamed from: a */
        public int m40648a(float f, float f2) {
            for (int i = 0; i < this.f3671b.size(); i++) {
                if (this.f3671b.get(i).m40646a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: androidx.constraintlayout.widget.a$b */
    /* loaded from: classes.dex */
    public static class C0421b {

        /* renamed from: a */
        int f3674a;

        /* renamed from: b */
        float f3675b;

        /* renamed from: c */
        float f3676c;

        /* renamed from: d */
        float f3677d;

        /* renamed from: e */
        float f3678e;

        /* renamed from: f */
        int f3679f;

        /* renamed from: g */
        ConstraintSet f3680g;

        public C0421b(Context context, XmlPullParser xmlPullParser) {
            this.f3675b = Float.NaN;
            this.f3676c = Float.NaN;
            this.f3677d = Float.NaN;
            this.f3678e = Float.NaN;
            this.f3679f = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.Variant_constraints) {
                    this.f3679f = obtainStyledAttributes.getResourceId(index, this.f3679f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3679f);
                    context.getResources().getResourceName(this.f3679f);
                    if (TtmlNode.f19469j.equals(resourceTypeName)) {
                        this.f3680g = new ConstraintSet();
                        this.f3680g.m40577a(context, this.f3679f);
                    }
                } else if (index == C0416R.styleable.Variant_region_heightLessThan) {
                    this.f3678e = obtainStyledAttributes.getDimension(index, this.f3678e);
                } else if (index == C0416R.styleable.Variant_region_heightMoreThan) {
                    this.f3676c = obtainStyledAttributes.getDimension(index, this.f3676c);
                } else if (index == C0416R.styleable.Variant_region_widthLessThan) {
                    this.f3677d = obtainStyledAttributes.getDimension(index, this.f3677d);
                } else if (index == C0416R.styleable.Variant_region_widthMoreThan) {
                    this.f3675b = obtainStyledAttributes.getDimension(index, this.f3675b);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        boolean m40646a(float f, float f2) {
            if (!Float.isNaN(this.f3675b) && f < this.f3675b) {
                return false;
            }
            if (!Float.isNaN(this.f3676c) && f2 < this.f3676c) {
                return false;
            }
            if (Float.isNaN(this.f3677d) || f <= this.f3677d) {
                return Float.isNaN(this.f3678e) || f2 <= this.f3678e;
            }
            return false;
        }
    }

    /* renamed from: a */
    private void m40652a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        C0420a aVar = null;
        try {
            int eventType = xml.getEventType();
            while (true) {
                char c = 1;
                if (eventType != 1) {
                    if (eventType != 0) {
                        switch (eventType) {
                            case 2:
                                String name = xml.getName();
                                switch (name.hashCode()) {
                                    case -1349929691:
                                        if (name.equals("ConstraintSet")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 80204913:
                                        if (name.equals("State")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1382829617:
                                        if (name.equals("StateSet")) {
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1657696882:
                                        if (name.equals("layoutDescription")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1901439077:
                                        if (name.equals("Variant")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                    case 1:
                                        continue;
                                    case 2:
                                        aVar = new C0420a(context, xml);
                                        this.f3667g.put(aVar.f3670a, aVar);
                                        continue;
                                    case 3:
                                        C0421b bVar = new C0421b(context, xml);
                                        if (aVar != null) {
                                            aVar.m40647a(bVar);
                                            break;
                                        } else {
                                            continue;
                                        }
                                    case 4:
                                        m40651a(context, xml);
                                        continue;
                                    default:
                                        Log.v("ConstraintLayoutStates", "unknown tag " + name);
                                        continue;
                                }
                            case 3:
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        xml.getName();
                    }
                    eventType = xml.next();
                } else {
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m40651a(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet cVar = new ConstraintSet();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue == null || attributeValue.length() <= 1) {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    } else {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    }
                }
                cVar.m40574a(context, xmlPullParser);
                this.f3668h.put(identifier, cVar);
                return;
            }
        }
    }
}
