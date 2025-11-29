package com.tencent.beacon.qimei;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p033c.Constant;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.base.net.p033c.NetworkStateReceiver;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.pack.JceInputStream;
import com.tencent.beacon.pack.QimeiPackage;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.beacon.qimei.c */
/* loaded from: classes2.dex */
public final class QimeiQueryTask implements Runnable, Callback<byte[]>, NetworkStateReceiver.AbstractC3291a {

    /* renamed from: a */
    public AtomicInteger f10207a = new AtomicInteger();

    /* renamed from: b */
    public final Context f10208b;

    /* compiled from: QimeiQueryTask.java */
    /* renamed from: com.tencent.beacon.qimei.c$a */
    /* loaded from: classes2.dex */
    public class RunnableC3310a implements Runnable {
        public RunnableC3310a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            QimeiUtil.m12510d();
            String a = QimeiUtil.m12517a(QimeiQueryTask.this.f10208b);
            ELog.m12910a(QimeiSDK.TAG, "non-main process check local qimei: " + a, new Object[0]);
            if (!TextUtils.isEmpty(a)) {
                QimeiQueryTask.this.m12527a(a);
                QimeiUtil.m12518a(System.currentTimeMillis());
                QimeiQueryTask.this.m12520d();
            } else if (QimeiQueryTask.this.f10207a.getAndIncrement() <= 30) {
                QimeiQueryTask.this.m12522c();
            }
        }
    }

    public QimeiQueryTask(Context context) {
        this.f10208b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m12520d() {
        ELog.m12911a(QimeiSDK.TAG, 4, "stop netListen.", new Object[0]);
        NetworkStateReceiver.m12769a(this);
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: b */
    public void mo12524b() {
    }

    @Override // java.lang.Runnable
    public void run() {
        NetworkStateReceiver.m12770a(this.f10208b, this);
        if (NetUtils.m12772d()) {
            if (!AppInfo.m13019f(this.f10208b)) {
                m12522c();
                return;
            }
            QimeiSDK instance = QimeiSDK.getInstance();
            JceRequestEntity a = JceRequestEntity.m12854a().m12844a(RequestType.QIMEI).m12841a(Constant.m12792b(true), 8081).m12837b(Constant.m12792b(false)).m12842a(instance.getAppKey()).m12845a(102).m12838b(103).m12843a(QimeiInfo.m12534a().m12531c()).m12836b("A141", instance.getBeaconIdInfo()).m12836b("A142", String.valueOf(instance.getContext().getApplicationInfo().targetSdkVersion)).m12836b("A143", instance.getOmgID()).m12836b("A144", DeviceInfo.m12984k().m12976s()).m12836b("A23", BeaconInfo.m13006d().m13016a()).m12846a();
            BeaconNet.m12758c().m12764a(a).m12858a(this);
            ELog.m12911a(QimeiSDK.TAG, 0, "QimeiQueryTask start. RequestEntity: %s", a.toString());
        }
    }

    /* renamed from: c */
    public void m12522c() {
        AbsAsyncTask.m13063a().mo13049a(300L, new RunnableC3310a());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo983a(@NonNull byte[] bArr) {
        ELog.m12911a(QimeiSDK.TAG, 1, "onResponse length: %d. ", Integer.valueOf(bArr.length));
        JceInputStream aVar = new JceInputStream(bArr);
        QimeiPackage qimeiPackage = new QimeiPackage();
        qimeiPackage.readFrom(aVar);
        String str = qimeiPackage.qimei;
        ELog.m12911a(QimeiSDK.TAG, 2, "get new qimei: %s", str);
        if (!TextUtils.isEmpty(str)) {
            ELog.m12911a(QimeiSDK.TAG, 3, "dispatch qimei to listener and save qimei!", new Object[0]);
            m12527a(str);
            QimeiUtil.m12516a(this.f10208b, str);
            QimeiUtil.m12518a(System.currentTimeMillis());
            m12520d();
        }
    }

    @Override // com.tencent.beacon.base.net.p031a.Callback
    /* renamed from: a */
    public void mo985a(NetFailure eVar) {
        ELog.m12911a(QimeiSDK.TAG, 1, "onFailure msg: %s. Waiting next query.", eVar.toString());
        AttaReport.m13056b().m13060a("498", eVar.toString());
        if (QimeiInfo.m12534a().m12532b().isEmpty()) {
            AbsAsyncTask.m13063a().mo13049a(10000L, this);
        }
    }

    /* renamed from: a */
    public void m12527a(String str) {
        Qimei b = QimeiInfo.m12534a().m12532b();
        HashMap<String, String> a = QimeiUtil.m12515a(str);
        if (a != null) {
            Qimei qimei = new Qimei(a.get("A3"), a.get("A153"), a);
            QimeiUtil.m12512b(this.f10208b, qimei.toString());
            b = qimei;
        }
        QimeiInfo.m12534a().m12533a(b);
        m12526a(a);
    }

    /* renamed from: a */
    private void m12526a(HashMap<String, String> hashMap) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put("q_m", hashMap);
        BeaconBus.m13071a().m13068a(new BusEvent(1, hashMap2));
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: a */
    public void mo12529a() {
        this.f10207a.set(0);
        AbsAsyncTask.m13063a().mo13048a(this);
    }
}
