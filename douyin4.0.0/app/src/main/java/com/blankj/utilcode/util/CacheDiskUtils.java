package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.CacheConstants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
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
    private static final long f12820e = Long.MAX_VALUE;

    /* renamed from: f */
    private static final int f12821f = Integer.MAX_VALUE;

    /* renamed from: g */
    private static final String f12822g = "cdu_";

    /* renamed from: h */
    private static final String f12823h = "by_";

    /* renamed from: i */
    private static final String f12824i = "st_";

    /* renamed from: j */
    private static final String f12825j = "jo_";

    /* renamed from: k */
    private static final String f12826k = "ja_";

    /* renamed from: l */
    private static final String f12827l = "bi_";

    /* renamed from: m */
    private static final String f12828m = "dr_";

    /* renamed from: n */
    private static final String f12829n = "pa_";

    /* renamed from: o */
    private static final String f12830o = "se_";

    /* renamed from: p */
    private static final Map<String, CacheDiskUtils> f12831p = new HashMap();

    /* renamed from: q */
    private final String f12832q;

    /* renamed from: r */
    private final File f12833r;

    /* renamed from: s */
    private final long f12834s;

    /* renamed from: t */
    private final int f12835t;

    /* renamed from: u */
    private C1989b f12836u;

    /* renamed from: a */
    public static CacheDiskUtils m29424a() {
        return m29419a("", Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static CacheDiskUtils m29420a(String str) {
        return m29419a(str, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static CacheDiskUtils m29423a(long j, int i) {
        return m29419a("", j, i);
    }

    /* renamed from: a */
    public static CacheDiskUtils m29419a(String str, long j, int i) {
        if (UtilsBridge.m29853o(str)) {
            str = "cacheUtils";
        }
        return m29421a(new File(C1973bg.m29992a().getCacheDir(), str), j, i);
    }

    /* renamed from: a */
    public static CacheDiskUtils m29422a(@NonNull File file) {
        if (file != null) {
            return m29421a(file, Long.MAX_VALUE, Integer.MAX_VALUE);
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static CacheDiskUtils m29421a(@NonNull File file, long j, int i) {
        if (file != null) {
            String str = file.getAbsoluteFile() + "_" + j + "_" + i;
            CacheDiskUtils hVar = f12831p.get(str);
            if (hVar == null) {
                synchronized (CacheDiskUtils.class) {
                    hVar = f12831p.get(str);
                    if (hVar == null) {
                        hVar = new CacheDiskUtils(str, file, j, i);
                        f12831p.put(str, hVar);
                    }
                }
            }
            return hVar;
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    private CacheDiskUtils(String str, File file, long j, int i) {
        this.f12832q = str;
        this.f12833r = file;
        this.f12834s = j;
        this.f12835t = i;
    }

    /* renamed from: e */
    private C1989b m29385e() {
        if (this.f12833r.exists()) {
            if (this.f12836u == null) {
                this.f12836u = new C1989b(this.f12833r, this.f12834s, this.f12835t);
            }
        } else if (this.f12833r.mkdirs()) {
            this.f12836u = new C1989b(this.f12833r, this.f12834s, this.f12835t);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.f12833r.getAbsolutePath());
        }
        return this.f12836u;
    }

    public String toString() {
        return this.f12832q + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: a */
    public void m29401a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            m29400a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29400a(@NonNull String str, byte[] bArr, int i) {
        if (str != null) {
            m29391b(f12823h + str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    private void m29391b(String str, byte[] bArr, int i) {
        C1989b e;
        if (bArr != null && (e = m29385e()) != null) {
            if (i >= 0) {
                bArr = C1988a.m29374b(i, bArr);
            }
            File a = e.m29363a(str);
            UtilsBridge.m29933a(a, bArr);
            e.m29358b(a);
            e.m29364a(a);
        }
    }

    /* renamed from: b */
    public byte[] m29398b(@NonNull String str) {
        if (str != null) {
            return m29392b(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public byte[] m29392b(@NonNull String str, byte[] bArr) {
        if (str != null) {
            return m29388c(f12823h + str, bArr);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: j */
    private byte[] m29379j(@NonNull String str) {
        if (str != null) {
            return m29388c(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private byte[] m29388c(@NonNull String str, byte[] bArr) {
        File b;
        if (str != null) {
            C1989b e = m29385e();
            if (e == null || (b = e.m29357b(str)) == null) {
                return bArr;
            }
            byte[] a = UtilsBridge.m29934a(b);
            if (C1988a.m29372c(a)) {
                e.m29350d(str);
                return bArr;
            }
            e.m29358b(b);
            return C1988a.m29370e(a);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29407a(@NonNull String str, String str2) {
        if (str != null) {
            m29406a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29406a(@NonNull String str, String str2, int i) {
        if (str != null) {
            m29391b(f12824i + str, UtilsBridge.m29882e(str2), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public String m29389c(@NonNull String str) {
        if (str != null) {
            return m29395b(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m29395b(@NonNull String str, String str2) {
        if (str != null) {
            byte[] j = m29379j(f12824i + str);
            return j == null ? str2 : UtilsBridge.m29897b(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29403a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            m29402a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29402a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            m29391b(f12825j + str, UtilsBridge.m29916a(jSONObject), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public JSONObject m29386d(@NonNull String str) {
        if (str != null) {
            return m29393b(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONObject m29393b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            byte[] j = m29379j(f12825j + str);
            return j == null ? jSONObject : UtilsBridge.m29891c(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29405a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            m29404a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29404a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            m29391b(f12826k + str, UtilsBridge.m29917a(jSONArray), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public JSONArray m29384e(@NonNull String str) {
        if (str != null) {
            return m29394b(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONArray m29394b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            byte[] j = m29379j(f12826k + str);
            return j == null ? jSONArray : UtilsBridge.m29885d(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29418a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            m29417a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29417a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            m29391b(f12827l + str, UtilsBridge.m29943a(bitmap), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public Bitmap m29383f(@NonNull String str) {
        if (str != null) {
            return m29397b(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Bitmap m29397b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            byte[] j = m29379j(f12827l + str);
            return j == null ? bitmap : UtilsBridge.m29869h(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29416a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            m29415a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29415a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            m29391b(f12828m + str, UtilsBridge.m29941a(drawable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public Drawable m29382g(@NonNull String str) {
        if (str != null) {
            return m29396b(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Drawable m29396b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            byte[] j = m29379j(f12828m + str);
            return j == null ? drawable : UtilsBridge.m29865i(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29412a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            m29411a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29411a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            m29391b(f12829n + str, UtilsBridge.m29938a(parcelable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m29414a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m29413a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m29413a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            byte[] j = m29379j(f12829n + str);
            return j == null ? t : (T) UtilsBridge.m29914a(j, creator);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m29410a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            m29409a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m29409a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            m29391b(f12830o + str, UtilsBridge.m29930a(serializable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public Object m29381h(@NonNull String str) {
        if (str != null) {
            return m29408a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m29408a(@NonNull String str, Object obj) {
        if (str != null) {
            byte[] j = m29379j(f12830o + str);
            return j == null ? obj : UtilsBridge.m29881e(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m29399b() {
        C1989b e = m29385e();
        if (e == null) {
            return 0L;
        }
        return e.m29368a();
    }

    /* renamed from: c */
    public int m29390c() {
        C1989b e = m29385e();
        if (e == null) {
            return 0;
        }
        return e.m29362b();
    }

    /* renamed from: i */
    public boolean m29380i(@NonNull String str) {
        if (str != null) {
            C1989b e = m29385e();
            if (e == null) {
                return true;
            }
            if (e.m29350d(f12823h + str)) {
                if (e.m29350d(f12824i + str)) {
                    if (e.m29350d(f12825j + str)) {
                        if (e.m29350d(f12826k + str)) {
                            if (e.m29350d(f12827l + str)) {
                                if (e.m29350d(f12828m + str)) {
                                    if (e.m29350d(f12829n + str)) {
                                        if (e.m29350d(f12830o + str)) {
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

    /* renamed from: d */
    public boolean m29387d() {
        C1989b e = m29385e();
        if (e == null) {
            return true;
        }
        return e.m29352d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDiskUtils.java */
    /* renamed from: com.blankj.utilcode.util.h$b */
    /* loaded from: classes.dex */
    public static final class C1989b {

        /* renamed from: a */
        private final AtomicLong f12838a;

        /* renamed from: b */
        private final AtomicInteger f12839b;

        /* renamed from: c */
        private final long f12840c;

        /* renamed from: d */
        private final int f12841d;

        /* renamed from: e */
        private final Map<File, Long> f12842e;

        /* renamed from: f */
        private final File f12843f;

        /* renamed from: g */
        private final Thread f12844g;

        private C1989b(final File file, long j, int i) {
            this.f12842e = Collections.synchronizedMap(new HashMap());
            this.f12843f = file;
            this.f12840c = j;
            this.f12841d = i;
            this.f12838a = new AtomicLong();
            this.f12839b = new AtomicInteger();
            this.f12844g = new Thread(new Runnable() { // from class: com.blankj.utilcode.util.h.b.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.h.b.1.1
                        @Override // java.io.FilenameFilter
                        public boolean accept(File file2, String str) {
                            return str.startsWith(CacheDiskUtils.f12822g);
                        }
                    });
                    if (listFiles != null) {
                        int i2 = 0;
                        int i3 = 0;
                        for (File file2 : listFiles) {
                            i2 = (int) (i2 + file2.length());
                            i3++;
                            C1989b.this.f12842e.put(file2, Long.valueOf(file2.lastModified()));
                        }
                        C1989b.this.f12838a.getAndAdd(i2);
                        C1989b.this.f12839b.getAndAdd(i3);
                    }
                }
            });
            this.f12844g.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public long m29368a() {
            m29356c();
            return this.f12838a.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public int m29362b() {
            m29356c();
            return this.f12839b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public File m29363a(String str) {
            m29356c();
            File file = new File(this.f12843f, m29353c(str));
            if (file.exists()) {
                this.f12839b.addAndGet(-1);
                this.f12838a.addAndGet(-file.length());
            }
            return file;
        }

        /* renamed from: c */
        private void m29356c() {
            try {
                this.f12844g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public File m29357b(String str) {
            File file = new File(this.f12843f, m29353c(str));
            if (!file.exists()) {
                return null;
            }
            return file;
        }

        /* renamed from: c */
        private String m29353c(String str) {
            return CacheDiskUtils.f12822g + str.substring(0, 3) + str.substring(3).hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m29364a(File file) {
            this.f12839b.addAndGet(1);
            this.f12838a.addAndGet(file.length());
            while (true) {
                if (this.f12839b.get() > this.f12841d || this.f12838a.get() > this.f12840c) {
                    this.f12838a.addAndGet(-m29349e());
                    this.f12839b.addAndGet(-1);
                } else {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m29358b(File file) {
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.f12842e.put(file, valueOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public boolean m29350d(String str) {
            File b = m29357b(str);
            if (b == null) {
                return true;
            }
            if (!b.delete()) {
                return false;
            }
            this.f12838a.addAndGet(-b.length());
            this.f12839b.addAndGet(-1);
            this.f12842e.remove(b);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public boolean m29352d() {
            File[] listFiles = this.f12843f.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.h.b.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith(CacheDiskUtils.f12822g);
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
                    this.f12838a.addAndGet(-file.length());
                    this.f12839b.addAndGet(-1);
                    this.f12842e.remove(file);
                }
            }
            if (z) {
                this.f12842e.clear();
                this.f12838a.set(0L);
                this.f12839b.set(0);
            }
            return z;
        }

        /* renamed from: e */
        private long m29349e() {
            if (this.f12842e.isEmpty()) {
                return 0L;
            }
            Long l = Long.MAX_VALUE;
            File file = null;
            Set<Map.Entry<File, Long>> entrySet = this.f12842e.entrySet();
            synchronized (this.f12842e) {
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
            this.f12842e.remove(file);
            return length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDiskUtils.java */
    /* renamed from: com.blankj.utilcode.util.h$a */
    /* loaded from: classes.dex */
    public static final class C1988a {

        /* renamed from: a */
        static final int f12837a = 14;

        private C1988a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static byte[] m29374b(int i, byte[] bArr) {
            byte[] bytes = m29378a(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        /* renamed from: a */
        private static String m29378a(int i) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static boolean m29372c(byte[] bArr) {
            long d = m29371d(bArr);
            return d != -1 && System.currentTimeMillis() > d;
        }

        /* renamed from: d */
        private static long m29371d(byte[] bArr) {
            if (!m29369f(bArr)) {
                return -1L;
            }
            try {
                return Long.parseLong(new String(m29375a(bArr, 2, 12))) * 1000;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static byte[] m29370e(byte[] bArr) {
            return m29369f(bArr) ? m29375a(bArr, 14, bArr.length) : bArr;
        }

        /* renamed from: a */
        private static byte[] m29375a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }

        /* renamed from: f */
        private static boolean m29369f(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }
    }
}
