package com.efs.sdk.base.core.p305c;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.config.C4162b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p304b.AbstractC4137f;
import com.efs.sdk.base.core.p304b.C4129a;
import com.efs.sdk.base.core.p304b.C4140h;
import com.efs.sdk.base.core.p305c.C4150f;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p311f.C4183b;
import com.efs.sdk.base.core.p311f.C4186e;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p312a.C4192a;
import com.efs.sdk.base.core.util.p312a.C4195d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.c.d */
/* loaded from: classes.dex */
public final class HandlerC4147d extends Handler {

    /* renamed from: a */
    public int f15357a;

    /* renamed from: b */
    public AbstractC4146c f15358b;

    /* renamed from: c */
    private AbstractC4146c f15359c;

    /* renamed from: d */
    private List<String> f15360d;

    /* renamed from: e */
    private AtomicInteger f15361e;

    /* renamed from: f */
    private AbstractC4137f f15362f;

    /* renamed from: com.efs.sdk.base.core.c.d$a */
    /* loaded from: classes.dex */
    public static class C4148a {

        /* renamed from: a */
        private static final HandlerC4147d f15363a = new HandlerC4147d((byte) 0);
    }

    private HandlerC4147d() {
        super(C4192a.f15468a.getLooper());
        this.f15357a = 5;
        this.f15360d = new ArrayList();
        this.f15361e = new AtomicInteger(0);
        this.f15358b = new C4141a();
        this.f15359c = new C4186e();
        this.f15362f = new C4140h();
    }

    /* synthetic */ HandlerC4147d(byte b) {
        this();
    }

    /* renamed from: a */
    public static HandlerC4147d m13561a() {
        return C4148a.f15363a;
    }

    /* renamed from: a */
    public final void m13560a(Object obj, int i) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = obj;
        obtain.arg1 = i;
        sendMessage(obtain);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C4150f c4150f;
        C4162b c4162b;
        C4129a c4129a;
        List<File> list;
        C4187f c4187f;
        super.handleMessage(message);
        c4150f = C4150f.C4152a.f15371a;
        if (c4150f.m13558a()) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Object obj = message.obj;
                if (obj != null) {
                    this.f15360d.remove(obj.toString());
                }
                int incrementAndGet = message.arg1 != 0 ? this.f15361e.incrementAndGet() : 0;
                if (!this.f15360d.isEmpty()) {
                    return;
                }
                if (incrementAndGet < 5) {
                    sendEmptyMessage(0);
                    return;
                }
                this.f15361e.set(0);
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                Log.m13482i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                return;
            }
            c4162b = C4162b.C4163a.f15410a;
            String m13524a = c4162b.m13524a();
            if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(m13524a) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(m13524a)) {
                Log.m13482i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(m13524a)));
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                return;
            }
            List<C4167b> emptyList = Collections.emptyList();
            try {
                c4129a = C4129a.C4131b.f15340a;
                int i2 = this.f15357a;
                AbstractC4137f abstractC4137f = this.f15362f;
                c4129a.m13588a();
                c4129a.m13588a();
                File m13464f = C4191a.m13464f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
                if (!m13464f.exists()) {
                    list = Collections.emptyList();
                } else {
                    List<File> m13448d = C4197b.m13448d(m13464f);
                    if (c4129a.f15337b) {
                        c4187f = C4187f.C4188a.f15460a;
                        int size = m13448d.size();
                        if (c4187f.f15457b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                            C4183b c4183b = new C4183b("efs_core", "log_lag", c4187f.f15456a.f15450c);
                            c4183b.put("cnt", Integer.valueOf(size));
                            c4187f.f15457b.send(c4183b);
                        }
                        c4129a.f15337b = false;
                    }
                    Collections.sort(m13448d, c4129a.f15339d);
                    ArrayList arrayList = new ArrayList(i2);
                    for (int size2 = m13448d.size() - 1; size2 >= 0 && arrayList.size() < i2; size2--) {
                        File file = m13448d.get(size2);
                        if (file.exists() && (abstractC4137f == null || !abstractC4137f.mo13571a(file))) {
                            arrayList.add(file);
                        }
                    }
                    list = arrayList;
                }
                ArrayList arrayList2 = new ArrayList(i2);
                for (File file2 : list) {
                    C4167b m13587a = c4129a.m13587a(file2);
                    if (m13587a == null) {
                        Log.m13474w("efs.cache", "file upload error, name is " + file2.getName());
                    } else {
                        arrayList2.add(m13587a);
                    }
                }
                emptyList = arrayList2;
            } catch (Throwable unused) {
            }
            for (C4167b c4167b : emptyList) {
                if ("wa".equals(c4167b.f15429a.f15422a) || HandlerC4142b.m13570a().m13568a(c4167b.f15429a.f15422a, c4167b.m13519a())) {
                    AbstractC4146c abstractC4146c = this.f15358b;
                    if ("wa".equals(c4167b.f15429a.f15422a)) {
                        abstractC4146c = this.f15359c;
                    }
                    String uuid = UUID.randomUUID().toString();
                    this.f15360d.add(uuid);
                    if (C4195d.m13461a(new RunnableC4149e(c4167b, abstractC4146c, uuid)) == null) {
                        m13560a(uuid, -1);
                    }
                }
            }
            if (this.f15360d.size() > 0) {
                return;
            }
            sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
        }
    }
}
