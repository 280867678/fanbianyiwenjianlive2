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
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.C0415e;
import androidx.constraintlayout.widget.C0416f;
import androidx.constraintlayout.widget.C0417g;
import com.p385uc.crashsdk.export.LogType;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p021e.p022a.p023a.C0953c;

/* renamed from: androidx.constraintlayout.motion.widget.q */
/* loaded from: classes.dex */
public class C0353q {

    /* renamed from: a */
    private final MotionLayout f1725a;

    /* renamed from: n */
    private MotionEvent f1738n;

    /* renamed from: q */
    private MotionLayout.AbstractC0311f f1741q;

    /* renamed from: r */
    private boolean f1742r;

    /* renamed from: s */
    float f1743s;

    /* renamed from: t */
    float f1744t;

    /* renamed from: b */
    C0417g f1726b = null;

    /* renamed from: c */
    C0355b f1727c = null;

    /* renamed from: d */
    private boolean f1728d = false;

    /* renamed from: e */
    private ArrayList<C0355b> f1729e = new ArrayList<>();

    /* renamed from: f */
    private C0355b f1730f = null;

    /* renamed from: g */
    private ArrayList<C0355b> f1731g = new ArrayList<>();

    /* renamed from: h */
    private SparseArray<C0408c> f1732h = new SparseArray<>();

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
    public class animationInterpolatorC0354a implements Interpolator {

        /* renamed from: a */
        final /* synthetic */ C0953c f1745a;

        animationInterpolatorC0354a(C0953c c0953c) {
            C0353q.this = r1;
            this.f1745a = c0953c;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.f1745a.mo23544a(f);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.q$b */
    /* loaded from: classes.dex */
    public static class C0355b {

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
        private final C0353q f1756j;

        /* renamed from: k */
        private ArrayList<C0341h> f1757k;

        /* renamed from: l */
        private C0389t f1758l;

        /* renamed from: m */
        private ArrayList<View$OnClickListenerC0356a> f1759m;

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
        public static class View$OnClickListenerC0356a implements View.OnClickListener {

            /* renamed from: a */
            private final C0355b f1765a;

            /* renamed from: b */
            int f1766b;

            /* renamed from: c */
            int f1767c;

            public View$OnClickListenerC0356a(Context context, C0355b c0355b, XmlPullParser xmlPullParser) {
                this.f1766b = -1;
                this.f1767c = 17;
                this.f1765a = c0355b;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2332W6);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == C0416f.f2350Y6) {
                        this.f1766b = obtainStyledAttributes.getResourceId(index, this.f1766b);
                    } else if (index == C0416f.f2341X6) {
                        this.f1767c = obtainStyledAttributes.getInt(index, this.f1767c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            /* renamed from: a */
            public void m26044a(MotionLayout motionLayout, int i, C0355b c0355b) {
                int i2 = this.f1766b;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f1766b);
                    return;
                }
                int i3 = c0355b.f1750d;
                int i4 = c0355b.f1749c;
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
            boolean m26043b(C0355b c0355b, MotionLayout motionLayout) {
                C0355b c0355b2 = this.f1765a;
                if (c0355b2 == c0355b) {
                    return true;
                }
                int i = c0355b2.f1749c;
                int i2 = this.f1765a.f1750d;
                int i3 = motionLayout.f1412C;
                return i2 == -1 ? i3 != i : i3 == i2 || i3 == i;
            }

            /* renamed from: c */
            public void m26042c(MotionLayout motionLayout) {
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
                if (!motionLayout.m26372k0()) {
                    return;
                }
                if (this.f1765a.f1750d == -1) {
                    int currentState = motionLayout.getCurrentState();
                    if (currentState == -1) {
                        motionLayout.m26360w0(this.f1765a.f1749c);
                        return;
                    }
                    C0355b c0355b = new C0355b(this.f1765a.f1756j, this.f1765a);
                    c0355b.f1750d = currentState;
                    c0355b.f1749c = this.f1765a.f1749c;
                    motionLayout.setTransition(c0355b);
                    motionLayout.m26362u0();
                    return;
                }
                C0355b c0355b2 = this.f1765a.f1756j.f1727c;
                int i = this.f1767c;
                boolean z = false;
                boolean z2 = ((i & 1) == 0 && (i & LogType.UNEXP) == 0) ? false : true;
                boolean z3 = ((i & 16) == 0 && (i & 4096) == 0) ? false : true;
                if (z2 && z3) {
                    C0355b c0355b3 = this.f1765a.f1756j.f1727c;
                    C0355b c0355b4 = this.f1765a;
                    if (c0355b3 != c0355b4) {
                        motionLayout.setTransition(c0355b4);
                    }
                    if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                        z = z2;
                        z3 = false;
                    }
                } else {
                    z = z2;
                }
                if (!m26043b(c0355b2, motionLayout)) {
                    return;
                }
                if (z && (this.f1767c & 1) != 0) {
                    motionLayout.setTransition(this.f1765a);
                    motionLayout.m26362u0();
                } else if (z3 && (this.f1767c & 16) != 0) {
                    motionLayout.setTransition(this.f1765a);
                    motionLayout.m26361v0();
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

        C0355b(C0353q c0353q, Context context, XmlPullParser xmlPullParser) {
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
            this.f1754h = c0353q.f1736l;
            this.f1763q = c0353q.f1737m;
            this.f1756j = c0353q;
            m26048w(c0353q, context, Xml.asAttributeSet(xmlPullParser));
        }

        C0355b(C0353q c0353q, C0355b c0355b) {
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
            this.f1756j = c0353q;
            if (c0355b != null) {
                this.f1762p = c0355b.f1762p;
                this.f1751e = c0355b.f1751e;
                this.f1752f = c0355b.f1752f;
                this.f1753g = c0355b.f1753g;
                this.f1754h = c0355b.f1754h;
                this.f1757k = c0355b.f1757k;
                this.f1755i = c0355b.f1755i;
                this.f1763q = c0355b.f1763q;
            }
        }

        /* renamed from: v */
        private void m26049v(C0353q c0353q, Context context, TypedArray typedArray) {
            C0408c c0408c;
            SparseArray sparseArray;
            int i;
            int indexCount = typedArray.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArray.getIndex(i2);
                if (index == C0416f.f2324V7) {
                    this.f1749c = typedArray.getResourceId(index, this.f1749c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f1749c))) {
                        c0408c = new C0408c();
                        c0408c.m25890w(context, this.f1749c);
                        sparseArray = c0353q.f1732h;
                        i = this.f1749c;
                        sparseArray.append(i, c0408c);
                    }
                } else {
                    if (index == C0416f.f2333W7) {
                        this.f1750d = typedArray.getResourceId(index, this.f1750d);
                        if ("layout".equals(context.getResources().getResourceTypeName(this.f1750d))) {
                            c0408c = new C0408c();
                            c0408c.m25890w(context, this.f1750d);
                            sparseArray = c0353q.f1732h;
                            i = this.f1750d;
                            sparseArray.append(i, c0408c);
                        }
                    } else if (index == C0416f.f2360Z7) {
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
                    } else if (index == C0416f.f2342X7) {
                        this.f1754h = typedArray.getInt(index, this.f1754h);
                    } else if (index == C0416f.f2380b8) {
                        this.f1755i = typedArray.getFloat(index, this.f1755i);
                    } else if (index == C0416f.f2315U7) {
                        this.f1760n = typedArray.getInteger(index, this.f1760n);
                    } else if (index == C0416f.f2306T7) {
                        this.f1747a = typedArray.getResourceId(index, this.f1747a);
                    } else if (index == C0416f.f2390c8) {
                        this.f1761o = typedArray.getBoolean(index, this.f1761o);
                    } else if (index == C0416f.f2370a8) {
                        this.f1762p = typedArray.getInteger(index, -1);
                    } else if (index == C0416f.f2351Y7) {
                        this.f1763q = typedArray.getInteger(index, 0);
                    } else if (index == C0416f.f2400d8) {
                        this.f1764r = typedArray.getInteger(index, 0);
                    }
                }
            }
            if (this.f1750d == -1) {
                this.f1748b = true;
            }
        }

        /* renamed from: w */
        private void m26048w(C0353q c0353q, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2297S7);
            m26049v(c0353q, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: A */
        public int m26076A() {
            return this.f1763q;
        }

        /* renamed from: B */
        public int m26075B() {
            return this.f1750d;
        }

        /* renamed from: C */
        public C0389t m26074C() {
            return this.f1758l;
        }

        /* renamed from: D */
        public boolean m26073D() {
            return !this.f1761o;
        }

        /* renamed from: E */
        public boolean m26072E(int i) {
            return (i & this.f1764r) != 0;
        }

        /* renamed from: F */
        public void m26071F(int i) {
            this.f1754h = i;
        }

        /* renamed from: t */
        public void m26051t(Context context, XmlPullParser xmlPullParser) {
            this.f1759m.add(new View$OnClickListenerC0356a(context, this, xmlPullParser));
        }

        /* renamed from: u */
        public String m26050u(Context context) {
            String resourceEntryName = this.f1750d == -1 ? "null" : context.getResources().getResourceEntryName(this.f1750d);
            if (this.f1749c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f1749c);
        }

        /* renamed from: x */
        public int m26047x() {
            return this.f1760n;
        }

        /* renamed from: y */
        public int m26046y() {
            return this.f1754h;
        }

        /* renamed from: z */
        public int m26045z() {
            return this.f1749c;
        }
    }

    public C0353q(Context context, MotionLayout motionLayout, int i) {
        this.f1725a = motionLayout;
        m26117C(context, i);
        SparseArray<C0408c> sparseArray = this.f1732h;
        int i2 = C0415e.f2126a;
        sparseArray.put(i2, new C0408c());
        this.f1733i.put("motion_base", Integer.valueOf(i2));
    }

    /* renamed from: A */
    private boolean m26119A(int i) {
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
    private boolean m26118B() {
        return this.f1741q != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: C */
    private void m26117C(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        C0355b c0355b = null;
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
                            m26115E(context, xml);
                            continue;
                        case 1:
                            ArrayList<C0355b> arrayList = this.f1729e;
                            C0355b c0355b2 = new C0355b(this, context, xml);
                            arrayList.add(c0355b2);
                            if (this.f1727c == null && !c0355b2.f1748b) {
                                this.f1727c = c0355b2;
                                if (c0355b2.f1758l != null) {
                                    this.f1727c.f1758l.m25999p(this.f1742r);
                                }
                            }
                            if (c0355b2.f1748b) {
                                if (c0355b2.f1749c == -1) {
                                    this.f1730f = c0355b2;
                                } else {
                                    this.f1731g.add(c0355b2);
                                }
                                this.f1729e.remove(c0355b2);
                            }
                            c0355b = c0355b2;
                            continue;
                        case 2:
                            if (c0355b == null) {
                                String resourceEntryName = context.getResources().getResourceEntryName(i);
                                int lineNumber = xml.getLineNumber();
                                Log.v("MotionScene", " OnSwipe (" + resourceEntryName + ".xml:" + lineNumber + ")");
                            }
                            c0355b.f1758l = new C0389t(context, this.f1725a, xml);
                            continue;
                        case 3:
                            c0355b.m26051t(context, xml);
                            continue;
                        case 4:
                            this.f1726b = new C0417g(context, xml);
                            continue;
                        case 5:
                            m26116D(context, xml);
                            continue;
                        case 6:
                            c0355b.f1757k.add(new C0341h(context, xml));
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
    private void m26116D(Context context, XmlPullParser xmlPullParser) {
        C0408c c0408c = new C0408c();
        c0408c.m25914C(false);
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
                i2 = m26088o(context, attributeValue);
            } else if (attributeName.equals("id")) {
                i = m26088o(context, attributeValue);
                this.f1733i.put(m26104P(attributeValue), Integer.valueOf(i));
            }
        }
        if (i != -1) {
            if (this.f1725a.f1444W != 0) {
                c0408c.m25913D(true);
            }
            c0408c.m25889x(context, xmlPullParser);
            if (i2 != -1) {
                this.f1734j.put(i, i2);
            }
            this.f1732h.put(i, c0408c);
        }
    }

    /* renamed from: E */
    private void m26115E(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0416f.f2269P6);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0416f.f2278Q6) {
                this.f1736l = obtainStyledAttributes.getInt(index, this.f1736l);
            } else if (index == C0416f.f2287R6) {
                this.f1737m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: I */
    private void m26111I(int i) {
        int i2 = this.f1734j.get(i);
        if (i2 > 0) {
            m26111I(this.f1734j.get(i));
            C0408c c0408c = this.f1732h.get(i);
            C0408c c0408c2 = this.f1732h.get(i2);
            if (c0408c2 != null) {
                c0408c.m25915B(c0408c2);
                this.f1734j.put(i, -1);
                return;
            }
            Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + C0316a.m26317b(this.f1725a.getContext(), i2));
        }
    }

    /* renamed from: P */
    public static String m26104P(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    /* renamed from: o */
    private int m26088o(Context context, String str) {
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
    private int m26081v(int i) {
        int m25868c;
        C0417g c0417g = this.f1726b;
        return (c0417g == null || (m25868c = c0417g.m25868c(i, -1, -1)) == -1) ? i : m25868c;
    }

    /* renamed from: F */
    public void m26114F(float f, float f2) {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.m26002m(f, f2);
    }

    /* renamed from: G */
    public void m26113G(float f, float f2) {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.m26001n(f, f2);
    }

    /* renamed from: H */
    public void m26112H(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.AbstractC0311f abstractC0311f;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f1741q == null) {
            this.f1741q = this.f1725a.m26371l0();
        }
        this.f1741q.mo26335a(motionEvent);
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
                RectF m26010e = this.f1727c.f1758l.m26010e(this.f1725a, rectF);
                if (m26010e != null && !m26010e.contains(this.f1738n.getX(), this.f1738n.getY())) {
                    this.f1738n = null;
                    this.f1739o = true;
                    return;
                }
                RectF m26005j = this.f1727c.f1758l.m26005j(this.f1725a, rectF);
                if (m26005j == null || m26005j.contains(this.f1738n.getX(), this.f1738n.getY())) {
                    this.f1740p = false;
                } else {
                    this.f1740p = true;
                }
                this.f1727c.f1758l.m26000o(this.f1743s, this.f1744t);
                return;
            } else if (action == 2 && !this.f1739o) {
                float rawY = motionEvent.getRawY() - this.f1744t;
                float rawX = motionEvent.getRawX() - this.f1743s;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f1738n) == null) {
                    return;
                }
                C0355b m26096g = m26096g(i, rawX, rawY, motionEvent2);
                if (m26096g != null) {
                    motionLayout.setTransition(m26096g);
                    RectF m26005j2 = this.f1727c.f1758l.m26005j(this.f1725a, rectF);
                    if (m26005j2 != null && !m26005j2.contains(this.f1738n.getX(), this.f1738n.getY())) {
                        z = true;
                    }
                    this.f1740p = z;
                    this.f1727c.f1758l.m25998q(this.f1743s, this.f1744t);
                }
            }
        }
        if (this.f1739o) {
            return;
        }
        C0355b c0355b = this.f1727c;
        if (c0355b != null && c0355b.f1758l != null && !this.f1740p) {
            this.f1727c.f1758l.m26003l(motionEvent, this.f1741q, i, this);
        }
        this.f1743s = motionEvent.getRawX();
        this.f1744t = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (abstractC0311f = this.f1741q) == null) {
            return;
        }
        abstractC0311f.recycle();
        this.f1741q = null;
        int i2 = motionLayout.f1412C;
        if (i2 == -1) {
            return;
        }
        m26097f(motionLayout, i2);
    }

    /* renamed from: J */
    public void m26110J(MotionLayout motionLayout) {
        for (int i = 0; i < this.f1732h.size(); i++) {
            int keyAt = this.f1732h.keyAt(i);
            if (m26119A(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m26111I(keyAt);
        }
        for (int i2 = 0; i2 < this.f1732h.size(); i2++) {
            this.f1732h.valueAt(i2).m25916A(motionLayout);
        }
    }

    /* renamed from: K */
    public void m26109K(int i) {
        C0355b c0355b = this.f1727c;
        if (c0355b != null) {
            c0355b.m26071F(i);
        } else {
            this.f1736l = i;
        }
    }

    /* renamed from: L */
    public void m26108L(boolean z) {
        this.f1742r = z;
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.m25999p(this.f1742r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
        if (r2 != (-1)) goto L9;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26107M(int i, int i2) {
        int i3;
        int i4;
        C0417g c0417g = this.f1726b;
        if (c0417g != null) {
            i3 = c0417g.m25868c(i, -1, -1);
            if (i3 == -1) {
                i3 = i;
            }
            i4 = this.f1726b.m25868c(i2, -1, -1);
        } else {
            i3 = i;
        }
        i4 = i2;
        Iterator<C0355b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0355b next = it.next();
            if ((next.f1749c == i4 && next.f1750d == i3) || (next.f1749c == i2 && next.f1750d == i)) {
                this.f1727c = next;
                if (next == null || next.f1758l == null) {
                    return;
                }
                this.f1727c.f1758l.m25999p(this.f1742r);
                return;
            }
        }
        C0355b c0355b = this.f1730f;
        Iterator<C0355b> it2 = this.f1731g.iterator();
        while (it2.hasNext()) {
            C0355b next2 = it2.next();
            if (next2.f1749c == i2) {
                c0355b = next2;
            }
        }
        C0355b c0355b2 = new C0355b(this, c0355b);
        c0355b2.f1750d = i3;
        c0355b2.f1749c = i4;
        if (i3 != -1) {
            this.f1729e.add(c0355b2);
        }
        this.f1727c = c0355b2;
    }

    /* renamed from: N */
    public void m26106N(C0355b c0355b) {
        this.f1727c = c0355b;
        if (c0355b == null || c0355b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.m25999p(this.f1742r);
    }

    /* renamed from: O */
    public void m26105O() {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return;
        }
        this.f1727c.f1758l.m25997r();
    }

    /* renamed from: Q */
    public boolean m26103Q() {
        Iterator<C0355b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            if (it.next().f1758l != null) {
                return true;
            }
        }
        C0355b c0355b = this.f1727c;
        return (c0355b == null || c0355b.f1758l == null) ? false : true;
    }

    /* renamed from: e */
    public void m26098e(MotionLayout motionLayout, int i) {
        Iterator<C0355b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0355b next = it.next();
            if (next.f1759m.size() > 0) {
                Iterator it2 = next.f1759m.iterator();
                while (it2.hasNext()) {
                    ((C0355b.View$OnClickListenerC0356a) it2.next()).m26042c(motionLayout);
                }
            }
        }
        Iterator<C0355b> it3 = this.f1731g.iterator();
        while (it3.hasNext()) {
            C0355b next2 = it3.next();
            if (next2.f1759m.size() > 0) {
                Iterator it4 = next2.f1759m.iterator();
                while (it4.hasNext()) {
                    ((C0355b.View$OnClickListenerC0356a) it4.next()).m26042c(motionLayout);
                }
            }
        }
        Iterator<C0355b> it5 = this.f1729e.iterator();
        while (it5.hasNext()) {
            C0355b next3 = it5.next();
            if (next3.f1759m.size() > 0) {
                Iterator it6 = next3.f1759m.iterator();
                while (it6.hasNext()) {
                    ((C0355b.View$OnClickListenerC0356a) it6.next()).m26044a(motionLayout, i, next3);
                }
            }
        }
        Iterator<C0355b> it7 = this.f1731g.iterator();
        while (it7.hasNext()) {
            C0355b next4 = it7.next();
            if (next4.f1759m.size() > 0) {
                Iterator it8 = next4.f1759m.iterator();
                while (it8.hasNext()) {
                    ((C0355b.View$OnClickListenerC0356a) it8.next()).m26044a(motionLayout, i, next4);
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m26097f(MotionLayout motionLayout, int i) {
        if (!m26118B() && !this.f1728d) {
            Iterator<C0355b> it = this.f1729e.iterator();
            while (it.hasNext()) {
                C0355b next = it.next();
                if (next.f1760n != 0 && this.f1727c != next) {
                    if (i == next.f1750d && (next.f1760n == 4 || next.f1760n == 2)) {
                        MotionLayout.EnumC0315j enumC0315j = MotionLayout.EnumC0315j.FINISHED;
                        motionLayout.setState(enumC0315j);
                        motionLayout.setTransition(next);
                        if (next.f1760n == 4) {
                            motionLayout.m26362u0();
                            motionLayout.setState(MotionLayout.EnumC0315j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0315j.MOVING);
                        } else {
                            motionLayout.setProgress(1.0f);
                            motionLayout.m26382a0(true);
                            motionLayout.setState(MotionLayout.EnumC0315j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0315j.MOVING);
                            motionLayout.setState(enumC0315j);
                            motionLayout.m26370m0();
                        }
                        return true;
                    } else if (i == next.f1749c && (next.f1760n == 3 || next.f1760n == 1)) {
                        MotionLayout.EnumC0315j enumC0315j2 = MotionLayout.EnumC0315j.FINISHED;
                        motionLayout.setState(enumC0315j2);
                        motionLayout.setTransition(next);
                        if (next.f1760n == 3) {
                            motionLayout.m26361v0();
                            motionLayout.setState(MotionLayout.EnumC0315j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0315j.MOVING);
                        } else {
                            motionLayout.setProgress(0.0f);
                            motionLayout.m26382a0(true);
                            motionLayout.setState(MotionLayout.EnumC0315j.SETUP);
                            motionLayout.setState(MotionLayout.EnumC0315j.MOVING);
                            motionLayout.setState(enumC0315j2);
                            motionLayout.m26370m0();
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
    public C0355b m26096g(int i, float f, float f2, MotionEvent motionEvent) {
        if (i != -1) {
            List<C0355b> m26077z = m26077z(i);
            float f3 = 0.0f;
            C0355b c0355b = null;
            RectF rectF = new RectF();
            for (C0355b c0355b2 : m26077z) {
                if (!c0355b2.f1761o && c0355b2.f1758l != null) {
                    c0355b2.f1758l.m25999p(this.f1742r);
                    RectF m26005j = c0355b2.f1758l.m26005j(this.f1725a, rectF);
                    if (m26005j == null || motionEvent == null || m26005j.contains(motionEvent.getX(), motionEvent.getY())) {
                        RectF m26005j2 = c0355b2.f1758l.m26005j(this.f1725a, rectF);
                        if (m26005j2 == null || motionEvent == null || m26005j2.contains(motionEvent.getX(), motionEvent.getY())) {
                            float m26014a = c0355b2.f1758l.m26014a(f, f2) * (c0355b2.f1749c == i ? -1.0f : 1.1f);
                            if (m26014a > f3) {
                                c0355b = c0355b2;
                                f3 = m26014a;
                            }
                        }
                    }
                }
            }
            return c0355b;
        }
        return this.f1727c;
    }

    /* renamed from: h */
    public int m26095h() {
        C0355b c0355b = this.f1727c;
        if (c0355b != null) {
            return c0355b.f1762p;
        }
        return -1;
    }

    /* renamed from: i */
    public C0408c m26094i(int i) {
        return m26093j(i, -1, -1);
    }

    /* renamed from: j */
    C0408c m26093j(int i, int i2, int i3) {
        C0408c c0408c;
        int m25868c;
        if (this.f1735k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f1732h.size());
        }
        C0417g c0417g = this.f1726b;
        if (c0417g != null && (m25868c = c0417g.m25868c(i, i2, i3)) != -1) {
            i = m25868c;
        }
        if (this.f1732h.get(i) == null) {
            Log.e("MotionScene", "Warning could not find ConstraintSet id/" + C0316a.m26317b(this.f1725a.getContext(), i) + " In MotionScene");
            SparseArray<C0408c> sparseArray = this.f1732h;
            c0408c = sparseArray.get(sparseArray.keyAt(0));
        } else {
            c0408c = this.f1732h.get(i);
        }
        return c0408c;
    }

    /* renamed from: k */
    public int[] m26092k() {
        int size = this.f1732h.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.f1732h.keyAt(i);
        }
        return iArr;
    }

    /* renamed from: l */
    public ArrayList<C0355b> m26091l() {
        return this.f1729e;
    }

    /* renamed from: m */
    public int m26090m() {
        C0355b c0355b = this.f1727c;
        return c0355b != null ? c0355b.f1754h : this.f1736l;
    }

    /* renamed from: n */
    public int m26089n() {
        C0355b c0355b = this.f1727c;
        if (c0355b == null) {
            return -1;
        }
        return c0355b.f1749c;
    }

    /* renamed from: p */
    public Interpolator m26087p() {
        int i = this.f1727c.f1751e;
        if (i != -2) {
            if (i == -1) {
                return new animationInterpolatorC0354a(C0953c.m23545c(this.f1727c.f1752f));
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
    public void m26086q(C0350n c0350n) {
        C0355b c0355b = this.f1727c;
        if (c0355b != null) {
            Iterator it = c0355b.f1757k.iterator();
            while (it.hasNext()) {
                ((C0341h) it.next()).m26224a(c0350n);
            }
            return;
        }
        C0355b c0355b2 = this.f1730f;
        if (c0355b2 == null) {
            return;
        }
        Iterator it2 = c0355b2.f1757k.iterator();
        while (it2.hasNext()) {
            ((C0341h) it2.next()).m26224a(c0350n);
        }
    }

    /* renamed from: r */
    public float m26085r() {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return 0.0f;
        }
        return this.f1727c.f1758l.m26009f();
    }

    /* renamed from: s */
    public float m26084s() {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return 0.0f;
        }
        return this.f1727c.f1758l.m26008g();
    }

    /* renamed from: t */
    public boolean m26083t() {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return false;
        }
        return this.f1727c.f1758l.m26007h();
    }

    /* renamed from: u */
    public float m26082u(float f, float f2) {
        C0355b c0355b = this.f1727c;
        if (c0355b == null || c0355b.f1758l == null) {
            return 0.0f;
        }
        return this.f1727c.f1758l.m26006i(f, f2);
    }

    /* renamed from: w */
    public float m26080w() {
        C0355b c0355b = this.f1727c;
        if (c0355b != null) {
            return c0355b.f1755i;
        }
        return 0.0f;
    }

    /* renamed from: x */
    public int m26079x() {
        C0355b c0355b = this.f1727c;
        if (c0355b == null) {
            return -1;
        }
        return c0355b.f1750d;
    }

    /* renamed from: y */
    public C0355b m26078y(int i) {
        Iterator<C0355b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0355b next = it.next();
            if (next.f1747a == i) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: z */
    public List<C0355b> m26077z(int i) {
        int m26081v = m26081v(i);
        ArrayList arrayList = new ArrayList();
        Iterator<C0355b> it = this.f1729e.iterator();
        while (it.hasNext()) {
            C0355b next = it.next();
            if (next.f1750d == m26081v || next.f1749c == m26081v) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
