package tencent.p020a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: tencent.a0.b */
/* loaded from: classes.dex */
public class ConstraintLayoutStates {

    /* renamed from: a */
    public final ConstraintLayout f5139a;

    /* renamed from: b */
    public int f5140b = -1;

    /* renamed from: c */
    public int f5141c = -1;

    /* renamed from: d */
    public SparseArray<C0812a> f5142d = new SparseArray<>();

    /* renamed from: e */
    public SparseArray<ConstraintSet> f5143e = new SparseArray<>();

    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: tencent.a0.b$a */
    /* loaded from: classes.dex */
    public static class C0812a {

        /* renamed from: a */
        public int f5144a;

        /* renamed from: b */
        public ArrayList<C0813b> f5145b = new ArrayList<>();

        /* renamed from: c */
        public int f5146c;

        /* renamed from: d */
        public ConstraintSet f5147d;

        public C0812a(Context context, XmlPullParser xmlPullParser) {
            this.f5146c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5276v);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f5144a = obtainStyledAttributes.getResourceId(index, this.f5144a);
                } else if (index == 1) {
                    this.f5146c = obtainStyledAttributes.getResourceId(index, this.f5146c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5146c);
                    context.getResources().getResourceName(this.f5146c);
                    if ("layout".equals(resourceTypeName)) {
                        ConstraintSet cVar = new ConstraintSet();
                        this.f5147d = cVar;
                        cVar.m9945d((ConstraintLayout) LayoutInflater.from(context).inflate(this.f5146c, (ViewGroup) null));
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public int m9950a(float f, float f2) {
            for (int i = 0; i < this.f5145b.size(); i++) {
                if (this.f5145b.get(i).m9949a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: tencent.a0.b$b */
    /* loaded from: classes.dex */
    public static class C0813b {

        /* renamed from: a */
        public float f5148a;

        /* renamed from: b */
        public float f5149b;

        /* renamed from: c */
        public float f5150c;

        /* renamed from: d */
        public float f5151d;

        /* renamed from: e */
        public int f5152e;

        /* renamed from: f */
        public ConstraintSet f5153f;

        public C0813b(Context context, XmlPullParser xmlPullParser) {
            this.f5148a = Float.NaN;
            this.f5149b = Float.NaN;
            this.f5150c = Float.NaN;
            this.f5151d = Float.NaN;
            this.f5152e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5280z);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f5152e = obtainStyledAttributes.getResourceId(index, this.f5152e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f5152e);
                    context.getResources().getResourceName(this.f5152e);
                    if ("layout".equals(resourceTypeName)) {
                        ConstraintSet cVar = new ConstraintSet();
                        this.f5153f = cVar;
                        cVar.m9945d((ConstraintLayout) LayoutInflater.from(context).inflate(this.f5152e, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f5151d = obtainStyledAttributes.getDimension(index, this.f5151d);
                } else if (index == 2) {
                    this.f5149b = obtainStyledAttributes.getDimension(index, this.f5149b);
                } else if (index == 3) {
                    this.f5150c = obtainStyledAttributes.getDimension(index, this.f5150c);
                } else if (index == 4) {
                    this.f5148a = obtainStyledAttributes.getDimension(index, this.f5148a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m9949a(float f, float f2) {
            if (!Float.isNaN(this.f5148a) && f < this.f5148a) {
                return false;
            }
            if (!Float.isNaN(this.f5149b) && f2 < this.f5149b) {
                return false;
            }
            if (Float.isNaN(this.f5150c) || f <= this.f5150c) {
                return Float.isNaN(this.f5151d) || f2 <= this.f5151d;
            }
            return false;
        }
    }

    public ConstraintLayoutStates(Context context, ConstraintLayout constraintLayout, int i) {
        boolean z;
        this.f5139a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            C0812a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                z = true;
                                break;
                            }
                            z = true;
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                z = true;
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
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                z = false;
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
                            C0812a aVar2 = new C0812a(context, xml);
                            this.f5142d.put(aVar2.f5144a, aVar2);
                            aVar = aVar2;
                        } else if (z) {
                            C0813b bVar = new C0813b(context, xml);
                            if (aVar != null) {
                                aVar.f5145b.add(bVar);
                            }
                        } else if (!z) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            m9951a(context, xml);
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

    /* renamed from: a */
    public final void m9951a(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet cVar = new ConstraintSet();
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
                cVar.m9940i(context, xmlPullParser);
                this.f5143e.put(identifier, cVar);
                return;
            }
        }
    }
}
