package com.alipay.android.phone.mrpc.core;

import com.p117c.p118a.p119a.C3858bk;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* renamed from: com.alipay.android.phone.mrpc.core.j */
/* loaded from: classes2.dex */
public final class C2646j extends AbstractC2625a {

    /* renamed from: g */
    private AbstractC2643g f5173g;

    public C2646j(AbstractC2643g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f5173g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2659v
    /* renamed from: a */
    public final Object mo67111a() {
        C2652o oVar = new C2652o(this.f5173g.mo67164a());
        oVar.m67143a(this.f5142b);
        oVar.m67147a(this.f5145e);
        oVar.m67144a(this.f5146f);
        oVar.m67146a("id", String.valueOf(this.f5144d));
        oVar.m67146a("operationType", this.f5143c);
        oVar.m67146a("gzip", String.valueOf(this.f5173g.mo67161d()));
        oVar.m67145a((Header) new BasicHeader(C3858bk.f11338b, UUID.randomUUID().toString()));
        List<Header> b = this.f5173g.mo67162c().m67180b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.m67145a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C2658u uVar = this.f5173g.mo67163b().mo67152a(oVar).get();
            if (uVar != null) {
                return uVar.m67113b();
            }
            throw new RpcException((Integer) 9, "response is null");
        } catch (InterruptedException e) {
            throw new RpcException(13, "", e);
        } catch (CancellationException e2) {
            throw new RpcException(13, "", e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause == null || !(cause instanceof HttpException)) {
                throw new RpcException(9, "", e3);
            }
            HttpException httpException = (HttpException) cause;
            int code = httpException.getCode();
            switch (code) {
                case 1:
                    code = 2;
                    break;
                case 2:
                    code = 3;
                    break;
                case 3:
                    code = 4;
                    break;
                case 4:
                    code = 5;
                    break;
                case 5:
                    code = 6;
                    break;
                case 6:
                    code = 7;
                    break;
                case 7:
                    code = 8;
                    break;
                case 8:
                    code = 15;
                    break;
                case 9:
                    code = 16;
                    break;
            }
            throw new RpcException(Integer.valueOf(code), httpException.getMsg());
        }
    }
}
