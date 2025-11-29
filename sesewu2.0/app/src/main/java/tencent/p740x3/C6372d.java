package tencent.p740x3;

import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailability;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6456j0;

/* renamed from: tencent.x3.d */
/* loaded from: classes.dex */
public final class C6372d extends C6423g7<C6389e> {

    /* renamed from: j */
    public String f24161j;

    /* renamed from: l */
    public C6503n f24163l;

    /* renamed from: m */
    public AbstractC6480k7<C6503n> f24164m;

    /* renamed from: n */
    public C6520o f24165n;

    /* renamed from: o */
    public C6499m7 f24166o;

    /* renamed from: k */
    public boolean f24162k = false;

    /* renamed from: p */
    public AbstractC6480k7<C6519n7> f24167p = new C6375b();

    /* renamed from: tencent.x3.d$a */
    /* loaded from: classes.dex */
    public class C6373a implements AbstractC6480k7<C6503n> {

        /* renamed from: tencent.x3.d$a$a */
        /* loaded from: classes.dex */
        public class C6374a extends AbstractRunnableC6484l2 {

            /* renamed from: a */
            public final /* synthetic */ C6503n f24169a;

            public C6374a(C6503n nVar) {
                this.f24169a = nVar;
            }

            @Override // tencent.p740x3.AbstractRunnableC6484l2
            /* renamed from: a */
            public final void mo1479a() {
                C6503n nVar = this.f24169a;
                boolean z = nVar.f24430a;
                C6372d dVar = C6372d.this;
                dVar.f24163l = nVar;
                C6372d.m1613k(dVar);
                C6372d dVar2 = C6372d.this;
                C6520o oVar = dVar2.f24165n;
                oVar.mo1542e(new C6440h7(oVar, dVar2.f24164m));
            }
        }

        public C6373a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final /* synthetic */ void mo1472a(C6503n nVar) {
            C6372d.this.mo1542e(new C6374a(nVar));
        }
    }

    /* renamed from: tencent.x3.d$b */
    /* loaded from: classes.dex */
    public class C6375b implements AbstractC6480k7<C6519n7> {
        public C6375b() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo1472a(C6519n7 n7Var) {
            C6372d.m1613k(C6372d.this);
        }
    }

    /* renamed from: tencent.x3.d$c */
    /* loaded from: classes.dex */
    public class C6376c extends AbstractRunnableC6484l2 {
        public C6376c() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6372d dVar = C6372d.this;
            if (!TextUtils.isEmpty(dVar.f24161j)) {
                int t = C5708a.m2869t("prev_streaming_api_key", 0);
                int hashCode = C5708a.m2861x("api_key", "").hashCode();
                int hashCode2 = dVar.f24161j.hashCode();
                if (!(t == hashCode2 || hashCode == hashCode2)) {
                    C5708a.m2887k("prev_streaming_api_key", hashCode2);
                    C6456j0 j0Var = C6469j7.m1580a().f24363k;
                    j0Var.mo1542e(new C6456j0.C6459c());
                }
            }
            C6372d.m1613k(C6372d.this);
        }
    }

    /* renamed from: tencent.x3.d$d */
    /* loaded from: classes.dex */
    public enum EnumC6377d {
        UNAVAILABLE(-2),
        UNKNOWN(-1),
        SUCCESS(0),
        SERVICE_MISSING(1),
        SERVICE_UPDATING(2),
        SERVICE_VERSION_UPDATE_REQUIRED(3),
        SERVICE_DISABLED(4),
        SERVICE_INVALID(5);
        

        /* renamed from: i */
        public int f24182i;

        EnumC6377d(int i) {
            this.f24182i = i;
        }
    }

    public C6372d(C6520o oVar, C6499m7 m7Var) {
        super("FlurryProvider");
        C6373a aVar = new C6373a();
        this.f24164m = aVar;
        this.f24165n = oVar;
        oVar.mo1506j(aVar);
        this.f24166o = m7Var;
        m7Var.mo1506j(this.f24167p);
    }

    /* renamed from: k */
    public static void m1613k(C6372d dVar) {
        if (!TextUtils.isEmpty(dVar.f24161j) && dVar.f24163l != null) {
            dVar.mo1542e(new C6452i7(dVar, new C6389e(C6595t0.m1516a().m1515b(), dVar.f24162k, m1612l(), dVar.f24163l)));
        }
    }

    /* renamed from: l */
    public static EnumC6377d m1612l() {
        EnumC6377d dVar = EnumC6377d.UNAVAILABLE;
        try {
            int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(C6431h0.f24264a);
            if (isGooglePlayServicesAvailable == 0) {
                return EnumC6377d.SUCCESS;
            }
            if (isGooglePlayServicesAvailable == 1) {
                return EnumC6377d.SERVICE_MISSING;
            }
            if (isGooglePlayServicesAvailable == 2) {
                return EnumC6377d.SERVICE_VERSION_UPDATE_REQUIRED;
            }
            if (isGooglePlayServicesAvailable == 3) {
                return EnumC6377d.SERVICE_DISABLED;
            }
            if (isGooglePlayServicesAvailable != 9) {
                return isGooglePlayServicesAvailable != 18 ? dVar : EnumC6377d.SERVICE_UPDATING;
            }
            return EnumC6377d.SERVICE_INVALID;
        } catch (Exception | NoClassDefFoundError unused) {
            return dVar;
        }
    }
}
