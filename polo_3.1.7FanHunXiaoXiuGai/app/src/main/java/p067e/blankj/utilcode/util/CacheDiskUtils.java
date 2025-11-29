package p067e.blankj.utilcode.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p067e.blankj.utilcode.p101a.CacheConstants;

/* renamed from: e.b.a.b.c */
/* loaded from: classes.dex */
public final class CacheDiskUtils implements CacheConstants {

    /* renamed from: f */
    public static final Map<String, CacheDiskUtils> f12108f = new HashMap();

    /* renamed from: a */
    public final String f12109a;

    /* renamed from: b */
    public final File f12110b;

    /* renamed from: c */
    public final long f12111c;

    /* renamed from: d */
    public final int f12112d;

    /* renamed from: e */
    public C3959c f12113e;

    /* compiled from: CacheDiskUtils.java */
    /* renamed from: e.b.a.b.c$b */
    /* loaded from: classes.dex */
    public static final class C3958b {
        /* renamed from: c */
        public static byte[] m10378c(byte[] bArr) {
            return m10376e(bArr) ? m10381a(bArr, 14, bArr.length) : bArr;
        }

        /* renamed from: d */
        public static long m10377d(byte[] bArr) {
            if (m10376e(bArr)) {
                try {
                    return Long.parseLong(new String(m10381a(bArr, 2, 12))) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
            return -1L;
        }

        /* renamed from: e */
        public static boolean m10376e(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }

        /* renamed from: f */
        public static boolean m10375f(byte[] bArr) {
            long d = m10377d(bArr);
            return d != -1 && System.currentTimeMillis() > d;
        }

        /* renamed from: b */
        public static byte[] m10380b(int i, byte[] bArr) {
            byte[] bytes = m10384a(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        /* renamed from: a */
        public static String m10384a(int i) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + i));
        }

        /* renamed from: a */
        public static byte[] m10381a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }
    }

    /* compiled from: CacheDiskUtils.java */
    /* renamed from: e.b.a.b.c$c */
    /* loaded from: classes.dex */
    public static final class C3959c {

        /* renamed from: a */
        public final AtomicLong f12114a;

        /* renamed from: b */
        public final AtomicInteger f12115b;

        /* renamed from: c */
        public final long f12116c;

        /* renamed from: d */
        public final int f12117d;

        /* renamed from: e */
        public final Map<File, Long> f12118e;

        /* renamed from: f */
        public final File f12119f;

        /* renamed from: g */
        public final Thread f12120g;

        /* compiled from: CacheDiskUtils.java */
        /* renamed from: e.b.a.b.c$c$a */
        /* loaded from: classes.dex */
        public class RunnableC3960a implements Runnable {

            /* renamed from: b */
            public final /* synthetic */ File f12121b;

            /* compiled from: CacheDiskUtils.java */
            /* renamed from: e.b.a.b.c$c$a$a */
            /* loaded from: classes.dex */
            public class C3961a implements FilenameFilter {
                public C3961a(RunnableC3960a aVar) {
                }

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith("cdu_");
                }
            }

            public RunnableC3960a(File file) {
                this.f12121b = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles = this.f12121b.listFiles(new C3961a(this));
                if (listFiles != null) {
                    int i = 0;
                    int i2 = 0;
                    for (File file : listFiles) {
                        i = (int) (i + file.length());
                        i2++;
                        C3959c.this.f12118e.put(file, Long.valueOf(file.lastModified()));
                    }
                    C3959c.this.f12114a.getAndAdd(i);
                    C3959c.this.f12115b.getAndAdd(i2);
                }
            }
        }

        /* compiled from: CacheDiskUtils.java */
        /* renamed from: e.b.a.b.c$c$b */
        /* loaded from: classes.dex */
        public class C3962b implements FilenameFilter {
            public C3962b(C3959c cVar) {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("cdu_");
            }
        }

        public C3959c(File file, long j, int i) {
            this.f12118e = Collections.synchronizedMap(new HashMap());
            this.f12119f = file;
            this.f12116c = j;
            this.f12117d = i;
            this.f12114a = new AtomicLong();
            this.f12115b = new AtomicInteger();
            this.f12120g = new Thread(new RunnableC3960a(file));
            this.f12120g.start();
        }

        /* renamed from: d */
        public final boolean m10357d(String str) {
            File c = m10359c(str);
            if (c == null) {
                return true;
            }
            if (!c.delete()) {
                return false;
            }
            this.f12114a.addAndGet(-c.length());
            this.f12115b.addAndGet(-1);
            this.f12118e.remove(c);
            return true;
        }

        /* renamed from: c */
        public final void m10362c() {
            try {
                this.f12120g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: a */
        public final String m10369a(String str) {
            return "cdu_" + str.substring(0, 3) + str.substring(3).hashCode();
        }

        /* renamed from: b */
        public final File m10363b(String str) {
            m10362c();
            File file = new File(this.f12119f, m10369a(str));
            if (file.exists()) {
                this.f12115b.addAndGet(-1);
                this.f12114a.addAndGet(-file.length());
            }
            return file;
        }

        /* renamed from: a */
        public final void m10370a(File file) {
            this.f12115b.addAndGet(1);
            this.f12114a.addAndGet(file.length());
            while (true) {
                if (this.f12115b.get() > this.f12117d || this.f12114a.get() > this.f12116c) {
                    this.f12114a.addAndGet(-m10368b());
                    this.f12115b.addAndGet(-1);
                } else {
                    return;
                }
            }
        }

        /* renamed from: c */
        public final File m10359c(String str) {
            File file = new File(this.f12119f, m10369a(str));
            if (!file.exists()) {
                return null;
            }
            return file;
        }

        /* renamed from: b */
        public final void m10364b(File file) {
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.f12118e.put(file, valueOf);
        }

        /* renamed from: a */
        public final boolean m10374a() {
            File[] listFiles = this.f12119f.listFiles(new C3962b(this));
            if (listFiles == null || listFiles.length <= 0) {
                return true;
            }
            boolean z = true;
            for (File file : listFiles) {
                if (!file.delete()) {
                    z = false;
                } else {
                    this.f12114a.addAndGet(-file.length());
                    this.f12115b.addAndGet(-1);
                    this.f12118e.remove(file);
                }
            }
            if (z) {
                this.f12118e.clear();
                this.f12114a.set(0L);
                this.f12115b.set(0);
            }
            return z;
        }

        /* renamed from: b */
        public final long m10368b() {
            if (this.f12118e.isEmpty()) {
                return 0L;
            }
            Long valueOf = Long.valueOf((long) RecyclerView.FOREVER_NS);
            File file = null;
            Set<Map.Entry<File, Long>> entrySet = this.f12118e.entrySet();
            synchronized (this.f12118e) {
                for (Map.Entry<File, Long> entry : entrySet) {
                    Long value = entry.getValue();
                    if (value.longValue() < valueOf.longValue()) {
                        file = entry.getKey();
                        valueOf = value;
                    }
                }
            }
            if (file == null) {
                return 0L;
            }
            long length = file.length();
            if (!file.delete()) {
                return 0L;
            }
            this.f12118e.remove(file);
            return length;
        }
    }

    public CacheDiskUtils(String str, File file, long j, int i) {
        this.f12109a = str;
        this.f12110b = file;
        this.f12111c = j;
        this.f12112d = i;
    }

    /* renamed from: a */
    public static CacheDiskUtils m10401a(String str, long j, int i) {
        if (m10385d(str)) {
            str = "cacheUtils";
        }
        return m10405a(new File(Utils.m21318c().getCacheDir(), str), j, i);
    }

    /* renamed from: c */
    public static CacheDiskUtils m10387c() {
        return m10401a("", (long) RecyclerView.FOREVER_NS, Integer.MAX_VALUE);
    }

    /* renamed from: d */
    public static boolean m10385d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final C3959c m10389b() {
        if (this.f12110b.exists()) {
            if (this.f12113e == null) {
                this.f12113e = new C3959c(this.f12110b, this.f12111c, this.f12112d);
            }
        } else if (this.f12110b.mkdirs()) {
            this.f12113e = new C3959c(this.f12110b, this.f12111c, this.f12112d);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.f12110b.getAbsolutePath());
        }
        return this.f12113e;
    }

    public String toString() {
        return this.f12109a + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: c */
    public boolean m10386c(@NonNull String str) {
        if (str != null) {
            C3959c b = m10389b();
            if (b == null) {
                return true;
            }
            if (b.m10357d("by_" + str)) {
                if (b.m10357d("st_" + str)) {
                    if (b.m10357d("jo_" + str)) {
                        if (b.m10357d("ja_" + str)) {
                            if (b.m10357d("bi_" + str)) {
                                if (b.m10357d("dr_" + str)) {
                                    if (b.m10357d("pa_" + str)) {
                                        if (b.m10357d("se_" + str)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static CacheDiskUtils m10405a(@NonNull File file, long j, int i) {
        if (file != null) {
            String str = file.getAbsoluteFile() + "_" + j + "_" + i;
            CacheDiskUtils cVar = f12108f.get(str);
            if (cVar == null) {
                synchronized (CacheDiskUtils.class) {
                    cVar = f12108f.get(str);
                    if (cVar == null) {
                        cVar = new CacheDiskUtils(str, file, j, i);
                        f12108f.put(str, cVar);
                    }
                }
            }
            return cVar;
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public final byte[] m10388b(@NonNull String str) {
        if (str != null) {
            return m10393a(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public final void m10392a(String str, byte[] bArr, int i) {
        C3959c b;
        if (bArr != null && (b = m10389b()) != null) {
            if (i >= 0) {
                bArr = C3958b.m10380b(i, bArr);
            }
            File b2 = b.m10363b(str);
            m10404a(b2, bArr);
            b.m10364b(b2);
            b.m10370a(b2);
        }
    }

    /* renamed from: a */
    public final byte[] m10393a(@NonNull String str, byte[] bArr) {
        File c;
        if (str != null) {
            C3959c b = m10389b();
            if (b == null || (c = b.m10359c(str)) == null) {
                return bArr;
            }
            byte[] a = m10406a(c);
            if (C3958b.m10375f(a)) {
                b.m10357d(str);
                return bArr;
            }
            b.m10364b(c);
            return C3958b.m10378c(a);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m10398a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            m10397a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m10397a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            m10392a("pa_" + str, m10407a(parcelable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m10400a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m10399a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m10399a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            byte[] b = m10388b("pa_" + str);
            return b == null ? t : (T) m10390a(b, creator);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m10396a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            m10395a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m10395a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            m10392a("se_" + str, m10403a(serializable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m10402a(@NonNull String str) {
        if (str != null) {
            return m10394a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m10394a(@NonNull String str, Object obj) {
        if (str != null) {
            byte[] b = m10388b("se_" + str);
            return b == null ? obj : m10391a(b);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public boolean m10408a() {
        C3959c b = m10389b();
        if (b == null) {
            return true;
        }
        return b.m10374a();
    }

    /* renamed from: a */
    public static byte[] m10407a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    /* renamed from: a */
    public static <T> T m10390a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        T createFromParcel = creator.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0033: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:22:0x0033 */
    /* renamed from: a */
    public static byte[] m10403a(Serializable serializable) {
        Throwable th;
        Exception e;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            if (serializable == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(serializable);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        objectOutputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return byteArray;
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Exception e5) {
                e = e5;
                objectOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m10391a(byte[] r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: all -> 0x001d, Exception -> 0x001f
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x001d, Exception -> 0x001f
            r2.<init>(r3)     // Catch: all -> 0x001d, Exception -> 0x001f
            r1.<init>(r2)     // Catch: all -> 0x001d, Exception -> 0x001f
            java.lang.Object r3 = r1.readObject()     // Catch: Exception -> 0x001b, all -> 0x002f
            r1.close()     // Catch: IOException -> 0x0016
            goto L_0x001a
        L_0x0016:
            r0 = move-exception
            r0.printStackTrace()
        L_0x001a:
            return r3
        L_0x001b:
            r3 = move-exception
            goto L_0x0021
        L_0x001d:
            r3 = move-exception
            goto L_0x0031
        L_0x001f:
            r3 = move-exception
            r1 = r0
        L_0x0021:
            r3.printStackTrace()     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x002e
            r1.close()     // Catch: IOException -> 0x002a
            goto L_0x002e
        L_0x002a:
            r3 = move-exception
            r3.printStackTrace()
        L_0x002e:
            return r0
        L_0x002f:
            r3 = move-exception
            r0 = r1
        L_0x0031:
            if (r0 == 0) goto L_0x003b
            r0.close()     // Catch: IOException -> 0x0037
            goto L_0x003b
        L_0x0037:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p099b.p100a.p102b.CacheDiskUtils.m10391a(byte[]):java.lang.Object");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:19:0x002c). Please submit an issue!!! */
    /* renamed from: a */
    public static void m10404a(File file, byte[] bArr) {
        FileChannel fileChannel = null;
        try {
            try {
                try {
                    fileChannel = new FileOutputStream(file, false).getChannel();
                    fileChannel.write(ByteBuffer.wrap(bArr));
                    fileChannel.force(true);
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileChannel != null) {
                    fileChannel.close();
                }
            }
        } catch (Throwable th) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m10406a(java.io.File r10) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: all -> 0x0032, IOException -> 0x0037
            java.lang.String r2 = "r"
            r1.<init>(r10, r2)     // Catch: all -> 0x0032, IOException -> 0x0037
            java.nio.channels.FileChannel r10 = r1.getChannel()     // Catch: all -> 0x0032, IOException -> 0x0037
            long r1 = r10.size()     // Catch: IOException -> 0x0030, all -> 0x0047
            int r2 = (int) r1     // Catch: IOException -> 0x0030, all -> 0x0047
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: IOException -> 0x0030, all -> 0x0047
            r5 = 0
            long r7 = (long) r2     // Catch: IOException -> 0x0030, all -> 0x0047
            r3 = r10
            java.nio.MappedByteBuffer r1 = r3.map(r4, r5, r7)     // Catch: IOException -> 0x0030, all -> 0x0047
            java.nio.MappedByteBuffer r1 = r1.load()     // Catch: IOException -> 0x0030, all -> 0x0047
            byte[] r3 = new byte[r2]     // Catch: IOException -> 0x0030, all -> 0x0047
            r4 = 0
            r1.get(r3, r4, r2)     // Catch: IOException -> 0x0030, all -> 0x0047
            if (r10 == 0) goto L_0x002f
            r10.close()     // Catch: IOException -> 0x002b
            goto L_0x002f
        L_0x002b:
            r10 = move-exception
            r10.printStackTrace()
        L_0x002f:
            return r3
        L_0x0030:
            r1 = move-exception
            goto L_0x0039
        L_0x0032:
            r10 = move-exception
            r9 = r0
            r0 = r10
            r10 = r9
            goto L_0x0048
        L_0x0037:
            r1 = move-exception
            r10 = r0
        L_0x0039:
            r1.printStackTrace()     // Catch: all -> 0x0047
            if (r10 == 0) goto L_0x0046
            r10.close()     // Catch: IOException -> 0x0042
            goto L_0x0046
        L_0x0042:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0046:
            return r0
        L_0x0047:
            r0 = move-exception
        L_0x0048:
            if (r10 == 0) goto L_0x0052
            r10.close()     // Catch: IOException -> 0x004e
            goto L_0x0052
        L_0x004e:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0052:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p099b.p100a.p102b.CacheDiskUtils.m10406a(java.io.File):byte[]");
    }
}
