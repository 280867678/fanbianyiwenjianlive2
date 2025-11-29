package com.alipay.android.phone.mrpc.core;

import com.coremedia.iso.boxes.UserBox;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* renamed from: com.alipay.android.phone.mrpc.core.j */
public final class C0889j extends AbstractC0868a {

    /* renamed from: g */
    private AbstractC0886g f793g;

    public C0889j(AbstractC0886g gVar, Method method, int i, String str, byte[] bArr, boolean z) {
        super(method, i, str, bArr, "application/x-www-form-urlencoded", z);
        this.f793g = gVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.AbstractC0902v
    /* renamed from: a */
    public final Object mo12553a() {
        C0895o oVar = new C0895o(this.f793g.mo12548a());
        oVar.mo12565a(this.f762b);
        oVar.mo12561a(this.f765e);
        oVar.mo12564a(this.f766f);
        oVar.mo12562a(DatabaseFieldConfigLoader.FIELD_NAME_ID, String.valueOf(this.f764d));
        oVar.mo12562a("operationType", this.f763c);
        oVar.mo12562a("gzip", String.valueOf(this.f793g.mo12551d()));
        oVar.mo12563a((Header) new BasicHeader(UserBox.TYPE, UUID.randomUUID().toString()));
        List<Header> b = this.f793g.mo12550c().mo12525b();
        if (b != null && !b.isEmpty()) {
            for (Header header : b) {
                oVar.mo12563a(header);
            }
        }
        StringBuilder sb = new StringBuilder("threadid = ");
        sb.append(Thread.currentThread().getId());
        sb.append("; ");
        sb.append(oVar.toString());
        try {
            C0901u uVar = this.f793g.mo12549b().mo12527a(oVar).get();
            if (uVar != null) {
                return uVar.mo12584b();
            }
            throw new RpcException((Integer) 9, "response is null");
        } catch (InterruptedException e) {
            throw new RpcException(13, "", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null || !(cause instanceof HttpException)) {
                throw new RpcException(9, "", e2);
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
        } catch (CancellationException e3) {
            throw new RpcException(13, "", e3);
        }
    }
}
