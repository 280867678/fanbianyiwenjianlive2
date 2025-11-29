package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.CacheConstants;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.h */
/* loaded from: classes.dex */
public final class CacheDiskUtils implements CacheConstants {

    /* renamed from: e */
    private static final long f11094e = Long.MAX_VALUE;

    /* renamed from: f */
    private static final int f11095f = Integer.MAX_VALUE;

    /* renamed from: g */
    private static final String f11096g = "cdu";

    /* renamed from: h */
    private static final Map<String, CacheDiskUtils> f11097h = new HashMap();

    /* renamed from: i */
    private final String f11098i;

    /* renamed from: j */
    private final File f11099j;

    /* renamed from: k */
    private final long f11100k;

    /* renamed from: l */
    private final int f11101l;

    /* renamed from: m */
    private C1713b f11102m;

    /* renamed from: a */
    public static CacheDiskUtils m26318a() {
        return m26308a("", Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static CacheDiskUtils m26309a(String str) {
        return m26308a(str, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static CacheDiskUtils m26317a(long j, int i) {
        return m26308a("", j, i);
    }

    /* renamed from: a */
    public static CacheDiskUtils m26308a(String str, long j, int i) {
        if (m26257k(str)) {
            str = "cacheUtils";
        }
        return m26312a(new File(Utils.m27424a().getCacheDir(), str), j, i);
    }

    /* renamed from: a */
    public static CacheDiskUtils m26313a(@NonNull File file) {
        if (file != null) {
            return m26312a(file, Long.MAX_VALUE, Integer.MAX_VALUE);
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static CacheDiskUtils m26312a(@NonNull File file, long j, int i) {
        if (file != null) {
            String str = file.getAbsoluteFile() + "_" + j + "_" + i;
            CacheDiskUtils hVar = f11097h.get(str);
            if (hVar == null) {
                synchronized (CacheDiskUtils.class) {
                    hVar = f11097h.get(str);
                    if (hVar == null) {
                        hVar = new CacheDiskUtils(str, file, j, i);
                        f11097h.put(str, hVar);
                    }
                }
            }
            return hVar;
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    private CacheDiskUtils(String str, File file, long j, int i) {
        this.f11098i = str;
        this.f11099j = file;
        this.f11100k = j;
        this.f11101l = i;
    }

    /* renamed from: e */
    private C1713b m26266e() {
        if (this.f11099j.exists()) {
            if (this.f11102m == null) {
                this.f11102m = new C1713b(this.f11099j, this.f11100k, this.f11101l);
            }
        } else if (this.f11099j.mkdirs()) {
            this.f11102m = new C1713b(this.f11099j, this.f11100k, this.f11101l);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.f11099j.getAbsolutePath());
        }
        return this.f11102m;
    }

    public String toString() {
        return this.f11098i + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: a */
    public void m26290a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            m26289a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26289a(@NonNull String str, byte[] bArr, int i) {
        C1713b e;
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (bArr != null && (e = m26266e()) != null) {
            if (i >= 0) {
                bArr = C1712a.m26252b(i, bArr);
            }
            File a = e.m26241a(str);
            m26311a(a, bArr);
            e.m26236b(a);
            e.m26242a(a);
        }
    }

    /* renamed from: b */
    public byte[] m26280b(@NonNull String str) {
        if (str != null) {
            return m26274b(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public byte[] m26274b(@NonNull String str, byte[] bArr) {
        File b;
        if (str != null) {
            C1713b e = m26266e();
            if (e == null || (b = e.m26235b(str)) == null) {
                return bArr;
            }
            byte[] b2 = m26281b(b);
            if (C1712a.m26250c(b2)) {
                e.m26231c(str);
                return bArr;
            }
            e.m26236b(b);
            return C1712a.m26248e(b2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26296a(@NonNull String str, String str2) {
        if (str != null) {
            m26295a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26295a(@NonNull String str, String str2, int i) {
        if (str != null) {
            m26289a(str, m26258j(str2), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public String m26271c(@NonNull String str) {
        if (str != null) {
            return m26277b(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m26277b(@NonNull String str, String str2) {
        if (str != null) {
            byte[] b = m26280b(str);
            return b == null ? str2 : m26286a(b);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26292a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            m26291a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26291a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            m26289a(str, m26287a(jSONObject), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public JSONObject m26268d(@NonNull String str) {
        if (str != null) {
            return m26275b(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONObject m26275b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            byte[] b = m26280b(str);
            return b == null ? jSONObject : m26273b(b);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26294a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            m26293a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26293a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            m26289a(str, m26288a(jSONArray), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public JSONArray m26265e(@NonNull String str) {
        if (str != null) {
            return m26276b(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONArray m26276b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            byte[] b = m26280b(str);
            return b == null ? jSONArray : m26270c(b);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26307a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            m26306a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26306a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            m26289a(str, m26316a(bitmap), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public Bitmap m26263f(@NonNull String str) {
        if (str != null) {
            return m26279b(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Bitmap m26279b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            byte[] b = m26280b(str);
            return b == null ? bitmap : m26264e(b);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26305a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            m26304a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26304a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            m26289a(str, m26315a(drawable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public Drawable m26261g(@NonNull String str) {
        if (str != null) {
            return m26278b(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Drawable m26278b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            byte[] b = m26280b(str);
            return b == null ? drawable : m26262f(b);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26301a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            m26300a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26300a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            m26289a(str, m26314a(parcelable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m26303a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m26302a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m26302a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            byte[] b = m26280b(str);
            return b == null ? t : (T) m26285a(b, creator);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m26299a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            m26298a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m26298a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            m26289a(str, m26310a(serializable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public Object m26260h(@NonNull String str) {
        if (str != null) {
            return m26297a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m26297a(@NonNull String str, Object obj) {
        if (str != null) {
            return m26280b(str) == null ? obj : m26267d(m26280b(str));
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m26284b() {
        C1713b e = m26266e();
        if (e == null) {
            return 0L;
        }
        return e.m26246a();
    }

    /* renamed from: c */
    public int m26272c() {
        C1713b e = m26266e();
        if (e == null) {
            return 0;
        }
        return e.m26240b();
    }

    /* renamed from: i */
    public boolean m26259i(@NonNull String str) {
        if (str != null) {
            C1713b e = m26266e();
            if (e == null) {
                return true;
            }
            return e.m26231c(str);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public boolean m26269d() {
        C1713b e = m26266e();
        if (e == null) {
            return true;
        }
        return e.m26234c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDiskUtils.java */
    /* renamed from: com.blankj.utilcode.util.h$b */
    /* loaded from: classes.dex */
    public static final class C1713b {

        /* renamed from: a */
        private final AtomicLong f11104a;

        /* renamed from: b */
        private final AtomicInteger f11105b;

        /* renamed from: c */
        private final long f11106c;

        /* renamed from: d */
        private final int f11107d;

        /* renamed from: e */
        private final Map<File, Long> f11108e;

        /* renamed from: f */
        private final File f11109f;

        /* renamed from: g */
        private final Thread f11110g;

        private C1713b(final File file, long j, int i) {
            this.f11108e = Collections.synchronizedMap(new HashMap());
            this.f11109f = file;
            this.f11106c = j;
            this.f11107d = i;
            this.f11104a = new AtomicLong();
            this.f11105b = new AtomicInteger();
            this.f11110g = new Thread(new Runnable() { // from class: com.blankj.utilcode.util.h.b.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.h.b.1.1
                        @Override // java.io.FilenameFilter
                        public boolean accept(File file2, String str) {
                            return str.startsWith(CacheDiskUtils.f11096g);
                        }
                    });
                    if (listFiles != null) {
                        int i2 = 0;
                        int i3 = 0;
                        for (File file2 : listFiles) {
                            i2 = (int) (i2 + file2.length());
                            i3++;
                            C1713b.this.f11108e.put(file2, Long.valueOf(file2.lastModified()));
                        }
                        C1713b.this.f11104a.getAndAdd(i2);
                        C1713b.this.f11105b.getAndAdd(i3);
                    }
                }
            });
            this.f11110g.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public long m26246a() {
            try {
                this.f11110g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return this.f11104a.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public int m26240b() {
            try {
                this.f11110g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return this.f11105b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public File m26241a(String str) {
            File file = this.f11109f;
            File file2 = new File(file, CacheDiskUtils.f11096g + String.valueOf(str.hashCode()));
            if (file2.exists()) {
                this.f11105b.addAndGet(-1);
                this.f11104a.addAndGet(-file2.length());
            }
            return file2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public File m26235b(String str) {
            File file = this.f11109f;
            File file2 = new File(file, CacheDiskUtils.f11096g + String.valueOf(str.hashCode()));
            if (!file2.exists()) {
                return null;
            }
            return file2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m26242a(File file) {
            this.f11105b.addAndGet(1);
            this.f11104a.addAndGet(file.length());
            while (true) {
                if (this.f11105b.get() > this.f11107d || this.f11104a.get() > this.f11106c) {
                    this.f11104a.addAndGet(-m26230d());
                    this.f11105b.addAndGet(-1);
                } else {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m26236b(File file) {
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.f11108e.put(file, valueOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m26231c(String str) {
            File b = m26235b(str);
            if (b == null) {
                return true;
            }
            if (!b.delete()) {
                return false;
            }
            this.f11104a.addAndGet(-b.length());
            this.f11105b.addAndGet(-1);
            this.f11108e.remove(b);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m26234c() {
            File[] listFiles = this.f11109f.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.h.b.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith(CacheDiskUtils.f11096g);
                }
            });
            if (listFiles == null || listFiles.length <= 0) {
                return true;
            }
            boolean z = true;
            for (File file : listFiles) {
                if (!file.delete()) {
                    z = false;
                } else {
                    this.f11104a.addAndGet(-file.length());
                    this.f11105b.addAndGet(-1);
                    this.f11108e.remove(file);
                }
            }
            if (z) {
                this.f11108e.clear();
                this.f11104a.set(0L);
                this.f11105b.set(0);
            }
            return z;
        }

        /* renamed from: d */
        private long m26230d() {
            if (this.f11108e.isEmpty()) {
                return 0L;
            }
            Long l = Long.MAX_VALUE;
            File file = null;
            Set<Map.Entry<File, Long>> entrySet = this.f11108e.entrySet();
            synchronized (this.f11108e) {
                for (Map.Entry<File, Long> entry : entrySet) {
                    Long value = entry.getValue();
                    if (value.longValue() < l.longValue()) {
                        file = entry.getKey();
                        l = value;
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
            this.f11108e.remove(file);
            return length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDiskUtils.java */
    /* renamed from: com.blankj.utilcode.util.h$a */
    /* loaded from: classes.dex */
    public static final class C1712a {

        /* renamed from: a */
        static final int f11103a = 14;

        private C1712a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static byte[] m26252b(int i, byte[] bArr) {
            byte[] bytes = m26256a(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        /* renamed from: a */
        private static String m26256a(int i) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static boolean m26250c(byte[] bArr) {
            long d = m26249d(bArr);
            return d != -1 && System.currentTimeMillis() > d;
        }

        /* renamed from: d */
        private static long m26249d(byte[] bArr) {
            if (!m26247f(bArr)) {
                return -1L;
            }
            try {
                return Long.parseLong(new String(m26253a(bArr, 2, 12))) * 1000;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static byte[] m26248e(byte[] bArr) {
            return m26247f(bArr) ? m26253a(bArr, 14, bArr.length) : bArr;
        }

        /* renamed from: a */
        private static byte[] m26253a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }

        /* renamed from: f */
        private static boolean m26247f(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }
    }

    /* renamed from: j */
    private static byte[] m26258j(String str) {
        if (str == null) {
            return null;
        }
        return str.getBytes();
    }

    /* renamed from: a */
    private static String m26286a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr);
    }

    /* renamed from: a */
    private static byte[] m26287a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString().getBytes();
    }

    /* renamed from: b */
    private static JSONObject m26273b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new JSONObject(new String(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m26288a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        return jSONArray.toString().getBytes();
    }

    /* renamed from: c */
    private static JSONArray m26270c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new JSONArray(new String(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m26314a(Parcelable parcelable) {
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
    private static <T> T m26285a(byte[] bArr, Parcelable.Creator<T> creator) {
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
    private static byte[] m26310a(Serializable serializable) {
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
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Object m26267d(byte[] r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.CacheDiskUtils.m26267d(byte[]):java.lang.Object");
    }

    /* renamed from: a */
    private static byte[] m26316a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: e */
    private static Bitmap m26264e(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    private static byte[] m26315a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        return m26316a(m26282b(drawable));
    }

    /* renamed from: f */
    private static Drawable m26262f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return m26283b(m26264e(bArr));
    }

    /* renamed from: b */
    private static Bitmap m26282b(Drawable drawable) {
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmap = Bitmap.createBitmap(1, 1, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        } else {
            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        }
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    /* renamed from: b */
    private static Drawable m26283b(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(Utils.m27424a().getResources(), bitmap);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:19:0x002c). Please submit an issue!!! */
    /* renamed from: a */
    private static void m26311a(File file, byte[] bArr) {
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
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m26281b(java.io.File r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.CacheDiskUtils.m26281b(java.io.File):byte[]");
    }

    /* renamed from: k */
    private static boolean m26257k(String str) {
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
}
