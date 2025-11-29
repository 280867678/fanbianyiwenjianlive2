package com.tencent.beacon.a.d;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.a.e.e;
import com.tencent.beacon.a.e.f;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PropertiesFile.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public FileChannel f5966a;

    /* renamed from: c  reason: collision with root package name */
    public MappedByteBuffer f5968c;

    /* renamed from: d  reason: collision with root package name */
    public long f5969d;

    /* renamed from: e  reason: collision with root package name */
    public Runnable f5970e;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5972g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5973h;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f5967b = new JSONObject();

    /* renamed from: f  reason: collision with root package name */
    public final Object f5971f = new Object();

    /* compiled from: PropertiesFile.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (g.this.f5971f) {
                    byte[] a2 = g.this.a(g.this.f5967b.toString().getBytes("ISO8859-1"));
                    if (a2 != null) {
                        if (a2.length + 10 > g.this.f5969d) {
                            g.this.f5969d = a2.length + 10;
                            g.this.a(g.this.f5969d);
                        }
                        g.this.f5968c.putInt(0, a2.length);
                        g.this.f5968c.position(10);
                        g.this.f5968c.put(a2);
                        g.this.f5968c.force();
                    }
                }
            } catch (Exception e2) {
                d.b().a("504", "[properties] write to file error!", e2);
            }
        }
    }

    /* compiled from: PropertiesFile.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Runnable f5975b;

        public b(Runnable runnable) {
            this.f5975b = runnable;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
            if (r1 == null) goto L_0x004a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
            r1.release();
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
            if (r1 != null) goto L_0x0047;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r8 = this;
                com.tencent.beacon.a.d.g r0 = com.tencent.beacon.a.d.g.this
                monitor-enter(r0)
                r1 = 0
                com.tencent.beacon.a.d.g r2 = com.tencent.beacon.a.d.g.this     // Catch: Exception -> 0x0016, all -> 0x0018
                java.nio.channels.FileChannel r2 = com.tencent.beacon.a.d.g.e(r2)     // Catch: Exception -> 0x0016, all -> 0x0018
                java.nio.channels.FileLock r1 = r2.lock()     // Catch: Exception -> 0x0016, all -> 0x0018
                java.lang.Runnable r2 = r8.f5975b     // Catch: Exception -> 0x0016, all -> 0x0018
                r2.run()     // Catch: Exception -> 0x0016, all -> 0x0018
                if (r1 == 0) goto L_0x004a
                goto L_0x0047
            L_0x0016:
                r2 = move-exception
                goto L_0x001a
            L_0x0018:
                r2 = move-exception
                goto L_0x004c
            L_0x001a:
                java.lang.String r3 = "[properties]"
                r4 = 1
                java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: all -> 0x0018
                r5 = 0
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0018
                r6.<init>()     // Catch: all -> 0x0018
                java.lang.String r7 = "file get lock error:"
                r6.append(r7)     // Catch: all -> 0x0018
                java.lang.String r7 = r2.getMessage()     // Catch: all -> 0x0018
                r6.append(r7)     // Catch: all -> 0x0018
                java.lang.String r6 = r6.toString()     // Catch: all -> 0x0018
                r4[r5] = r6     // Catch: all -> 0x0018
                com.tencent.beacon.a.e.c.b(r3, r4)     // Catch: all -> 0x0018
                com.tencent.beacon.a.b.d r3 = com.tencent.beacon.a.b.d.b()     // Catch: all -> 0x0018
                java.lang.String r4 = "504"
                java.lang.String r5 = "[properties] File get lock error!"
                r3.a(r4, r5, r2)     // Catch: all -> 0x0018
                if (r1 == 0) goto L_0x004a
            L_0x0047:
                r1.release()     // Catch: IOException -> 0x004a, all -> 0x0052
            L_0x004a:
                monitor-exit(r0)     // Catch: all -> 0x0052
                return
            L_0x004c:
                if (r1 == 0) goto L_0x0051
                r1.release()     // Catch: IOException -> 0x0051, all -> 0x0052
            L_0x0051:
                throw r2     // Catch: all -> 0x0052
            L_0x0052:
                r1 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x0052
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.a.d.g.b.run():void");
        }
    }

    public g(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f5966a = randomAccessFile.getChannel();
        this.f5969d = randomAccessFile.length();
        c.a("[properties]", "file size: " + this.f5969d, new Object[0]);
        f();
    }

    private void f() throws IOException {
        if (this.f5969d <= 10) {
            this.f5973h = true;
            this.f5969d = 4L;
        }
        this.f5968c = this.f5966a.map(FileChannel.MapMode.READ_WRITE, 0L, this.f5969d);
        this.f5968c.rewind();
        if (this.f5973h) {
            this.f5968c.putInt(0, 1);
            a(e());
            return;
        }
        byte[] a2 = a(this.f5968c);
        if (a2 != null) {
            try {
                this.f5967b = new JSONObject(new String(b(a2), "ISO8859-1"));
            } catch (Exception e2) {
                c.a("[properties]", "init error" + e2.getMessage(), new Object[0]);
                d b2 = d.b();
                b2.a("504", "[properties] init error! msg: " + e2.getMessage() + ". file size: " + this.f5969d, e2);
            }
            c.a("[properties]", "init json: " + this.f5967b.toString(), new Object[0]);
        }
    }

    private Object c(@NonNull String str) {
        Object obj = null;
        try {
            synchronized (this.f5971f) {
                obj = this.f5967b.get(str);
            }
        } catch (Exception unused) {
            c.a("[properties]", "current jsonObject not exist key: " + str, new Object[0]);
        }
        return obj;
    }

    private boolean d() {
        if (!this.f5972g) {
            return false;
        }
        c.a("[properties]", "File is close!", new Object[0]);
        return true;
    }

    private Runnable e() {
        if (this.f5970e == null) {
            this.f5970e = new a();
        }
        return this.f5970e;
    }

    public synchronized void b(@NonNull String str, @NonNull Object obj) {
        Object c2;
        if (!d()) {
            try {
                c2 = c(str);
            } catch (Exception e2) {
                d.b().a("504", "[properties] JSON put error!", e2);
                c.b("[properties] JSON put error!" + e2.getMessage(), new Object[0]);
            }
            if (c2 == null || !c2.equals(obj)) {
                if (obj instanceof String) {
                    if (!TextUtils.isEmpty((String) obj)) {
                        if (!f.b((String) obj)) {
                            c.b("[properties] JSON put value not english ! !", new Object[0]);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                synchronized (this.f5971f) {
                    this.f5967b.put(str, obj);
                }
                a(e());
            }
        }
    }

    private byte[] a(ByteBuffer byteBuffer) {
        int i2 = byteBuffer.getInt(0);
        if (i2 <= 1 || i2 > 2097152 || byteBuffer.capacity() <= 10) {
            return null;
        }
        byteBuffer.position(10);
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr, 0, i2);
        return bArr;
    }

    public void c() {
        synchronized (this.f5971f) {
            FileLock fileLock = null;
            try {
                try {
                    fileLock = this.f5966a.lock();
                    this.f5968c.clear();
                    this.f5968c = this.f5966a.map(FileChannel.MapMode.READ_WRITE, 0L, this.f5966a.size());
                    this.f5967b = new JSONObject(new String(b(a(this.f5968c)), "ISO8859-1"));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                if (!this.f5973h) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("loadStoreData error: ");
                    sb.append(e3.getMessage());
                    c.a("[properties]", sb.toString(), new Object[0]);
                }
                if (fileLock != null) {
                    fileLock.release();
                }
            }
            if (fileLock != null) {
                fileLock.release();
            }
        }
    }

    public static g a(Context context, String str) throws IOException {
        File file = new File(context.getFilesDir(), "beacon");
        if (!(!file.exists() ? file.mkdirs() : true)) {
            e.a("mkdir " + file.getName() + " exception!");
        }
        return new g(new File(file, str + "V1"));
    }

    public synchronized <T> T a(@NonNull String str, @NonNull T t) {
        if (d()) {
            return t;
        }
        T t2 = (T) c(str);
        if (t2 == null) {
            t2 = t;
        }
        return t2;
    }

    public synchronized <T> void b(@NonNull String str, @NonNull Set<T> set) {
        if (!d()) {
            try {
                JSONObject jSONObject = new JSONObject();
                Iterator<T> it = set.iterator();
                for (int i2 = 0; i2 < set.size(); i2++) {
                    if (it.hasNext()) {
                        jSONObject.put(String.valueOf(i2), it.next());
                    }
                }
                b(str, jSONObject);
            } catch (JSONException e2) {
                c.a(e2);
                d.b().a("504", "[properties] JSON put set error!", e2);
            }
        }
    }

    public synchronized <T> Set<T> a(@NonNull String str, @Nullable Set<T> set) {
        JSONObject jSONObject;
        if (d()) {
            return set;
        }
        try {
            HashSet hashSet = new HashSet();
            synchronized (this.f5971f) {
                jSONObject = this.f5967b.getJSONObject(str);
            }
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    hashSet.add(jSONObject.get(keys.next()));
                }
            }
            if (!hashSet.isEmpty()) {
                set = hashSet;
            }
        } catch (JSONException e2) {
            d.b().a("504", "[properties] JSON getSet error!", e2);
            c.b("[properties] JSON get error!" + e2.getMessage(), new Object[0]);
        }
        return set;
    }

    private byte[] b(byte[] bArr) {
        byte[] a2 = a(bArr, "BEACONDEFAULTAES");
        if (a2 != null) {
            return a2;
        }
        byte[] a3 = a(bArr, com.tencent.beacon.a.c.e.k().d());
        return a3 != null ? a3 : a(bArr, "");
    }

    public synchronized void b(String str) {
        synchronized (this.f5971f) {
            this.f5967b.remove(str);
        }
        a(e());
    }

    private byte[] a(byte[] bArr, String str) {
        try {
            return com.tencent.beacon.base.net.c.c.a(3, str, bArr);
        } catch (Throwable th) {
            c.a(th);
            d b2 = d.b();
            b2.a("513", "unEncrypt error: key=" + str, th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] a(byte[] bArr) throws Exception {
        return com.tencent.beacon.base.net.c.c.b(3, "BEACONDEFAULTAES", bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) throws IOException {
        if (j <= 2097152) {
            this.f5968c.rewind();
            this.f5968c = this.f5966a.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            return;
        }
        throw new IllegalArgumentException("file size to reach maximum!");
    }

    public Map<String, ?> b() {
        synchronized (this.f5971f) {
            if (this.f5967b == null) {
                return null;
            }
            Iterator<String> keys = this.f5967b.keys();
            HashMap hashMap = new HashMap();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    hashMap.put(next, this.f5967b.get(next));
                } catch (JSONException e2) {
                    c.a(e2);
                }
            }
            return hashMap;
        }
    }

    private void a(Runnable runnable) {
        com.tencent.beacon.a.b.a.a().a(new b(runnable));
    }

    public synchronized void a() {
        this.f5967b = new JSONObject();
        a(e());
    }

    public boolean a(String str) {
        synchronized (this.f5971f) {
            Iterator<String> keys = this.f5967b.keys();
            if (keys != null) {
                while (keys.hasNext()) {
                    if (str.equals(keys.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
    }
}
