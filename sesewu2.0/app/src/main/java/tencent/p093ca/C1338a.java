package tencent.p093ca;

import tencent.p030aa.EncodingException;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ObjectEncoderContext;
import tencent.p093ca.C1341e;
import tencent.p583s1.outline;

/* compiled from: lambda */
/* renamed from: tencent.ca.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C1338a implements ObjectEncoder {

    /* renamed from: a */
    public static final /* synthetic */ C1338a f6776a = new C1338a();

    @Override // tencent.p030aa.Encoder
    /* renamed from: a */
    public final void mo4709a(Object obj, ObjectEncoderContext fVar) {
        C1341e.C1342a aVar = C1341e.f6779e;
        StringBuilder T = outline.m3646T("Couldn't find encoder for type ");
        T.append(obj.getClass().getCanonicalName());
        throw new EncodingException(T.toString());
    }
}
