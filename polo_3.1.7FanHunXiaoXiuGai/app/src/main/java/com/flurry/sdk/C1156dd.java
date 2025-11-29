package com.flurry.sdk;

import com.flurry.sdk.C1161df;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.dd */
/* loaded from: classes.dex */
public final class C1156dd<RequestObjectType, ResponseObjectType> extends C1161df {

    /* renamed from: a */
    public AbstractC1158a<RequestObjectType, ResponseObjectType> f2634a;

    /* renamed from: b */
    public RequestObjectType f2635b;

    /* renamed from: c */
    public AbstractC1190ds<RequestObjectType> f2636c;

    /* renamed from: d */
    public AbstractC1190ds<ResponseObjectType> f2637d;

    /* renamed from: q */
    public ResponseObjectType f2638q;

    /* renamed from: com.flurry.sdk.dd$a */
    /* loaded from: classes.dex */
    public interface AbstractC1158a<RequestObjectType, ResponseObjectType> {
        /* renamed from: a */
        void mo19487a(C1156dd<RequestObjectType, ResponseObjectType> ddVar, ResponseObjectType responseobjecttype);
    }

    /* renamed from: d */
    public static /* synthetic */ void m19571d(C1156dd ddVar) {
        if (ddVar.f2634a != null && !ddVar.m19566c()) {
            ddVar.f2634a.mo19487a(ddVar, ddVar.f2638q);
        }
    }

    @Override // com.flurry.sdk.C1161df, com.flurry.sdk.AbstractRunnableC1204eb
    /* renamed from: a */
    public final void mo19295a() {
        this.f2651h = new C1161df.AbstractC1165b() { // from class: com.flurry.sdk.dd.1
            @Override // com.flurry.sdk.C1161df.AbstractC1165b
            /* renamed from: a */
            public final void mo19561a(OutputStream outputStream) throws Exception {
                if (C1156dd.this.f2635b != null && C1156dd.this.f2636c != null) {
                    C1156dd.this.f2636c.mo19524a(outputStream, C1156dd.this.f2635b);
                }
            }

            @Override // com.flurry.sdk.C1161df.AbstractC1165b
            /* renamed from: a */
            public final void mo19562a(InputStream inputStream) throws Exception {
                if (C1156dd.this.f2637d != null) {
                    C1156dd ddVar = C1156dd.this;
                    ddVar.f2638q = ddVar.f2637d.mo19525a(inputStream);
                }
            }

            @Override // com.flurry.sdk.C1161df.AbstractC1165b
            /* renamed from: a */
            public final void mo19563a() {
                C1156dd.m19571d(C1156dd.this);
            }
        };
        super.mo19295a();
    }
}
