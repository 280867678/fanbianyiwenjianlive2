package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class ConstraintLayoutStates {

    /* renamed from: a */
    public final ConstraintLayout f2757a;

    /* renamed from: b */
    public ConstraintSet f2758b;

    /* renamed from: c */
    public int f2759c = -1;

    /* renamed from: d */
    public int f2760d = -1;

    /* renamed from: e */
    public SparseArray<State> f2761e = new SparseArray<>();

    /* renamed from: f */
    public SparseArray<ConstraintSet> f2762f = new SparseArray<>();

    /* renamed from: g */
    public ConstraintsChangedListener f2763g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class State {

        /* renamed from: a */
        public int f2764a;

        /* renamed from: b */
        public ArrayList<Variant> f2765b = new ArrayList<>();

        /* renamed from: c */
        public int f2766c;

        /* renamed from: d */
        public ConstraintSet f2767d;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.f2766c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.State_android_id) {
                    this.f2764a = obtainStyledAttributes.getResourceId(index, this.f2764a);
                } else if (index == C0220R.styleable.State_constraints) {
                    this.f2766c = obtainStyledAttributes.getResourceId(index, this.f2766c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2766c);
                    context.getResources().getResourceName(this.f2766c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2767d = new ConstraintSet();
                        this.f2767d.m40495a(context, this.f2766c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m40502a(Variant variant) {
            this.f2765b.add(variant);
        }

        /* renamed from: a */
        public int m40503a(float f, float f2) {
            for (int i = 0; i < this.f2765b.size(); i++) {
                if (this.f2765b.get(i).m40501a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Variant {

        /* renamed from: a */
        public float f2768a;

        /* renamed from: b */
        public float f2769b;

        /* renamed from: c */
        public float f2770c;

        /* renamed from: d */
        public float f2771d;

        /* renamed from: e */
        public int f2772e;

        /* renamed from: f */
        public ConstraintSet f2773f;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.f2768a = Float.NaN;
            this.f2769b = Float.NaN;
            this.f2770c = Float.NaN;
            this.f2771d = Float.NaN;
            this.f2772e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.Variant_constraints) {
                    this.f2772e = obtainStyledAttributes.getResourceId(index, this.f2772e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2772e);
                    context.getResources().getResourceName(this.f2772e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2773f = new ConstraintSet();
                        this.f2773f.m40495a(context, this.f2772e);
                    }
                } else if (index == C0220R.styleable.Variant_region_heightLessThan) {
                    this.f2771d = obtainStyledAttributes.getDimension(index, this.f2771d);
                } else if (index == C0220R.styleable.Variant_region_heightMoreThan) {
                    this.f2769b = obtainStyledAttributes.getDimension(index, this.f2769b);
                } else if (index == C0220R.styleable.Variant_region_widthLessThan) {
                    this.f2770c = obtainStyledAttributes.getDimension(index, this.f2770c);
                } else if (index == C0220R.styleable.Variant_region_widthMoreThan) {
                    this.f2768a = obtainStyledAttributes.getDimension(index, this.f2768a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m40501a(float f, float f2) {
            if (!Float.isNaN(this.f2768a) && f < this.f2768a) {
                return false;
            }
            if (!Float.isNaN(this.f2769b) && f2 < this.f2769b) {
                return false;
            }
            if (Float.isNaN(this.f2770c) || f <= this.f2770c) {
                return Float.isNaN(this.f2771d) || f2 <= this.f2771d;
            }
            return false;
        }
    }

    public ConstraintLayoutStates(Context context, ConstraintLayout constraintLayout, int i) {
        this.f2757a = constraintLayout;
        m40506a(context, i);
    }

    /* renamed from: a */
    public void m40507a(int i, float f, float f2) {
        ConstraintSet constraintSet;
        int i2;
        State state;
        int a;
        ConstraintSet constraintSet2;
        int i3;
        int i4 = this.f2759c;
        if (i4 == i) {
            if (i == -1) {
                state = this.f2761e.valueAt(0);
            } else {
                state = this.f2761e.get(i4);
            }
            int i5 = this.f2760d;
            if ((i5 == -1 || !state.f2765b.get(i5).m40501a(f, f2)) && this.f2760d != (a = state.m40503a(f, f2))) {
                if (a == -1) {
                    constraintSet2 = this.f2758b;
                } else {
                    constraintSet2 = state.f2765b.get(a).f2773f;
                }
                if (a == -1) {
                    i3 = state.f2766c;
                } else {
                    i3 = state.f2765b.get(a).f2772e;
                }
                if (constraintSet2 != null) {
                    this.f2760d = a;
                    ConstraintsChangedListener constraintsChangedListener = this.f2763g;
                    if (constraintsChangedListener != null) {
                        constraintsChangedListener.m40453b(-1, i3);
                    }
                    constraintSet2.m40479b(this.f2757a);
                    ConstraintsChangedListener constraintsChangedListener2 = this.f2763g;
                    if (constraintsChangedListener2 != null) {
                        constraintsChangedListener2.m40454a(-1, i3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f2759c = i;
        State state2 = this.f2761e.get(this.f2759c);
        int a2 = state2.m40503a(f, f2);
        if (a2 == -1) {
            constraintSet = state2.f2767d;
        } else {
            constraintSet = state2.f2765b.get(a2).f2773f;
        }
        if (a2 == -1) {
            i2 = state2.f2766c;
        } else {
            i2 = state2.f2765b.get(a2).f2772e;
        }
        if (constraintSet == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =" + f + ", " + f2);
            return;
        }
        this.f2760d = a2;
        ConstraintsChangedListener constraintsChangedListener3 = this.f2763g;
        if (constraintsChangedListener3 != null) {
            constraintsChangedListener3.m40453b(i, i2);
        }
        constraintSet.m40479b(this.f2757a);
        ConstraintsChangedListener constraintsChangedListener4 = this.f2763g;
        if (constraintsChangedListener4 != null) {
            constraintsChangedListener4.m40454a(i, i2);
        }
    }

    /* renamed from: a */
    public void m40504a(ConstraintsChangedListener constraintsChangedListener) {
        this.f2763g = constraintsChangedListener;
    }

    /* renamed from: a */
    public final void m40506a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        State state = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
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
                    if (!(c == 0 || c == 1)) {
                        if (c == 2) {
                            state = new State(context, xml);
                            this.f2761e.put(state.f2764a, state);
                        } else if (c == 3) {
                            Variant variant = new Variant(context, xml);
                            if (state != null) {
                                state.m40502a(variant);
                            }
                        } else if (c != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            m40505a(context, xml);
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
    public final void m40505a(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet constraintSet = new ConstraintSet();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (VUserManagerService.ATTR_ID.equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), VUserManagerService.ATTR_ID, context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue == null || attributeValue.length() <= 1) {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    } else {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    }
                }
                constraintSet.m40492a(context, xmlPullParser);
                this.f2762f.put(identifier, constraintSet);
                return;
            }
        }
    }
}
