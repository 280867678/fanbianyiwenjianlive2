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
public final class C1561j extends AbstractC1540a {

    /* renamed from: g */
    private AbstractC1558g f10931g;

    public C1561j(AbstractC1558g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f10931g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1574v
    /* renamed from: a */
    public final Object mo33065a() {
        C1567o oVar = new C1567o(this.f10931g.mo33118a());
        oVar.m33097a(this.f10900b);
        oVar.m33101a(this.f10903e);
        oVar.m33098a(this.f10904f);
        oVar.m33100a("id", String.valueOf(this.f10902d));
        oVar.m33100a("operationType", this.f10901c);
        oVar.m33100a("gzip", String.valueOf(this.f10931g.mo33115d()));
        oVar.m33099a((Header) new BasicHeader("uuid", UUID.randomUUID().toString()));
        List<Header> b = this.f10931g.mo33116c().m33134b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.m33099a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C1573u uVar = this.f10931g.mo33117b().mo33106a(oVar).get();
            if (uVar != null) {
                return uVar.m33067b();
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
