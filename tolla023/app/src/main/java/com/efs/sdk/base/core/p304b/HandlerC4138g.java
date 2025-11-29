package com.efs.sdk.base.core.p304b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p304b.C4129a;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p309e.p310a.C4173c;
import com.efs.sdk.base.core.p309e.p310a.C4174d;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4197b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p312a.C4192a;
import com.efs.sdk.base.core.util.p314c.C4205b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.b.g */
/* loaded from: classes.dex */
public final class HandlerC4138g extends Handler implements AbstractC4136e {

    /* renamed from: a */
    private final ConcurrentHashMap<String, C4139a> f15344a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private C4174d f15345b = new C4174d();

    /* renamed from: c */
    private C4173c f15346c = new C4173c();

    /* renamed from: com.efs.sdk.base.core.b.g$a */
    /* loaded from: classes.dex */
    public static class C4139a extends FileOutputStream {

        /* renamed from: a */
        long f15347a = System.currentTimeMillis();

        /* renamed from: b */
        File f15348b;

        C4139a(File file) {
            super(file);
            this.f15348b = file;
        }
    }

    public HandlerC4138g() {
        super(C4192a.f15468a.getLooper());
    }

    /* renamed from: a */
    private boolean m13578a(C4167b c4167b, File file) {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            c4167b.m13515a(sb.toString().getBytes());
                            c4167b.m13512c();
                            this.f15346c.mo13507a(c4167b);
                            c4167b.f15432d = file;
                            C4197b.m13457a(bufferedReader);
                            C4197b.m13457a(fileReader2);
                            return true;
                        }
                        String m13426b = C4205b.m13426b(readLine.getBytes());
                        if (!TextUtils.isEmpty(m13426b)) {
                            sb.append(m13426b);
                            sb.append("\n");
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader = fileReader2;
                        try {
                            Log.m13485e("efs.cache", "local decode error", th);
                            C4197b.m13457a(bufferedReader);
                            C4197b.m13457a(fileReader);
                            return false;
                        } catch (Throwable th2) {
                            C4197b.m13457a(bufferedReader);
                            C4197b.m13457a(fileReader);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    /* renamed from: b */
    private static long m13573b(String str) {
        Map<String, String> m13539c = C4157c.m13547a().m13539c();
        String concat = "record_accumulation_time_".concat(String.valueOf(str));
        if (!m13539c.containsKey(concat)) {
            return 60000L;
        }
        String str2 = m13539c.get(concat);
        if (TextUtils.isEmpty(str2)) {
            return 60000L;
        }
        try {
            return Math.max(Long.parseLong(str2) * 1000, 1000L);
        } catch (Throwable th) {
            Log.m13485e("efs.cache", "get cache interval error", th);
            return 60000L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4139a m13574b(C4167b c4167b) {
        C4139a c4139a;
        Throwable th;
        C4187f c4187f;
        C4139a putIfAbsent;
        if (this.f15344a.containsKey(c4167b.f15429a.f15422a)) {
            return this.f15344a.get(c4167b.f15429a.f15422a);
        }
        File file = new File(C4191a.m13465e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4197b.m13458a(c4167b));
        try {
            c4139a = new C4139a(file);
            try {
                putIfAbsent = this.f15344a.putIfAbsent(c4167b.f15429a.f15422a, c4139a);
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                if (!"wa".equalsIgnoreCase(c4167b.f15429a.f15422a)) {
                }
                return c4139a;
            }
        } catch (Throwable th3) {
            c4139a = null;
            th = th3;
        }
        if (putIfAbsent != null) {
            C4197b.m13457a(c4139a);
            C4197b.m13451b(file);
            return putIfAbsent;
        }
        Message obtain = Message.obtain();
        String str = c4167b.f15429a.f15422a;
        obtain.obj = str;
        obtain.what = 1;
        sendMessageDelayed(obtain, m13573b(str));
        if (!"wa".equalsIgnoreCase(c4167b.f15429a.f15422a)) {
            c4187f = C4187f.C4188a.f15460a;
            c4187f.f15458c.m13504b();
        }
        return c4139a;
    }

    /* renamed from: c */
    private void m13572c(String str) {
        C4139a c4139a;
        C4187f c4187f;
        if (this.f15344a.containsKey(str) && (c4139a = this.f15344a.get(str)) != null) {
            try {
                c4139a.flush();
                C4197b.m13457a(c4139a);
                mo13577a(c4139a.f15348b);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    this.f15344a.remove(str);
                    if ("wa".equalsIgnoreCase(str)) {
                    }
                } finally {
                    this.f15344a.remove(str);
                    if (!"wa".equalsIgnoreCase(str)) {
                        c4187f = C4187f.C4188a.f15460a;
                        c4187f.f15458c.m13503c();
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final void mo13579a(C4167b c4167b) {
        Message obtain = Message.obtain();
        obtain.obj = c4167b;
        obtain.what = 0;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final void mo13577a(File file) {
        byte[] bArr;
        C4129a unused;
        C4129a unused2;
        C4167b m13450b = C4197b.m13450b(file.getName());
        if (m13450b == null) {
            unused = C4129a.C4131b.f15340a;
            C4129a.m13585b(file);
        } else if (!m13578a(m13450b, file) || (bArr = m13450b.f15431c) == null || bArr.length <= 0) {
            unused2 = C4129a.C4131b.f15340a;
            C4129a.m13585b(file);
        } else {
            C4197b.m13453a(new File(C4191a.m13464f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4197b.m13458a(m13450b)), m13450b.f15431c);
            C4197b.m13451b(file);
        }
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final void mo13575a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.obj = str;
        obtain.what = 1;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.p304b.AbstractC4136e
    /* renamed from: a */
    public final boolean mo13576a(File file, C4167b c4167b) {
        if (!c4167b.m13514b()) {
            mo13577a(file);
            return false;
        } else if (!file.exists()) {
            return false;
        } else {
            c4167b.f15432d = file;
            c4167b.m13512c();
            c4167b.m13513b(1);
            return true;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return;
            }
            Object obj = message.obj;
            if (!(obj instanceof String)) {
                return;
            }
            m13572c(obj.toString());
            return;
        }
        C4167b c4167b = (C4167b) message.obj;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                C4139a m13574b = m13574b(c4167b);
                if (m13574b == null) {
                    Log.m13474w("efs.cache", "writer is null for type " + c4167b.f15429a.f15422a);
                    return;
                }
                if (m13574b.getChannel().position() + c4167b.f15431c.length > 819200) {
                    m13572c(c4167b.f15429a.f15422a);
                    m13574b = m13574b(c4167b);
                    if (m13574b == null) {
                        Log.m13474w("efs.cache", "writer is null for type " + c4167b.f15429a.f15422a);
                        return;
                    }
                }
                m13574b.write(Base64.encode(c4167b.f15431c, 11));
                m13574b.write("\n".getBytes());
                return;
            } catch (Throwable th) {
                Log.m13485e("efs.cache", "cache file error", th);
            }
        }
    }
}
