package com.flurry.sdk;

import com.flurry.sdk.df;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class dd<RequestObjectType, ResponseObjectType> extends df {

    /* renamed from: a  reason: collision with root package name */
    public a<RequestObjectType, ResponseObjectType> f1852a;

    /* renamed from: b  reason: collision with root package name */
    public RequestObjectType f1853b;

    /* renamed from: c  reason: collision with root package name */
    public ds<RequestObjectType> f1854c;

    /* renamed from: d  reason: collision with root package name */
    public ds<ResponseObjectType> f1855d;
    public ResponseObjectType q;

    /* loaded from: classes.dex */
    public interface a<RequestObjectType, ResponseObjectType> {
        void a(dd<RequestObjectType, ResponseObjectType> ddVar, ResponseObjectType responseobjecttype);
    }

    public static /* synthetic */ void d(dd ddVar) {
        if (ddVar.f1852a != null && !ddVar.c()) {
            ddVar.f1852a.a(ddVar, ddVar.q);
        }
    }

    @Override // com.flurry.sdk.df, com.flurry.sdk.eb
    public final void a() {
        this.f1868h = new df.b() { // from class: com.flurry.sdk.dd.1
            @Override // com.flurry.sdk.df.b
            public final void a(OutputStream outputStream) throws Exception {
                if (dd.this.f1853b != null && dd.this.f1854c != null) {
                    dd.this.f1854c.a(outputStream, dd.this.f1853b);
                }
            }

            @Override // com.flurry.sdk.df.b
            public final void a(InputStream inputStream) throws Exception {
                if (dd.this.f1855d != null) {
                    dd ddVar = dd.this;
                    ddVar.q = ddVar.f1855d.a(inputStream);
                }
            }

            @Override // com.flurry.sdk.df.b
            public final void a() {
                dd.d(dd.this);
            }
        };
        super.a();
    }
}
