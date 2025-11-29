package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.p013a.ConstraintAnchor;
import java.util.ArrayList;

/* renamed from: android.support.constraint.a.a.p */
/* loaded from: classes.dex */
public class Snapshot {

    /* renamed from: a */
    private int f449a;

    /* renamed from: b */
    private int f450b;

    /* renamed from: c */
    private int f451c;

    /* renamed from: d */
    private int f452d;

    /* renamed from: e */
    private ArrayList<C0052a> f453e = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Snapshot.java */
    /* renamed from: android.support.constraint.a.a.p$a */
    /* loaded from: classes.dex */
    public static class C0052a {

        /* renamed from: a */
        private ConstraintAnchor f454a;

        /* renamed from: b */
        private ConstraintAnchor f455b;

        /* renamed from: c */
        private int f456c;

        /* renamed from: d */
        private ConstraintAnchor.EnumC0047b f457d;

        /* renamed from: e */
        private int f458e;

        public C0052a(ConstraintAnchor eVar) {
            this.f454a = eVar;
            this.f455b = eVar.m26069g();
            this.f456c = eVar.m26071e();
            this.f457d = eVar.m26070f();
            this.f458e = eVar.m26068h();
        }

        /* renamed from: a */
        public void m25923a(ConstraintWidget fVar) {
            this.f454a = fVar.mo25958a(this.f454a.m26072d());
            ConstraintAnchor eVar = this.f454a;
            if (eVar != null) {
                this.f455b = eVar.m26069g();
                this.f456c = this.f454a.m26071e();
                this.f457d = this.f454a.m26070f();
                this.f458e = this.f454a.m26068h();
                return;
            }
            this.f455b = null;
            this.f456c = 0;
            this.f457d = ConstraintAnchor.EnumC0047b.STRONG;
            this.f458e = 0;
        }

        /* renamed from: b */
        public void m25922b(ConstraintWidget fVar) {
            fVar.mo25958a(this.f454a.m26072d()).m26076a(this.f455b, this.f456c, this.f457d, this.f458e);
        }
    }

    public Snapshot(ConstraintWidget fVar) {
        this.f449a = fVar.m26009n();
        this.f450b = fVar.m26007o();
        this.f451c = fVar.m26005p();
        this.f452d = fVar.m26001r();
        ArrayList<ConstraintAnchor> C = fVar.mo25962C();
        int size = C.size();
        for (int i = 0; i < size; i++) {
            this.f453e.add(new C0052a(C.get(i)));
        }
    }

    /* renamed from: a */
    public void m25925a(ConstraintWidget fVar) {
        this.f449a = fVar.m26009n();
        this.f450b = fVar.m26007o();
        this.f451c = fVar.m26005p();
        this.f452d = fVar.m26001r();
        int size = this.f453e.size();
        for (int i = 0; i < size; i++) {
            this.f453e.get(i).m25923a(fVar);
        }
    }

    /* renamed from: b */
    public void m25924b(ConstraintWidget fVar) {
        fVar.m26020h(this.f449a);
        fVar.m26018i(this.f450b);
        fVar.m26016j(this.f451c);
        fVar.m26014k(this.f452d);
        int size = this.f453e.size();
        for (int i = 0; i < size; i++) {
            this.f453e.get(i).m25922b(fVar);
        }
    }
}
