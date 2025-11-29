package tencent.p125da;

import tencent.p030aa.EncodingException;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p583s1.outline;

/* compiled from: lambda */
/* renamed from: tencent.da.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1510b implements ObjectEncoder {

    /* renamed from: a */
    public static final /* synthetic */ C1510b f7474a = new C1510b();

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public final void mo4709a(Object obj, ObjectEncoderContext fVar) {
        StringBuilder T = outline.m3646T("Couldn't find encoder for type ");
        T.append(obj.getClass().getCanonicalName());
        throw new EncodingException(T.toString());
    }
}
