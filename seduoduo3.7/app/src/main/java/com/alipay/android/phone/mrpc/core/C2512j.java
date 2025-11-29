package com.alipay.android.phone.mrpc.core;

import com.lody.virtual.server.p371pm.VUserManagerService;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* renamed from: com.alipay.android.phone.mrpc.core.j */
/* loaded from: classes.dex */
public final class C2512j extends AbstractC2491a {

    /* renamed from: g */
    public AbstractC2509g f8644g;

    public C2512j(AbstractC2509g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f8644g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC2525v
    /* renamed from: a */
    public final Object mo35828a() {
        C2518o oVar = new C2518o(this.f8644g.mo35881a());
        oVar.m35860a(this.f8613b);
        oVar.m35864a(this.f8616e);
        oVar.m35861a(this.f8617f);
        oVar.m35863a(VUserManagerService.ATTR_ID, String.valueOf(this.f8615d));
        oVar.m35863a("operationType", this.f8614c);
        oVar.m35863a("gzip", String.valueOf(this.f8644g.mo35878d()));
        oVar.m35862a(new BasicHeader("uuid", UUID.randomUUID().toString()));
        List<Header> b = this.f8644g.mo35879c().m35897b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.m35862a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C2524u uVar = this.f8644g.mo35880b().mo35869a(oVar).get();
            if (uVar != null) {
                return uVar.m35830b();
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
