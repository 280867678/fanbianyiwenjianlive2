package tencent.p276i4;

import com.umeng.commonsdk.proguard.UMCommonContent;
import tencent.p030aa.FieldDescriptor;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;

/* renamed from: tencent.i4.b */
/* loaded from: classes.dex */
public final class AutoBatchedLogRequestEncoder implements ObjectEncoder<AndroidClientInfo> {

    /* renamed from: a */
    public static final AutoBatchedLogRequestEncoder f10511a = new AutoBatchedLogRequestEncoder();

    /* renamed from: b */
    public static final FieldDescriptor f10512b = FieldDescriptor.m9901a("sdkVersion");

    /* renamed from: c */
    public static final FieldDescriptor f10513c = FieldDescriptor.m9901a("model");

    /* renamed from: d */
    public static final FieldDescriptor f10514d = FieldDescriptor.m9901a("hardware");

    /* renamed from: e */
    public static final FieldDescriptor f10515e = FieldDescriptor.m9901a("device");

    /* renamed from: f */
    public static final FieldDescriptor f10516f = FieldDescriptor.m9901a("product");

    /* renamed from: g */
    public static final FieldDescriptor f10517g = FieldDescriptor.m9901a("osBuild");

    /* renamed from: h */
    public static final FieldDescriptor f10518h = FieldDescriptor.m9901a("manufacturer");

    /* renamed from: i */
    public static final FieldDescriptor f10519i = FieldDescriptor.m9901a("fingerprint");

    /* renamed from: j */
    public static final FieldDescriptor f10520j = FieldDescriptor.m9901a("locale");

    /* renamed from: k */
    public static final FieldDescriptor f10521k = FieldDescriptor.m9901a(UMCommonContent.f4322N);

    /* renamed from: l */
    public static final FieldDescriptor f10522l = FieldDescriptor.m9901a("mccMnc");

    /* renamed from: m */
    public static final FieldDescriptor f10523m = FieldDescriptor.m9901a("applicationBuild");

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public void mo4709a(Object obj, ObjectEncoderContext fVar) {
        AndroidClientInfo aVar = (AndroidClientInfo) obj;
        ObjectEncoderContext fVar2 = fVar;
        fVar2.mo9101f(f10512b, aVar.mo8188l());
        fVar2.mo9101f(f10513c, aVar.mo8191i());
        fVar2.mo9101f(f10514d, aVar.mo8195e());
        fVar2.mo9101f(f10515e, aVar.mo8197c());
        fVar2.mo9101f(f10516f, aVar.mo8189k());
        fVar2.mo9101f(f10517g, aVar.mo8190j());
        fVar2.mo9101f(f10518h, aVar.mo8193g());
        fVar2.mo9101f(f10519i, aVar.mo8196d());
        fVar2.mo9101f(f10520j, aVar.mo8194f());
        fVar2.mo9101f(f10521k, aVar.mo8198b());
        fVar2.mo9101f(f10522l, aVar.mo8192h());
        fVar2.mo9101f(f10523m, aVar.mo8199a());
    }
}
