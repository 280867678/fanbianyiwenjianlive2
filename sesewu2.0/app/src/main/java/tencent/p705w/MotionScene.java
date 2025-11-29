package tencent.p705w;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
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
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintSet;
import tencent.p020a0.StateSet;
import tencent.p581s.C5249a;
import tencent.p583s1.outline;
import tencent.p674v.Easing;

/* renamed from: tencent.w.p */
/* loaded from: classes.dex */
public class MotionScene {

    /* renamed from: a */
    public final MotionLayout f23007a;

    /* renamed from: b */
    public StateSet f23008b;

    /* renamed from: c */
    public C6002b f23009c;

    /* renamed from: e */
    public C6002b f23011e;

    /* renamed from: l */
    public MotionEvent f23018l;

    /* renamed from: n */
    public MotionLayout.AbstractC0092e f23020n;

    /* renamed from: o */
    public boolean f23021o;

    /* renamed from: p */
    public float f23022p;

    /* renamed from: q */
    public float f23023q;

    /* renamed from: d */
    public ArrayList<C6002b> f23010d = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<C6002b> f23012f = new ArrayList<>();

    /* renamed from: g */
    public SparseArray<ConstraintSet> f23013g = new SparseArray<>();

    /* renamed from: h */
    public HashMap<String, Integer> f23014h = new HashMap<>();

    /* renamed from: i */
    public SparseIntArray f23015i = new SparseIntArray();

    /* renamed from: j */
    public int f23016j = 400;

    /* renamed from: k */
    public int f23017k = 0;

    /* renamed from: m */
    public boolean f23019m = false;

    /* compiled from: MotionScene.java */
    /* renamed from: tencent.w.p$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationInterpolatorC6001a implements Interpolator {

        /* renamed from: a */
        public final /* synthetic */ Easing f23024a;

        public animationInterpolatorC6001a(MotionScene pVar, Easing cVar) {
            this.f23024a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.f23024a.mo2975a(f);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public MotionScene(Context context, MotionLayout motionLayout, int i) {
        int eventType;
        C6002b bVar = null;
        this.f23008b = null;
        this.f23009c = null;
        this.f23011e = null;
        this.f23007a = motionLayout;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            eventType = xml.getEventType();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        while (true) {
            char c = 1;
            if (eventType != 1) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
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
                            m1997k(context, xml);
                            continue;
                        case 1:
                            ArrayList<C6002b> arrayList = this.f23010d;
                            C6002b bVar2 = new C6002b(this, context, xml);
                            arrayList.add(bVar2);
                            if (this.f23009c == null && !bVar2.f23026b) {
                                this.f23009c = bVar2;
                                C6033u uVar = bVar2.f23036l;
                                if (uVar != null) {
                                    uVar.m1980b(this.f23021o);
                                }
                            }
                            if (bVar2.f23026b) {
                                if (bVar2.f23027c == -1) {
                                    this.f23011e = bVar2;
                                } else {
                                    this.f23012f.add(bVar2);
                                }
                                this.f23010d.remove(bVar2);
                            }
                            bVar = bVar2;
                            continue;
                        case 2:
                            if (bVar == null) {
                                Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i) + ".xml:" + xml.getLineNumber() + ")");
                            }
                            bVar.f23036l = new C6033u(context, this.f23007a, xml);
                            continue;
                        case 3:
                            bVar.f23037m.add(new C6002b.View$OnClickListenerC6003a(context, bVar, xml));
                            continue;
                        case 4:
                            this.f23008b = new StateSet(context, xml);
                            continue;
                        case 5:
                            m1998j(context, xml);
                            continue;
                        case 6:
                            bVar.f23035k.add(new KeyFrames(context, xml));
                            continue;
                        default:
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            continue;
                    }
                }
                eventType = xml.next();
            } else {
                this.f23013g.put(R.id.motion_base, new ConstraintSet());
                this.f23014h.put("motion_base", Integer.valueOf((int) R.id.motion_base));
                return;
            }
        }
    }

    /* renamed from: a */
    public boolean m2007a(MotionLayout motionLayout, int i) {
        MotionLayout.EnumC0096i iVar = MotionLayout.EnumC0096i.FINISHED;
        MotionLayout.EnumC0096i iVar2 = MotionLayout.EnumC0096i.MOVING;
        MotionLayout.EnumC0096i iVar3 = MotionLayout.EnumC0096i.SETUP;
        if (this.f23020n != null) {
            return false;
        }
        Iterator<C6002b> it = this.f23010d.iterator();
        while (it.hasNext()) {
            C6002b next = it.next();
            int i2 = next.f23038n;
            if (i2 != 0) {
                if (i == next.f23028d && (i2 == 4 || i2 == 2)) {
                    motionLayout.setState(iVar);
                    motionLayout.setTransition(next);
                    if (next.f23038n == 4) {
                        motionLayout.m12422s(1.0f);
                        motionLayout.setState(iVar3);
                        motionLayout.setState(iVar2);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m12421t(true);
                        motionLayout.setState(iVar3);
                        motionLayout.setState(iVar2);
                        motionLayout.setState(iVar);
                    }
                    return true;
                } else if (i == next.f23027c && (i2 == 3 || i2 == 1)) {
                    motionLayout.setState(iVar);
                    motionLayout.setTransition(next);
                    if (next.f23038n == 3) {
                        motionLayout.m12422s(0.0f);
                        motionLayout.setState(iVar3);
                        motionLayout.setState(iVar2);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m12421t(true);
                        motionLayout.setState(iVar3);
                        motionLayout.setState(iVar2);
                        motionLayout.setState(iVar);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public ConstraintSet m2006b(int i) {
        int a;
        StateSet gVar = this.f23008b;
        if (!(gVar == null || (a = gVar.m9928a(i, -1, -1)) == -1)) {
            i = a;
        }
        if (this.f23013g.get(i) != null) {
            return this.f23013g.get(i);
        }
        StringBuilder T = outline.m3646T("Warning could not find ConstraintSet id/");
        T.append(C5249a.m3672c(this.f23007a.getContext(), i));
        T.append(" In MotionScene");
        Log.e("MotionScene", T.toString());
        SparseArray<ConstraintSet> sparseArray = this.f23013g;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    /* renamed from: c */
    public int m2005c() {
        C6002b bVar = this.f23009c;
        if (bVar != null) {
            return bVar.f23032h;
        }
        return this.f23016j;
    }

    /* renamed from: d */
    public int m2004d() {
        C6002b bVar = this.f23009c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f23027c;
    }

    /* renamed from: e */
    public final int m2003e(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            i = -1;
        }
        if (i != -1) {
            return i;
        }
        if (str.length() > 1) {
            return Integer.parseInt(str.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return i;
    }

    /* renamed from: f */
    public Interpolator m2002f() {
        C6002b bVar = this.f23009c;
        int i = bVar.f23029e;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this.f23007a.getContext(), this.f23009c.f23031g);
        }
        if (i == -1) {
            return new animationInterpolatorC6001a(this, Easing.m2976c(bVar.f23030f));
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
        if (i != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    /* renamed from: g */
    public void m2001g(MotionController mVar) {
        C6002b bVar = this.f23009c;
        if (bVar == null) {
            C6002b bVar2 = this.f23011e;
            if (bVar2 != null) {
                Iterator<KeyFrames> it = bVar2.f23035k.iterator();
                while (it.hasNext()) {
                    it.next().m2028a(mVar);
                }
                return;
            }
            return;
        }
        Iterator<KeyFrames> it2 = bVar.f23035k.iterator();
        while (it2.hasNext()) {
            it2.next().m2028a(mVar);
        }
    }

    /* renamed from: h */
    public float m2000h() {
        C6033u uVar;
        C6002b bVar = this.f23009c;
        if (bVar == null || (uVar = bVar.f23036l) == null) {
            return 0.0f;
        }
        return uVar.f23087q;
    }

    /* renamed from: i */
    public int m1999i() {
        C6002b bVar = this.f23009c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f23028d;
    }

    /* renamed from: j */
    public final void m1998j(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet cVar = new ConstraintSet();
        cVar.f5157b = false;
        int attributeCount = xmlPullParser.getAttributeCount();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            attributeName.hashCode();
            if (attributeName.equals("deriveConstraintsFrom")) {
                i2 = m2003e(context, attributeValue);
            } else if (attributeName.equals("id")) {
                i = m2003e(context, attributeValue);
                HashMap<String, Integer> hashMap = this.f23014h;
                int indexOf = attributeValue.indexOf(47);
                if (indexOf >= 0) {
                    attributeValue = attributeValue.substring(indexOf + 1);
                }
                hashMap.put(attributeValue, Integer.valueOf(i));
            }
        }
        if (i != -1) {
            int i4 = this.f23007a.f560W;
            cVar.m9940i(context, xmlPullParser);
            if (i2 != -1) {
                this.f23015i.put(i, i2);
            }
            this.f23013g.put(i, cVar);
        }
    }

    /* renamed from: k */
    public final void m1997k(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5271q);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f23016j = obtainStyledAttributes.getInt(index, this.f23016j);
            } else if (index == 1) {
                this.f23017k = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: l */
    public final void m1996l(int i) {
        int i2 = this.f23015i.get(i);
        if (i2 > 0) {
            m1996l(this.f23015i.get(i));
            ConstraintSet cVar = this.f23013g.get(i);
            ConstraintSet cVar2 = this.f23013g.get(i2);
            if (cVar2 == null) {
                StringBuilder T = outline.m3646T("ERROR! invalid deriveConstraintsFrom: @id/");
                T.append(C5249a.m3672c(this.f23007a.getContext(), i2));
                Log.e("MotionScene", T.toString());
                return;
            }
            Objects.requireNonNull(cVar);
            for (Integer num : cVar2.f5158c.keySet()) {
                int intValue = num.intValue();
                ConstraintSet.C0814a aVar = cVar2.f5158c.get(num);
                if (!cVar.f5158c.containsKey(Integer.valueOf(intValue))) {
                    cVar.f5158c.put(Integer.valueOf(intValue), new ConstraintSet.C0814a());
                }
                ConstraintSet.C0814a aVar2 = cVar.f5158c.get(Integer.valueOf(intValue));
                ConstraintSet.C0815b bVar = aVar2.f5162d;
                if (!bVar.f5194b) {
                    bVar.m9936a(aVar.f5162d);
                }
                ConstraintSet.C0817d dVar = aVar2.f5160b;
                if (!dVar.f5236a) {
                    dVar.m9932a(aVar.f5160b);
                }
                ConstraintSet.C0818e eVar = aVar2.f5163e;
                if (!eVar.f5242a) {
                    eVar.m9930a(aVar.f5163e);
                }
                ConstraintSet.C0816c cVar3 = aVar2.f5161c;
                if (!cVar3.f5229a) {
                    cVar3.m9934a(aVar.f5161c);
                }
                for (String str : aVar.f5164f.keySet()) {
                    if (!aVar2.f5164f.containsKey(str)) {
                        aVar2.f5164f.put(str, aVar.f5164f.get(str));
                    }
                }
            }
            this.f23015i.put(i, -1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
        if (r2 != (-1)) goto L11;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1995m(int r8, int r9) {
        /*
            r7 = this;
            tencent.a0.g r0 = r7.f23008b
            r1 = -1
            if (r0 == 0) goto L16
            int r0 = r0.m9928a(r8, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r8
        Ld:
            tencent.a0.g r2 = r7.f23008b
            int r2 = r2.m9928a(r9, r1, r1)
            if (r2 == r1) goto L17
            goto L18
        L16:
            r0 = r8
        L17:
            r2 = r9
        L18:
            java.util.ArrayList<tencent.w.p$b> r3 = r7.f23010d
            java.util.Iterator r3 = r3.iterator()
        L1e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r4 = r3.next()
            tencent.w.p$b r4 = (tencent.p705w.MotionScene.C6002b) r4
            int r5 = r4.f23027c
            if (r5 != r2) goto L32
            int r6 = r4.f23028d
            if (r6 == r0) goto L38
        L32:
            if (r5 != r9) goto L1e
            int r5 = r4.f23028d
            if (r5 != r8) goto L1e
        L38:
            r7.f23009c = r4
            tencent.w.u r8 = r4.f23036l
            if (r8 == 0) goto L43
            boolean r9 = r7.f23021o
            r8.m1980b(r9)
        L43:
            return
        L44:
            tencent.w.p$b r8 = r7.f23011e
            java.util.ArrayList<tencent.w.p$b> r3 = r7.f23012f
            java.util.Iterator r3 = r3.iterator()
        L4c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5e
            java.lang.Object r4 = r3.next()
            tencent.w.p$b r4 = (tencent.p705w.MotionScene.C6002b) r4
            int r5 = r4.f23027c
            if (r5 != r9) goto L4c
            r8 = r4
            goto L4c
        L5e:
            tencent.w.p$b r9 = new tencent.w.p$b
            r9.<init>(r7, r8)
            r9.f23028d = r0
            r9.f23027c = r2
            if (r0 == r1) goto L6e
            java.util.ArrayList<tencent.w.p$b> r8 = r7.f23010d
            r8.add(r9)
        L6e:
            r7.f23009c = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p705w.MotionScene.m1995m(int, int):void");
    }

    /* renamed from: n */
    public boolean m1994n() {
        Iterator<C6002b> it = this.f23010d.iterator();
        while (it.hasNext()) {
            if (it.next().f23036l != null) {
                return true;
            }
        }
        C6002b bVar = this.f23009c;
        return (bVar == null || bVar.f23036l == null) ? false : true;
    }

    /* compiled from: MotionScene.java */
    /* renamed from: tencent.w.p$b */
    /* loaded from: classes.dex */
    public static class C6002b {

        /* renamed from: a */
        public int f23025a;

        /* renamed from: b */
        public boolean f23026b;

        /* renamed from: c */
        public int f23027c;

        /* renamed from: d */
        public int f23028d;

        /* renamed from: e */
        public int f23029e;

        /* renamed from: f */
        public String f23030f;

        /* renamed from: g */
        public int f23031g;

        /* renamed from: h */
        public int f23032h;

        /* renamed from: i */
        public float f23033i;

        /* renamed from: j */
        public final MotionScene f23034j;

        /* renamed from: k */
        public ArrayList<KeyFrames> f23035k;

        /* renamed from: l */
        public C6033u f23036l;

        /* renamed from: m */
        public ArrayList<View$OnClickListenerC6003a> f23037m;

        /* renamed from: n */
        public int f23038n;

        /* renamed from: o */
        public boolean f23039o;

        /* renamed from: p */
        public int f23040p;

        /* renamed from: q */
        public int f23041q;

        /* renamed from: r */
        public int f23042r;

        /* compiled from: MotionScene.java */
        /* renamed from: tencent.w.p$b$a */
        /* loaded from: classes.dex */
        public static class View$OnClickListenerC6003a implements View.OnClickListener {

            /* renamed from: a */
            public final C6002b f23043a;

            /* renamed from: b */
            public int f23044b;

            /* renamed from: c */
            public int f23045c;

            public View$OnClickListenerC6003a(Context context, C6002b bVar, XmlPullParser xmlPullParser) {
                this.f23044b = -1;
                this.f23045c = 17;
                this.f23043a = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5273s);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == 1) {
                        this.f23044b = obtainStyledAttributes.getResourceId(index, this.f23044b);
                    } else if (index == 0) {
                        this.f23045c = obtainStyledAttributes.getInt(index, this.f23045c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View] */
            /* renamed from: a */
            public void m1993a(MotionLayout motionLayout, int i, C6002b bVar) {
                int i2 = this.f23044b;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 == null) {
                    StringBuilder T = outline.m3646T("OnClick could not find id ");
                    T.append(this.f23044b);
                    Log.e("MotionScene", T.toString());
                    return;
                }
                int i3 = bVar.f23028d;
                int i4 = bVar.f23027c;
                if (i3 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                int i5 = this.f23045c;
                int i6 = i5 & 1;
                boolean z = false;
                boolean z2 = (i6 != 0 && i == i3) | (i6 != 0 && i == i3) | ((i5 & 256) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
                if ((i5 & RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 && i == i4) {
                    z = true;
                }
                if (z2 || z) {
                    motionLayout2.setOnClickListener(this);
                }
            }

            /* renamed from: b */
            public void m1992b(MotionLayout motionLayout) {
                int i = this.f23044b;
                if (i != -1) {
                    View findViewById = motionLayout.findViewById(i);
                    if (findViewById == null) {
                        StringBuilder T = outline.m3646T(" (*)  could not find id ");
                        T.append(this.f23044b);
                        Log.e("MotionScene", T.toString());
                        return;
                    }
                    findViewById.setOnClickListener(null);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C6002b bVar = this.f23043a;
                MotionScene pVar = bVar.f23034j;
                MotionLayout motionLayout = pVar.f23007a;
                if (motionLayout.f594z) {
                    if (bVar.f23028d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m12423E(this.f23043a.f23027c);
                            return;
                        }
                        C6002b bVar2 = this.f23043a;
                        C6002b bVar3 = new C6002b(bVar2.f23034j, bVar2);
                        bVar3.f23028d = currentState;
                        bVar3.f23027c = this.f23043a.f23027c;
                        motionLayout.setTransition(bVar3);
                        motionLayout.m12422s(1.0f);
                        return;
                    }
                    C6002b bVar4 = pVar.f23009c;
                    int i = this.f23045c;
                    boolean z = false;
                    boolean z2 = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    boolean z3 = ((i & 16) == 0 && (i & RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT) == 0) ? false : true;
                    if (z2 && z3) {
                        if (bVar4 != bVar) {
                            motionLayout.setTransition(bVar);
                        }
                        if (motionLayout.getCurrentState() == motionLayout.getEndState() || motionLayout.getProgress() > 0.5f) {
                            z2 = false;
                        } else {
                            z3 = false;
                        }
                    }
                    C6002b bVar5 = this.f23043a;
                    if (bVar5 != bVar4) {
                        int i2 = bVar5.f23027c;
                        int i3 = bVar5.f23028d;
                        if (i3 != -1) {
                        }
                    }
                    z = true;
                    if (!z) {
                        return;
                    }
                    if (z2 && (this.f23045c & 1) != 0) {
                        motionLayout.setTransition(bVar5);
                        motionLayout.m12422s(1.0f);
                    } else if (z3 && (this.f23045c & 16) != 0) {
                        motionLayout.setTransition(bVar5);
                        motionLayout.m12422s(0.0f);
                    } else if (z2 && (this.f23045c & 256) != 0) {
                        motionLayout.setTransition(bVar5);
                        motionLayout.setProgress(1.0f);
                    } else if (z3 && (this.f23045c & RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT) != 0) {
                        motionLayout.setTransition(bVar5);
                        motionLayout.setProgress(0.0f);
                    }
                }
            }
        }

        public C6002b(MotionScene pVar, C6002b bVar) {
            this.f23025a = -1;
            this.f23026b = false;
            this.f23027c = -1;
            this.f23028d = -1;
            this.f23029e = 0;
            this.f23030f = null;
            this.f23031g = -1;
            this.f23032h = 400;
            this.f23033i = 0.0f;
            this.f23035k = new ArrayList<>();
            this.f23036l = null;
            this.f23037m = new ArrayList<>();
            this.f23038n = 0;
            this.f23039o = false;
            this.f23040p = -1;
            this.f23041q = 0;
            this.f23042r = 0;
            this.f23034j = pVar;
            if (bVar != null) {
                this.f23040p = bVar.f23040p;
                this.f23029e = bVar.f23029e;
                this.f23030f = bVar.f23030f;
                this.f23031g = bVar.f23031g;
                this.f23032h = bVar.f23032h;
                this.f23035k = bVar.f23035k;
                this.f23033i = bVar.f23033i;
                this.f23041q = bVar.f23041q;
            }
        }

        public C6002b(MotionScene pVar, Context context, XmlPullParser xmlPullParser) {
            this.f23025a = -1;
            this.f23026b = false;
            this.f23027c = -1;
            this.f23028d = -1;
            this.f23029e = 0;
            this.f23030f = null;
            this.f23031g = -1;
            this.f23032h = 400;
            this.f23033i = 0.0f;
            this.f23035k = new ArrayList<>();
            this.f23036l = null;
            this.f23037m = new ArrayList<>();
            this.f23038n = 0;
            this.f23039o = false;
            this.f23040p = -1;
            this.f23041q = 0;
            this.f23042r = 0;
            this.f23032h = pVar.f23016j;
            this.f23041q = pVar.f23017k;
            this.f23034j = pVar;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5279y);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 2) {
                    this.f23027c = obtainStyledAttributes.getResourceId(index, this.f23027c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f23027c))) {
                        ConstraintSet cVar = new ConstraintSet();
                        cVar.m9941h(context, this.f23027c);
                        pVar.f23013g.append(this.f23027c, cVar);
                    }
                } else if (index == 3) {
                    this.f23028d = obtainStyledAttributes.getResourceId(index, this.f23028d);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f23028d))) {
                        ConstraintSet cVar2 = new ConstraintSet();
                        cVar2.m9941h(context, this.f23028d);
                        pVar.f23013g.append(this.f23028d, cVar2);
                    }
                } else if (index == 6) {
                    int i2 = obtainStyledAttributes.peekValue(index).type;
                    if (i2 == 1) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                        this.f23031g = resourceId;
                        if (resourceId != -1) {
                            this.f23029e = -2;
                        }
                    } else if (i2 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f23030f = string;
                        if (string.indexOf("/") > 0) {
                            this.f23031g = obtainStyledAttributes.getResourceId(index, -1);
                            this.f23029e = -2;
                        } else {
                            this.f23029e = -1;
                        }
                    } else {
                        this.f23029e = obtainStyledAttributes.getInteger(index, this.f23029e);
                    }
                } else if (index == 4) {
                    this.f23032h = obtainStyledAttributes.getInt(index, this.f23032h);
                } else if (index == 8) {
                    this.f23033i = obtainStyledAttributes.getFloat(index, this.f23033i);
                } else if (index == 1) {
                    this.f23038n = obtainStyledAttributes.getInteger(index, this.f23038n);
                } else if (index == 0) {
                    this.f23025a = obtainStyledAttributes.getResourceId(index, this.f23025a);
                } else if (index == 9) {
                    this.f23039o = obtainStyledAttributes.getBoolean(index, this.f23039o);
                } else if (index == 7) {
                    this.f23040p = obtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f23041q = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f23042r = obtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.f23028d == -1) {
                this.f23026b = true;
            }
            obtainStyledAttributes.recycle();
        }
    }
}
