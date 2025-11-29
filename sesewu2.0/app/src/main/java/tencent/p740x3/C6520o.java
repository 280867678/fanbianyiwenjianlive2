package tencent.p740x3;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.instantapps.InstantApps;
import tencent.p740x3.C6535p;

/* renamed from: tencent.x3.o */
/* loaded from: classes.dex */
public final class C6520o extends C6423g7<C6503n> {

    /* renamed from: j */
    public ComponentCallbacks2C6551q f24476j;

    /* renamed from: k */
    public boolean f24477k;

    /* renamed from: l */
    public String f24478l;

    /* renamed from: m */
    public AbstractC6480k7<C6535p> f24479m;

    /* renamed from: tencent.x3.o$a */
    /* loaded from: classes.dex */
    public class C6521a implements AbstractC6480k7<C6535p> {

        /* renamed from: tencent.x3.o$a$a */
        /* loaded from: classes.dex */
        public class C6522a extends AbstractRunnableC6484l2 {

            /* renamed from: a */
            public final /* synthetic */ C6535p f24481a;

            public C6522a(C6535p pVar) {
                this.f24481a = pVar;
            }

            @Override // tencent.p740x3.AbstractRunnableC6484l2
            /* renamed from: a */
            public final void mo1479a() {
                if (C6520o.this.f24478l == null && this.f24481a.f24500a.equals(C6535p.EnumC6536a.CREATED)) {
                    C6520o.this.f24478l = this.f24481a.f24501b.getString("activity_name");
                    C6520o.m1549k(C6520o.this);
                    C6520o oVar = C6520o.this;
                    ComponentCallbacks2C6551q qVar = oVar.f24476j;
                    qVar.mo1542e(new C6440h7(qVar, oVar.f24479m));
                }
            }
        }

        public C6521a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final /* synthetic */ void mo1472a(C6535p pVar) {
            C6520o.this.mo1542e(new C6522a(pVar));
        }
    }

    /* renamed from: tencent.x3.o$b */
    /* loaded from: classes.dex */
    public class C6523b extends AbstractRunnableC6484l2 {
        public C6523b() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            Context context = C6431h0.f24264a;
            if (context != null) {
                try {
                    Class.forName("com.google.android.instantapps.InstantApps");
                    C6520o.this.f24477k = InstantApps.isInstantApp(context);
                    String.valueOf(C6520o.this.f24477k);
                } catch (ClassNotFoundException unused) {
                }
                C6520o.m1549k(C6520o.this);
            }
        }
    }

    public C6520o(ComponentCallbacks2C6551q qVar) {
        super("InstantAppProvider");
        C6521a aVar = new C6521a();
        this.f24479m = aVar;
        this.f24476j = qVar;
        qVar.mo1506j(aVar);
    }

    /* renamed from: k */
    public static void m1549k(C6520o oVar) {
        boolean z = oVar.f24477k;
        String str = null;
        if (z) {
            if (((z && TextUtils.isEmpty(null)) ? oVar.f24478l : null) == null) {
                return;
            }
        }
        boolean z2 = oVar.f24477k;
        if (z2 && z2 && TextUtils.isEmpty(null)) {
            str = oVar.f24478l;
        }
        oVar.mo1542e(new C6452i7(oVar, new C6503n(z2, str)));
    }

    /* renamed from: l */
    public final void m1548l() {
        mo1542e(new C6523b());
    }
}
