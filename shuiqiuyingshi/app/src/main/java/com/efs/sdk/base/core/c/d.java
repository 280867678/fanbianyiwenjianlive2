package com.efs.sdk.base.core.c;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.b.h;
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.config.b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class d extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public int f1178a;

    /* renamed from: b  reason: collision with root package name */
    public c f1179b;
    private c c;
    private List<String> d;
    private AtomicInteger e;
    private com.efs.sdk.base.core.b.f f;

    /* synthetic */ d(byte b2) {
        this();
    }

    private d() {
        super(com.efs.sdk.base.core.util.concurrent.a.f1245a.getLooper());
        this.f1178a = 5;
        this.d = new ArrayList();
        this.e = new AtomicInteger(0);
        this.f1179b = new com.efs.sdk.base.core.c.a();
        this.c = new com.efs.sdk.base.core.f.e();
        this.f = new h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final d f1180a = new d((byte) 0);
    }

    public static d a() {
        return a.f1180a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        f fVar;
        com.efs.sdk.base.core.config.b bVar;
        com.efs.sdk.base.core.b.a aVar;
        List<File> list;
        com.efs.sdk.base.core.f.f fVar2;
        super.handleMessage(message);
        fVar = f.a.f1187a;
        if (fVar.a()) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Object obj = message.obj;
                if (obj != null) {
                    this.d.remove(obj.toString());
                }
                int incrementAndGet = message.arg1 != 0 ? this.e.incrementAndGet() : 0;
                if (!this.d.isEmpty()) {
                    return;
                }
                if (incrementAndGet < 5) {
                    sendEmptyMessage(0);
                    return;
                }
                this.e.set(0);
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                Log.i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                return;
            }
            bVar = b.a.f1202a;
            String a2 = bVar.a();
            if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(a2) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(a2)) {
                Log.i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(a2)));
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                return;
            }
            List<com.efs.sdk.base.core.d.b> emptyList = Collections.emptyList();
            try {
                aVar = a.b.f1167a;
                int i2 = this.f1178a;
                com.efs.sdk.base.core.b.f fVar3 = this.f;
                aVar.a();
                aVar.a();
                File f = com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
                if (!f.exists()) {
                    list = Collections.emptyList();
                } else {
                    List<File> d = com.efs.sdk.base.core.util.b.d(f);
                    if (aVar.f1166b) {
                        fVar2 = f.a.f1228a;
                        int size = d.size();
                        if (fVar2.f1227b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                            com.efs.sdk.base.core.f.b bVar2 = new com.efs.sdk.base.core.f.b("efs_core", "log_lag", fVar2.f1226a.c);
                            bVar2.put("cnt", Integer.valueOf(size));
                            fVar2.f1227b.send(bVar2);
                        }
                        aVar.f1166b = false;
                    }
                    Collections.sort(d, aVar.d);
                    ArrayList arrayList = new ArrayList(i2);
                    for (int size2 = d.size() - 1; size2 >= 0 && arrayList.size() < i2; size2--) {
                        File file = d.get(size2);
                        if (file.exists() && (fVar3 == null || !fVar3.a(file))) {
                            arrayList.add(file);
                        }
                    }
                    list = arrayList;
                }
                ArrayList arrayList2 = new ArrayList(i2);
                for (File file2 : list) {
                    com.efs.sdk.base.core.d.b a3 = aVar.a(file2);
                    if (a3 == null) {
                        Log.w("efs.cache", "file upload error, name is " + file2.getName());
                    } else {
                        arrayList2.add(a3);
                    }
                }
                emptyList = arrayList2;
            } catch (Throwable unused) {
            }
            for (com.efs.sdk.base.core.d.b bVar3 : emptyList) {
                if ("wa".equals(bVar3.f1209a.f1207a) || b.a().a(bVar3.f1209a.f1207a, bVar3.a())) {
                    c cVar = this.f1179b;
                    if ("wa".equals(bVar3.f1209a.f1207a)) {
                        cVar = this.c;
                    }
                    String uuid = UUID.randomUUID().toString();
                    this.d.add(uuid);
                    if (WorkThreadUtil.submit(new e(bVar3, cVar, uuid)) == null) {
                        a(uuid, -1);
                    }
                }
            }
            if (this.d.size() > 0) {
                return;
            }
            sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Object obj, int i) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = obj;
        obtain.arg1 = i;
        sendMessage(obtain);
    }
}
