package tencent.p740x3;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6506n2;
import tencent.p740x3.C6526o2;
import tencent.p740x3.C6540p1;

/* renamed from: tencent.x3.y0 */
/* loaded from: classes.dex */
public abstract class AbstractC6654y0 extends C6543p2 {

    /* renamed from: i */
    public final String f24820i;

    /* renamed from: k */
    public AbstractC6644x0 f24822k;

    /* renamed from: m */
    public C6335a1 f24824m;

    /* renamed from: n */
    public C6629w f24825n;

    /* renamed from: o */
    public AbstractC6480k7<C6615v> f24826o;

    /* renamed from: l */
    public Set<String> f24823l = new HashSet();

    /* renamed from: j */
    public String f24821j = "AnalyticsData_";

    /* renamed from: tencent.x3.y0$a */
    /* loaded from: classes.dex */
    public class C6655a implements AbstractC6480k7<C6615v> {
        public C6655a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final void mo1472a(C6615v vVar) {
            C6615v vVar2 = vVar;
            String str = AbstractC6654y0.this.f24820i;
            C6483l1.m1574a(2, str, "NetworkAvailabilityChanged : NetworkAvailable = " + vVar2.f24681a);
            if (vVar2.f24681a) {
                AbstractC6654y0.this.m1480k();
            }
        }
    }

    /* renamed from: tencent.x3.y0$b */
    /* loaded from: classes.dex */
    public class C6656b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ byte[] f24828a;

        /* renamed from: b */
        public final /* synthetic */ String f24829b;

        /* renamed from: c */
        public final /* synthetic */ String f24830c;

        public C6656b(byte[] bArr, String str, String str2) {
            this.f24828a = bArr;
            this.f24829b = str;
            this.f24830c = str2;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            boolean z;
            AbstractC6654y0 y0Var = AbstractC6654y0.this;
            byte[] bArr = this.f24828a;
            String str = y0Var.f24821j + this.f24829b + "_" + this.f24830c;
            C6672z0 z0Var = new C6672z0(bArr);
            String str2 = z0Var.f24877a;
            C6672z0.m1470b(str2).m1603b(z0Var);
            String str3 = "Saving Block File " + str2 + " at " + C6431h0.f24264a.getFileStreamPath(C6672z0.m1471a(str2));
            C6335a1 a1Var = y0Var.f24824m;
            synchronized (a1Var) {
                "addBlockInfo".concat(String.valueOf(str));
                String str4 = z0Var.f24877a;
                List<String> list = a1Var.f24114b.get(str);
                if (list == null) {
                    list = new LinkedList<>();
                    z = true;
                } else {
                    z = false;
                }
                list.add(str4);
                if (list.size() > C6335a1.f24112c.intValue()) {
                    C6672z0.m1470b(list.get(0)).m1602c();
                    list.remove(0);
                }
                a1Var.f24114b.put(str, list);
                a1Var.m1620b(str, list, ".YFlurrySenderIndex.info.");
                if (z) {
                    a1Var.m1618d();
                }
            }
        }
    }

    /* renamed from: tencent.x3.y0$c */
    /* loaded from: classes.dex */
    public class C6657c extends AbstractRunnableC6484l2 {
        public C6657c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:62:0x002d, code lost:
            continue;
         */
        /* JADX WARN: Type inference failed for: r8v9, types: [byte[], RequestObjectType] */
        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo1479a() {
            /*
                Method dump skipped, instructions count: 298
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.AbstractC6654y0.C6657c.mo1479a():void");
        }
    }

    /* renamed from: tencent.x3.y0$d */
    /* loaded from: classes.dex */
    public class C6658d implements C6540p1.AbstractC6542b<byte[], String> {

        /* renamed from: a */
        public final /* synthetic */ String f24833a;

        /* renamed from: b */
        public final /* synthetic */ String f24834b;

        /* renamed from: c */
        public final /* synthetic */ String f24835c;

        /* renamed from: tencent.x3.y0$d$a */
        /* loaded from: classes.dex */
        public class C6659a extends AbstractRunnableC6484l2 {

            /* renamed from: a */
            public final /* synthetic */ int f24837a;

            /* renamed from: b */
            public final /* synthetic */ String f24838b;

            public C6659a(int i, String str) {
                this.f24837a = i;
                this.f24838b = str;
            }

            @Override // tencent.p740x3.AbstractRunnableC6484l2
            /* renamed from: a */
            public final void mo1479a() {
                AbstractC6654y0 y0Var = AbstractC6654y0.this;
                int i = this.f24837a;
                String j = AbstractC6654y0.m1481j(this.f24838b);
                String str = C6658d.this.f24833a;
                Objects.requireNonNull((C6379d1) y0Var);
                if (C6469j7.m1580a().f24363k.f24333l.get()) {
                    C5708a.m2893h(i, j, str, true);
                    return;
                }
                C5708a.m2887k("last_streaming_http_error_code", i);
                C5708a.m2883m("last_streaming_http_error_message", j);
                C5708a.m2883m("last_streaming_http_report_identifier", str);
            }
        }

        public C6658d(String str, String str2, String str3) {
            this.f24833a = str;
            this.f24834b = str2;
            this.f24835c = str3;
        }
    }

    /* renamed from: tencent.x3.y0$e */
    /* loaded from: classes.dex */
    public class C6660e extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ int f24840a;

        /* renamed from: b */
        public final /* synthetic */ String f24841b;

        /* renamed from: c */
        public final /* synthetic */ String f24842c;

        public C6660e(int i, String str, String str2) {
            this.f24840a = i;
            this.f24841b = str;
            this.f24842c = str2;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            AbstractC6644x0 x0Var = AbstractC6654y0.this.f24822k;
            if (x0Var != null) {
                if (this.f24840a == 200) {
                    C6526o2.C6528b bVar = (C6526o2.C6528b) x0Var;
                    C6555q2.m1529a().m1528b(new C6439h6(new C6451i6(true)));
                } else {
                    C6526o2.C6528b bVar2 = (C6526o2.C6528b) x0Var;
                    C6555q2.m1529a().m1528b(new C6439h6(new C6451i6(false)));
                }
            }
            if (!AbstractC6654y0.this.f24824m.m1619c(this.f24841b, this.f24842c)) {
                String str = AbstractC6654y0.this.f24820i;
            }
            if (!AbstractC6654y0.this.f24823l.remove(this.f24841b)) {
                String str2 = AbstractC6654y0.this.f24820i;
            }
        }
    }

    /* renamed from: tencent.x3.y0$f */
    /* loaded from: classes.dex */
    public class C6661f extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ String f24844a;

        public C6661f(String str) {
            this.f24844a = str;
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            AbstractC6644x0 x0Var = AbstractC6654y0.this.f24822k;
            if (x0Var != null) {
                C6526o2.C6528b bVar = (C6526o2.C6528b) x0Var;
                C6555q2.m1529a().m1528b(new C6439h6(new C6451i6(false)));
            }
            if (!AbstractC6654y0.this.f24823l.remove(this.f24844a)) {
                String str = AbstractC6654y0.this.f24820i;
            }
        }
    }

    public AbstractC6654y0(String str, String str2) {
        super(str2, C6506n2.m1565a(C6506n2.EnumC6508b.REPORTS));
        C6629w wVar = C6469j7.m1580a().f24354b;
        this.f24825n = wVar;
        C6655a aVar = new C6655a();
        this.f24826o = aVar;
        this.f24820i = str2;
        wVar.mo1506j(aVar);
        this.f24824m = new C6335a1(str);
    }

    /* renamed from: j */
    public static /* synthetic */ String m1481j(String str) {
        if (str != null && str.contains("<body>") && str.contains("</body>")) {
            return str.substring(str.indexOf("<body>") + 6, str.indexOf("</body>"));
        }
        StringBuilder sb = new StringBuilder("Can not parse http error message: ");
        if (str == null) {
            str = "NULL";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: k */
    public final void m1480k() {
        mo1542e(new C6657c());
    }
}
