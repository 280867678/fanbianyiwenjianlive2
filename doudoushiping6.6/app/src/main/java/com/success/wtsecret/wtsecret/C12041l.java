package com.success.wtsecret.wtsecret;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.one.cucumber.constants.C8911g;
import com.success.wtsecret.network.C12026a;
import com.success.wtsecret.p338e.C12005a;
import java.io.IOException;
import java.util.Random;
import java.util.UUID;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20164z;

/* renamed from: com.success.wtsecret.wtsecret.l */
/* loaded from: classes2.dex */
public class C12041l {
    /* renamed from: a */
    public static void m31555a(final String str, final String str2, final String str3, final AbstractC12040k kVar) {
        new Thread(new Runnable() { // from class: com.success.wtsecret.wtsecret.l.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                Handler handler = new Handler() { // from class: com.success.wtsecret.wtsecret.l.1.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        super.handleMessage(message);
                        if (AbstractC12040k.this != null) {
                            Object obj = message.obj;
                            if (obj instanceof Throwable) {
                                AbstractC12040k.this.mo31521a((Exception) obj);
                            } else {
                                AbstractC12040k.this.mo31520a((String) obj);
                            }
                        }
                    }
                };
                Message message = new Message();
                try {
                    message.obj = new C12026a(4).m31611a(str, str2, str3);
                } catch (Throwable th) {
                    C12039j.m31558e("请求URL：" + str, "HTTP 异常 ", th);
                    message.obj = th;
                }
                handler.sendMessage(message);
                Looper.loop();
            }
        }).start();
    }

    /* renamed from: a */
    public static void m31556a(final String str, final AbstractC12040k kVar) {
        new Thread(new Runnable() { // from class: com.success.wtsecret.wtsecret.l.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                Handler handler = new Handler() { // from class: com.success.wtsecret.wtsecret.l.2.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        super.handleMessage(message);
                        if (AbstractC12040k.this != null) {
                            Object obj = message.obj;
                            if (obj instanceof Throwable) {
                                AbstractC12040k.this.mo31521a((Exception) obj);
                            } else {
                                AbstractC12040k.this.mo31520a((String) obj);
                            }
                        }
                    }
                };
                Message message = new Message();
                message.obj = new C12026a(4).m31611a(str, "", "");
                handler.sendMessage(message);
                Looper.loop();
            }
        }).start();
    }

    /* renamed from: b */
    public static void m31554b(String str, String str2, String str3, final AbstractC12040k kVar) {
        String str4 = ((new Random().nextInt(100000000) % 90000001) + 10000000) + "";
        C20164z zVar = new C20164z();
        C19971ab.C19972a b = new C19971ab.C19972a().m8558a(str).m8548b(C8911g.f29073i, UUID.randomUUID().toString() + System.currentTimeMillis()).m8548b("Authorization", "").m8548b(C8911g.f29067c, "").m8548b(C8911g.f29074j, C8911g.f29012V).m8548b(C8911g.f29075k, String.valueOf(System.currentTimeMillis())).m8548b(C8911g.f29076l, str4).m8548b(C8911g.f29090z, "2").m8548b("release", str2).m8548b(C8911g.f28991A, str3);
        if (C12034g.m31585a().m31574k()) {
            b.m8548b("what", "1");
        }
        zVar.mo7596a(b.m8544d()).mo8430a(new AbstractC20001f() { // from class: com.success.wtsecret.wtsecret.l.3
            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar, IOException iOException) {
                AbstractC12040k.this.mo31521a(iOException);
            }

            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar, C19977ad adVar) {
                try {
                    String g = adVar.m8531h().m8496g();
                    String b2 = adVar.m8537b("domainVersion");
                    if (!TextUtils.isEmpty(b2)) {
                        C12005a.m31816b(b2);
                    }
                    AbstractC12040k.this.mo31520a(g);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
