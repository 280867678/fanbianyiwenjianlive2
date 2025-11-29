package tencent.p768y0;

import java.util.ArrayList;
import tencent.p052b1.Lifecycle;

/* renamed from: tencent.y0.j0 */
/* loaded from: classes.dex */
public abstract class FragmentTransaction {

    /* renamed from: b */
    public int f25944b;

    /* renamed from: c */
    public int f25945c;

    /* renamed from: d */
    public int f25946d;

    /* renamed from: e */
    public int f25947e;

    /* renamed from: f */
    public int f25948f;

    /* renamed from: g */
    public boolean f25949g;

    /* renamed from: h */
    public String f25950h;

    /* renamed from: i */
    public int f25951i;

    /* renamed from: j */
    public CharSequence f25952j;

    /* renamed from: k */
    public int f25953k;

    /* renamed from: l */
    public CharSequence f25954l;

    /* renamed from: m */
    public ArrayList<String> f25955m;

    /* renamed from: n */
    public ArrayList<String> f25956n;

    /* renamed from: a */
    public ArrayList<C6884a> f25943a = new ArrayList<>();

    /* renamed from: o */
    public boolean f25957o = false;

    /* compiled from: FragmentTransaction.java */
    /* renamed from: tencent.y0.j0$a */
    /* loaded from: classes.dex */
    public static final class C6884a {

        /* renamed from: a */
        public int f25958a;

        /* renamed from: b */
        public Fragment f25959b;

        /* renamed from: c */
        public int f25960c;

        /* renamed from: d */
        public int f25961d;

        /* renamed from: e */
        public int f25962e;

        /* renamed from: f */
        public int f25963f;

        /* renamed from: g */
        public Lifecycle.EnumC0984b f25964g;

        /* renamed from: h */
        public Lifecycle.EnumC0984b f25965h;

        public C6884a() {
        }

        public C6884a(int i, Fragment mVar) {
            this.f25958a = i;
            this.f25959b = mVar;
            Lifecycle.EnumC0984b bVar = Lifecycle.EnumC0984b.RESUMED;
            this.f25964g = bVar;
            this.f25965h = bVar;
        }

        public C6884a(int i, Fragment mVar, Lifecycle.EnumC0984b bVar) {
            this.f25958a = i;
            this.f25959b = mVar;
            this.f25964g = mVar.f26002X;
            this.f25965h = bVar;
        }
    }

    public FragmentTransaction(FragmentFactory xVar, ClassLoader classLoader) {
    }

    /* renamed from: b */
    public void m978b(C6884a aVar) {
        this.f25943a.add(aVar);
        aVar.f25960c = this.f25944b;
        aVar.f25961d = this.f25945c;
        aVar.f25962e = this.f25946d;
        aVar.f25963f = this.f25947e;
    }

    /* renamed from: c */
    public abstract int mo977c();

    /* renamed from: d */
    public abstract void mo976d();
}
