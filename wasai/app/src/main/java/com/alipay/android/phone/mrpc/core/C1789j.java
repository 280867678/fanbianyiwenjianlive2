package com.alipay.android.phone.mrpc.core;

import com.tencent.qcloud.core.http.HttpConstants;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* renamed from: com.alipay.android.phone.mrpc.core.j */
/* loaded from: classes.dex */
public final class C1789j extends AbstractC1768a {

    /* renamed from: g */
    private AbstractC1786g f7995g;

    public C1789j(AbstractC1786g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, HttpConstants.ContentType.X_WWW_FORM_URLENCODED, z);
        this.f7995g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC1802v
    /* renamed from: a */
    public final Object mo16736a() {
        C1795o oVar = new C1795o(this.f7995g.mo16789a());
        oVar.m16768a(this.f7964b);
        oVar.m16772a(this.f7967e);
        oVar.m16769a(this.f7968f);
        oVar.m16771a("id", String.valueOf(this.f7966d));
        oVar.m16771a("operationType", this.f7965c);
        oVar.m16771a("gzip", String.valueOf(this.f7995g.mo16786d()));
        oVar.m16770a((Header) new BasicHeader("uuid", UUID.randomUUID().toString()));
        List<Header> b = this.f7995g.mo16787c().m16805b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.m16770a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C1801u uVar = this.f7995g.mo16788b().mo16777a(oVar).get();
            if (uVar != null) {
                return uVar.m16738b();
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
