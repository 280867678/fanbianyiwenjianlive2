package com.efs.sdk.base.core.p299b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299b.C4056a;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p304e.p305a.C4100c;
import com.efs.sdk.base.core.p304e.p305a.C4101d;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4124b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p307a.C4119a;
import com.efs.sdk.base.core.util.p309c.C4132b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.b.g */
/* loaded from: classes.dex */
public final class HandlerC4065g extends Handler implements AbstractC4063e {

    /* renamed from: a */
    private final ConcurrentHashMap<String, C4066a> f15171a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private C4101d f15172b = new C4101d();

    /* renamed from: c */
    private C4100c f15173c = new C4100c();

    /* renamed from: com.efs.sdk.base.core.b.g$a */
    /* loaded from: classes.dex */
    public static class C4066a extends FileOutputStream {

        /* renamed from: a */
        long f15174a = System.currentTimeMillis();

        /* renamed from: b */
        File f15175b;

        C4066a(File file) {
            super(file);
            this.f15175b = file;
        }
    }

    public HandlerC4065g() {
        super(C4119a.f15295a.getLooper());
    }

    /* renamed from: a */
    private boolean m12667a(C4094b c4094b, File file) {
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
                            c4094b.m12604a(sb.toString().getBytes());
                            c4094b.m12601c();
                            this.f15173c.mo12596a(c4094b);
                            c4094b.f15259d = file;
                            C4124b.m12546a(bufferedReader);
                            C4124b.m12546a(fileReader2);
                            return true;
                        }
                        String m12515b = C4132b.m12515b(readLine.getBytes());
                        if (!TextUtils.isEmpty(m12515b)) {
                            sb.append(m12515b);
                            sb.append("\n");
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader = fileReader2;
                        try {
                            Log.m12574e("efs.cache", "local decode error", th);
                            C4124b.m12546a(bufferedReader);
                            C4124b.m12546a(fileReader);
                            return false;
                        } catch (Throwable th2) {
                            C4124b.m12546a(bufferedReader);
                            C4124b.m12546a(fileReader);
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
    private static long m12662b(String str) {
        Map<String, String> m12628c = C4084c.m12636a().m12628c();
        String concat = "record_accumulation_time_".concat(String.valueOf(str));
        if (!m12628c.containsKey(concat)) {
            return 60000L;
        }
        String str2 = m12628c.get(concat);
        if (TextUtils.isEmpty(str2)) {
            return 60000L;
        }
        try {
            return Math.max(Long.parseLong(str2) * 1000, 1000L);
        } catch (Throwable th) {
            Log.m12574e("efs.cache", "get cache interval error", th);
            return 60000L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4066a m12663b(C4094b c4094b) {
        C4066a c4066a;
        Throwable th;
        C4114f c4114f;
        C4066a putIfAbsent;
        if (this.f15171a.containsKey(c4094b.f15256a.f15249a)) {
            return this.f15171a.get(c4094b.f15256a.f15249a);
        }
        File file = new File(C4118a.m12554e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4124b.m12547a(c4094b));
        try {
            c4066a = new C4066a(file);
            try {
                putIfAbsent = this.f15171a.putIfAbsent(c4094b.f15256a.f15249a, c4066a);
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                if (!"wa".equalsIgnoreCase(c4094b.f15256a.f15249a)) {
                }
                return c4066a;
            }
        } catch (Throwable th3) {
            c4066a = null;
            th = th3;
        }
        if (putIfAbsent != null) {
            C4124b.m12546a(c4066a);
            C4124b.m12540b(file);
            return putIfAbsent;
        }
        Message obtain = Message.obtain();
        String str = c4094b.f15256a.f15249a;
        obtain.obj = str;
        obtain.what = 1;
        sendMessageDelayed(obtain, m12662b(str));
        if (!"wa".equalsIgnoreCase(c4094b.f15256a.f15249a)) {
            c4114f = C4114f.C4115a.f15287a;
            c4114f.f15285c.m12593b();
        }
        return c4066a;
    }

    /* renamed from: c */
    private void m12661c(String str) {
        C4066a c4066a;
        C4114f c4114f;
        if (this.f15171a.containsKey(str) && (c4066a = this.f15171a.get(str)) != null) {
            try {
                c4066a.flush();
                C4124b.m12546a(c4066a);
                mo12666a(c4066a.f15175b);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    this.f15171a.remove(str);
                    if ("wa".equalsIgnoreCase(str)) {
                    }
                } finally {
                    this.f15171a.remove(str);
                    if (!"wa".equalsIgnoreCase(str)) {
                        c4114f = C4114f.C4115a.f15287a;
                        c4114f.f15285c.m12592c();
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final void mo12668a(C4094b c4094b) {
        Message obtain = Message.obtain();
        obtain.obj = c4094b;
        obtain.what = 0;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final void mo12666a(File file) {
        byte[] bArr;
        C4056a unused;
        C4056a unused2;
        C4094b m12539b = C4124b.m12539b(file.getName());
        if (m12539b == null) {
            unused = C4056a.C4058b.f15167a;
            C4056a.m12674b(file);
        } else if (!m12667a(m12539b, file) || (bArr = m12539b.f15258c) == null || bArr.length <= 0) {
            unused2 = C4056a.C4058b.f15167a;
            C4056a.m12674b(file);
        } else {
            C4124b.m12542a(new File(C4118a.m12553f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4124b.m12547a(m12539b)), m12539b.f15258c);
            C4124b.m12540b(file);
        }
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final void mo12664a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.obj = str;
        obtain.what = 1;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.p299b.AbstractC4063e
    /* renamed from: a */
    public final boolean mo12665a(File file, C4094b c4094b) {
        if (!c4094b.m12603b()) {
            mo12666a(file);
            return false;
        } else if (!file.exists()) {
            return false;
        } else {
            c4094b.f15259d = file;
            c4094b.m12601c();
            c4094b.m12602b(1);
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
            m12661c(obj.toString());
            return;
        }
        C4094b c4094b = (C4094b) message.obj;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                C4066a m12663b = m12663b(c4094b);
                if (m12663b == null) {
                    Log.m12563w("efs.cache", "writer is null for type " + c4094b.f15256a.f15249a);
                    return;
                }
                if (m12663b.getChannel().position() + c4094b.f15258c.length > 819200) {
                    m12661c(c4094b.f15256a.f15249a);
                    m12663b = m12663b(c4094b);
                    if (m12663b == null) {
                        Log.m12563w("efs.cache", "writer is null for type " + c4094b.f15256a.f15249a);
                        return;
                    }
                }
                m12663b.write(Base64.encode(c4094b.f15258c, 11));
                m12663b.write("\n".getBytes());
                return;
            } catch (Throwable th) {
                Log.m12574e("efs.cache", "cache file error", th);
            }
        }
    }
}
