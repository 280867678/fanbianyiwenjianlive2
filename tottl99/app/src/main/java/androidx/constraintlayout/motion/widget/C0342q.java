package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0397c;
import androidx.constraintlayout.widget.C0404e;
import androidx.constraintlayout.widget.C0405f;
import androidx.constraintlayout.widget.C0406g;
import com.p381uc.crashsdk.export.LogType;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p021e.p022a.p023a.C0927c;

/* renamed from: androidx.constraintlayout.motion.widget.q */
/* loaded from: classes.dex */
public class C0342q {

    /* renamed from: a */
    private final MotionLayout f1725a;

    /* renamed from: n */
    private MotionEvent f1738n;

    /* renamed from: q */
    private MotionLayout.AbstractC0300f f1741q;

    /* renamed from: r */
    private boolean f1742r;

    /* renamed from: s */
    float f1743s;

    /* renamed from: t */
    float f1744t;

    /* renamed from: b */
    C0406g f1726b = null;

    /* renamed from: c */
    C0344b f1727c = null;

    /* renamed from: d */
    private boolean f1728d = false;

    /* renamed from: e */
    private ArrayList<C0344b> f1729e = new ArrayList<>();

    /* renamed from: f */
    private C0344b f1730f = null;

    /* renamed from: g */
    private ArrayList<C0344b> f1731g = new ArrayList<>();

    /* renamed from: h */
    private SparseArray<C0397c> f1732h = new SparseArray<>();

    /* renamed from: i */
    private HashMap<String, Integer> f1733i = new HashMap<>();

    /* renamed from: j */
    private SparseIntArray f1734j = new SparseIntArray();

    /* renamed from: k */
    private boolean f1735k = false;

    /* renamed from: l */
    private int f1736l = 400;

    /* renamed from: m */
    private int f1737m = 0;

    /* renamed from: o */
    private boolean f1739o = false;

    /* renamed from: p */
    private boolean f1740p = false;

    /* renamed from: androidx.constraintlayout.motion.widget.q$a */
    /* loaded from: classes.dex */
    public class animationInterpolatorC0343a implements Interpolator {

        /* renamed from: a */
        final /* synthetic */ C0927c f1745a;

        animationInterpolatorC0343a(C0927c c0927c) {
            C0342q.this = r1;
            this.f1745a = c0927c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.f1745a.mo5428a(f);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.q$b */
    /* loaded from: classes.dex */
    public static class C0344b {

        /* renamed from: a */
        private int f1747a;

        /* renamed from: b */
        private boolean f1748b;

        /* renamed from: c */
        private int f1749c;

        /* renamed from: d */
        private int f1750d;

        /* renamed from: e */
        private int f1751e;

        /* renamed from: f */
        private String f1752f;

        /* renamed from: g */
        private int f1753g;

        /* renamed from: h */
        private int f1754h;

        /* renamed from: i */
        private float f1755i;

        /* renamed from: j */
        private final C0342q f1756j;

        /* renamed from: k */
        private ArrayList<C0330h> f1757k;

        /* renamed from: l */
        private C0378t f1758l;

        /* renamed from: m */
        private ArrayList<View$OnClickListenerC0345a> f1759m;

        /* renamed from: n */
        private int f1760n;

        /* renamed from: o */
        private boolean f1761o;

        /* renamed from: p */
        private int f1762p;

        /* renamed from: q */
        private int f1763q;

        /* renamed from: r */
        private int f1764r;

        /* renamed from: androidx.constraintlayout.motion.widget.q$b$a */
        /* loaded from: classes.dex */
        public static class View$OnClickListenerC0345a implements View.OnClickListener {

            /* renamed from: a */
            private final C0344b f1765a;

            /* renamed from: b */
            int f1766b;

            /* renamed from: c */
            int f1767c;

            public View$OnClickListenerC0345a(Context context, C0344b c0344b, XmlPullParser xmlPullParser) {
                this.f1766b = -1;
                this.f1767c = 17;
                this.f1765a = c0344b;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0405f.f2332W6);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == C0405f.f2350Y6) {
                        this.f1766b = obtainStyledAttributes.getResourceId(index, this.f1766b);
                    } else if (index == C0405f.f2341X6) {
                        this.f1767c = obtainStyledAttributes.getInt(index, this.f1767c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            /* renamed from: a */
            public void mo2278a(MotionLayout motionLayout, int i, C0344b c0344b) {
                int i2 = this.f1766b;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f1766b);
                    return;
                }
                int i3 = c0344b.f1750d;
                int i4 = c0344b.f1749c;
                if (i3 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                int i5 = this.f1767c;
                boolean z = false;
                boolean z2 = ((i5 & 1) != 0 && i == i3) | ((i5 & 1) != 0 && i == i3) | ((i5 & LogType.UNEXP) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
                if ((i5 & 4096) != 0 && i == i4) {
                    z = true;
                }
                if (!z2 && !z) {
                    return;
                }
                motionLayout2.setOnClickListener(this);
            }

            /* renamed from: b */
            boolean mo2279b(C0344b c0344b, MotionLayout motionLayout) {
                C0344b c0344b2 = this.f1765a;
                if (c0344b2 == c0344b) {
                    return true;
                }
                int i = c0344b2.f1749c;
                int i2 = this.f1765a.f1750d;
                int i3 = motionLayout.f1412C;
                return i2 == -1 ? i3 != i : i3 == i2 || i3 == i;
            }

            /* renamed from: c */
            public void mo2280c(MotionLayout motionLayout) {
                int i = this.f1766b;
                if (i == -1) {
                    return;
                }
                View findViewById = motionLayout.findViewById(i);
                if (findViewById != null) {
                    findViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f1766b);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                float f;
                MotionLayout motionLayout = this.f1765a.f1756j.f1725a;
                if (!motionLayout.mo2100k0()) {
                    return;
                }
                if (this.f1765a.f1750d == -1) {
                    int currentState = motionLayout.getCurrentState();
                    if (currentState == -1) {
                        motionLayout.mo2134w0(this.f1765a.f1749c);
                        return;
                    }
                    C0344b c0344b = new C0344b(this.f1765a.f1756j, this.f1765a);
                    c0344b.f1750d = currentState;
                    c0344b.f1749c = this.f1765a.f1749c;
                    motionLayout.setTransition(c0344b);
                    motionLayout.mo2132u0();
                    return;
                }
                C0344b c0344b2 = this.f1765a.f1756j.f1727c;
                int i = this.f1767c;
                boolean z = false;
                boolean z2 = ((i & 1) == 0 && (i & LogType.UNEXP) == 0) ? false : true;
                boolean z3 = ((i & 16) == 0 && (i & 4096) == 0) ? false : true;
                if (z2 && z3) {
                    C0344b c0344b3 = this.f1765a.f1756j.f1727c;
                    C0344b c0344b4 = this.f1765a;
                    if (c0344b3 != c0344b4) {
                        motionLayout.setTransition(c0344b4);
                    }
                    if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                        z = z2;
                        z3 = false;
                    }
                } else {
                    z = z2;
                }
                if (!mo2279b(c0344b2, motionLayout)) {
                    return;
                }
                if (z && (this.f1767c & 1) != 0) {
                    motionLayout.setTransition(this.f1765a);
                    motionLayout.mo2132u0();
                } else if (z3 && (this.f1767c & 16) != 0) {
                    motionLayout.setTransition(this.f1765a);
                    motionLayout.mo2133v0();
                } else {
                    if (z && (this.f1767c & LogType.UNEXP) != 0) {
                        motionLayout.setTransition(this.f1765a);
                        f = 1.0f;
                    } else if (!z3 || (this.f1767c & 4096) == 0) {
                        return;
                    } else {
                        motionLayout.setTransition(this.f1765a);
                        f = 0.0f;
                    }
                    motionLayout.setProgress(f);
                }
            }
        }

        C0344b(C0342q c0342q, Context context, XmlPullParser xmlPullParser) {
            this.f1747a = -1;
            this.f1748b = false;
            this.f1749c = -1;
            this.f1750d = -1;
            this.f1751e = 0;
            this.f1752f = null;
            this.f1753g = -1;
            this.f1754h = 400;
            this.f1755i = 0.0f;
            this.f1757k = new ArrayList<>();
            this.f1758l = null;
            this.f1759m = new ArrayList<>();
            this.f1760n = 0;
            this.f1761o = false;
            this.f1762p = -1;
            this.f1763q = 0;
            this.f1764r = 0;
            this.f1754h = c0342q.f1736l;
            this.f1763q = c0342q.f1737m;
            this.f1756j = c0342q;
            m2022w(c0342q, context, Xml.asAttributeSet(xmlPullParser));
        }

        C0344b(C0342q c0342q, C0344b c0344b) {
            this.f1747a = -1;
            this.f1748b = false;
            this.f1749c = -1;
            this.f1750d = -1;
            this.f1751e = 0;
            this.f1752f = null;
            this.f1753g = -1;
            this.f1754h = 400;
            this.f1755i = 0.0f;
            this.f1757k = new ArrayList<>();
            this.f1758l = null;
            this.f1759m = new ArrayList<>();
            this.f1760n = 0;
            this.f1761o = false;
            this.f1762p = -1;
            this.f1763q = 0;
            this.f1764r = 0;
            this.f1756j = c0342q;
            if (c0344b != null) {
                this.f1762p = c0344b.f1762p;
                this.f1751e = c0344b.f1751e;
                this.f1752f = c0344b.f1752f;
                this.f1753g = c0344b.f1753g;
                this.f1754h = c0344b.f1754h;
                this.f1757k = c0344b.f1757k;
                this.f1755i = c0344b.f1755i;
                this.f1763q = c0344b.f1763q;
            }
        }

        /* renamed from: v */
        private void m2021v(C0342q c0342q, Context context, TypedArray typedArray) {
            C0397c c0397c;
            SparseArray sparseArray;
            int i;
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                if (index == C0405f.f2324V7) {
                    this.f1749c = typedArray.getResourceId(index, this.f1749c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f1749c))) {
                        c0397c = new C0397c();
                        c0397c.mo2472w(context, this.f1749c);
                        sparseArray = c0342q.f1732h;
                        i = this.f1749c;
                        sparseArray.append(i, c0397c);
                    }
                } else {
                    if (index == C0405f.f2333W7) {
                        this.f1750d = typedArray.getResourceId(index, this.f1750d);
                        if ("layout".equals(context.getResources().getResourceTypeName(this.f1750d))) {
                            c0397c = new C0397c();
                            c0397c.mo2472w(context, this.f1750d);
                            sparseArray = c0342q.f1732h;
                            i = this.f1750d;
                            sparseArray.append(i, c0397c);
                        }
                    } else if (index == C0405f.f2360Z7) {
                        int i3 = typedArray.peekValue(index).type;
                        if (i3 == 1) {
                            int resourceId = typedArray.getResourceId(index, -1);
                            this.f1753g = resourceId;
                            if (resourceId == -1) {
                            }
                            this.f1751e = -2;
                        } else if (i3 == 3) {
                            String string = typedArray.getString(index);
                            this.f1752f = string;
                            if (string.indexOf("/") > 0) {
                                this.f1753g = typedArray.getResourceId(index, -1);
                                this.f1751e = -2;
                            } else {
                                this.f1751e = -1;
                            }
                        } else {
                            this.f1751e = typedArray.getInteger(index, this.f1751e);
                        }
                    } else if (index == C0405f.f2342X7) {
                        this.f1754h = typedArray.getInt(index, this.f1754h);
                    } else if (index == C0405f.f2380b8) {
                        this.f1755i = typedArray.getFloat(index, this.f1755i);
                    } else if (index == C0405f.f2315U7) {
                        this.f1760n = typedArray.getInteger(index, this.f1760n);
                    } else if (index == C0405f.f2306T7) {
                        this.f1747a = typedArray.getResourceId(index, this.f1747a);
                    } else if (index == C0405f.f2390c8) {
                        this.f1761o = typedArray.getBoolean(index, this.f1761o);
                    } else if (index == C0405f.f2370a8) {
                        this.f1762p = typedArray.getInteger(index, -1);
                    } else if (index == C0405f.f2351Y7) {
                        this.f1763q = typedArray.getInteger(index, 0);
                    } else if (index == C0405f.f2400d8) {
                        this.f1764r = typedArray.getInteger(index, 0);
                    }
                }
            }
            if (this.f1750d == -1) {
                this.f1748b = true;
            }
        }

        /* renamed from: w */
        private void m2022w(C0342q c0342q, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0405f.f2297S7);
            m2021v(c0342q, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: A */
        public int mo2267A() {
            return this.f1763q;
        }

        /* renamed from: B */
        public int mo2268B() {
            return this.f1750d;
        }

        /* renamed from: C */
        public C0378t mo2269C() {
            return this.f1758l;
        }

        /* renamed from: D */
        public boolean mo2270D() {
            return !this.f1761o;
        }

        /* renamed from: E */
        public boolean mo2271E(int i) {
            return (i & this.f1764r) != 0;
        }

        /* renamed from: F */
        public void mo2272F(int i) {
            this.f1754h = i;
        }

        /* renamed from: t */
        public void mo2273t(Context context, XmlPullParser xmlPullParser) {
            this.f1759m.add(new View$OnClickListenerC0345a(context, this, xmlPullParser));
        }

        /* renamed from: u */
        public String mo2274u(Context context) {
            String resourceEntryName = this.f1750d == -1 ? "null" : context.getResources().getResourceEntryName(this.f1750d);
            if (this.f1749c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f1749c);
        }

        /* renamed from: x */
        public int mo2275x() {
            return this.f1760n;
        }

        /* renamed from: y */
        public int mo2276y() {
            return this.f1754h;
        }

        /* renamed from: z */
        public int mo2277z() {
            return this.f1749c;
        }
    }

    public C0342q(Context context, MotionLayout motionLayout, int i) {
        this.f1725a = motionLayout;
        m1961C(context, i);
        SparseArray<C0397c> sparseArray = this.f1732h;
        int i2 = C0404e.f2126a;
        sparseArray.put(i2, new C0397c());
        this.f1733i.put("motion_base", Integer.valueOf(i2));
    }

    /* renamed from: A */
    private boolean m1959A(int i) {
        int i2 = this.f1734j.get(i);
        int size = this.f1734j.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            int i3 = size - 1;
            if (size < 0) {
                return true;
            }
            i2 = this.f1734j.get(i2);
            size = i3;
        }
        return false;
    }

    /* renamed from: B */
    private boolean m1960B() {
        return this.f1741q != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: C */
    private void m1961C(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        C0344b c0344b = null;
        try {
            int eventType = xml.getEventType();
            while (true) {
                char c = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                    continue;
                } else if (eventType != 2) {
                    continue;
                } else {
                    String name = xml.getName();
                    if (this.f1735k) {
                        PrintStream printStream = System.out;
                        printStream.println("parsing = " + name);
                    }
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                break;
                            }
                            c = 65535;
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                c = 4;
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
                            m1963E(context, xml);
                            continue;
                        case 1:
                            ArrayList<C0344b> arrayList = this.f1729e;
                            C0344b c0344b2 = new C0344b(this, context, xml);
                            arrayList.add(c0344b2);
                            if (this.f1727c == null && !c0344b2.f1748b) {
                                this.f1727c = c0344b2;
                                if (c0344b2.f1758l != null) {
                                    this.f1727c.f1758l.mo2314p(this.f1742r);
                                }
                            }
                            if (c0344b2.f1748b) {
                                if (c0344b2.f1749c == -1) {
                                    this.f1730f = c0344b2;
                                } else {
                                    this.f1731g.add(c0344b2);
                                }
                                this.f1729e.remove(c0344b2);
                            }
                            c0344b = c0344b2;
                            continue;
                        case 2:
                            if (c0344b == null) {
                                String resourceEntryName = context.getResources().getResourceEntryName(i);
                                int lineNumber = xml.getLineNumber();
                                Log.v("MotionScene", " OnSwipe (" + resourceEntryName + ".xml:" + lineNumber + ")");
                            }
                            c0344b.f1758l = new C0378t(context, this.f1725a, xml);
                            continue;
                        case 3:
                            c0344b.mo2273t(context, xml);
                            continue;
                        case 4:
                            this.f1726b = new C0406g(context, xml);
                            continue;
                        case 5:
                            m1962D(context, xml);
                            continue;
                        case 6:
                            c0344b.f1757k.add(new C0330h(context, xml));
                            continue;
                        default:
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            continue;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: D */
    private void m1962D(Context context, XmlPullParser xmlPullParser) {
        C0397c c0397c = new C0397c();
        c0397c.mo2453C(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (this.f1735k) {
                PrintStream printStream = System.out;
                printStream.println("id string = " + attributeValue);
            }
            attributeName.hashCode();
            if (attributeName.equals("deriveConstraintsFrom")) {
                i2 = m1970o(context, attributeValue);
            } else if (attributeName.equals("id")) {
                i = m1970o(context, attributeValue);
                this.f1733i.put(m1965P(attributeValue), Integer.valueOf(i));
            }
        }
        if (i != -1) {
            if (this.f1725a.f1444W != 0) {
                c0397c.mo2454D(true);
            }
            c0397c.mo2473x(context, xmlPullParser);
            if (i2 != -1) {
                this.f1734j.put(i, i2);
            }
            this.f1732h.put(i, c0397c);
        }
    }

    /* renamed from: E */
    private void m1963E(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0405f.f2269P6);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0405f.f2278Q6) {
                this.f1736l = obtainStyledAttributes.getInt(index, this.f1736l);
            } else if (index == C0405f.f2287R6) {
                this.f1737m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: I */
    private void m1964I(int i) {
        int i2 = this.f1734j.get(i);
        if (i2 > 0) {
            m1964I(this.f1734j.get(i));
            C0397c c0397c = this.f1732h.get(i);
            C0397c c0397c2 = this.f1732h.get(i2);
            if (c0397c2 != null) {
                c0397c.mo2452B(c0397c2);
                this.f1734j.put(i, -1);
                return;
            }
            Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + C0305a.m1730b(this.f1725a.getContext(), i2));
        }
    }

    /* renamed from: P */
    public static String m1965P(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    /* renamed from: o */
    private int m1970o(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.f1735k) {
                PrintStream printStream = System.out;
                printStream.println("id getMap res = " + i);
            }
        } else {
            i = -1;
        }
        if (i == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
            return i;
        }
        return i;
    }

    /* renamed from: v */
    private int m1971v(int i) {
        int mo2486c;
        C0406g c0406g = this.f1726b;
        return (c0406g == null || (mo2486c = c0406g.mo2486c(i, -1, -1)) == -1) ? i : mo2486c;
    }

    /* renamed from: F */
    public void mo2236F(float f, float f2) {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.mo2311m(f, f2);
    }

    /* renamed from: G */
    public void mo2237G(float f, float f2) {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.mo2312n(f, f2);
    }

    /* renamed from: H */
    public void mo2238H(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.AbstractC0300f abstractC0300f;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f1741q == null) {
            this.f1741q = this.f1725a.mo2101l0();
        }
        this.f1741q.mo2151a(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.f1743s = motionEvent.getRawX();
                this.f1744t = motionEvent.getRawY();
                this.f1738n = motionEvent;
                this.f1739o = false;
                if (this.f1727c.f1758l == null) {
                    return;
                }
                RectF mo2303e = this.f1727c.f1758l.mo2303e(this.f1725a, rectF);
                if (mo2303e != null && !mo2303e.contains(this.f1738n.getX(), this.f1738n.getY())) {
                    this.f1738n = null;
                    this.f1739o = true;
                    return;
                }
                RectF mo2308j = this.f1727c.f1758l.mo2308j(this.f1725a, rectF);
                if (mo2308j == null || mo2308j.contains(this.f1738n.getX(), this.f1738n.getY())) {
                    this.f1740p = false;
                } else {
                    this.f1740p = true;
                }
                this.f1727c.f1758l.mo2313o(this.f1743s, this.f1744t);
                return;
            } else if (action == 2 && !this.f1739o) {
                float rawY = motionEvent.getRawY() - this.f1744t;
                float rawX = motionEvent.getRawX() - this.f1743s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f1738n) == null) {
                    return;
                }
                C0344b mo2248g = mo2248g(i, rawX, rawY, motionEvent2);
                if (mo2248g != null) {
                    motionLayout.setTransition(mo2248g);
                    RectF mo2308j2 = this.f1727c.f1758l.mo2308j(this.f1725a, rectF);
                    if (mo2308j2 != null && !mo2308j2.contains(this.f1738n.getX(), this.f1738n.getY())) {
                        z = true;
                    }
                    this.f1740p = z;
                    this.f1727c.f1758l.mo2315q(this.f1743s, this.f1744t);
                }
            }
        }
        if (this.f1739o) {
            return;
        }
        C0344b c0344b = this.f1727c;
        if (c0344b != null && c0344b.f1758l != null && !this.f1740p) {
            this.f1727c.f1758l.mo2310l(motionEvent, this.f1741q, i, this);
        }
        this.f1743s = motionEvent.getRawX();
        this.f1744t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (abstractC0300f = this.f1741q) == null) {
            return;
        }
        abstractC0300f.recycle();
        this.f1741q = null;
        int i2 = motionLayout.f1412C;
        if (i2 == -1) {
            return;
        }
        mo2247f(motionLayout, i2);
    }

    /* renamed from: J */
    public void mo2239J(MotionLayout motionLayout) {
        for (int i = 0; i < this.f1732h.size(); i++) {
            int keyAt = this.f1732h.keyAt(i);
            if (m1959A(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m1964I(keyAt);
        }
        for (int i2 = 0; i2 < this.f1732h.size(); i2++) {
            this.f1732h.valueAt(i2).mo2451A(motionLayout);
        }
    }

    /* renamed from: K */
    public void mo2240K(int i) {
        C0344b c0344b = this.f1727c;
        if (c0344b != null) {
            c0344b.mo2272F(i);
        } else {
            this.f1736l = i;
        }
    }

    /* renamed from: L */
    public void mo2241L(boolean z) {
        this.f1742r = z;
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.mo2314p(this.f1742r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
        if (r2 != (-1)) goto L9;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo2242M(int i, int i2) {
        int i3;
        int i4;
        C0406g c0406g = this.f1726b;
        if (c0406g != null) {
            i3 = c0406g.mo2486c(i, -1, -1);
            if (i3 == -1) {
                i3 = i;
            }
            i4 = this.f1726b.mo2486c(i2, -1, -1);
        } else {
            i3 = i;
        }
        i4 = i2;
        Iterator<C0344b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0344b next = it.next();
            if ((next.f1749c == i4 && next.f1750d == i3) || (next.f1749c == i2 && next.f1750d == i)) {
                this.f1727c = next;
                if (next == null || next.f1758l == null) {
                    return;
                }
                this.f1727c.f1758l.mo2314p(this.f1742r);
                return;
            }
        }
        C0344b c0344b = this.f1730f;
        Iterator<C0344b> it2 = this.f1731g.iterator();
        while (it2.hasNext()) {
            C0344b next2 = it2.next();
            if (next2.f1749c == i2) {
                c0344b = next2;
            }
        }
        C0344b c0344b2 = new C0344b(this, c0344b);
        c0344b2.f1750d = i3;
        c0344b2.f1749c = i4;
        if (i3 != -1) {
            this.f1729e.add(c0344b2);
        }
        this.f1727c = c0344b2;
    }

    /* renamed from: N */
    public void mo2243N(C0344b c0344b) {
        this.f1727c = c0344b;
        if (c0344b == null || c0344b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.mo2314p(this.f1742r);
    }

    /* renamed from: O */
    public void mo2244O() {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.mo2316r();
    }

    /* renamed from: Q */
    public boolean mo2245Q() {
        Iterator<C0344b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            if (it.next().f1758l != null) {
                return true;
            }
        }
        C0344b c0344b = this.f1727c;
        return (c0344b == null || c0344b.f1758l == null) ? false : true;
    }

    /* renamed from: e */
    public void mo2246e(MotionLayout motionLayout, int i) {
        Iterator<C0344b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0344b next = it.next();
            if (next.f1759m.size() > 0) {
                Iterator it2 = next.f1759m.iterator();
                while (it2.hasNext()) {
                    ((C0344b.View$OnClickListenerC0345a) it2.next()).mo2280c(motionLayout);
                }
            }
        }
        Iterator<C0344b> it3 = this.f1731g.iterator();
        while (it3.hasNext()) {
            C0344b next2 = it3.next();
            if (next2.f1759m.size() > 0) {
                Iterator it4 = next2.f1759m.iterator();
                while (it4.hasNext()) {
                    ((C0344b.View$OnClickListenerC0345a) it4.next()).mo2280c(motionLayout);
                }
            }
        }
        Iterator<C0344b> it5 = this.f1729e.iterator();
        while (it5.hasNext()) {
            C0344b next3 = it5.next();
            if (next3.f1759m.size() > 0) {
                Iterator it6 = next3.f1759m.iterator();
                while (it6.hasNext()) {
                    ((C0344b.View$OnClickListenerC0345a) it6.next()).mo2278a(motionLayout, i, next3);
                }
            }
        }
        Iterator<C0344b> it7 = this.f1731g.iterator();
        while (it7.hasNext()) {
            C0344b next4 = it7.next();
            if (next4.f1759m.size() > 0) {
                Iterator it8 = next4.f1759m.iterator();
                while (it8.hasNext()) {
                    ((C0344b.View$OnClickListenerC0345a) it8.next()).mo2278a(motionLayout, i, next4);
                }
            }
        }
    }

    /* renamed from: f */
    public boolean mo2247f(MotionLayout motionLayout, int i) {
        if (!m1960B() && !this.f1728d) {
            Iterator<C0344b> it = this.f1729e.iterator();
            while (it.hasNext()) {
                C0344b next = it.next();
                if (next.f1760n != 0 && this.f1727c != next) {
                    if (i == next.f1750d && (next.f1760n == 4 || next.f1760n == 2)) {
                        MotionLayout.EnumC0304j enumC0304j = MotionLayout.EnumC0304j.FINISHED;
                        motionLayout.setState(enumC0304j);
                        motionLayout.setTransition(next);
                        if (next.f1760n == 4) {
                            motionLayout.mo2132u0();
                            motionLayout.setState(MotionLayout.EnumC0304j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0304j.MOVING);
                        } else {
                            motionLayout.setProgress(1.0f);
                            motionLayout.mo2080a0(true);
                            motionLayout.setState(MotionLayout.EnumC0304j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0304j.MOVING);
                            motionLayout.setState(enumC0304j);
                            motionLayout.mo2102m0();
                        }
                        return true;
                    } else if (i == next.f1749c && (next.f1760n == 3 || next.f1760n == 1)) {
                        MotionLayout.EnumC0304j enumC0304j2 = MotionLayout.EnumC0304j.FINISHED;
                        motionLayout.setState(enumC0304j2);
                        motionLayout.setTransition(next);
                        if (next.f1760n == 3) {
                            motionLayout.mo2133v0();
                            motionLayout.setState(MotionLayout.EnumC0304j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0304j.MOVING);
                        } else {
                            motionLayout.setProgress(0.0f);
                            motionLayout.mo2080a0(true);
                            motionLayout.setState(MotionLayout.EnumC0304j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0304j.MOVING);
                            motionLayout.setState(enumC0304j2);
                            motionLayout.mo2102m0();
                        }
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: g */
    public C0344b mo2248g(int i, float f, float f2, MotionEvent motionEvent) {
        if (i != -1) {
            List<C0344b> mo2265z = mo2265z(i);
            float f3 = 0.0f;
            C0344b c0344b = null;
            RectF rectF = new RectF();
            for (C0344b c0344b2 : mo2265z) {
                if (!c0344b2.f1761o && c0344b2.f1758l != null) {
                    c0344b2.f1758l.mo2314p(this.f1742r);
                    RectF mo2308j = c0344b2.f1758l.mo2308j(this.f1725a, rectF);
                    if (mo2308j == null || motionEvent == null || mo2308j.contains(motionEvent.getX(), motionEvent.getY())) {
                        RectF mo2308j2 = c0344b2.f1758l.mo2308j(this.f1725a, rectF);
                        if (mo2308j2 == null || motionEvent == null || mo2308j2.contains(motionEvent.getX(), motionEvent.getY())) {
                            float mo2301a = c0344b2.f1758l.mo2301a(f, f2) * (c0344b2.f1749c == i ? -1.0f : 1.1f);
                            if (mo2301a > f3) {
                                c0344b = c0344b2;
                                f3 = mo2301a;
                            }
                        }
                    }
                }
            }
            return c0344b;
        }
        return this.f1727c;
    }

    /* renamed from: h */
    public int mo2249h() {
        C0344b c0344b = this.f1727c;
        if (c0344b != null) {
            return c0344b.f1762p;
        }
        return -1;
    }

    /* renamed from: i */
    public C0397c mo2250i(int i) {
        return mo2251j(i, -1, -1);
    }

    /* renamed from: j */
    C0397c mo2251j(int i, int i2, int i3) {
        C0397c c0397c;
        int mo2486c;
        if (this.f1735k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f1732h.size());
        }
        C0406g c0406g = this.f1726b;
        if (c0406g != null && (mo2486c = c0406g.mo2486c(i, i2, i3)) != -1) {
            i = mo2486c;
        }
        if (this.f1732h.get(i) == null) {
            Log.e("MotionScene", "Warning could not find ConstraintSet id/" + C0305a.m1730b(this.f1725a.getContext(), i) + " In MotionScene");
            SparseArray<C0397c> sparseArray = this.f1732h;
            c0397c = sparseArray.get(sparseArray.keyAt(0));
        } else {
            c0397c = this.f1732h.get(i);
        }
        return c0397c;
    }

    /* renamed from: k */
    public int[] mo2252k() {
        int size = this.f1732h.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.f1732h.keyAt(i);
        }
        return iArr;
    }

    /* renamed from: l */
    public ArrayList<C0344b> mo2253l() {
        return this.f1729e;
    }

    /* renamed from: m */
    public int mo2254m() {
        C0344b c0344b = this.f1727c;
        return c0344b != null ? c0344b.f1754h : this.f1736l;
    }

    /* renamed from: n */
    public int mo2255n() {
        C0344b c0344b = this.f1727c;
        if (c0344b == null) {
            return -1;
        }
        return c0344b.f1749c;
    }

    /* renamed from: p */
    public Interpolator mo2256p() {
        int i = this.f1727c.f1751e;
        if (i != -2) {
            if (i == -1) {
                return new animationInterpolatorC0343a(C0927c.m5192c(this.f1727c.f1752f));
            }
            if (i == 0) {
                return new AccelerateDecelerateInterpolator();
            }
            if (i == 1) {
                return new AccelerateInterpolator();
            }
            if (i == 2) {
                return new DecelerateInterpolator();
            }
            if (i == 4) {
                return new AnticipateInterpolator();
            }
            if (i == 5) {
                return new BounceInterpolator();
            }
            return null;
        }
        return AnimationUtils.loadInterpolator(this.f1725a.getContext(), this.f1727c.f1753g);
    }

    /* renamed from: q */
    public void mo2257q(C0339n c0339n) {
        C0344b c0344b = this.f1727c;
        if (c0344b != null) {
            Iterator it = c0344b.f1757k.iterator();
            while (it.hasNext()) {
                ((C0330h) it.next()).mo2189a(c0339n);
            }
            return;
        }
        C0344b c0344b2 = this.f1730f;
        if (c0344b2 == null) {
            return;
        }
        Iterator it2 = c0344b2.f1757k.iterator();
        while (it2.hasNext()) {
            ((C0330h) it2.next()).mo2189a(c0339n);
        }
    }

    /* renamed from: r */
    public float mo2258r() {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return 0.0f;
        }
        return this.f1727c.f1758l.mo2304f();
    }

    /* renamed from: s */
    public float mo2259s() {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return 0.0f;
        }
        return this.f1727c.f1758l.mo2305g();
    }

    /* renamed from: t */
    public boolean mo2260t() {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return false;
        }
        return this.f1727c.f1758l.mo2306h();
    }

    /* renamed from: u */
    public float mo2261u(float f, float f2) {
        C0344b c0344b = this.f1727c;
        if (c0344b == null || c0344b.f1758l == null) {
            return 0.0f;
        }
        return this.f1727c.f1758l.mo2307i(f, f2);
    }

    /* renamed from: w */
    public float mo2262w() {
        C0344b c0344b = this.f1727c;
        if (c0344b != null) {
            return c0344b.f1755i;
        }
        return 0.0f;
    }

    /* renamed from: x */
    public int mo2263x() {
        C0344b c0344b = this.f1727c;
        if (c0344b == null) {
            return -1;
        }
        return c0344b.f1750d;
    }

    /* renamed from: y */
    public C0344b mo2264y(int i) {
        Iterator<C0344b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0344b next = it.next();
            if (next.f1747a == i) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: z */
    public List<C0344b> mo2265z(int i) {
        int m1971v = m1971v(i);
        ArrayList arrayList = new ArrayList();
        Iterator<C0344b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0344b next = it.next();
            if (next.f1750d == m1971v || next.f1749c == m1971v) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
