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

/* loaded from: classes.dex */
public class StateSet {

    /* renamed from: a */
    public int f2895a = -1;

    /* renamed from: b */
    public int f2896b = -1;

    /* renamed from: c */
    public int f2897c = -1;

    /* renamed from: d */
    public SparseArray<State> f2898d = new SparseArray<>();

    /* renamed from: e */
    public SparseArray<ConstraintSet> f2899e = new SparseArray<>();

    /* renamed from: f */
    public ConstraintsChangedListener f2900f = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class State {

        /* renamed from: a */
        public int f2901a;

        /* renamed from: b */
        public ArrayList<Variant> f2902b = new ArrayList<>();

        /* renamed from: c */
        public int f2903c;

        /* renamed from: d */
        public boolean f2904d;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.f2903c = -1;
            this.f2904d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.State_android_id) {
                    this.f2901a = obtainStyledAttributes.getResourceId(index, this.f2901a);
                } else if (index == C0220R.styleable.State_constraints) {
                    this.f2903c = obtainStyledAttributes.getResourceId(index, this.f2903c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2903c);
                    context.getResources().getResourceName(this.f2903c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2904d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m40443a(Variant variant) {
            this.f2902b.add(variant);
        }

        /* renamed from: a */
        public int m40444a(float f, float f2) {
            for (int i = 0; i < this.f2902b.size(); i++) {
                if (this.f2902b.get(i).m40442a(f, f2)) {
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
        public float f2905a;

        /* renamed from: b */
        public float f2906b;

        /* renamed from: c */
        public float f2907c;

        /* renamed from: d */
        public float f2908d;

        /* renamed from: e */
        public int f2909e;

        /* renamed from: f */
        public boolean f2910f;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.f2905a = Float.NaN;
            this.f2906b = Float.NaN;
            this.f2907c = Float.NaN;
            this.f2908d = Float.NaN;
            this.f2909e = -1;
            this.f2910f = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.Variant_constraints) {
                    this.f2909e = obtainStyledAttributes.getResourceId(index, this.f2909e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f2909e);
                    context.getResources().getResourceName(this.f2909e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f2910f = true;
                    }
                } else if (index == C0220R.styleable.Variant_region_heightLessThan) {
                    this.f2908d = obtainStyledAttributes.getDimension(index, this.f2908d);
                } else if (index == C0220R.styleable.Variant_region_heightMoreThan) {
                    this.f2906b = obtainStyledAttributes.getDimension(index, this.f2906b);
                } else if (index == C0220R.styleable.Variant_region_widthLessThan) {
                    this.f2907c = obtainStyledAttributes.getDimension(index, this.f2907c);
                } else if (index == C0220R.styleable.Variant_region_widthMoreThan) {
                    this.f2905a = obtainStyledAttributes.getDimension(index, this.f2905a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m40442a(float f, float f2) {
            if (!Float.isNaN(this.f2905a) && f < this.f2905a) {
                return false;
            }
            if (!Float.isNaN(this.f2906b) && f2 < this.f2906b) {
                return false;
            }
            if (Float.isNaN(this.f2907c) || f <= this.f2907c) {
                return Float.isNaN(this.f2908d) || f2 <= this.f2908d;
            }
            return false;
        }
    }

    public StateSet(Context context, XmlPullParser xmlPullParser) {
        m40446a(context, xmlPullParser);
    }

    /* renamed from: a */
    public final void m40446a(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.StateSet);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0220R.styleable.StateSet_defaultState) {
                this.f2895a = obtainStyledAttributes.getResourceId(index, this.f2895a);
            }
        }
        State state = null;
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
                    if (!(c == 0 || c == 1)) {
                        if (c == 2) {
                            state = new State(context, xmlPullParser);
                            this.f2898d.put(state.f2901a, state);
                        } else if (c != 3) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            Variant variant = new Variant(context, xmlPullParser);
                            if (state != null) {
                                state.m40443a(variant);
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

    /* renamed from: b */
    public int m40445b(int i, int i2, float f, float f2) {
        State state;
        int a;
        if (i == i2) {
            if (i2 == -1) {
                state = this.f2898d.valueAt(0);
            } else {
                state = this.f2898d.get(this.f2896b);
            }
            if (state == null) {
                return -1;
            }
            return ((this.f2897c == -1 || !state.f2902b.get(i).m40442a(f, f2)) && i != (a = state.m40444a(f, f2))) ? a == -1 ? state.f2903c : state.f2902b.get(a).f2909e : i;
        }
        State state2 = this.f2898d.get(i2);
        if (state2 == null) {
            return -1;
        }
        int a2 = state2.m40444a(f, f2);
        return a2 == -1 ? state2.f2903c : state2.f2902b.get(a2).f2909e;
    }

    /* renamed from: a */
    public int m40447a(int i, int i2, int i3) {
        return m40445b(-1, i, i2, i3);
    }

    /* renamed from: a */
    public int m40448a(int i, int i2, float f, float f2) {
        State state = this.f2898d.get(i2);
        if (state == null) {
            return i2;
        }
        if (f != -1.0f && f2 != -1.0f) {
            Variant variant = null;
            Iterator<Variant> it = state.f2902b.iterator();
            while (it.hasNext()) {
                Variant next = it.next();
                if (next.m40442a(f, f2)) {
                    if (i == next.f2909e) {
                        return i;
                    }
                    variant = next;
                }
            }
            if (variant != null) {
                return variant.f2909e;
            }
            return state.f2903c;
        } else if (state.f2903c == i) {
            return i;
        } else {
            Iterator<Variant> it2 = state.f2902b.iterator();
            while (it2.hasNext()) {
                if (i == it2.next().f2909e) {
                    return i;
                }
            }
            return state.f2903c;
        }
    }
}
