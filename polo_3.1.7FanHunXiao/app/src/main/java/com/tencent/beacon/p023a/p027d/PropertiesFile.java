package com.tencent.beacon.p023a.p027d;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tencent.beacon.base.net.p033c.EncryUtil;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import com.tencent.beacon.p023a.p028e.StringUtil;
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

/* renamed from: com.tencent.beacon.a.d.g */
/* loaded from: classes2.dex */
public class PropertiesFile {

    /* renamed from: a */
    public FileChannel f9874a;

    /* renamed from: c */
    public MappedByteBuffer f9876c;

    /* renamed from: d */
    public long f9877d;

    /* renamed from: e */
    public Runnable f9878e;

    /* renamed from: g */
    public boolean f9880g;

    /* renamed from: h */
    public boolean f9881h;

    /* renamed from: b */
    public JSONObject f9875b = new JSONObject();

    /* renamed from: f */
    public final Object f9879f = new Object();

    /* compiled from: PropertiesFile.java */
    /* renamed from: com.tencent.beacon.a.d.g$a */
    /* loaded from: classes2.dex */
    public class RunnableC3271a implements Runnable {
        public RunnableC3271a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (PropertiesFile.this.f9879f) {
                    byte[] a = PropertiesFile.this.m12953a(PropertiesFile.this.f9875b.toString().getBytes("ISO8859-1"));
                    if (a != null) {
                        if (a.length + 10 > PropertiesFile.this.f9877d) {
                            PropertiesFile.this.f9877d = a.length + 10;
                            PropertiesFile.this.m12963a(PropertiesFile.this.f9877d);
                        }
                        PropertiesFile.this.f9876c.putInt(0, a.length);
                        PropertiesFile.this.f9876c.position(10);
                        PropertiesFile.this.f9876c.put(a);
                        PropertiesFile.this.f9876c.force();
                    }
                }
            } catch (Exception e) {
                AttaReport.m13056b().m13059a("504", "[properties] write to file error!", e);
            }
        }
    }

    /* compiled from: PropertiesFile.java */
    /* renamed from: com.tencent.beacon.a.d.g$b */
    /* loaded from: classes2.dex */
    public class RunnableC3272b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Runnable f9883b;

        public RunnableC3272b(Runnable runnable) {
            this.f9883b = runnable;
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
                com.tencent.beacon.a.d.g r0 = com.tencent.beacon.p023a.p027d.PropertiesFile.this
                monitor-enter(r0)
                r1 = 0
                com.tencent.beacon.a.d.g r2 = com.tencent.beacon.p023a.p027d.PropertiesFile.this     // Catch: Exception -> 0x0016, all -> 0x0018
                java.nio.channels.FileChannel r2 = com.tencent.beacon.p023a.p027d.PropertiesFile.m12938e(r2)     // Catch: Exception -> 0x0016, all -> 0x0018
                java.nio.channels.FileLock r1 = r2.lock()     // Catch: Exception -> 0x0016, all -> 0x0018
                java.lang.Runnable r2 = r8.f9883b     // Catch: Exception -> 0x0016, all -> 0x0018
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
                com.tencent.beacon.p023a.p028e.ELog.m12904b(r3, r4)     // Catch: all -> 0x0018
                com.tencent.beacon.a.b.d r3 = com.tencent.beacon.p023a.p025b.AttaReport.m13056b()     // Catch: all -> 0x0018
                java.lang.String r4 = "504"
                java.lang.String r5 = "[properties] File get lock error!"
                r3.m13059a(r4, r5, r2)     // Catch: all -> 0x0018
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
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.p023a.p027d.PropertiesFile.RunnableC3272b.run():void");
        }
    }

    public PropertiesFile(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.f9874a = randomAccessFile.getChannel();
        this.f9877d = randomAccessFile.length();
        ELog.m12910a("[properties]", "file size: " + this.f9877d, new Object[0]);
        m12937f();
    }

    /* renamed from: f */
    private void m12937f() throws IOException {
        if (this.f9877d <= 10) {
            this.f9881h = true;
            this.f9877d = 4L;
        }
        this.f9876c = this.f9874a.map(FileChannel.MapMode.READ_WRITE, 0L, this.f9877d);
        this.f9876c.rewind();
        if (this.f9881h) {
            this.f9876c.putInt(0, 1);
            m12958a(m12939e());
            return;
        }
        byte[] a = m12954a(this.f9876c);
        if (a != null) {
            try {
                this.f9875b = new JSONObject(new String(m12945b(a), "ISO8859-1"));
            } catch (Exception e) {
                ELog.m12910a("[properties]", "init error" + e.getMessage(), new Object[0]);
                AttaReport b = AttaReport.m13056b();
                b.m13059a("504", "[properties] init error! msg: " + e.getMessage() + ". file size: " + this.f9877d, e);
            }
            ELog.m12910a("[properties]", "init json: " + this.f9875b.toString(), new Object[0]);
        }
    }

    /* renamed from: c */
    private Object m12942c(@NonNull String str) {
        Object obj = null;
        try {
            synchronized (this.f9879f) {
                obj = this.f9875b.get(str);
            }
        } catch (Exception unused) {
            ELog.m12910a("[properties]", "current jsonObject not exist key: " + str, new Object[0]);
        }
        return obj;
    }

    /* renamed from: d */
    private boolean m12941d() {
        if (!this.f9880g) {
            return false;
        }
        ELog.m12910a("[properties]", "File is close!", new Object[0]);
        return true;
    }

    /* renamed from: e */
    private Runnable m12939e() {
        if (this.f9878e == null) {
            this.f9878e = new RunnableC3271a();
        }
        return this.f9878e;
    }

    /* renamed from: b */
    public synchronized void m12947b(@NonNull String str, @NonNull Object obj) {
        Object c;
        if (!m12941d()) {
            try {
                c = m12942c(str);
            } catch (Exception e) {
                AttaReport.m13056b().m13059a("504", "[properties] JSON put error!", e);
                ELog.m12904b("[properties] JSON put error!" + e.getMessage(), new Object[0]);
            }
            if (c == null || !c.equals(obj)) {
                if (obj instanceof String) {
                    if (!TextUtils.isEmpty((String) obj)) {
                        if (!StringUtil.m12885b((String) obj)) {
                            ELog.m12904b("[properties] JSON put value not english ! !", new Object[0]);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                synchronized (this.f9879f) {
                    this.f9875b.put(str, obj);
                }
                m12958a(m12939e());
            }
        }
    }

    /* renamed from: a */
    private byte[] m12954a(ByteBuffer byteBuffer) {
        int i = byteBuffer.getInt(0);
        if (i <= 1 || i > 2097152 || byteBuffer.capacity() <= 10) {
            return null;
        }
        byteBuffer.position(10);
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr, 0, i);
        return bArr;
    }

    /* renamed from: c */
    public void m12944c() {
        synchronized (this.f9879f) {
            FileLock fileLock = null;
            try {
                try {
                    fileLock = this.f9874a.lock();
                    this.f9876c.clear();
                    this.f9876c = this.f9874a.map(FileChannel.MapMode.READ_WRITE, 0L, this.f9874a.size());
                    this.f9875b = new JSONObject(new String(m12945b(m12954a(this.f9876c)), "ISO8859-1"));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                if (!this.f9881h) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("loadStoreData error: ");
                    sb.append(e2.getMessage());
                    ELog.m12910a("[properties]", sb.toString(), new Object[0]);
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

    /* renamed from: a */
    public static PropertiesFile m12962a(Context context, String str) throws IOException {
        File file = new File(context.getFilesDir(), "beacon");
        if (!(!file.exists() ? file.mkdirs() : true)) {
            StrictMode.m12890a("mkdir " + file.getName() + " exception!");
        }
        return new PropertiesFile(new File(file, str + "V1"));
    }

    /* renamed from: a */
    public synchronized <T> T m12956a(@NonNull String str, @NonNull T t) {
        if (m12941d()) {
            return t;
        }
        T t2 = (T) m12942c(str);
        if (t2 == null) {
            t2 = t;
        }
        return t2;
    }

    /* renamed from: b */
    public synchronized <T> void m12946b(@NonNull String str, @NonNull Set<T> set) {
        if (!m12941d()) {
            try {
                JSONObject jSONObject = new JSONObject();
                Iterator<T> it = set.iterator();
                for (int i = 0; i < set.size(); i++) {
                    if (it.hasNext()) {
                        jSONObject.put(String.valueOf(i), it.next());
                    }
                }
                m12947b(str, jSONObject);
            } catch (JSONException e) {
                ELog.m12908a(e);
                AttaReport.m13056b().m13059a("504", "[properties] JSON put set error!", e);
            }
        }
    }

    /* renamed from: a */
    public synchronized <T> Set<T> m12955a(@NonNull String str, @Nullable Set<T> set) {
        JSONObject jSONObject;
        if (m12941d()) {
            return set;
        }
        try {
            HashSet hashSet = new HashSet();
            synchronized (this.f9879f) {
                jSONObject = this.f9875b.getJSONObject(str);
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
        } catch (JSONException e) {
            AttaReport.m13056b().m13059a("504", "[properties] JSON getSet error!", e);
            ELog.m12904b("[properties] JSON get error!" + e.getMessage(), new Object[0]);
        }
        return set;
    }

    /* renamed from: b */
    private byte[] m12945b(byte[] bArr) {
        byte[] a = m12952a(bArr, "BEACONDEFAULTAES");
        if (a != null) {
            return a;
        }
        byte[] a2 = m12952a(bArr, DeviceInfo.m12984k().m12991d());
        return a2 != null ? a2 : m12952a(bArr, "");
    }

    /* renamed from: b */
    public synchronized void m12948b(String str) {
        synchronized (this.f9879f) {
            this.f9875b.remove(str);
        }
        m12958a(m12939e());
    }

    /* renamed from: a */
    private byte[] m12952a(byte[] bArr, String str) {
        try {
            return EncryUtil.m12788a(3, str, bArr);
        } catch (Throwable th) {
            ELog.m12908a(th);
            AttaReport b = AttaReport.m13056b();
            b.m13059a("513", "unEncrypt error: key=" + str, th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public byte[] m12953a(byte[] bArr) throws Exception {
        return EncryUtil.m12785b(3, "BEACONDEFAULTAES", bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12963a(long j) throws IOException {
        if (j <= 2097152) {
            this.f9876c.rewind();
            this.f9876c = this.f9874a.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            return;
        }
        throw new IllegalArgumentException("file size to reach maximum!");
    }

    /* renamed from: b */
    public Map<String, ?> m12951b() {
        synchronized (this.f9879f) {
            if (this.f9875b == null) {
                return null;
            }
            Iterator<String> keys = this.f9875b.keys();
            HashMap hashMap = new HashMap();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    hashMap.put(next, this.f9875b.get(next));
                } catch (JSONException e) {
                    ELog.m12908a(e);
                }
            }
            return hashMap;
        }
    }

    /* renamed from: a */
    private void m12958a(Runnable runnable) {
        AbsAsyncTask.m13063a().mo13048a(new RunnableC3272b(runnable));
    }

    /* renamed from: a */
    public synchronized void m12964a() {
        this.f9875b = new JSONObject();
        m12958a(m12939e());
    }

    /* renamed from: a */
    public boolean m12957a(String str) {
        synchronized (this.f9879f) {
            Iterator<String> keys = this.f9875b.keys();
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
