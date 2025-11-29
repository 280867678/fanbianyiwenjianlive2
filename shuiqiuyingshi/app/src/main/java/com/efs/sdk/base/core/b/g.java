package com.efs.sdk.base.core.b;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.efs.sdk.base.core.b.a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class g extends Handler implements e {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, a> f1171a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private com.efs.sdk.base.core.e.a.d f1172b = new com.efs.sdk.base.core.e.a.d();
    private com.efs.sdk.base.core.e.a.c c = new com.efs.sdk.base.core.e.a.c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public g() {
        super(com.efs.sdk.base.core.util.concurrent.a.f1245a.getLooper());
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1 || !(message.obj instanceof String)) {
                return;
            }
            c(message.obj.toString());
            return;
        }
        com.efs.sdk.base.core.d.b bVar = (com.efs.sdk.base.core.d.b) message.obj;
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                a b2 = b(bVar);
                if (b2 == null) {
                    Log.w("efs.cache", "writer is null for type " + bVar.f1209a.f1207a);
                    return;
                }
                if (b2.getChannel().position() + bVar.c.length > 819200) {
                    c(bVar.f1209a.f1207a);
                    b2 = b(bVar);
                    if (b2 == null) {
                        Log.w("efs.cache", "writer is null for type " + bVar.f1209a.f1207a);
                        return;
                    }
                }
                b2.write(Base64.encode(bVar.c, 11));
                b2.write("\n".getBytes());
                return;
            } catch (Throwable th) {
                Log.e("efs.cache", "cache file error", th);
            }
        }
    }

    @Override // com.efs.sdk.base.core.b.e
    public final void a(com.efs.sdk.base.core.d.b bVar) {
        Message obtain = Message.obtain();
        obtain.obj = bVar;
        obtain.what = 0;
        sendMessage(obtain);
    }

    @Override // com.efs.sdk.base.core.b.e
    public final boolean a(File file, com.efs.sdk.base.core.d.b bVar) {
        if (!bVar.b()) {
            a(file);
            return false;
        } else if (!file.exists()) {
            return false;
        } else {
            bVar.d = file;
            bVar.c();
            bVar.b(1);
            return true;
        }
    }

    @Override // com.efs.sdk.base.core.b.e
    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.obj = str;
        obtain.what = 1;
        sendMessage(obtain);
    }

    private static long b(String str) {
        Map<String, String> c = com.efs.sdk.base.core.config.a.c.a().c();
        String concat = "record_accumulation_time_".concat(String.valueOf(str));
        if (!c.containsKey(concat)) {
            return 60000L;
        }
        String str2 = c.get(concat);
        if (TextUtils.isEmpty(str2)) {
            return 60000L;
        }
        try {
            return Math.max(Long.parseLong(str2) * 1000, 1000L);
        } catch (Throwable th) {
            Log.e("efs.cache", "get cache interval error", th);
            return 60000L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private a b(com.efs.sdk.base.core.d.b bVar) {
        a aVar;
        Throwable th;
        com.efs.sdk.base.core.f.f fVar;
        a putIfAbsent;
        if (this.f1171a.containsKey(bVar.f1209a.f1207a)) {
            return this.f1171a.get(bVar.f1209a.f1207a);
        }
        File file = new File(com.efs.sdk.base.core.util.a.e(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), com.efs.sdk.base.core.util.b.a(bVar));
        try {
            aVar = new a(file);
            try {
                putIfAbsent = this.f1171a.putIfAbsent(bVar.f1209a.f1207a, aVar);
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                if (!"wa".equalsIgnoreCase(bVar.f1209a.f1207a)) {
                }
                return aVar;
            }
        } catch (Throwable th3) {
            aVar = null;
            th = th3;
        }
        if (putIfAbsent != null) {
            com.efs.sdk.base.core.util.b.a(aVar);
            com.efs.sdk.base.core.util.b.b(file);
            return putIfAbsent;
        }
        Message obtain = Message.obtain();
        obtain.obj = bVar.f1209a.f1207a;
        obtain.what = 1;
        sendMessageDelayed(obtain, b(bVar.f1209a.f1207a));
        if (!"wa".equalsIgnoreCase(bVar.f1209a.f1207a)) {
            fVar = f.a.f1228a;
            fVar.c.b();
        }
        return aVar;
    }

    private void c(String str) {
        a aVar;
        com.efs.sdk.base.core.f.f fVar;
        com.efs.sdk.base.core.f.f fVar2;
        if (this.f1171a.containsKey(str) && (aVar = this.f1171a.get(str)) != null) {
            try {
                aVar.flush();
                com.efs.sdk.base.core.util.b.a(aVar);
                a(aVar.f1174b);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    this.f1171a.remove(str);
                    if ("wa".equalsIgnoreCase(str)) {
                        return;
                    }
                    fVar2 = f.a.f1228a;
                    fVar2.c.c();
                } finally {
                    this.f1171a.remove(str);
                    if (!"wa".equalsIgnoreCase(str)) {
                        fVar = f.a.f1228a;
                        fVar.c.c();
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.base.core.b.e
    public final void a(File file) {
        com.efs.sdk.base.core.b.a unused;
        com.efs.sdk.base.core.b.a unused2;
        com.efs.sdk.base.core.d.b b2 = com.efs.sdk.base.core.util.b.b(file.getName());
        if (b2 == null) {
            unused = a.b.f1167a;
            com.efs.sdk.base.core.b.a.b(file);
        } else if (!a(b2, file) || b2.c == null || b2.c.length <= 0) {
            unused2 = a.b.f1167a;
            com.efs.sdk.base.core.b.a.b(file);
        } else {
            com.efs.sdk.base.core.util.b.a(new File(com.efs.sdk.base.core.util.a.f(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid()), com.efs.sdk.base.core.util.b.a(b2)), b2.c);
            com.efs.sdk.base.core.util.b.b(file);
        }
    }

    private boolean a(com.efs.sdk.base.core.d.b bVar, File file) {
        BufferedReader bufferedReader;
        FileReader fileReader;
        StringBuilder sb = new StringBuilder();
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader);
            } catch (Throwable th) {
                th = th;
                bufferedReader = null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        try {
            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                String b2 = com.efs.sdk.base.core.util.b.b.b(readLine.getBytes());
                if (!TextUtils.isEmpty(b2)) {
                    sb.append(b2);
                    sb.append("\n");
                }
            }
            bVar.a(sb.toString().getBytes());
            bVar.c();
            this.c.a(bVar);
            bVar.d = file;
            com.efs.sdk.base.core.util.b.a(bufferedReader);
            com.efs.sdk.base.core.util.b.a(fileReader);
            return true;
        } catch (Throwable th3) {
            th = th3;
            fileReader2 = fileReader;
            try {
                Log.e("efs.cache", "local decode error", th);
                com.efs.sdk.base.core.util.b.a(bufferedReader);
                com.efs.sdk.base.core.util.b.a(fileReader2);
                return false;
            } catch (Throwable th4) {
                com.efs.sdk.base.core.util.b.a(bufferedReader);
                com.efs.sdk.base.core.util.b.a(fileReader2);
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes7.dex */
    public static class a extends FileOutputStream {

        /* renamed from: a  reason: collision with root package name */
        long f1173a = System.currentTimeMillis();

        /* renamed from: b  reason: collision with root package name */
        File f1174b;

        a(File file) {
            super(file);
            this.f1174b = file;
        }
    }
}
