package com.alipay.android.phone.mrpc.core;

import com.coremedia.iso.boxes.UserBox;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;
import org.eclipse.jetty.http.HttpHeaderValues;

/* renamed from: com.alipay.android.phone.mrpc.core.j */
/* loaded from: classes.dex */
public final class C0935j extends AbstractC0914a {

    /* renamed from: g */
    private AbstractC0932g f126g;

    public C0935j(AbstractC0932g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f126g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0948v
    /* renamed from: a */
    public final Object mo2544a() {
        C0941o oVar = new C0941o(this.f126g.mo2597a());
        oVar.m2576a(this.f95b);
        oVar.m2580a(this.f98e);
        oVar.m2577a(this.f99f);
        oVar.m2579a("id", String.valueOf(this.f97d));
        oVar.m2579a("operationType", this.f96c);
        oVar.m2579a(HttpHeaderValues.GZIP, String.valueOf(this.f126g.mo2594d()));
        oVar.m2578a((Header) new BasicHeader(UserBox.TYPE, UUID.randomUUID().toString()));
        List<Header> b = this.f126g.mo2595c().m2613b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.m2578a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C0947u uVar = this.f126g.mo2596b().mo2585a(oVar).get();
            if (uVar != null) {
                return uVar.m2546b();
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
