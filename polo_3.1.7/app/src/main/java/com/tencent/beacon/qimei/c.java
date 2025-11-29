package com.tencent.beacon.qimei;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.a.b;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.base.net.c.d;
import com.tencent.beacon.base.net.c.e;
import com.tencent.beacon.pack.QimeiPackage;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: QimeiQueryTask.java */
/* loaded from: classes2.dex */
public final class c implements Runnable, b<byte[]>, e.a {

    /* renamed from: a  reason: collision with root package name */
    public AtomicInteger f6250a = new AtomicInteger();

    /* renamed from: b  reason: collision with root package name */
    public final Context f6251b;

    /* compiled from: QimeiQueryTask.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.d();
            String a2 = f.a(c.this.f6251b);
            com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, "non-main process check local qimei: " + a2, new Object[0]);
            if (!TextUtils.isEmpty(a2)) {
                c.this.a(a2);
                f.a(System.currentTimeMillis());
                c.this.d();
            } else if (c.this.f6250a.getAndIncrement() <= 30) {
                c.this.c();
            }
        }
    }

    public c(Context context) {
        this.f6251b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, 4, "stop netListen.", new Object[0]);
        e.a(this);
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void b() {
    }

    @Override // java.lang.Runnable
    public void run() {
        e.a(this.f6251b, this);
        if (d.d()) {
            if (!com.tencent.beacon.a.c.b.f(this.f6251b)) {
                c();
                return;
            }
            QimeiSDK instance = QimeiSDK.getInstance();
            k a2 = k.a().a(RequestType.QIMEI).a(com.tencent.beacon.base.net.c.b.b(true), 8081).b(com.tencent.beacon.base.net.c.b.b(false)).a(instance.getAppKey()).a(102).b(103).a(com.tencent.beacon.qimei.a.a().c()).b("A141", instance.getBeaconIdInfo()).b("A142", String.valueOf(instance.getContext().getApplicationInfo().targetSdkVersion)).b("A143", instance.getOmgID()).b("A144", com.tencent.beacon.a.c.e.k().s()).b("A23", com.tencent.beacon.a.c.c.d().a()).a();
            com.tencent.beacon.base.net.d.c().a(a2).a(this);
            com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, 0, "QimeiQueryTask start. RequestEntity: %s", a2.toString());
        }
    }

    public void c() {
        com.tencent.beacon.a.b.a.a().a(300L, new a());
    }

    public void a(@NonNull byte[] bArr) {
        com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, 1, "onResponse length: %d. ", Integer.valueOf(bArr.length));
        com.tencent.beacon.pack.a aVar = new com.tencent.beacon.pack.a(bArr);
        QimeiPackage qimeiPackage = new QimeiPackage();
        qimeiPackage.readFrom(aVar);
        String str = qimeiPackage.qimei;
        com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, 2, "get new qimei: %s", str);
        if (!TextUtils.isEmpty(str)) {
            com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, 3, "dispatch qimei to listener and save qimei!", new Object[0]);
            a(str);
            f.a(this.f6251b, str);
            f.a(System.currentTimeMillis());
            d();
        }
    }

    @Override // com.tencent.beacon.base.net.a.b
    public void a(com.tencent.beacon.base.net.e eVar) {
        com.tencent.beacon.a.e.c.a(QimeiSDK.TAG, 1, "onFailure msg: %s. Waiting next query.", eVar.toString());
        com.tencent.beacon.a.b.d.b().a("498", eVar.toString());
        if (com.tencent.beacon.qimei.a.a().b().isEmpty()) {
            com.tencent.beacon.a.b.a.a().a(10000L, this);
        }
    }

    public void a(String str) {
        Qimei b2 = com.tencent.beacon.qimei.a.a().b();
        HashMap<String, String> a2 = f.a(str);
        if (a2 != null) {
            Qimei qimei = new Qimei(a2.get("A3"), a2.get("A153"), a2);
            f.b(this.f6251b, qimei.toString());
            b2 = qimei;
        }
        com.tencent.beacon.qimei.a.a().a(b2);
        a(a2);
    }

    private void a(HashMap<String, String> hashMap) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put("q_m", hashMap);
        com.tencent.beacon.a.a.b.a().a(new com.tencent.beacon.a.a.c(1, hashMap2));
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void a() {
        this.f6250a.set(0);
        com.tencent.beacon.a.b.a.a().a(this);
    }
}
