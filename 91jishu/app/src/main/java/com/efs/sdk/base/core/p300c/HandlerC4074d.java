package com.efs.sdk.base.core.p300c;

import android.os.Handler;
import android.os.Message;
import com.efs.sdk.base.core.config.C4089b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299b.AbstractC4064f;
import com.efs.sdk.base.core.p299b.C4056a;
import com.efs.sdk.base.core.p299b.C4067h;
import com.efs.sdk.base.core.p300c.C4077f;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p306f.C4110b;
import com.efs.sdk.base.core.p306f.C4113e;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.p307a.C4119a;
import com.efs.sdk.base.core.util.p307a.C4122d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.base.core.c.d */
/* loaded from: classes.dex */
public final class HandlerC4074d extends Handler {

    /* renamed from: a */
    public int f15184a;

    /* renamed from: b */
    public AbstractC4073c f15185b;

    /* renamed from: c */
    private AbstractC4073c f15186c;

    /* renamed from: d */
    private List<String> f15187d;

    /* renamed from: e */
    private AtomicInteger f15188e;

    /* renamed from: f */
    private AbstractC4064f f15189f;

    /* renamed from: com.efs.sdk.base.core.c.d$a */
    /* loaded from: classes.dex */
    public static class C4075a {

        /* renamed from: a */
        private static final HandlerC4074d f15190a = new HandlerC4074d((byte) 0);
    }

    private HandlerC4074d() {
        super(C4119a.f15295a.getLooper());
        this.f15184a = 5;
        this.f15187d = new ArrayList();
        this.f15188e = new AtomicInteger(0);
        this.f15185b = new C4068a();
        this.f15186c = new C4113e();
        this.f15189f = new C4067h();
    }

    /* synthetic */ HandlerC4074d(byte b) {
        this();
    }

    /* renamed from: a */
    public static HandlerC4074d m12650a() {
        return C4075a.f15190a;
    }

    /* renamed from: a */
    public final void m12649a(Object obj, int i) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = obj;
        obtain.arg1 = i;
        sendMessage(obtain);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C4077f c4077f;
        C4089b c4089b;
        C4056a c4056a;
        List<File> list;
        C4114f c4114f;
        super.handleMessage(message);
        c4077f = C4077f.C4079a.f15198a;
        if (c4077f.m12647a()) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                Object obj = message.obj;
                if (obj != null) {
                    this.f15187d.remove(obj.toString());
                }
                int incrementAndGet = message.arg1 != 0 ? this.f15188e.incrementAndGet() : 0;
                if (!this.f15187d.isEmpty()) {
                    return;
                }
                if (incrementAndGet < 5) {
                    sendEmptyMessage(0);
                    return;
                }
                this.f15188e.set(0);
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendDelayMills());
                Log.m12571i("efs.send_log", "request error cnt gt 5, next request delay 10s");
                return;
            }
            c4089b = C4089b.C4090a.f15237a;
            String m12613a = c4089b.m12613a();
            if (NetworkUtil.NETWORK_CLASS_DENIED.equalsIgnoreCase(m12613a) || NetworkUtil.NETWORK_CLASS_DISCONNECTED.equalsIgnoreCase(m12613a)) {
                Log.m12571i("efs.send_log", "log cann't be send because net status is ".concat(String.valueOf(m12613a)));
                sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
                return;
            }
            List<C4094b> emptyList = Collections.emptyList();
            try {
                c4056a = C4056a.C4058b.f15167a;
                int i2 = this.f15184a;
                AbstractC4064f abstractC4064f = this.f15189f;
                c4056a.m12677a();
                c4056a.m12677a();
                File m12553f = C4118a.m12553f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
                if (!m12553f.exists()) {
                    list = Collections.emptyList();
                } else {
                    List<File> m12537d = C4124b.m12537d(m12553f);
                    if (c4056a.f15164b) {
                        c4114f = C4114f.C4115a.f15287a;
                        int size = m12537d.size();
                        if (c4114f.f15284b != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                            C4110b c4110b = new C4110b("efs_core", "log_lag", c4114f.f15283a.f15277c);
                            c4110b.put("cnt", Integer.valueOf(size));
                            c4114f.f15284b.send(c4110b);
                        }
                        c4056a.f15164b = false;
                    }
                    Collections.sort(m12537d, c4056a.f15166d);
                    ArrayList arrayList = new ArrayList(i2);
                    for (int size2 = m12537d.size() - 1; size2 >= 0 && arrayList.size() < i2; size2--) {
                        File file = m12537d.get(size2);
                        if (file.exists() && (abstractC4064f == null || !abstractC4064f.mo12660a(file))) {
                            arrayList.add(file);
                        }
                    }
                    list = arrayList;
                }
                ArrayList arrayList2 = new ArrayList(i2);
                for (File file2 : list) {
                    C4094b m12676a = c4056a.m12676a(file2);
                    if (m12676a == null) {
                        Log.m12563w("efs.cache", "file upload error, name is " + file2.getName());
                    } else {
                        arrayList2.add(m12676a);
                    }
                }
                emptyList = arrayList2;
            } catch (Throwable unused) {
            }
            for (C4094b c4094b : emptyList) {
                if ("wa".equals(c4094b.f15256a.f15249a) || HandlerC4069b.m12659a().m12657a(c4094b.f15256a.f15249a, c4094b.m12608a())) {
                    AbstractC4073c abstractC4073c = this.f15185b;
                    if ("wa".equals(c4094b.f15256a.f15249a)) {
                        abstractC4073c = this.f15186c;
                    }
                    String uuid = UUID.randomUUID().toString();
                    this.f15187d.add(uuid);
                    if (C4122d.m12550a(new RunnableC4076e(c4094b, abstractC4073c, uuid)) == null) {
                        m12649a(uuid, -1);
                    }
                }
            }
            if (this.f15187d.size() > 0) {
                return;
            }
            sendEmptyMessageDelayed(0, ControllerCenter.getGlobalEnvStruct().getLogSendIntervalMills());
        }
    }
}
