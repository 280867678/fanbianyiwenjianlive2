package tencent.p798z;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.ConstraintWidgetContainer;

/* renamed from: tencent.z.b */
/* loaded from: classes.dex */
public class BasicMeasure {

    /* renamed from: a */
    public final ArrayList<ConstraintWidget> f26766a = new ArrayList<>();

    /* renamed from: b */
    public C7114a f26767b = new C7114a();

    /* renamed from: c */
    public ConstraintWidgetContainer f26768c;

    /* compiled from: BasicMeasure.java */
    /* renamed from: tencent.z.b$a */
    /* loaded from: classes.dex */
    public static class C7114a {

        /* renamed from: a */
        public ConstraintWidget.EnumC6848a f26769a;

        /* renamed from: b */
        public ConstraintWidget.EnumC6848a f26770b;

        /* renamed from: c */
        public int f26771c;

        /* renamed from: d */
        public int f26772d;

        /* renamed from: e */
        public int f26773e;

        /* renamed from: f */
        public int f26774f;

        /* renamed from: g */
        public int f26775g;

        /* renamed from: h */
        public boolean f26776h;

        /* renamed from: i */
        public boolean f26777i;

        /* renamed from: j */
        public boolean f26778j;
    }

    /* compiled from: BasicMeasure.java */
    /* renamed from: tencent.z.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC7115b {
    }

    public BasicMeasure(ConstraintWidgetContainer eVar) {
        this.f26768c = eVar;
    }

    /* renamed from: a */
    public final boolean m473a(AbstractC7115b bVar, ConstraintWidget dVar, boolean z) {
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.FIXED;
        this.f26767b.f26769a = dVar.m1158o();
        this.f26767b.f26770b = dVar.m1154s();
        this.f26767b.f26771c = dVar.m1153t();
        this.f26767b.f26772d = dVar.m1159n();
        C7114a aVar2 = this.f26767b;
        aVar2.f26777i = false;
        aVar2.f26778j = z;
        ConstraintWidget.EnumC6848a aVar3 = aVar2.f26769a;
        ConstraintWidget.EnumC6848a aVar4 = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        boolean z2 = aVar3 == aVar4;
        boolean z3 = aVar2.f26770b == aVar4;
        boolean z4 = z2 && dVar.f25666P > 0.0f;
        boolean z5 = z3 && dVar.f25666P > 0.0f;
        if (z4 && dVar.f25699l[0] == 4) {
            aVar2.f26769a = aVar;
        }
        if (z5 && dVar.f25699l[1] == 4) {
            aVar2.f26770b = aVar;
        }
        ((ConstraintLayout.C0104b) bVar).m12366a(dVar, aVar2);
        dVar.m1166I(this.f26767b.f26773e);
        dVar.m1171D(this.f26767b.f26774f);
        C7114a aVar5 = this.f26767b;
        dVar.f25725y = aVar5.f26776h;
        dVar.m1172C(aVar5.f26775g);
        C7114a aVar6 = this.f26767b;
        aVar6.f26778j = false;
        return aVar6.f26777i;
    }

    /* renamed from: b */
    public final void m472b(ConstraintWidgetContainer eVar, int i, int i2) {
        int i3 = eVar.f25675Y;
        int i4 = eVar.f25676Z;
        eVar.m1168G(0);
        eVar.m1169F(0);
        eVar.f25664N = i;
        int i5 = eVar.f25675Y;
        if (i < i5) {
            eVar.f25664N = i5;
        }
        eVar.f25665O = i2;
        int i6 = eVar.f25676Z;
        if (i2 < i6) {
            eVar.f25665O = i6;
        }
        eVar.m1168G(i3);
        eVar.m1169F(i4);
        this.f26768c.mo1118L();
    }
}
