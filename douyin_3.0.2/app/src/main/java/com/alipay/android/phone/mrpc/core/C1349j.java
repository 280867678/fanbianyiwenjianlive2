package com.alipay.android.phone.mrpc.core;

import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* renamed from: com.alipay.android.phone.mrpc.core.j */
/* loaded from: classes.dex */
public final class C1349j extends AbstractC1328a {

    /* renamed from: g */
    private AbstractC1346g f9401g;

    public C1349j(AbstractC1346g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f9401g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1362v
    /* renamed from: a */
    public final Object mo29221a() {
        C1355o oVar = new C1355o(this.f9401g.mo29274a());
        oVar.m29253a(this.f9370b);
        oVar.m29257a(this.f9373e);
        oVar.m29254a(this.f9374f);
        oVar.m29256a("id", String.valueOf(this.f9372d));
        oVar.m29256a("operationType", this.f9371c);
        oVar.m29256a("gzip", String.valueOf(this.f9401g.mo29271d()));
        oVar.m29255a((Header) new BasicHeader("uuid", UUID.randomUUID().toString()));
        List<Header> b = this.f9401g.mo29272c().m29290b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.m29255a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C1361u uVar = this.f9401g.mo29273b().mo29262a(oVar).get();
            if (uVar != null) {
                return uVar.m29223b();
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
