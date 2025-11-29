package com.efs.sdk.base.core.p300b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300b.C4035a;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p305e.p306a.C4079c;
import com.efs.sdk.base.core.p305e.p306a.C4080d;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4103b;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308a.C4098a;
import com.efs.sdk.base.core.util.p310c.C4111b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.efs.sdk.base.core.b.g */
/* loaded from: classes.dex */
public final class HandlerC4044g extends Handler implements AbstractC4042e {

    /* renamed from: a */
    private final ConcurrentHashMap<String, C4045a> f15160a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private C4080d f15161b = new C4080d();

    /* renamed from: c */
    private C4079c f15162c = new C4079c();

    /* renamed from: com.efs.sdk.base.core.b.g$a */
    /* loaded from: classes.dex */
    public static class C4045a extends FileOutputStream {

        /* renamed from: a */
        long f15163a = System.currentTimeMillis();

        /* renamed from: b */
        File f15164b;

        C4045a(File file) {
            super(file);
            this.f15164b = file;
        }
    }

    public HandlerC4044g() {
        super(C4098a.f15284a.getLooper());
    }

    /* renamed from: a */
    private boolean m17757a(C4073b c4073b, File file) {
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
                            c4073b.mo14486a(sb.toString().getBytes());
                            c4073b.mo14489c();
                            this.f15162c.mo14492a(c4073b);
                            c4073b.f15248d = file;
                            C4103b.m17891a(bufferedReader);
                            C4103b.m17891a(fileReader2);
                            return true;
                        }
                        String m17921b = C4111b.m17921b(readLine.getBytes());
                        if (!TextUtils.isEmpty(m17921b)) {
                            sb.append(m17921b);
                            sb.append("\n");
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader = fileReader2;
                        try {
                            Log.m17861e("efs.cache", "local decode error", th);
                            C4103b.m17891a(bufferedReader);
                            C4103b.m17891a(fileReader);
                            return false;
                        } catch (Throwable th2) {
                            C4103b.m17891a(bufferedReader);
                            C4103b.m17891a(fileReader);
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
    private static long m17758b(String str) {
        Map<String, String> mo14469c = C4063c.m17791a().mo14469c();
        String concat = "record_accumulation_time_".concat(String.valueOf(str));
        if (!mo14469c.containsKey(concat)) {
            return 60000L;
        }
        String str2 = mo14469c.get(concat);
        if (TextUtils.isEmpty(str2)) {
            return 60000L;
        }
        try {
            return Math.max(Long.parseLong(str2) * 1000, 1000L);
        } catch (Throwable th) {
            Log.m17861e("efs.cache", "get cache interval error", th);
            return 60000L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4045a m17759b(C4073b c4073b) {
        C4045a c4045a;
        Throwable th;
        C4093f c4093f;
        C4045a putIfAbsent;
        if (this.f15160a.containsKey(c4073b.f15245a.f15238a)) {
            return this.f15160a.get(c4073b.f15245a.f15238a);
        }
        File file = new File(C4097a.m17881e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4103b.m17889a(c4073b));
        try {
            c4045a = new C4045a(file);
            try {
                putIfAbsent = this.f15160a.putIfAbsent(c4073b.f15245a.f15238a, c4045a);
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                if (!"wa".equalsIgnoreCase(c4073b.f15245a.f15238a)) {
                }
                return c4045a;
            }
        } catch (Throwable th3) {
            c4045a = null;
            th = th3;
        }
        if (putIfAbsent != null) {
            C4103b.m17891a(c4045a);
            C4103b.m17897b(file);
            return putIfAbsent;
        }
        Message obtain = Message.obtain();
        String str = c4073b.f15245a.f15238a;
        obtain.obj = str;
        obtain.what = 1;
        sendMessageDelayed(obtain, m17758b(str));
        if (!"wa".equalsIgnoreCase(c4073b.f15245a.f15238a)) {
            c4093f = C4093f.C4094a.f15276a;
            c4093f.f15274c.mo14505b();
        }
        return c4045a;
    }

    /* renamed from: c */
    private void m17760c(String str) {
        C4045a c4045a;
        C4093f c4093f;
        if (this.f15160a.containsKey(str) && (c4045a = this.f15160a.get(str)) != null) {
            try {
                c4045a.flush();
                C4103b.m17891a(c4045a);
                mo14421a(c4045a.f15164b);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    this.f15160a.remove(str);
                    if ("wa".equalsIgnoreCase(str)) {
                    }
                } finally {
                    this.f15160a.remove(str);
                    if (!"wa".equalsIgnoreCase(str)) {
                        c4093f = C4093f.C4094a.f15276a;
                        c4093f.f15274c.mo14506c();
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final void mo14420a(C4073b c4073b) {
        Message obtain = Message.obtain();
        obtain.obj = c4073b;
        obtain.what = 0;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final void mo14421a(File file) {
        byte[] bArr;
        C4035a unused;
        C4035a unused2;
        C4073b m17896b = C4103b.m17896b(file.getName());
        if (m17896b == null) {
            unused = C4035a.C4037b.f15156a;
            C4035a.m17740b(file);
        } else if (!m17757a(m17896b, file) || (bArr = m17896b.f15247c) == null || bArr.length <= 0) {
            unused2 = C4035a.C4037b.f15156a;
            C4035a.m17740b(file);
        } else {
            C4103b.m17894a(new File(C4097a.m17882f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), C4103b.m17889a(m17896b)), m17896b.f15247c);
            C4103b.m17897b(file);
        }
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final void mo14422a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.obj = str;
        obtain.what = 1;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.p300b.AbstractC4042e
    /* renamed from: a */
    public final boolean mo14423a(File file, C4073b c4073b) {
        if (!c4073b.mo14488b()) {
            mo14421a(file);
            return false;
        } else if (!file.exists()) {
            return false;
        } else {
            c4073b.f15248d = file;
            c4073b.mo14489c();
            c4073b.mo14487b(1);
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
            m17760c(obj.toString());
            return;
        }
        C4073b c4073b = (C4073b) message.obj;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                C4045a m17759b = m17759b(c4073b);
                if (m17759b == null) {
                    Log.m17872w("efs.cache", "writer is null for type " + c4073b.f15245a.f15238a);
                    return;
                }
                if (m17759b.getChannel().position() + c4073b.f15247c.length > 819200) {
                    m17760c(c4073b.f15245a.f15238a);
                    m17759b = m17759b(c4073b);
                    if (m17759b == null) {
                        Log.m17872w("efs.cache", "writer is null for type " + c4073b.f15245a.f15238a);
                        return;
                    }
                }
                m17759b.write(Base64.encode(c4073b.f15247c, 11));
                m17759b.write("\n".getBytes());
                return;
            } catch (Throwable th) {
                Log.m17861e("efs.cache", "cache file error", th);
            }
        }
    }
}
