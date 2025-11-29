package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.p017a.AlignHorizontallyReference;
import androidx.constraintlayout.solver.state.p017a.AlignVerticallyReference;
import androidx.constraintlayout.solver.state.p017a.BarrierReference;
import androidx.constraintlayout.solver.state.p017a.GuidelineReference;
import androidx.constraintlayout.solver.state.p017a.HorizontalChainReference;
import androidx.constraintlayout.solver.state.p017a.VerticalChainReference;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class State {

    /* renamed from: c */
    static final int f2877c = -1;

    /* renamed from: d */
    static final int f2878d = 0;

    /* renamed from: e */
    static final int f2879e = 1;

    /* renamed from: f */
    static final int f2880f = 2;

    /* renamed from: g */
    public static final Integer f2881g = 0;

    /* renamed from: a */
    protected HashMap<Object, Reference> f2882a = new HashMap<>();

    /* renamed from: b */
    protected HashMap<Object, HelperReference> f2883b = new HashMap<>();

    /* renamed from: h */
    public final ConstraintReference f2884h = new ConstraintReference(this);

    /* renamed from: i */
    private int f2885i = 0;

    /* loaded from: classes.dex */
    public enum Chain {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    /* loaded from: classes.dex */
    public enum Constraint {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BASELINE_TO_BASELINE,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY
    }

    /* loaded from: classes.dex */
    public enum Direction {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* loaded from: classes.dex */
    public enum Helper {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        FLOW
    }

    public State() {
        this.f2882a.put(f2881g, this.f2884h);
    }

    /* renamed from: a */
    public void m41292a() {
        this.f2883b.clear();
    }

    /* renamed from: a */
    public int m41289a(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* renamed from: b */
    public ConstraintReference m41281b(Object obj) {
        return new ConstraintReference(this);
    }

    /* renamed from: a */
    public State m41291a(Dimension dimension) {
        return m41278c(dimension);
    }

    /* renamed from: b */
    public State m41282b(Dimension dimension) {
        return m41275d(dimension);
    }

    /* renamed from: c */
    public State m41278c(Dimension dimension) {
        this.f2884h.m41259c(dimension);
        return this;
    }

    /* renamed from: d */
    public State m41275d(Dimension dimension) {
        this.f2884h.m41255d(dimension);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Reference m41277c(Object obj) {
        return this.f2882a.get(obj);
    }

    /* renamed from: d */
    public ConstraintReference m41274d(Object obj) {
        Reference cVar = this.f2882a.get(obj);
        if (cVar == null) {
            cVar = m41281b(obj);
            this.f2882a.put(obj, cVar);
            cVar.mo41182a(obj);
        }
        if (cVar instanceof ConstraintReference) {
            return (ConstraintReference) cVar;
        }
        return null;
    }

    /* renamed from: c */
    private String m41279c() {
        StringBuilder sb = new StringBuilder();
        sb.append("__HELPER_KEY_");
        int i = this.f2885i;
        this.f2885i = i + 1;
        sb.append(i);
        sb.append("__");
        return sb.toString();
    }

    /* renamed from: a */
    public HelperReference m41286a(Object obj, Helper helper) {
        if (obj == null) {
            obj = m41279c();
        }
        HelperReference bVar = this.f2883b.get(obj);
        if (bVar == null) {
            switch (helper) {
                case HORIZONTAL_CHAIN:
                    bVar = new HorizontalChainReference(this);
                    break;
                case VERTICAL_CHAIN:
                    bVar = new VerticalChainReference(this);
                    break;
                case ALIGN_HORIZONTALLY:
                    bVar = new AlignHorizontallyReference(this);
                    break;
                case ALIGN_VERTICALLY:
                    bVar = new AlignVerticallyReference(this);
                    break;
                case BARRIER:
                    bVar = new BarrierReference(this);
                    break;
                default:
                    bVar = new HelperReference(this, helper);
                    break;
            }
            this.f2883b.put(obj, bVar);
        }
        return bVar;
    }

    /* renamed from: e */
    public GuidelineReference m41272e(Object obj) {
        return m41288a(obj, 0);
    }

    /* renamed from: f */
    public GuidelineReference m41271f(Object obj) {
        return m41288a(obj, 1);
    }

    /* renamed from: a */
    public GuidelineReference m41288a(Object obj, int i) {
        Reference cVar = this.f2882a.get(obj);
        GuidelineReference eVar = cVar;
        if (cVar == null) {
            GuidelineReference eVar2 = new GuidelineReference(this);
            eVar2.m41201a(i);
            eVar2.mo41182a(obj);
            this.f2882a.put(obj, eVar2);
            eVar = eVar2;
        }
        return (GuidelineReference) eVar;
    }

    /* renamed from: a */
    public BarrierReference m41287a(Object obj, Direction direction) {
        BarrierReference cVar = (BarrierReference) m41286a(obj, Helper.BARRIER);
        cVar.m41208a(direction);
        return cVar;
    }

    /* renamed from: a */
    public VerticalChainReference m41284a(Object... objArr) {
        VerticalChainReference gVar = (VerticalChainReference) m41286a((Object) null, Helper.VERTICAL_CHAIN);
        gVar.m41187a(objArr);
        return gVar;
    }

    /* renamed from: b */
    public HorizontalChainReference m41280b(Object... objArr) {
        HorizontalChainReference fVar = (HorizontalChainReference) m41286a((Object) null, Helper.HORIZONTAL_CHAIN);
        fVar.m41187a(objArr);
        return fVar;
    }

    /* renamed from: c */
    public AlignHorizontallyReference m41276c(Object... objArr) {
        AlignHorizontallyReference aVar = (AlignHorizontallyReference) m41286a((Object) null, Helper.ALIGN_HORIZONTALLY);
        aVar.m41187a(objArr);
        return aVar;
    }

    /* renamed from: d */
    public AlignVerticallyReference m41273d(Object... objArr) {
        AlignVerticallyReference bVar = (AlignVerticallyReference) m41286a((Object) null, Helper.ALIGN_VERTICALLY);
        bVar.m41187a(objArr);
        return bVar;
    }

    /* renamed from: b */
    public void m41283b() {
        for (Object obj : this.f2882a.keySet()) {
            m41274d(obj).m41262b(obj);
        }
    }

    /* renamed from: a */
    public void m41285a(Object obj, Object obj2) {
        m41274d(obj).m41262b(obj2);
    }

    /* renamed from: a */
    public void m41290a(ConstraintWidgetContainer dVar) {
        dVar.m40750aA();
        this.f2884h.m41230p().m41312a(this, dVar, 0);
        this.f2884h.m41228q().m41312a(this, dVar, 1);
        for (Object obj : this.f2883b.keySet()) {
            HelperWidget b = this.f2883b.get(obj).mo41186b();
            if (b != null) {
                Reference cVar = this.f2882a.get(obj);
                if (cVar == null) {
                    cVar = m41274d(obj);
                }
                cVar.mo41183a((ConstraintWidget) b);
            }
        }
        for (Object obj2 : this.f2882a.keySet()) {
            Reference cVar2 = this.f2882a.get(obj2);
            if (cVar2 != this.f2884h) {
                ConstraintWidget c = cVar2.mo41181c();
                c.m41100a_(null);
                if (cVar2 instanceof GuidelineReference) {
                    cVar2.mo41180s();
                }
                dVar.m40746b(c);
            } else {
                cVar2.mo41183a((ConstraintWidget) dVar);
            }
        }
        for (Object obj3 : this.f2883b.keySet()) {
            HelperReference bVar = this.f2883b.get(obj3);
            if (bVar.mo41186b() != null) {
                Iterator<Object> it = bVar.f2963c.iterator();
                while (it.hasNext()) {
                    bVar.mo41186b().mo40786a(this.f2882a.get(it.next()).mo41181c());
                }
                bVar.mo41185c();
            }
        }
        for (Object obj4 : this.f2882a.keySet()) {
            this.f2882a.get(obj4).mo41180s();
        }
    }
}
