package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: androidx.constraintlayout.widget.e */
/* loaded from: classes.dex */
public class StateSet {

    /* renamed from: a */
    public static final String f3978a = "ConstraintLayoutStates";

    /* renamed from: f */
    private static final boolean f3979f = false;

    /* renamed from: c */
    ConstraintSet f3981c;

    /* renamed from: b */
    int f3980b = -1;

    /* renamed from: d */
    int f3982d = -1;

    /* renamed from: e */
    int f3983e = -1;

    /* renamed from: g */
    private SparseArray<C0427a> f3984g = new SparseArray<>();

    /* renamed from: h */
    private SparseArray<ConstraintSet> f3985h = new SparseArray<>();

    /* renamed from: i */
    private ConstraintsChangedListener f3986i = null;

    public StateSet(Context context, XmlPullParser xmlPullParser) {
        m40447a(context, xmlPullParser);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090 A[Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb, TryCatch #2 {IOException -> 0x00c6, XmlPullParserException -> 0x00cb, blocks: (B:9:0x0029, B:13:0x0032, B:15:0x0037, B:18:0x0044, B:27:0x0062, B:30:0x006c, B:33:0x0075, B:36:0x007f, B:40:0x008a, B:42:0x0090, B:44:0x0097, B:45:0x009b, B:46:0x00a8, B:47:0x00bd, B:48:0x00c0), top: B:54:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b A[Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb, TryCatch #2 {IOException -> 0x00c6, XmlPullParserException -> 0x00cb, blocks: (B:9:0x0029, B:13:0x0032, B:15:0x0037, B:18:0x0044, B:27:0x0062, B:30:0x006c, B:33:0x0075, B:36:0x007f, B:40:0x008a, B:42:0x0090, B:44:0x0097, B:45:0x009b, B:46:0x00a8, B:47:0x00bd, B:48:0x00c0), top: B:54:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m40447a(android.content.Context r8, org.xmlpull.v1.XmlPullParser r9) {
        /*
            r7 = this;
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r9)
            int[] r1 = androidx.constraintlayout.widget.C0416R.styleable.StateSet
            android.content.res.TypedArray r0 = r8.obtainStyledAttributes(r0, r1)
            int r1 = r0.getIndexCount()
            r2 = 0
            r3 = 0
        L_0x0010:
            if (r3 >= r1) goto L_0x0025
            int r4 = r0.getIndex(r3)
            int r5 = androidx.constraintlayout.widget.C0416R.styleable.StateSet_defaultState
            if (r4 != r5) goto L_0x0022
            int r5 = r7.f3980b
            int r4 = r0.getResourceId(r4, r5)
            r7.f3980b = r4
        L_0x0022:
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0025:
            r0.recycle()
            r0 = 0
            int r1 = r9.getEventType()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
        L_0x002d:
            r3 = 1
            if (r1 == r3) goto L_0x00cf
            if (r1 == 0) goto L_0x00bd
            switch(r1) {
                case 2: goto L_0x0044;
                case 3: goto L_0x0037;
                default: goto L_0x0035;
            }     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
        L_0x0035:
            goto L_0x00c0
        L_0x0037:
            java.lang.String r1 = "StateSet"
            java.lang.String r3 = r9.getName()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            boolean r1 = r1.equals(r3)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            if (r1 == 0) goto L_0x00c0
            return
        L_0x0044:
            java.lang.String r1 = r9.getName()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r4 = -1
            int r5 = r1.hashCode()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r6 = 80204913(0x4c7d471, float:4.697977E-36)
            if (r5 == r6) goto L_0x007f
            r6 = 1301459538(0x4d92b252, float:3.07644992E8)
            if (r5 == r6) goto L_0x0075
            r6 = 1382829617(0x526c4e31, float:2.53731029E11)
            if (r5 == r6) goto L_0x006c
            r3 = 1901439077(0x7155a865, float:1.0579821E30)
            if (r5 == r3) goto L_0x0062
            goto L_0x0089
        L_0x0062:
            java.lang.String r3 = "Variant"
            boolean r3 = r1.equals(r3)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            if (r3 == 0) goto L_0x0089
            r3 = 3
            goto L_0x008a
        L_0x006c:
            java.lang.String r5 = "StateSet"
            boolean r5 = r1.equals(r5)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            if (r5 == 0) goto L_0x0089
            goto L_0x008a
        L_0x0075:
            java.lang.String r3 = "LayoutDescription"
            boolean r3 = r1.equals(r3)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            if (r3 == 0) goto L_0x0089
            r3 = 0
            goto L_0x008a
        L_0x007f:
            java.lang.String r3 = "State"
            boolean r3 = r1.equals(r3)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            if (r3 == 0) goto L_0x0089
            r3 = 2
            goto L_0x008a
        L_0x0089:
            r3 = -1
        L_0x008a:
            switch(r3) {
                case 0: goto L_0x00c0;
                case 1: goto L_0x00c0;
                case 2: goto L_0x009b;
                case 3: goto L_0x0090;
                default: goto L_0x008d;
            }     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
        L_0x008d:
            java.lang.String r3 = "ConstraintLayoutStates"
            goto L_0x00a8
        L_0x0090:
            androidx.constraintlayout.widget.e$b r1 = new androidx.constraintlayout.widget.e$b     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r1.<init>(r8, r9)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            if (r0 == 0) goto L_0x00c0
            r0.m40443a(r1)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            goto L_0x00c0
        L_0x009b:
            androidx.constraintlayout.widget.e$a r0 = new androidx.constraintlayout.widget.e$a     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r0.<init>(r8, r9)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            android.util.SparseArray<androidx.constraintlayout.widget.e$a> r1 = r7.f3984g     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            int r3 = r0.f3987a     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r1.put(r3, r0)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            goto L_0x00c0
        L_0x00a8:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r4.<init>()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            java.lang.String r5 = "unknown tag "
            r4.append(r5)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            r4.append(r1)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            java.lang.String r1 = r4.toString()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            android.util.Log.v(r3, r1)     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            goto L_0x00c0
        L_0x00bd:
            r9.getName()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
        L_0x00c0:
            int r1 = r9.next()     // Catch: IOException -> 0x00c6, XmlPullParserException -> 0x00cb
            goto L_0x002d
        L_0x00c6:
            r8 = move-exception
            r8.printStackTrace()
            goto L_0x00cf
        L_0x00cb:
            r8 = move-exception
            r8.printStackTrace()
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.StateSet.m40447a(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: a */
    public boolean m40450a(int i, float f, float f2) {
        int i2 = this.f3982d;
        if (i2 != i) {
            return true;
        }
        C0427a valueAt = i == -1 ? this.f3984g.valueAt(0) : this.f3984g.get(i2);
        return (this.f3983e == -1 || !valueAt.f3988b.get(this.f3983e).m40442a(f, f2)) && this.f3983e != valueAt.m40444a(f, f2);
    }

    /* renamed from: a */
    public void m40446a(ConstraintsChangedListener dVar) {
        this.f3986i = dVar;
    }

    /* renamed from: a */
    public int m40448a(int i, int i2, int i3) {
        return m40445b(-1, i, i2, i3);
    }

    /* renamed from: a */
    public int m40449a(int i, int i2, float f, float f2) {
        C0427a aVar = this.f3984g.get(i2);
        if (aVar == null) {
            return i2;
        }
        if (f != -1.0f && f2 != -1.0f) {
            C0428b bVar = null;
            Iterator<C0428b> it = aVar.f3988b.iterator();
            while (it.hasNext()) {
                C0428b next = it.next();
                if (next.m40442a(f, f2)) {
                    if (i == next.f3996f) {
                        return i;
                    }
                    bVar = next;
                }
            }
            if (bVar != null) {
                return bVar.f3996f;
            }
            return aVar.f3989c;
        } else if (aVar.f3989c == i) {
            return i;
        } else {
            Iterator<C0428b> it2 = aVar.f3988b.iterator();
            while (it2.hasNext()) {
                if (i == it2.next().f3996f) {
                    return i;
                }
            }
            return aVar.f3989c;
        }
    }

    /* renamed from: b */
    public int m40445b(int i, int i2, float f, float f2) {
        C0427a aVar;
        int a;
        if (i == i2) {
            if (i2 == -1) {
                aVar = this.f3984g.valueAt(0);
            } else {
                aVar = this.f3984g.get(this.f3982d);
            }
            if (aVar == null) {
                return -1;
            }
            return ((this.f3983e == -1 || !aVar.f3988b.get(i).m40442a(f, f2)) && i != (a = aVar.m40444a(f, f2))) ? a == -1 ? aVar.f3989c : aVar.f3988b.get(a).f3996f : i;
        }
        C0427a aVar2 = this.f3984g.get(i2);
        if (aVar2 == null) {
            return -1;
        }
        int a2 = aVar2.m40444a(f, f2);
        return a2 == -1 ? aVar2.f3989c : aVar2.f3988b.get(a2).f3996f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateSet.java */
    /* renamed from: androidx.constraintlayout.widget.e$a */
    /* loaded from: classes.dex */
    public static class C0427a {

        /* renamed from: a */
        int f3987a;

        /* renamed from: b */
        ArrayList<C0428b> f3988b = new ArrayList<>();

        /* renamed from: c */
        int f3989c;

        /* renamed from: d */
        boolean f3990d;

        public C0427a(Context context, XmlPullParser xmlPullParser) {
            this.f3989c = -1;
            this.f3990d = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.State);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.State_android_id) {
                    this.f3987a = obtainStyledAttributes.getResourceId(index, this.f3987a);
                } else if (index == C0416R.styleable.State_constraints) {
                    this.f3989c = obtainStyledAttributes.getResourceId(index, this.f3989c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3989c);
                    context.getResources().getResourceName(this.f3989c);
                    if (TtmlNode.f19469j.equals(resourceTypeName)) {
                        this.f3990d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        void m40443a(C0428b bVar) {
            this.f3988b.add(bVar);
        }

        /* renamed from: a */
        public int m40444a(float f, float f2) {
            for (int i = 0; i < this.f3988b.size(); i++) {
                if (this.f3988b.get(i).m40442a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateSet.java */
    /* renamed from: androidx.constraintlayout.widget.e$b */
    /* loaded from: classes.dex */
    public static class C0428b {

        /* renamed from: a */
        int f3991a;

        /* renamed from: b */
        float f3992b;

        /* renamed from: c */
        float f3993c;

        /* renamed from: d */
        float f3994d;

        /* renamed from: e */
        float f3995e;

        /* renamed from: f */
        int f3996f;

        /* renamed from: g */
        boolean f3997g;

        public C0428b(Context context, XmlPullParser xmlPullParser) {
            this.f3992b = Float.NaN;
            this.f3993c = Float.NaN;
            this.f3994d = Float.NaN;
            this.f3995e = Float.NaN;
            this.f3996f = -1;
            this.f3997g = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416R.styleable.Variant);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.Variant_constraints) {
                    this.f3996f = obtainStyledAttributes.getResourceId(index, this.f3996f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3996f);
                    context.getResources().getResourceName(this.f3996f);
                    if (TtmlNode.f19469j.equals(resourceTypeName)) {
                        this.f3997g = true;
                    }
                } else if (index == C0416R.styleable.Variant_region_heightLessThan) {
                    this.f3995e = obtainStyledAttributes.getDimension(index, this.f3995e);
                } else if (index == C0416R.styleable.Variant_region_heightMoreThan) {
                    this.f3993c = obtainStyledAttributes.getDimension(index, this.f3993c);
                } else if (index == C0416R.styleable.Variant_region_widthLessThan) {
                    this.f3994d = obtainStyledAttributes.getDimension(index, this.f3994d);
                } else if (index == C0416R.styleable.Variant_region_widthMoreThan) {
                    this.f3992b = obtainStyledAttributes.getDimension(index, this.f3992b);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        boolean m40442a(float f, float f2) {
            if (!Float.isNaN(this.f3992b) && f < this.f3992b) {
                return false;
            }
            if (!Float.isNaN(this.f3993c) && f2 < this.f3993c) {
                return false;
            }
            if (Float.isNaN(this.f3994d) || f <= this.f3994d) {
                return Float.isNaN(this.f3995e) || f2 <= this.f3995e;
            }
            return false;
        }
    }
}
