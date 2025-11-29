package p063c.p254o.p261b.p264b.p265a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import java.io.File;
import p063c.p254o.p255a.p260f.C3205h;
import p063c.p254o.p261b.p262a.p263a.C3214f;
import p063c.p254o.p261b.p264b.p265a.AbstractC3218b;

/* renamed from: c.o.b.b.a.c */
/* loaded from: classes.dex */
public class C3221c {

    /* renamed from: a */
    private SharedPreferences f13268a;

    /* renamed from: b */
    private AbstractC3218b f13269b;

    public C3221c(Context context, String str, String str2) {
        String str3 = null;
        this.f13268a = null;
        this.f13269b = null;
        if (context == null) {
            return;
        }
        this.f13268a = context.getSharedPreferences(str2, 0);
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            C3205h.m14822d("PersistentConfiguration", e, new Object[0]);
        }
        boolean z = !C3214f.m14793c(str3) && (str3.equals("mounted") || str3.equals("mounted_ro"));
        C3205h.m14821e("PersistentConfiguration", "PersistentConfiguration canRead", Boolean.valueOf(z));
        if (!z || C3214f.m14793c(str)) {
            return;
        }
        try {
            C3222d m14780b = m14780b(str);
            if (m14780b == null) {
                return;
            }
            this.f13269b = m14780b.m14772a(str2, 0);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private C3222d m14780b(String str) {
        File m14779c = m14779c(str);
        if (m14779c != null) {
            return new C3222d(m14779c.getAbsolutePath());
        }
        return null;
    }

    /* renamed from: c */
    private File m14779c(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
        return null;
    }

    /* renamed from: a */
    public int m14781a() {
        SharedPreferences sharedPreferences = this.f13268a;
        int i = sharedPreferences != null ? sharedPreferences.getInt("type", 0) : 0;
        C3205h.m14821e("PersistentConfiguration", "getTypeFromSp type", Integer.valueOf(i));
        return i;
    }

    /* renamed from: d */
    public void m14778d(String str, int i) {
        if (this.f13268a != null) {
            C3205h.m14821e("PersistentConfiguration", "writeUtdidToSp utdid", str);
            SharedPreferences.Editor edit = this.f13268a.edit();
            edit.putString("UTDID2", str);
            edit.putInt("type", i);
            if (this.f13268a.getLong("t2", 0L) == 0) {
                edit.putLong("t2", System.currentTimeMillis());
            }
            try {
                edit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public boolean m14777e(int i) {
        boolean z;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        if (this.f13269b != null && (sharedPreferences = this.f13268a) != null && (edit = sharedPreferences.edit()) != null) {
            edit.clear();
            edit.putString("UTDID2", this.f13269b.getString("UTDID2", ""));
            edit.putInt("type", i);
            edit.putLong("t2", this.f13269b.getLong("t2", 0L));
            try {
                z = edit.commit();
            } catch (Exception unused) {
            }
            C3205h.m14821e("PersistentConfiguration", "copyMySPToSP", Boolean.valueOf(z));
            return z;
        }
        z = false;
        C3205h.m14821e("PersistentConfiguration", "copyMySPToSP", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: f */
    public boolean m14776f() {
        boolean z;
        if (this.f13268a != null && this.f13269b != null) {
            C3205h.m14821e("PersistentConfiguration", "copySPToMySP");
            AbstractC3218b.AbstractC3219a mo14765a = this.f13269b.mo14765a();
            if (mo14765a != null) {
                mo14765a.mo14754b();
                mo14765a.mo14755a("UTDID2", this.f13268a.getString("UTDID2", ""));
                mo14765a.mo14756a("t2", this.f13268a.getLong("t2", 0L));
                try {
                    z = mo14765a.commit();
                } catch (Exception unused) {
                }
                C3205h.m14821e("PersistentConfiguration", "copySPToMySP", Boolean.valueOf(z));
                return z;
            }
        }
        z = false;
        C3205h.m14821e("PersistentConfiguration", "copySPToMySP", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: g */
    public void m14775g(String str) {
        if (this.f13268a != null) {
            C3205h.m14821e("PersistentConfiguration", "updateUtdidToSp utdid", str);
            SharedPreferences.Editor edit = this.f13268a.edit();
            edit.putString("UTDID2", str);
            if (this.f13268a.getLong("t2", 0L) == 0) {
                edit.putLong("t2", System.currentTimeMillis());
            }
            try {
                edit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: h */
    public String m14774h() {
        SharedPreferences sharedPreferences = this.f13268a;
        String str = "";
        if (sharedPreferences != null) {
            str = sharedPreferences.getString("UTDID2", str);
        }
        C3205h.m14821e("PersistentConfiguration", "getUtdidFromSp utdid", str);
        return str;
    }

    /* renamed from: i */
    public String m14773i() {
        AbstractC3218b abstractC3218b = this.f13269b;
        String str = "";
        if (abstractC3218b != null) {
            str = abstractC3218b.getString("UTDID2", str);
        }
        C3205h.m14821e("PersistentConfiguration", "getUtdidFromMySp utdid", str);
        return str;
    }
}
