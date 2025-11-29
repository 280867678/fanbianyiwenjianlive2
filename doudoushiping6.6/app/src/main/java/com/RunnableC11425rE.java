package com;

import android.app.Application;
import android.os.Handler;
import arm.a5;
import arm.y4;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;

/* compiled from: ۖۖۖۖۖۢۢۢۢۖۢۖۖۢۖۖۖۖۖۖۖۖۢۖۢۖۢۢۖۢ */
/* renamed from: com.rE */
/* loaded from: classes6.dex */
public class RunnableC11425rE implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Application f39106a;

    /* renamed from: b */
    public final /* synthetic */ int f39107b;

    /* renamed from: c */
    public final /* synthetic */ Handler f39108c;

    /* renamed from: d */
    public final /* synthetic */ C11426rF f39109d;

    public RunnableC11425rE(C11426rF rFVar, Application application, int i, Handler handler) {
        this.f39109d = rFVar;
        this.f39106a = application;
        this.f39107b = i;
        this.f39108c = handler;
    }

    /* renamed from: a */
    public static /* synthetic */ void m33637a(C7726jS jSVar) {
        if (jSVar.getCode() != 200) {
            System.exit(0);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C7706iz b = C7706iz.m44029b();
        C4557eK eKVar = C4557eK.f13260a;
        String str = C7715jH.appkey.get();
        String a = C11458rl.m33511a(this.f39106a.getApplicationContext());
        String str2 = this.f39109d.f39117g.get();
        int i = this.f39107b;
        if (b != null) {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(TransferTable.f7663g, str);
            hashMap.put(C16443b.f51494f, a);
            hashMap.put("token", str2);
            hashMap.put("type", Integer.valueOf(i));
            b.m44032a((y4<?>) eKVar, hashMap, (a5) EnumC11473s.TOKENCHECK, C7726jS.class);
            this.f39108c.postDelayed(this, 60000L);
            return;
        }
        throw null;
    }
}
