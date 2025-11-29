package com.vivo.push;

import android.content.Context;
import com.vivo.push.p419b.OnLogReceiveCommand;
import com.vivo.push.p424g.C4598s;

/* renamed from: com.vivo.push.j */
/* loaded from: classes2.dex */
public abstract class PushClientTask implements Runnable {

    /* renamed from: a */
    private int f19296a;

    /* renamed from: b */
    protected Context f19297b;

    /* renamed from: c */
    private PushCommand f19298c;

    /* renamed from: a */
    protected abstract void mo5073a(PushCommand mVar);

    public PushClientTask(PushCommand mVar) {
        this.f19296a = -1;
        this.f19298c = mVar;
        this.f19296a = mVar.m5061h();
        if (this.f19296a >= 0) {
            this.f19297b = PushClientManager.m5098a().m5081f();
            return;
        }
        throw new IllegalArgumentException("PushTask need a > 0 task id.");
    }

    /* renamed from: a */
    public final int m5074a() {
        return this.f19296a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f19297b;
        if (context != null && !(this.f19298c instanceof OnLogReceiveCommand)) {
            C4598s.m5134a(context, "[执行指令]" + this.f19298c);
        }
        mo5073a(this.f19298c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        PushCommand mVar = this.f19298c;
        sb.append(mVar == null ? "[null]" : mVar.toString());
        sb.append("}");
        return sb.toString();
    }
}
