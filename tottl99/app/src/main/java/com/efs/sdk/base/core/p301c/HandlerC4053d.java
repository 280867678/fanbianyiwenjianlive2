package com.efs.sdk.base.core.p301c;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.config.C4068b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300b.AbstractC4043f;
import com.efs.sdk.base.core.p300b.C4035a;
import com.efs.sdk.base.core.p300b.C4046h;
import com.efs.sdk.base.core.p301c.C4056f;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p307f.C4089b;
import com.efs.sdk.base.core.p307f.C4092e;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p308a.C4098a;
import com.efs.sdk.base.core.util.p308a.C4101d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.c.d */
/* loaded from: classes.dex */
public final class HandlerC4053d extends Handler {

    /* renamed from: a */
    public int f15173a;

    /* renamed from: b */
    public AbstractC4052c f15174b;

    /* renamed from: c */
    private AbstractC4052c f15175c;

    /* renamed from: d */
    private List<String> f15176d;

    /* renamed from: e */
    private AtomicInteger f15177e;

    /* renamed from: f */
    private AbstractC4043f f15178f;

    /* renamed from: com.efs.sdk.base.core.c.d$a */
    /* loaded from: classes.dex */
    public static class C4054a {

        /* renamed from: a */
        private static final HandlerC4053d f15179a = new HandlerC4053d((byte) 0);
    }

    private HandlerC4053d() {
        super(C4098a.f15284a.getLooper());
        this.f15173a = 5;
        this.f15176d = new ArrayList();
        this.f15177e = new AtomicInteger(0);
        this.f15174b = new C4047a();
        this.f15175c = new C4092e();
        this.f15178f = new C4046h();
    }

    /* synthetic */ HandlerC4053d(byte b) {
        this();
    }

    /* renamed from: a */
    public static HandlerC4053d m17777a() {
        return C4054a.f15179a;
    }

    /* renamed from: a */
    public final void mo14429a(Object obj, int i) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = obj;
        obtain.arg1 = i;
        sendMessage(obtain);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C4056f c4056f;
        C4068b c4068b;
        C4035a c4035a;
        List<File> list;
        C4093f c4093f;
        super.handleMessage(message);
        c4056f = C4056f.C4058a.f15187a;
        if (c4056f.mo14432a()) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Object obj = message.obj;
                if (obj != null) {
                    this.f15176d.remove(obj.toString());
                }
                int incrementAndGet = message.arg1 != 0 ? this.f15177e.incrementAndGet() : 0;
                if (!this.f15176d.isEmpty()) {
                    return;
                }
                if (incrementAndGet < 5) {
                    sendEmptyMessage(0);
                    return;
                }
                this.f15177e.set(0);
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                Log.m17864i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                return;
            }
            c4068b = C4068b.C4069a.f15226a;
            String mo14476a = c4068b.mo14476a();
            if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(mo14476a) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(mo14476a)) {
                Log.m17864i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(mo14476a)));
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                return;
            }
            List<C4073b> emptyList = Collections.emptyList();
            try {
                c4035a = C4035a.C4037b.f15156a;
                int i2 = this.f15173a;
                AbstractC4043f abstractC4043f = this.f15178f;
                c4035a.mo14415a();
                c4035a.mo14415a();
                File m17882f = C4097a.m17882f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
                if (!m17882f.exists()) {
                    list = Collections.emptyList();
                } else {
                    List<File> m17899d = C4103b.m17899d(m17882f);
                    if (c4035a.f15153b) {
                        c4093f = C4093f.C4094a.f15276a;
                        int size = m17899d.size();
                        if (c4093f.f15273b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                            C4089b c4089b = new C4089b("efs_core", "log_lag", c4093f.f15272a.f15266c);
                            c4089b.put("cnt", Integer.valueOf(size));
                            c4093f.f15273b.send(c4089b);
                        }
                        c4035a.f15153b = false;
                    }
                    Collections.sort(m17899d, c4035a.f15155d);
                    ArrayList arrayList = new ArrayList(i2);
                    for (int size2 = m17899d.size() - 1; size2 >= 0 && arrayList.size() < i2; size2--) {
                        File file = m17899d.get(size2);
                        if (file.exists() && (abstractC4043f == null || !abstractC4043f.mo14424a(file))) {
                            arrayList.add(file);
                        }
                    }
                    list = arrayList;
                }
                ArrayList arrayList2 = new ArrayList(i2);
                for (File file2 : list) {
                    C4073b mo14414a = c4035a.mo14414a(file2);
                    if (mo14414a == null) {
                        Log.m17872w("efs.cache", "file upload error, name is " + file2.getName());
                    } else {
                        arrayList2.add(mo14414a);
                    }
                }
                emptyList = arrayList2;
            } catch (Throwable unused) {
            }
            for (C4073b c4073b : emptyList) {
                if ("wa".equals(c4073b.f15245a.f15238a) || HandlerC4048b.m17768a().mo14427a(c4073b.f15245a.f15238a, c4073b.mo14483a())) {
                    AbstractC4052c abstractC4052c = this.f15174b;
                    if ("wa".equals(c4073b.f15245a.f15238a)) {
                        abstractC4052c = this.f15175c;
                    }
                    String uuid = UUID.randomUUID().toString();
                    this.f15176d.add(uuid);
                    if (C4101d.m17886a(new RunnableC4055e(c4073b, abstractC4052c, uuid)) == null) {
                        mo14429a(uuid, -1);
                    }
                }
            }
            if (this.f15176d.size() > 0) {
                return;
            }
            sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
        }
    }
}
