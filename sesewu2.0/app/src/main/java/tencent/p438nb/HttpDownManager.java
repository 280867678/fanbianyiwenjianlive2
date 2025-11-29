package tencent.p438nb;

import java.io.File;
import java.io.IOException;
import tencent.p332jt.AbstractC2797k0;
import tencent.p376lb.HttpTimeException;
import tencent.p702vr.AbstractC5961d;

/* renamed from: tencent.nb.c */
/* loaded from: classes.dex */
public class HttpDownManager implements AbstractC5961d<AbstractC2797k0, DownInfo> {

    /* renamed from: a */
    public final /* synthetic */ DownInfo f14771a;
    public final /* synthetic */ C3429d this$0;

    public HttpDownManager(C3429d dVar, DownInfo aVar) {
        this.this$0 = dVar;
        this.f14771a = aVar;
    }

    @Override // tencent.p702vr.AbstractC5961d
    public DownInfo apply(AbstractC2797k0 k0Var) {
        try {
            C3429d.m6785a(this.this$0, k0Var, new File(this.f14771a.f14755b), this.f14771a);
            return this.f14771a;
        } catch (IOException e) {
            throw new HttpTimeException(e.getMessage());
        }
    }
}
