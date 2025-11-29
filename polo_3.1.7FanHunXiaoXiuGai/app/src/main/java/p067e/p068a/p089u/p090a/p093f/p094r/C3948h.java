package p067e.p068a.p089u.p090a.p093f.p094r;

import java.io.InputStream;
import p067e.p068a.p089u.p090a.p093f.InitiateMultipartUploadResult;
import p067e.p068a.p096v.Unmarshaller;

/* compiled from: Unmarshallers.java */
/* renamed from: e.a.u.a.f.r.h */
/* loaded from: classes.dex */
public final class C3948h implements Unmarshaller<InitiateMultipartUploadResult, InputStream> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public InitiateMultipartUploadResult mo10524a(InputStream inputStream) throws Exception {
        return new XmlResponsesSaxParser().m10534b(inputStream).m10528c();
    }
}
