package p067e.p068a.p071l;

import p067e.p068a.Request;
import p067e.p068a.Response;

/* renamed from: e.a.l.c */
/* loaded from: classes.dex */
public abstract class RequestHandler2 {
    /* renamed from: a */
    public static RequestHandler2 m10878a(RequestHandler eVar) {
        return new RequestHandler2Adaptor(eVar);
    }

    /* renamed from: a */
    public abstract void mo10877a(Request<?> fVar);

    /* renamed from: a */
    public abstract void mo10876a(Request<?> fVar, Response<?> gVar);

    /* renamed from: a */
    public abstract void mo10875a(Request<?> fVar, Response<?> gVar, Exception exc);
}
