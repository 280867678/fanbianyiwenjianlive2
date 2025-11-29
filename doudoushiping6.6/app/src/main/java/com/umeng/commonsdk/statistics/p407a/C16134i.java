package com.umeng.commonsdk.statistics.p407a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15973d;
import com.umeng.commonsdk.statistics.p409c.C16165a;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.a.i */
/* loaded from: classes3.dex */
public final class C16134i {

    /* renamed from: a */
    private static C16134i f50177a = null;

    /* renamed from: b */
    private static Context f50178b = null;

    /* renamed from: c */
    private static String f50179c = null;

    /* renamed from: e */
    private static final String f50180e = "mobclick_agent_user_";

    /* renamed from: f */
    private static final String f50181f = "mobclick_agent_header_";

    /* renamed from: g */
    private static final String f50182g = "mobclick_agent_cached_";

    /* renamed from: d */
    private C16135a f50183d;

    /* renamed from: com.umeng.commonsdk.statistics.a.i$b */
    /* loaded from: classes3.dex */
    public interface AbstractC16137b {
        /* renamed from: a */
        void m23907a(File file);

        /* renamed from: b */
        boolean m23906b(File file);

        /* renamed from: c */
        void m23905c(File file);
    }

    public C16134i(Context context) {
        this.f50183d = new C16135a(context);
    }

    /* renamed from: a */
    public static synchronized C16134i m23920a(Context context) {
        C16134i iVar;
        synchronized (C16134i.class) {
            f50178b = context.getApplicationContext();
            f50179c = context.getPackageName();
            if (f50177a == null) {
                f50177a = new C16134i(context);
            }
            iVar = f50177a;
        }
        return iVar;
    }

    /* renamed from: a */
    public void m23921a(int i) {
        SharedPreferences a = C16165a.m23797a(f50178b);
        if (a != null) {
            a.edit().putInt("vt", i).commit();
        }
    }

    /* renamed from: a */
    public int m23922a() {
        SharedPreferences a = C16165a.m23797a(f50178b);
        if (a != null) {
            return a.getInt("vt", 0);
        }
        return 0;
    }

    /* renamed from: b */
    public String m23917b() {
        SharedPreferences a = C16165a.m23797a(f50178b);
        if (a != null) {
            return a.getString("st", null);
        }
        return null;
    }

    /* renamed from: a */
    public void m23919a(String str) {
        SharedPreferences a = C16165a.m23797a(f50178b);
        if (a != null) {
            a.edit().putString("st", str).commit();
        }
    }

    /* renamed from: c */
    public boolean m23916c() {
        return C15973d.m24666c(f50178b) > 0;
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.i$a */
    /* loaded from: classes3.dex */
    public static class C16135a {

        /* renamed from: a */
        private final int f50184a;

        /* renamed from: b */
        private File f50185b;

        /* renamed from: c */
        private FilenameFilter f50186c;

        public C16135a(Context context) {
            this(context, ".um");
        }

        public C16135a(Context context, String str) {
            this.f50184a = 10;
            this.f50186c = new FilenameFilter() { // from class: com.umeng.commonsdk.statistics.a.i.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith("um");
                }
            };
            this.f50185b = new File(context.getFilesDir(), str);
            if (!this.f50185b.exists() || !this.f50185b.isDirectory()) {
                this.f50185b.mkdir();
            }
        }

        /* renamed from: a */
        public boolean m23912a() {
            File[] listFiles = this.f50185b.listFiles();
            return listFiles != null && listFiles.length > 0;
        }

        /* renamed from: a */
        public void m23911a(AbstractC16137b bVar) {
            File file;
            File[] listFiles = this.f50185b.listFiles(this.f50186c);
            if (listFiles != null && listFiles.length >= 10) {
                Arrays.sort(listFiles);
                int length = listFiles.length - 10;
                for (int i = 0; i < length; i++) {
                    listFiles[i].delete();
                }
            }
            if (listFiles != null && listFiles.length > 0) {
                bVar.m23907a(this.f50185b);
                int length2 = listFiles.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    try {
                    } catch (Throwable unused) {
                        file = listFiles[i2];
                    }
                    if (bVar.m23906b(listFiles[i2])) {
                        file = listFiles[i2];
                        file.delete();
                    }
                }
                bVar.m23905c(this.f50185b);
            }
        }

        /* renamed from: a */
        public void m23910a(byte[] bArr) {
            if (bArr != null && bArr.length != 0) {
                try {
                    C16114c.m23983a(new File(this.f50185b, String.format(Locale.US, "um_cache_%d.env", Long.valueOf(System.currentTimeMillis()))), bArr);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: b */
        public void m23909b() {
            File[] listFiles = this.f50185b.listFiles(this.f50186c);
            if (listFiles != null && listFiles.length > 0) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
        }

        /* renamed from: c */
        public int m23908c() {
            File[] listFiles = this.f50185b.listFiles(this.f50186c);
            if (listFiles == null || listFiles.length <= 0) {
                return 0;
            }
            return listFiles.length;
        }
    }

    /* renamed from: f */
    private SharedPreferences m23913f() {
        Context context = f50178b;
        return context.getSharedPreferences(f50180e + f50179c, 0);
    }

    /* renamed from: a */
    public void m23918a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor edit = m23913f().edit();
            edit.putString("au_p", str);
            edit.putString("au_u", str2);
            edit.commit();
        }
    }

    /* renamed from: d */
    public String[] m23915d() {
        try {
            SharedPreferences f = m23913f();
            String string = f.getString("au_p", null);
            String string2 = f.getString("au_u", null);
            if (!(string == null || string2 == null)) {
                return new String[]{string, string2};
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: e */
    public void m23914e() {
        m23913f().edit().remove("au_p").remove("au_u").commit();
    }
}
