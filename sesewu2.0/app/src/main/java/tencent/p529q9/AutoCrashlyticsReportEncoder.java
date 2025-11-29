package tencent.p529q9;

import com.umeng.analytics.pro.UContent;
import com.umeng.commonsdk.proguard.UMCommonContent;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p061ba.Configurator;
import tencent.p061ba.EncoderConfig;
import tencent.p529q9.CrashlyticsReport;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.q9.a */
/* loaded from: classes.dex */
public final class AutoCrashlyticsReportEncoder implements Configurator {

    /* renamed from: a */
    public static final Configurator f17766a = new AutoCrashlyticsReportEncoder();

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$a */
    /* loaded from: classes.dex */
    public static final class C4481a implements ObjectEncoder<CrashlyticsReport.AbstractC4502a> {

        /* renamed from: a */
        public static final C4481a f17767a = new C4481a();

        /* renamed from: b */
        public static final FieldDescriptor f17768b = FieldDescriptor.m9901a("pid");

        /* renamed from: c */
        public static final FieldDescriptor f17769c = FieldDescriptor.m9901a("processName");

        /* renamed from: d */
        public static final FieldDescriptor f17770d = FieldDescriptor.m9901a("reasonCode");

        /* renamed from: e */
        public static final FieldDescriptor f17771e = FieldDescriptor.m9901a("importance");

        /* renamed from: f */
        public static final FieldDescriptor f17772f = FieldDescriptor.m9901a("pss");

        /* renamed from: g */
        public static final FieldDescriptor f17773g = FieldDescriptor.m9901a("rss");

        /* renamed from: h */
        public static final FieldDescriptor f17774h = FieldDescriptor.m9901a("timestamp");

        /* renamed from: i */
        public static final FieldDescriptor f17775i = FieldDescriptor.m9901a("traceFile");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4502a aVar = (CrashlyticsReport.AbstractC4502a) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9104c(f17768b, aVar.mo4696b());
            fVar2.mo9101f(f17769c, aVar.mo4695c());
            fVar2.mo9104c(f17770d, aVar.mo4693e());
            fVar2.mo9104c(f17771e, aVar.mo4697a());
            fVar2.mo9105b(f17772f, aVar.mo4694d());
            fVar2.mo9105b(f17773g, aVar.mo4692f());
            fVar2.mo9105b(f17774h, aVar.mo4691g());
            fVar2.mo9101f(f17775i, aVar.mo4690h());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$b */
    /* loaded from: classes.dex */
    public static final class C4482b implements ObjectEncoder<CrashlyticsReport.AbstractC4505c> {

        /* renamed from: a */
        public static final C4482b f17776a = new C4482b();

        /* renamed from: b */
        public static final FieldDescriptor f17777b = FieldDescriptor.m9901a("key");

        /* renamed from: c */
        public static final FieldDescriptor f17778c = FieldDescriptor.m9901a("value");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4505c cVar = (CrashlyticsReport.AbstractC4505c) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17777b, cVar.mo4688a());
            fVar2.mo9101f(f17778c, cVar.mo4687b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$c */
    /* loaded from: classes.dex */
    public static final class C4483c implements ObjectEncoder<CrashlyticsReport> {

        /* renamed from: a */
        public static final C4483c f17779a = new C4483c();

        /* renamed from: b */
        public static final FieldDescriptor f17780b = FieldDescriptor.m9901a("sdkVersion");

        /* renamed from: c */
        public static final FieldDescriptor f17781c = FieldDescriptor.m9901a("gmpAppId");

        /* renamed from: d */
        public static final FieldDescriptor f17782d = FieldDescriptor.m9901a("platform");

        /* renamed from: e */
        public static final FieldDescriptor f17783e = FieldDescriptor.m9901a("installationUuid");

        /* renamed from: f */
        public static final FieldDescriptor f17784f = FieldDescriptor.m9901a("buildVersion");

        /* renamed from: g */
        public static final FieldDescriptor f17785g = FieldDescriptor.m9901a("displayVersion");

        /* renamed from: h */
        public static final FieldDescriptor f17786h = FieldDescriptor.m9901a(UContent.f3519at);

        /* renamed from: i */
        public static final FieldDescriptor f17787i = FieldDescriptor.m9901a("ndkPayload");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport a0Var = (CrashlyticsReport) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17780b, a0Var.mo4701g());
            fVar2.mo9101f(f17781c, a0Var.mo4705c());
            fVar2.mo9104c(f17782d, a0Var.mo4702f());
            fVar2.mo9101f(f17783e, a0Var.mo4704d());
            fVar2.mo9101f(f17784f, a0Var.mo4707a());
            fVar2.mo9101f(f17785g, a0Var.mo4706b());
            fVar2.mo9101f(f17786h, a0Var.mo4700h());
            fVar2.mo9101f(f17787i, a0Var.mo4703e());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$d */
    /* loaded from: classes.dex */
    public static final class C4484d implements ObjectEncoder<CrashlyticsReport.AbstractC4506d> {

        /* renamed from: a */
        public static final C4484d f17788a = new C4484d();

        /* renamed from: b */
        public static final FieldDescriptor f17789b = FieldDescriptor.m9901a("files");

        /* renamed from: c */
        public static final FieldDescriptor f17790c = FieldDescriptor.m9901a("orgId");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4506d dVar = (CrashlyticsReport.AbstractC4506d) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17789b, dVar.mo4686a());
            fVar2.mo9101f(f17790c, dVar.mo4685b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$e */
    /* loaded from: classes.dex */
    public static final class C4485e implements ObjectEncoder<CrashlyticsReport.AbstractC4506d.AbstractC4507a> {

        /* renamed from: a */
        public static final C4485e f17791a = new C4485e();

        /* renamed from: b */
        public static final FieldDescriptor f17792b = FieldDescriptor.m9901a("filename");

        /* renamed from: c */
        public static final FieldDescriptor f17793c = FieldDescriptor.m9901a("contents");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4506d.AbstractC4507a aVar = (CrashlyticsReport.AbstractC4506d.AbstractC4507a) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17792b, aVar.mo4683b());
            fVar2.mo9101f(f17793c, aVar.mo4684a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$f */
    /* loaded from: classes.dex */
    public static final class C4486f implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4509a> {

        /* renamed from: a */
        public static final C4486f f17794a = new C4486f();

        /* renamed from: b */
        public static final FieldDescriptor f17795b = FieldDescriptor.m9901a("identifier");

        /* renamed from: c */
        public static final FieldDescriptor f17796c = FieldDescriptor.m9901a("version");

        /* renamed from: d */
        public static final FieldDescriptor f17797d = FieldDescriptor.m9901a("displayVersion");

        /* renamed from: e */
        public static final FieldDescriptor f17798e = FieldDescriptor.m9901a("organization");

        /* renamed from: f */
        public static final FieldDescriptor f17799f = FieldDescriptor.m9901a("installationUuid");

        /* renamed from: g */
        public static final FieldDescriptor f17800g = FieldDescriptor.m9901a("developmentPlatform");

        /* renamed from: h */
        public static final FieldDescriptor f17801h = FieldDescriptor.m9901a("developmentPlatformVersion");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4509a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4509a) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17795b, aVar.mo4665d());
            fVar2.mo9101f(f17796c, aVar.mo4662g());
            fVar2.mo9101f(f17797d, aVar.mo4666c());
            fVar2.mo9101f(f17798e, aVar.mo4663f());
            fVar2.mo9101f(f17799f, aVar.mo4664e());
            fVar2.mo9101f(f17800g, aVar.mo4668a());
            fVar2.mo9101f(f17801h, aVar.mo4667b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$g */
    /* loaded from: classes.dex */
    public static final class C4487g implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a> {

        /* renamed from: a */
        public static final C4487g f17802a = new C4487g();

        /* renamed from: b */
        public static final FieldDescriptor f17803b = FieldDescriptor.m9901a("clsId");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            fVar.mo9101f(f17803b, ((CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a) obj).mo4661a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$h */
    /* loaded from: classes.dex */
    public static final class C4488h implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4512c> {

        /* renamed from: a */
        public static final C4488h f17804a = new C4488h();

        /* renamed from: b */
        public static final FieldDescriptor f17805b = FieldDescriptor.m9901a("arch");

        /* renamed from: c */
        public static final FieldDescriptor f17806c = FieldDescriptor.m9901a("model");

        /* renamed from: d */
        public static final FieldDescriptor f17807d = FieldDescriptor.m9901a("cores");

        /* renamed from: e */
        public static final FieldDescriptor f17808e = FieldDescriptor.m9901a("ram");

        /* renamed from: f */
        public static final FieldDescriptor f17809f = FieldDescriptor.m9901a("diskSpace");

        /* renamed from: g */
        public static final FieldDescriptor f17810g = FieldDescriptor.m9901a("simulator");

        /* renamed from: h */
        public static final FieldDescriptor f17811h = FieldDescriptor.m9901a("state");

        /* renamed from: i */
        public static final FieldDescriptor f17812i = FieldDescriptor.m9901a("manufacturer");

        /* renamed from: j */
        public static final FieldDescriptor f17813j = FieldDescriptor.m9901a("modelClass");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4512c cVar = (CrashlyticsReport.AbstractC4508e.AbstractC4512c) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9104c(f17805b, cVar.mo4660a());
            fVar2.mo9101f(f17806c, cVar.mo4656e());
            fVar2.mo9104c(f17807d, cVar.mo4659b());
            fVar2.mo9105b(f17808e, cVar.mo4654g());
            fVar2.mo9105b(f17809f, cVar.mo4658c());
            fVar2.mo9106a(f17810g, cVar.mo4652i());
            fVar2.mo9104c(f17811h, cVar.mo4653h());
            fVar2.mo9101f(f17812i, cVar.mo4657d());
            fVar2.mo9101f(f17813j, cVar.mo4655f());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$i */
    /* loaded from: classes.dex */
    public static final class C4489i implements ObjectEncoder<CrashlyticsReport.AbstractC4508e> {

        /* renamed from: a */
        public static final C4489i f17814a = new C4489i();

        /* renamed from: b */
        public static final FieldDescriptor f17815b = FieldDescriptor.m9901a("generator");

        /* renamed from: c */
        public static final FieldDescriptor f17816c = FieldDescriptor.m9901a("identifier");

        /* renamed from: d */
        public static final FieldDescriptor f17817d = FieldDescriptor.m9901a("startedAt");

        /* renamed from: e */
        public static final FieldDescriptor f17818e = FieldDescriptor.m9901a("endedAt");

        /* renamed from: f */
        public static final FieldDescriptor f17819f = FieldDescriptor.m9901a("crashed");

        /* renamed from: g */
        public static final FieldDescriptor f17820g = FieldDescriptor.m9901a("app");

        /* renamed from: h */
        public static final FieldDescriptor f17821h = FieldDescriptor.m9901a("user");

        /* renamed from: i */
        public static final FieldDescriptor f17822i = FieldDescriptor.m9901a(UMCommonContent.f4385w);

        /* renamed from: j */
        public static final FieldDescriptor f17823j = FieldDescriptor.m9901a("device");

        /* renamed from: k */
        public static final FieldDescriptor f17824k = FieldDescriptor.m9901a(UContent.f3514ao);

        /* renamed from: l */
        public static final FieldDescriptor f17825l = FieldDescriptor.m9901a("generatorType");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e eVar = (CrashlyticsReport.AbstractC4508e) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17815b, eVar.mo4678e());
            fVar2.mo9101f(f17816c, eVar.mo4676g().getBytes(CrashlyticsReport.f17885a));
            fVar2.mo9105b(f17817d, eVar.mo4674i());
            fVar2.mo9101f(f17818e, eVar.mo4680c());
            fVar2.mo9106a(f17819f, eVar.mo4672k());
            fVar2.mo9101f(f17820g, eVar.mo4682a());
            fVar2.mo9101f(f17821h, eVar.mo4673j());
            fVar2.mo9101f(f17822i, eVar.mo4675h());
            fVar2.mo9101f(f17823j, eVar.mo4681b());
            fVar2.mo9101f(f17824k, eVar.mo4679d());
            fVar2.mo9104c(f17825l, eVar.mo4677f());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$j */
    /* loaded from: classes.dex */
    public static final class C4490j implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a> {

        /* renamed from: a */
        public static final C4490j f17826a = new C4490j();

        /* renamed from: b */
        public static final FieldDescriptor f17827b = FieldDescriptor.m9901a("execution");

        /* renamed from: c */
        public static final FieldDescriptor f17828c = FieldDescriptor.m9901a("customAttributes");

        /* renamed from: d */
        public static final FieldDescriptor f17829d = FieldDescriptor.m9901a("internalKeys");

        /* renamed from: e */
        public static final FieldDescriptor f17830e = FieldDescriptor.m9901a("background");

        /* renamed from: f */
        public static final FieldDescriptor f17831f = FieldDescriptor.m9901a("uiOrientation");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17827b, aVar.mo4637c());
            fVar2.mo9101f(f17828c, aVar.mo4638b());
            fVar2.mo9101f(f17829d, aVar.mo4636d());
            fVar2.mo9101f(f17830e, aVar.mo4639a());
            fVar2.mo9104c(f17831f, aVar.mo4635e());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$k */
    /* loaded from: classes.dex */
    public static final class C4491k implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a> {

        /* renamed from: a */
        public static final C4491k f17832a = new C4491k();

        /* renamed from: b */
        public static final FieldDescriptor f17833b = FieldDescriptor.m9901a("baseAddress");

        /* renamed from: c */
        public static final FieldDescriptor f17834c = FieldDescriptor.m9901a("size");

        /* renamed from: d */
        public static final FieldDescriptor f17835d = FieldDescriptor.m9901a("name");

        /* renamed from: e */
        public static final FieldDescriptor f17836e = FieldDescriptor.m9901a("uuid");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9105b(f17833b, aVar.mo4627a());
            fVar2.mo9105b(f17834c, aVar.mo4625c());
            fVar2.mo9101f(f17835d, aVar.mo4626b());
            FieldDescriptor dVar = f17836e;
            String d = aVar.mo4624d();
            fVar2.mo9101f(dVar, d != null ? d.getBytes(CrashlyticsReport.f17885a) : null);
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$l */
    /* loaded from: classes.dex */
    public static final class C4492l implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b> {

        /* renamed from: a */
        public static final C4492l f17837a = new C4492l();

        /* renamed from: b */
        public static final FieldDescriptor f17838b = FieldDescriptor.m9901a("threads");

        /* renamed from: c */
        public static final FieldDescriptor f17839c = FieldDescriptor.m9901a("exception");

        /* renamed from: d */
        public static final FieldDescriptor f17840d = FieldDescriptor.m9901a("appExitInfo");

        /* renamed from: e */
        public static final FieldDescriptor f17841e = FieldDescriptor.m9901a("signal");

        /* renamed from: f */
        public static final FieldDescriptor f17842f = FieldDescriptor.m9901a("binaries");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b bVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17838b, bVar.mo4628e());
            fVar2.mo9101f(f17839c, bVar.mo4630c());
            fVar2.mo9101f(f17840d, bVar.mo4632a());
            fVar2.mo9101f(f17841e, bVar.mo4629d());
            fVar2.mo9101f(f17842f, bVar.mo4631b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$m */
    /* loaded from: classes.dex */
    public static final class C4493m implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b> {

        /* renamed from: a */
        public static final C4493m f17843a = new C4493m();

        /* renamed from: b */
        public static final FieldDescriptor f17844b = FieldDescriptor.m9901a("type");

        /* renamed from: c */
        public static final FieldDescriptor f17845c = FieldDescriptor.m9901a("reason");

        /* renamed from: d */
        public static final FieldDescriptor f17846d = FieldDescriptor.m9901a("frames");

        /* renamed from: e */
        public static final FieldDescriptor f17847e = FieldDescriptor.m9901a("causedBy");

        /* renamed from: f */
        public static final FieldDescriptor f17848f = FieldDescriptor.m9901a("overflowCount");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b bVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17844b, bVar.mo4619e());
            fVar2.mo9101f(f17845c, bVar.mo4620d());
            fVar2.mo9101f(f17846d, bVar.mo4622b());
            fVar2.mo9101f(f17847e, bVar.mo4623a());
            fVar2.mo9104c(f17848f, bVar.mo4621c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$n */
    /* loaded from: classes.dex */
    public static final class C4494n implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c> {

        /* renamed from: a */
        public static final C4494n f17849a = new C4494n();

        /* renamed from: b */
        public static final FieldDescriptor f17850b = FieldDescriptor.m9901a("name");

        /* renamed from: c */
        public static final FieldDescriptor f17851c = FieldDescriptor.m9901a("code");

        /* renamed from: d */
        public static final FieldDescriptor f17852d = FieldDescriptor.m9901a("address");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c cVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17850b, cVar.mo4616c());
            fVar2.mo9101f(f17851c, cVar.mo4617b());
            fVar2.mo9105b(f17852d, cVar.mo4618a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$o */
    /* loaded from: classes.dex */
    public static final class C4495o implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d> {

        /* renamed from: a */
        public static final C4495o f17853a = new C4495o();

        /* renamed from: b */
        public static final FieldDescriptor f17854b = FieldDescriptor.m9901a("name");

        /* renamed from: c */
        public static final FieldDescriptor f17855c = FieldDescriptor.m9901a("importance");

        /* renamed from: d */
        public static final FieldDescriptor f17856d = FieldDescriptor.m9901a("frames");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d dVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17854b, dVar.mo4613c());
            fVar2.mo9104c(f17855c, dVar.mo4614b());
            fVar2.mo9101f(f17856d, dVar.mo4615a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$p */
    /* loaded from: classes.dex */
    public static final class C4496p implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a> {

        /* renamed from: a */
        public static final C4496p f17857a = new C4496p();

        /* renamed from: b */
        public static final FieldDescriptor f17858b = FieldDescriptor.m9901a("pc");

        /* renamed from: c */
        public static final FieldDescriptor f17859c = FieldDescriptor.m9901a("symbol");

        /* renamed from: d */
        public static final FieldDescriptor f17860d = FieldDescriptor.m9901a("file");

        /* renamed from: e */
        public static final FieldDescriptor f17861e = FieldDescriptor.m9901a(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET);

        /* renamed from: f */
        public static final FieldDescriptor f17862f = FieldDescriptor.m9901a("importance");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a aVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9105b(f17858b, aVar.mo4609d());
            fVar2.mo9101f(f17859c, aVar.mo4608e());
            fVar2.mo9101f(f17860d, aVar.mo4612a());
            fVar2.mo9105b(f17861e, aVar.mo4610c());
            fVar2.mo9104c(f17862f, aVar.mo4611b());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$q */
    /* loaded from: classes.dex */
    public static final class C4497q implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c> {

        /* renamed from: a */
        public static final C4497q f17863a = new C4497q();

        /* renamed from: b */
        public static final FieldDescriptor f17864b = FieldDescriptor.m9901a("batteryLevel");

        /* renamed from: c */
        public static final FieldDescriptor f17865c = FieldDescriptor.m9901a("batteryVelocity");

        /* renamed from: d */
        public static final FieldDescriptor f17866d = FieldDescriptor.m9901a("proximityOn");

        /* renamed from: e */
        public static final FieldDescriptor f17867e = FieldDescriptor.m9901a("orientation");

        /* renamed from: f */
        public static final FieldDescriptor f17868f = FieldDescriptor.m9901a("ramUsed");

        /* renamed from: g */
        public static final FieldDescriptor f17869g = FieldDescriptor.m9901a("diskUsed");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c cVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9101f(f17864b, cVar.mo4606a());
            fVar2.mo9104c(f17865c, cVar.mo4605b());
            fVar2.mo9106a(f17866d, cVar.mo4601f());
            fVar2.mo9104c(f17867e, cVar.mo4603d());
            fVar2.mo9105b(f17868f, cVar.mo4602e());
            fVar2.mo9105b(f17869g, cVar.mo4604c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$r */
    /* loaded from: classes.dex */
    public static final class C4498r implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d> {

        /* renamed from: a */
        public static final C4498r f17870a = new C4498r();

        /* renamed from: b */
        public static final FieldDescriptor f17871b = FieldDescriptor.m9901a("timestamp");

        /* renamed from: c */
        public static final FieldDescriptor f17872c = FieldDescriptor.m9901a("type");

        /* renamed from: d */
        public static final FieldDescriptor f17873d = FieldDescriptor.m9901a("app");

        /* renamed from: e */
        public static final FieldDescriptor f17874e = FieldDescriptor.m9901a("device");

        /* renamed from: f */
        public static final FieldDescriptor f17875f = FieldDescriptor.m9901a("log");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4514d dVar = (CrashlyticsReport.AbstractC4508e.AbstractC4514d) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9105b(f17871b, dVar.mo4647d());
            fVar2.mo9101f(f17872c, dVar.mo4646e());
            fVar2.mo9101f(f17873d, dVar.mo4650a());
            fVar2.mo9101f(f17874e, dVar.mo4649b());
            fVar2.mo9101f(f17875f, dVar.mo4648c());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$s */
    /* loaded from: classes.dex */
    public static final class C4499s implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d> {

        /* renamed from: a */
        public static final C4499s f17876a = new C4499s();

        /* renamed from: b */
        public static final FieldDescriptor f17877b = FieldDescriptor.m9901a("content");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            fVar.mo9101f(f17877b, ((CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d) obj).mo4599a());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$t */
    /* loaded from: classes.dex */
    public static final class C4500t implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4528e> {

        /* renamed from: a */
        public static final C4500t f17878a = new C4500t();

        /* renamed from: b */
        public static final FieldDescriptor f17879b = FieldDescriptor.m9901a("platform");

        /* renamed from: c */
        public static final FieldDescriptor f17880c = FieldDescriptor.m9901a("version");

        /* renamed from: d */
        public static final FieldDescriptor f17881d = FieldDescriptor.m9901a("buildVersion");

        /* renamed from: e */
        public static final FieldDescriptor f17882e = FieldDescriptor.m9901a("jailbroken");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            CrashlyticsReport.AbstractC4508e.AbstractC4528e eVar = (CrashlyticsReport.AbstractC4508e.AbstractC4528e) obj;
            ObjectEncoderContext fVar2 = fVar;
            fVar2.mo9104c(f17879b, eVar.mo4597b());
            fVar2.mo9101f(f17880c, eVar.mo4596c());
            fVar2.mo9101f(f17881d, eVar.mo4598a());
            fVar2.mo9106a(f17882e, eVar.mo4595d());
        }
    }

    /* compiled from: AutoCrashlyticsReportEncoder.java */
    /* renamed from: tencent.q9.a$u */
    /* loaded from: classes.dex */
    public static final class C4501u implements ObjectEncoder<CrashlyticsReport.AbstractC4508e.AbstractC4529f> {

        /* renamed from: a */
        public static final C4501u f17883a = new C4501u();

        /* renamed from: b */
        public static final FieldDescriptor f17884b = FieldDescriptor.m9901a("identifier");

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ObjectEncoderContext fVar) {
            fVar.mo9101f(f17884b, ((CrashlyticsReport.AbstractC4508e.AbstractC4529f) obj).mo4594a());
        }
    }

    /* renamed from: a */
    public void m4710a(EncoderConfig<?> bVar) {
        C4483c cVar = C4483c.f17779a;
        bVar.mo9092a(CrashlyticsReport.class, cVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport.class, cVar);
        C4489i iVar = C4489i.f17814a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.class, iVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session.class, iVar);
        C4486f fVar = C4486f.f17794a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4509a.class, fVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Application.class, fVar);
        C4487g gVar = C4487g.f17802a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4509a.AbstractC4510a.class, gVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Application_Organization.class, gVar);
        C4501u uVar = C4501u.f17883a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4529f.class, uVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_User.class, uVar);
        C4500t tVar = C4500t.f17878a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4528e.class, tVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, tVar);
        C4488h hVar = C4488h.f17804a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4512c.class, hVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Device.class, hVar);
        C4498r rVar = C4498r.f17870a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.class, rVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event.class, rVar);
        C4490j jVar = C4490j.f17826a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.class, jVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application.class, jVar);
        C4492l lVar = C4492l.f17837a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.class, lVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, lVar);
        C4495o oVar = C4495o.f17853a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.class, oVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.class, oVar);
        C4496p pVar = C4496p.f17857a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4521d.AbstractC4522a.class, pVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.class, pVar);
        C4493m mVar = C4493m.f17843a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4519b.class, mVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.class, mVar);
        C4481a aVar = C4481a.f17767a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4502a.class, aVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_ApplicationExitInfo.class, aVar);
        C4494n nVar = C4494n.f17849a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4520c.class, nVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.class, nVar);
        C4491k kVar = C4491k.f17832a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4515a.AbstractC4517b.AbstractC4518a.class, kVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.class, kVar);
        C4482b bVar2 = C4482b.f17776a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4505c.class, bVar2);
        bVar.mo9092a(AutoValue_CrashlyticsReport_CustomAttribute.class, bVar2);
        C4497q qVar = C4497q.f17863a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4525c.class, qVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Device.class, qVar);
        C4499s sVar = C4499s.f17876a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4508e.AbstractC4514d.AbstractC4527d.class, sVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_Session_Event_Log.class, sVar);
        C4484d dVar = C4484d.f17788a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4506d.class, dVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_FilesPayload.class, dVar);
        C4485e eVar = C4485e.f17791a;
        bVar.mo9092a(CrashlyticsReport.AbstractC4506d.AbstractC4507a.class, eVar);
        bVar.mo9092a(AutoValue_CrashlyticsReport_FilesPayload_File.class, eVar);
    }
}
