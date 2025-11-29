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
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.StateSet;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class MotionScene {

    /* renamed from: a */
    public final MotionLayout f1979a;

    /* renamed from: n */
    public MotionEvent f1992n;

    /* renamed from: p */
    public MotionLayout.MotionTracker f1994p;

    /* renamed from: q */
    public boolean f1995q;

    /* renamed from: r */
    public float f1996r;

    /* renamed from: s */
    public float f1997s;

    /* renamed from: b */
    public StateSet f1980b = null;

    /* renamed from: c */
    public Transition f1981c = null;

    /* renamed from: d */
    public boolean f1982d = false;

    /* renamed from: e */
    public ArrayList<Transition> f1983e = new ArrayList<>();

    /* renamed from: f */
    public Transition f1984f = null;

    /* renamed from: g */
    public ArrayList<Transition> f1985g = new ArrayList<>();

    /* renamed from: h */
    public SparseArray<ConstraintSet> f1986h = new SparseArray<>();

    /* renamed from: i */
    public HashMap<String, Integer> f1987i = new HashMap<>();

    /* renamed from: j */
    public SparseIntArray f1988j = new SparseIntArray();

    /* renamed from: k */
    public boolean f1989k = false;

    /* renamed from: l */
    public int f1990l = TbsListener.ErrorCode.INFO_CODE_BASE;

    /* renamed from: m */
    public int f1991m = 0;

    /* renamed from: o */
    public boolean f1993o = false;

    /* loaded from: classes.dex */
    public static class Transition {

        /* renamed from: a */
        public int f1999a;

        /* renamed from: b */
        public boolean f2000b;

        /* renamed from: c */
        public int f2001c;

        /* renamed from: d */
        public int f2002d;

        /* renamed from: e */
        public int f2003e;

        /* renamed from: f */
        public String f2004f;

        /* renamed from: g */
        public int f2005g;

        /* renamed from: h */
        public int f2006h;

        /* renamed from: i */
        public float f2007i;

        /* renamed from: j */
        public final MotionScene f2008j;

        /* renamed from: k */
        public ArrayList<KeyFrames> f2009k;

        /* renamed from: l */
        public TouchResponse f2010l;

        /* renamed from: m */
        public ArrayList<TransitionOnClick> f2011m;

        /* renamed from: n */
        public int f2012n;

        /* renamed from: o */
        public boolean f2013o;

        /* renamed from: p */
        public int f2014p;

        /* renamed from: q */
        public int f2015q;

        /* renamed from: r */
        public int f2016r;

        public Transition(MotionScene motionScene, Transition transition) {
            this.f1999a = -1;
            this.f2000b = false;
            this.f2001c = -1;
            this.f2002d = -1;
            this.f2003e = 0;
            this.f2004f = null;
            this.f2005g = -1;
            this.f2006h = TbsListener.ErrorCode.INFO_CODE_BASE;
            this.f2007i = 0.0f;
            this.f2009k = new ArrayList<>();
            this.f2010l = null;
            this.f2011m = new ArrayList<>();
            this.f2012n = 0;
            this.f2013o = false;
            this.f2014p = -1;
            this.f2015q = 0;
            this.f2016r = 0;
            this.f2008j = motionScene;
            if (transition != null) {
                this.f2014p = transition.f2014p;
                this.f2003e = transition.f2003e;
                this.f2004f = transition.f2004f;
                this.f2005g = transition.f2005g;
                this.f2006h = transition.f2006h;
                this.f2009k = transition.f2009k;
                this.f2007i = transition.f2007i;
                this.f2015q = transition.f2015q;
            }
        }

        /* renamed from: c */
        public int m41016c() {
            return this.f2015q;
        }

        /* renamed from: d */
        public int m41014d() {
            return this.f2002d;
        }

        /* renamed from: e */
        public TouchResponse m41012e() {
            return this.f2010l;
        }

        /* renamed from: f */
        public boolean m41010f() {
            return !this.f2013o;
        }

        /* renamed from: b */
        public int m41020b() {
            return this.f2001c;
        }

        /* renamed from: a */
        public void m41026a(Context context, XmlPullParser xmlPullParser) {
            this.f2011m.add(new TransitionOnClick(context, this, xmlPullParser));
        }

        /* renamed from: b */
        public void m41019b(int i) {
            this.f2006h = i;
        }

        /* renamed from: a */
        public int m41029a() {
            return this.f2006h;
        }

        /* renamed from: a */
        public String m41027a(Context context) {
            String resourceEntryName = this.f2002d == -1 ? "null" : context.getResources().getResourceEntryName(this.f2002d);
            if (this.f2001c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.f2001c);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class TransitionOnClick implements View.OnClickListener {

            /* renamed from: a */
            public final Transition f2017a;

            /* renamed from: b */
            public int f2018b;

            /* renamed from: c */
            public int f2019c;

            public TransitionOnClick(Context context, Transition transition, XmlPullParser xmlPullParser) {
                this.f2018b = -1;
                this.f2019c = 17;
                this.f2017a = transition;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.OnClick);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == C0220R.styleable.OnClick_targetId) {
                        this.f2018b = obtainStyledAttributes.getResourceId(index, this.f2018b);
                    } else if (index == C0220R.styleable.OnClick_clickAction) {
                        this.f2019c = obtainStyledAttributes.getInt(index, this.f2019c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View] */
            /* renamed from: a */
            public void m40997a(MotionLayout motionLayout, int i, Transition transition) {
                int i2 = this.f2018b;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f2018b);
                    return;
                }
                int i3 = transition.f2002d;
                int i4 = transition.f2001c;
                if (i3 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                boolean z = true;
                boolean z2 = ((this.f2019c & 1) != 0 && i == i3) | ((this.f2019c & 1) != 0 && i == i3) | ((this.f2019c & 256) != 0 && i == i3) | ((this.f2019c & 16) != 0 && i == i4);
                if ((this.f2019c & 4096) == 0 || i != i4) {
                    z = false;
                }
                if (z2 || z) {
                    motionLayout2.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f2017a.f2008j.f1979a;
                if (motionLayout.m41135j()) {
                    if (this.f2017a.f2002d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m41149e(this.f2017a.f2001c);
                            return;
                        }
                        Transition transition = new Transition(this.f2017a.f2008j, this.f2017a);
                        transition.f2002d = currentState;
                        transition.f2001c = this.f2017a.f2001c;
                        motionLayout.setTransition(transition);
                        motionLayout.m41127p();
                        return;
                    }
                    Transition transition2 = this.f2017a.f2008j.f1981c;
                    int i = this.f2019c;
                    boolean z = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    int i2 = this.f2019c;
                    boolean z2 = ((i2 & 16) == 0 && (i2 & 4096) == 0) ? false : true;
                    if (z && z2) {
                        Transition transition3 = this.f2017a.f2008j.f1981c;
                        Transition transition4 = this.f2017a;
                        if (transition3 != transition4) {
                            motionLayout.setTransition(transition4);
                        }
                        if (motionLayout.getCurrentState() == motionLayout.getEndState() || motionLayout.getProgress() > 0.5f) {
                            z = false;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!m40996a(transition2, motionLayout)) {
                        return;
                    }
                    if (z && (this.f2019c & 1) != 0) {
                        motionLayout.setTransition(this.f2017a);
                        motionLayout.m41127p();
                    } else if (z2 && (this.f2019c & 16) != 0) {
                        motionLayout.setTransition(this.f2017a);
                        motionLayout.m41126q();
                    } else if (z && (this.f2019c & 256) != 0) {
                        motionLayout.setTransition(this.f2017a);
                        motionLayout.setProgress(1.0f);
                    } else if (z2 && (this.f2019c & 4096) != 0) {
                        motionLayout.setTransition(this.f2017a);
                        motionLayout.setProgress(0.0f);
                    }
                }
            }

            /* renamed from: a */
            public void m40998a(MotionLayout motionLayout) {
                int i = this.f2018b;
                if (i != -1) {
                    View findViewById = motionLayout.findViewById(i);
                    if (findViewById == null) {
                        Log.e("MotionScene", " (*)  could not find id " + this.f2018b);
                        return;
                    }
                    findViewById.setOnClickListener(null);
                }
            }

            /* renamed from: a */
            public boolean m40996a(Transition transition, MotionLayout motionLayout) {
                Transition transition2 = this.f2017a;
                if (transition2 == transition) {
                    return true;
                }
                int i = transition2.f2001c;
                int i2 = this.f2017a.f2002d;
                if (i2 == -1) {
                    return motionLayout.f1858D != i;
                }
                int i3 = motionLayout.f1858D;
                return i3 == i2 || i3 == i;
            }
        }

        /* renamed from: a */
        public boolean m41028a(int i) {
            return (i & this.f2016r) != 0;
        }

        /* renamed from: a */
        public final void m41021a(MotionScene motionScene, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.Transition);
            m41022a(motionScene, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public final void m41022a(MotionScene motionScene, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                if (index == C0220R.styleable.Transition_constraintSetEnd) {
                    this.f2001c = typedArray.getResourceId(index, this.f2001c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f2001c))) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.m40481b(context, this.f2001c);
                        motionScene.f1986h.append(this.f2001c, constraintSet);
                    }
                } else if (index == C0220R.styleable.Transition_constraintSetStart) {
                    this.f2002d = typedArray.getResourceId(index, this.f2002d);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f2002d))) {
                        ConstraintSet constraintSet2 = new ConstraintSet();
                        constraintSet2.m40481b(context, this.f2002d);
                        motionScene.f1986h.append(this.f2002d, constraintSet2);
                    }
                } else if (index == C0220R.styleable.Transition_motionInterpolator) {
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        this.f2005g = typedArray.getResourceId(index, -1);
                        if (this.f2005g != -1) {
                            this.f2003e = -2;
                        }
                    } else if (i2 == 3) {
                        this.f2004f = typedArray.getString(index);
                        if (this.f2004f.indexOf("/") > 0) {
                            this.f2005g = typedArray.getResourceId(index, -1);
                            this.f2003e = -2;
                        } else {
                            this.f2003e = -1;
                        }
                    } else {
                        this.f2003e = typedArray.getInteger(index, this.f2003e);
                    }
                } else if (index == C0220R.styleable.Transition_duration) {
                    this.f2006h = typedArray.getInt(index, this.f2006h);
                } else if (index == C0220R.styleable.Transition_staggered) {
                    this.f2007i = typedArray.getFloat(index, this.f2007i);
                } else if (index == C0220R.styleable.Transition_autoTransition) {
                    this.f2012n = typedArray.getInteger(index, this.f2012n);
                } else if (index == C0220R.styleable.Transition_android_id) {
                    this.f1999a = typedArray.getResourceId(index, this.f1999a);
                } else if (index == C0220R.styleable.Transition_transitionDisable) {
                    this.f2013o = typedArray.getBoolean(index, this.f2013o);
                } else if (index == C0220R.styleable.Transition_pathMotionArc) {
                    this.f2014p = typedArray.getInteger(index, -1);
                } else if (index == C0220R.styleable.Transition_layoutDuringTransition) {
                    this.f2015q = typedArray.getInteger(index, 0);
                } else if (index == C0220R.styleable.Transition_transitionFlags) {
                    this.f2016r = typedArray.getInteger(index, 0);
                }
            }
            if (this.f2002d == -1) {
                this.f2000b = true;
            }
        }

        public Transition(MotionScene motionScene, Context context, XmlPullParser xmlPullParser) {
            this.f1999a = -1;
            this.f2000b = false;
            this.f2001c = -1;
            this.f2002d = -1;
            this.f2003e = 0;
            this.f2004f = null;
            this.f2005g = -1;
            this.f2006h = TbsListener.ErrorCode.INFO_CODE_BASE;
            this.f2007i = 0.0f;
            this.f2009k = new ArrayList<>();
            this.f2010l = null;
            this.f2011m = new ArrayList<>();
            this.f2012n = 0;
            this.f2013o = false;
            this.f2014p = -1;
            this.f2015q = 0;
            this.f2016r = 0;
            this.f2006h = motionScene.f1990l;
            this.f2015q = motionScene.f1991m;
            this.f2008j = motionScene;
            m41021a(motionScene, context, Xml.asAttributeSet(xmlPullParser));
        }
    }

    public MotionScene(Context context, MotionLayout motionLayout, int i) {
        this.f1979a = motionLayout;
        m41066a(context, i);
        this.f1986h.put(C0220R.C0224id.motion_base, new ConstraintSet());
        this.f1987i.put("motion_base", Integer.valueOf(C0220R.C0224id.motion_base));
    }

    /* renamed from: e */
    public int m41042e() {
        Transition transition = this.f1981c;
        if (transition == null) {
            return -1;
        }
        return transition.f2001c;
    }

    /* renamed from: f */
    public Interpolator m41040f() {
        switch (this.f1981c.f2003e) {
            case -2:
                return AnimationUtils.loadInterpolator(this.f1979a.getContext(), this.f1981c.f2005g);
            case -1:
                final Easing a = Easing.m41394a(this.f1981c.f2004f);
                return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.MotionScene.1
                    @Override // android.animation.TimeInterpolator
                    public float getInterpolation(float f) {
                        return (float) a.mo41393a(f);
                    }
                };
            case 0:
                return new AccelerateDecelerateInterpolator();
            case 1:
                return new AccelerateInterpolator();
            case 2:
                return new DecelerateInterpolator();
            case 3:
                return null;
            case 4:
                return new AnticipateInterpolator();
            case 5:
                return new BounceInterpolator();
            default:
                return null;
        }
    }

    /* renamed from: g */
    public void m41037g(int i) {
        Transition transition = this.f1981c;
        if (transition != null) {
            transition.m41019b(i);
        } else {
            this.f1990l = i;
        }
    }

    /* renamed from: h */
    public float m41036h() {
        Transition transition = this.f1981c;
        if (transition == null || transition.f2010l == null) {
            return 0.0f;
        }
        return this.f1981c.f2010l.m40958c();
    }

    /* renamed from: i */
    public boolean m41035i() {
        Transition transition = this.f1981c;
        if (transition == null || transition.f2010l == null) {
            return false;
        }
        return this.f1981c.f2010l.m40956d();
    }

    /* renamed from: j */
    public float m41034j() {
        Transition transition = this.f1981c;
        if (transition != null) {
            return transition.f2007i;
        }
        return 0.0f;
    }

    /* renamed from: k */
    public int m41033k() {
        Transition transition = this.f1981c;
        if (transition == null) {
            return -1;
        }
        return transition.f2002d;
    }

    /* renamed from: l */
    public final boolean m41032l() {
        return this.f1994p != null;
    }

    /* renamed from: m */
    public void m41031m() {
        Transition transition = this.f1981c;
        if (transition != null && transition.f2010l != null) {
            this.f1981c.f2010l.m40952f();
        }
    }

    /* renamed from: n */
    public boolean m41030n() {
        Iterator<Transition> it = this.f1983e.iterator();
        while (it.hasNext()) {
            if (it.next().f2010l != null) {
                return true;
            }
        }
        Transition transition = this.f1981c;
        return (transition == null || transition.f2010l == null) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        if (r2 != (-1)) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41068a(int r7, int r8) {
        /*
            r6 = this;
            androidx.constraintlayout.widget.StateSet r0 = r6.f1980b
            r1 = -1
            if (r0 == 0) goto L16
            int r0 = r0.m40447a(r7, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r7
        Ld:
            androidx.constraintlayout.widget.StateSet r2 = r6.f1980b
            int r2 = r2.m40447a(r8, r1, r1)
            if (r2 == r1) goto L17
            goto L18
        L16:
            r0 = r7
        L17:
            r2 = r8
        L18:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionScene$Transition> r3 = r6.f1983e
            java.util.Iterator r3 = r3.iterator()
        L1e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.MotionScene$Transition r4 = (androidx.constraintlayout.motion.widget.MotionScene.Transition) r4
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41025a(r4)
            if (r5 != r2) goto L36
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41018b(r4)
            if (r5 == r0) goto L42
        L36:
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41025a(r4)
            if (r5 != r8) goto L1e
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41018b(r4)
            if (r5 != r7) goto L1e
        L42:
            r6.f1981c = r4
            androidx.constraintlayout.motion.widget.MotionScene$Transition r7 = r6.f1981c
            if (r7 == 0) goto L59
            androidx.constraintlayout.motion.widget.TouchResponse r7 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41004k(r7)
            if (r7 == 0) goto L59
            androidx.constraintlayout.motion.widget.MotionScene$Transition r7 = r6.f1981c
            androidx.constraintlayout.motion.widget.TouchResponse r7 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41004k(r7)
            boolean r8 = r6.f1995q
            r7.m40962a(r8)
        L59:
            return
        L5a:
            androidx.constraintlayout.motion.widget.MotionScene$Transition r7 = r6.f1984f
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionScene$Transition> r3 = r6.f1985g
            java.util.Iterator r3 = r3.iterator()
        L62:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L76
            java.lang.Object r4 = r3.next()
            androidx.constraintlayout.motion.widget.MotionScene$Transition r4 = (androidx.constraintlayout.motion.widget.MotionScene.Transition) r4
            int r5 = androidx.constraintlayout.motion.widget.MotionScene.Transition.m41025a(r4)
            if (r5 != r8) goto L62
            r7 = r4
            goto L62
        L76:
            androidx.constraintlayout.motion.widget.MotionScene$Transition r8 = new androidx.constraintlayout.motion.widget.MotionScene$Transition
            r8.<init>(r6, r7)
            androidx.constraintlayout.motion.widget.MotionScene.Transition.m41017b(r8, r0)
            androidx.constraintlayout.motion.widget.MotionScene.Transition.m41024a(r8, r2)
            if (r0 == r1) goto L88
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionScene$Transition> r7 = r6.f1983e
            r7.add(r8)
        L88:
            r6.f1981c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionScene.m41068a(int, int):void");
    }

    /* renamed from: b */
    public final int m41053b(int i) {
        int a;
        StateSet stateSet = this.f1980b;
        return (stateSet == null || (a = stateSet.m40447a(i, -1, -1)) == -1) ? i : a;
    }

    /* renamed from: c */
    public ArrayList<Transition> m41049c() {
        return this.f1983e;
    }

    /* renamed from: d */
    public List<Transition> m41044d(int i) {
        int b = m41053b(i);
        ArrayList arrayList = new ArrayList();
        Iterator<Transition> it = this.f1983e.iterator();
        while (it.hasNext()) {
            Transition next = it.next();
            if (next.f2002d == b || next.f2001c == b) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public Transition m41047c(int i) {
        Iterator<Transition> it = this.f1983e.iterator();
        while (it.hasNext()) {
            Transition next = it.next();
            if (next.f1999a == i) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m41041e(int i) {
        int i2 = this.f1988j.get(i);
        int size = this.f1988j.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            size--;
            if (size < 0) {
                return true;
            }
            i2 = this.f1988j.get(i2);
        }
        return false;
    }

    /* renamed from: b */
    public int[] m41055b() {
        int[] iArr = new int[this.f1986h.size()];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = this.f1986h.keyAt(i);
        }
        return iArr;
    }

    /* renamed from: g */
    public float m41038g() {
        Transition transition = this.f1981c;
        if (transition == null || transition.f2010l == null) {
            return 0.0f;
        }
        return this.f1981c.f2010l.m40961b();
    }

    /* renamed from: c */
    public void m41048c(float f, float f2) {
        Transition transition = this.f1981c;
        if (transition != null && transition.f2010l != null) {
            this.f1981c.f2010l.m40955d(f, f2);
        }
    }

    /* renamed from: b */
    public boolean m41051b(MotionLayout motionLayout, int i) {
        if (m41032l() || this.f1982d) {
            return false;
        }
        Iterator<Transition> it = this.f1983e.iterator();
        while (it.hasNext()) {
            Transition next = it.next();
            if (next.f2012n != 0) {
                if (i == next.f2002d && (next.f2012n == 4 || next.f2012n == 2)) {
                    motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    motionLayout.setTransition(next);
                    if (next.f2012n == 4) {
                        motionLayout.m41127p();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m41159a(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    }
                    return true;
                } else if (i == next.f2001c && (next.f2012n == 3 || next.f2012n == 1)) {
                    motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    motionLayout.setTransition(next);
                    if (next.f2012n == 3) {
                        motionLayout.m41126q();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m41159a(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(MotionLayout.TransitionState.FINISHED);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public int m41045d() {
        Transition transition = this.f1981c;
        if (transition != null) {
            return transition.f2006h;
        }
        return this.f1990l;
    }

    /* renamed from: f */
    public final void m41039f(int i) {
        int i2 = this.f1988j.get(i);
        if (i2 > 0) {
            m41039f(this.f1988j.get(i));
            ConstraintSet constraintSet = this.f1986h.get(i);
            ConstraintSet constraintSet2 = this.f1986h.get(i2);
            if (constraintSet2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + Debug.m41361a(this.f1979a.getContext(), i2));
                return;
            }
            constraintSet.m40486a(constraintSet2);
            this.f1988j.put(i, -1);
        }
    }

    /* renamed from: a */
    public void m41059a(Transition transition) {
        this.f1981c = transition;
        Transition transition2 = this.f1981c;
        if (transition2 != null && transition2.f2010l != null) {
            this.f1981c.f2010l.m40962a(this.f1995q);
        }
    }

    /* renamed from: a */
    public void m41060a(MotionLayout motionLayout, int i) {
        Iterator<Transition> it = this.f1983e.iterator();
        while (it.hasNext()) {
            Transition next = it.next();
            if (next.f2011m.size() > 0) {
                Iterator it2 = next.f2011m.iterator();
                while (it2.hasNext()) {
                    ((Transition.TransitionOnClick) it2.next()).m40998a(motionLayout);
                }
            }
        }
        Iterator<Transition> it3 = this.f1985g.iterator();
        while (it3.hasNext()) {
            Transition next2 = it3.next();
            if (next2.f2011m.size() > 0) {
                Iterator it4 = next2.f2011m.iterator();
                while (it4.hasNext()) {
                    ((Transition.TransitionOnClick) it4.next()).m40998a(motionLayout);
                }
            }
        }
        Iterator<Transition> it5 = this.f1983e.iterator();
        while (it5.hasNext()) {
            Transition next3 = it5.next();
            if (next3.f2011m.size() > 0) {
                Iterator it6 = next3.f2011m.iterator();
                while (it6.hasNext()) {
                    ((Transition.TransitionOnClick) it6.next()).m40997a(motionLayout, i, next3);
                }
            }
        }
        Iterator<Transition> it7 = this.f1985g.iterator();
        while (it7.hasNext()) {
            Transition next4 = it7.next();
            if (next4.f2011m.size() > 0) {
                Iterator it8 = next4.f2011m.iterator();
                while (it8.hasNext()) {
                    ((Transition.TransitionOnClick) it8.next()).m40997a(motionLayout, i, next4);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m41052b(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0220R.styleable.MotionScene);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == C0220R.styleable.MotionScene_defaultDuration) {
                this.f1990l = obtainStyledAttributes.getInt(index, this.f1990l);
            } else if (index == C0220R.styleable.MotionScene_layoutDuringTransition) {
                this.f1991m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public Transition m41069a(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.f1981c;
        }
        List<Transition> d = m41044d(i);
        float f3 = 0.0f;
        Transition transition = null;
        RectF rectF = new RectF();
        for (Transition transition2 : d) {
            if (!transition2.f2013o && transition2.f2010l != null) {
                transition2.f2010l.m40962a(this.f1995q);
                RectF b = transition2.f2010l.m40959b(this.f1979a, rectF);
                if (b == null || motionEvent == null || b.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF b2 = transition2.f2010l.m40959b(this.f1979a, rectF);
                    if (b2 == null || motionEvent == null || b2.contains(motionEvent.getX(), motionEvent.getY())) {
                        float a = transition2.f2010l.m40967a(f, f2) * (transition2.f2001c == i ? -1.0f : 1.1f);
                        if (a > f3) {
                            transition = transition2;
                            f3 = a;
                        }
                    }
                }
            }
        }
        return transition;
    }

    /* renamed from: b */
    public void m41054b(float f, float f2) {
        Transition transition = this.f1981c;
        if (transition != null && transition.f2010l != null) {
            this.f1981c.f2010l.m40957c(f, f2);
        }
    }

    /* renamed from: a */
    public void m41056a(boolean z) {
        this.f1995q = z;
        Transition transition = this.f1981c;
        if (transition != null && transition.f2010l != null) {
            this.f1981c.f2010l.m40962a(this.f1995q);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final void m41066a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        Transition transition = null;
        try {
            int eventType = xml.getEventType();
            while (true) {
                char c = 1;
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        String name = xml.getName();
                        if (this.f1989k) {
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
                                m41052b(context, xml);
                                continue;
                            case 1:
                                ArrayList<Transition> arrayList = this.f1983e;
                                Transition transition2 = new Transition(this, context, xml);
                                arrayList.add(transition2);
                                if (this.f1981c == null && !transition2.f2000b) {
                                    this.f1981c = transition2;
                                    if (!(this.f1981c == null || this.f1981c.f2010l == null)) {
                                        this.f1981c.f2010l.m40962a(this.f1995q);
                                    }
                                }
                                if (transition2.f2000b) {
                                    if (transition2.f2001c == -1) {
                                        this.f1984f = transition2;
                                    } else {
                                        this.f1985g.add(transition2);
                                    }
                                    this.f1983e.remove(transition2);
                                }
                                transition = transition2;
                                continue;
                            case 2:
                                if (transition == null) {
                                    String resourceEntryName = context.getResources().getResourceEntryName(i);
                                    int lineNumber = xml.getLineNumber();
                                    Log.v("MotionScene", " OnSwipe (" + resourceEntryName + ".xml:" + lineNumber + ")");
                                }
                                transition.f2010l = new TouchResponse(context, this.f1979a, xml);
                                continue;
                            case 3:
                                transition.m41026a(context, xml);
                                continue;
                            case 4:
                                this.f1980b = new StateSet(context, xml);
                                continue;
                            case 5:
                                m41064a(context, xml);
                                continue;
                            case 6:
                                transition.f2009k.add(new KeyFrames(context, xml));
                                continue;
                            default:
                                Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                                continue;
                        }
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
    public final int m41065a(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), VUserManagerService.ATTR_ID, context.getPackageName());
            if (this.f1989k) {
                PrintStream printStream = System.out;
                printStream.println("id getMap res = " + i);
            }
        } else {
            i = -1;
        }
        if (i != -1) {
            return i;
        }
        if (str != null && str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m41064a(android.content.Context r14, org.xmlpull.v1.XmlPullParser r15) {
        /*
            r13 = this;
            androidx.constraintlayout.widget.ConstraintSet r0 = new androidx.constraintlayout.widget.ConstraintSet
            r0.<init>()
            r1 = 0
            r0.m40484a(r1)
            int r2 = r15.getAttributeCount()
            r3 = -1
            r4 = 0
            r5 = -1
            r6 = -1
        L11:
            r7 = 1
            if (r4 >= r2) goto L77
            java.lang.String r8 = r15.getAttributeName(r4)
            java.lang.String r9 = r15.getAttributeValue(r4)
            boolean r10 = r13.f1989k
            if (r10 == 0) goto L36
            java.io.PrintStream r10 = java.lang.System.out
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "id string = "
            r11.append(r12)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r10.println(r11)
        L36:
            int r10 = r8.hashCode()
            r11 = -1496482599(0xffffffffa6cd7cd9, float:-1.4258573E-15)
            if (r10 == r11) goto L4e
            r11 = 3355(0xd1b, float:4.701E-42)
            if (r10 == r11) goto L44
            goto L58
        L44:
            java.lang.String r10 = "id"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L58
            r8 = 0
            goto L59
        L4e:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L58
            r8 = 1
            goto L59
        L58:
            r8 = -1
        L59:
            if (r8 == 0) goto L63
            if (r8 == r7) goto L5e
            goto L74
        L5e:
            int r6 = r13.m41065a(r14, r9)
            goto L74
        L63:
            int r5 = r13.m41065a(r14, r9)
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r13.f1987i
            java.lang.String r8 = m41057a(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r7.put(r8, r9)
        L74:
            int r4 = r4 + 1
            goto L11
        L77:
            if (r5 == r3) goto L91
            androidx.constraintlayout.motion.widget.MotionLayout r1 = r13.f1979a
            int r1 = r1.f1888V
            if (r1 == 0) goto L82
            r0.m40478b(r7)
        L82:
            r0.m40492a(r14, r15)
            if (r6 == r3) goto L8c
            android.util.SparseIntArray r14 = r13.f1988j
            r14.put(r5, r6)
        L8c:
            android.util.SparseArray<androidx.constraintlayout.widget.ConstraintSet> r14 = r13.f1986h
            r14.put(r5, r0)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionScene.m41064a(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: a */
    public ConstraintSet m41070a(int i) {
        return m41067a(i, -1, -1);
    }

    /* renamed from: a */
    public ConstraintSet m41067a(int i, int i2, int i3) {
        int a;
        if (this.f1989k) {
            PrintStream printStream = System.out;
            printStream.println("id " + i);
            PrintStream printStream2 = System.out;
            printStream2.println("size " + this.f1986h.size());
        }
        StateSet stateSet = this.f1980b;
        if (!(stateSet == null || (a = stateSet.m40447a(i, i2, i3)) == -1)) {
            i = a;
        }
        if (this.f1986h.get(i) != null) {
            return this.f1986h.get(i);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + Debug.m41361a(this.f1979a.getContext(), i) + " In MotionScene");
        SparseArray<ConstraintSet> sparseArray = this.f1986h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    /* renamed from: a */
    public void m41062a(MotionController motionController) {
        Transition transition = this.f1981c;
        if (transition == null) {
            Transition transition2 = this.f1984f;
            if (transition2 != null) {
                Iterator it = transition2.f2009k.iterator();
                while (it.hasNext()) {
                    ((KeyFrames) it.next()).m41267a(motionController);
                }
                return;
            }
            return;
        }
        Iterator it2 = transition.f2009k.iterator();
        while (it2.hasNext()) {
            ((KeyFrames) it2.next()).m41267a(motionController);
        }
    }

    /* renamed from: a */
    public void m41063a(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.MotionTracker motionTracker;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f1994p == null) {
            this.f1994p = this.f1979a.m41133k();
        }
        this.f1994p.mo41100a(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.f1996r = motionEvent.getRawX();
                this.f1997s = motionEvent.getRawY();
                this.f1992n = motionEvent;
                if (this.f1981c.f2010l != null) {
                    RectF a = this.f1981c.f2010l.m40963a(this.f1979a, rectF);
                    if (a == null || a.contains(this.f1992n.getX(), this.f1992n.getY())) {
                        RectF b = this.f1981c.f2010l.m40959b(this.f1979a, rectF);
                        if (b == null || b.contains(this.f1992n.getX(), this.f1992n.getY())) {
                            this.f1993o = false;
                        } else {
                            this.f1993o = true;
                        }
                        this.f1981c.f2010l.m40953e(this.f1996r, this.f1997s);
                        return;
                    }
                    this.f1992n = null;
                    return;
                }
                return;
            } else if (action == 2) {
                float rawY = motionEvent.getRawY() - this.f1997s;
                float rawX = motionEvent.getRawX() - this.f1996r;
                if ((rawX != 0.0d || rawY != 0.0d) && (motionEvent2 = this.f1992n) != null) {
                    Transition a2 = m41069a(i, rawX, rawY, motionEvent2);
                    if (a2 != null) {
                        motionLayout.setTransition(a2);
                        RectF b2 = this.f1981c.f2010l.m40959b(this.f1979a, rectF);
                        if (b2 != null && !b2.contains(this.f1992n.getX(), this.f1992n.getY())) {
                            z = true;
                        }
                        this.f1993o = z;
                        this.f1981c.f2010l.m40951f(this.f1996r, this.f1997s);
                    }
                } else {
                    return;
                }
            }
        }
        Transition transition = this.f1981c;
        if (!(transition == null || transition.f2010l == null || this.f1993o)) {
            this.f1981c.f2010l.m40964a(motionEvent, this.f1994p, i, this);
        }
        this.f1996r = motionEvent.getRawX();
        this.f1997s = motionEvent.getRawY();
        if (motionEvent.getAction() == 1 && (motionTracker = this.f1994p) != null) {
            motionTracker.mo41102a();
            this.f1994p = null;
            int i2 = motionLayout.f1858D;
            if (i2 != -1) {
                m41051b(motionLayout, i2);
            }
        }
    }

    /* renamed from: a */
    public float m41071a(float f, float f2) {
        Transition transition = this.f1981c;
        if (transition == null || transition.f2010l == null) {
            return 0.0f;
        }
        return this.f1981c.f2010l.m40960b(f, f2);
    }

    /* renamed from: a */
    public int m41072a() {
        Transition transition = this.f1981c;
        if (transition != null) {
            return transition.f2014p;
        }
        return -1;
    }

    /* renamed from: a */
    public void m41061a(MotionLayout motionLayout) {
        for (int i = 0; i < this.f1986h.size(); i++) {
            int keyAt = this.f1986h.keyAt(i);
            if (m41041e(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            } else {
                m41039f(keyAt);
            }
        }
        for (int i2 = 0; i2 < this.f1986h.size(); i2++) {
            this.f1986h.valueAt(i2).m40474d(motionLayout);
        }
    }

    /* renamed from: a */
    public static String m41057a(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }
}
