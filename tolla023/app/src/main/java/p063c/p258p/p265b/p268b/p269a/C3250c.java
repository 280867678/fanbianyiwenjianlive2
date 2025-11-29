package p063c.p258p.p265b.p268b.p269a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import java.io.File;
import p063c.p258p.p259a.p264f.C3234h;
import p063c.p258p.p265b.p266a.p267a.C3243f;
import p063c.p258p.p265b.p268b.p269a.AbstractC3247b;

/* renamed from: c.p.b.b.a.c */
/* loaded from: classes.dex */
public class C3250c {

    /* renamed from: a */
    private SharedPreferences f13323a;

    /* renamed from: b */
    private AbstractC3247b f13324b;

    public C3250c(Context context, String str, String str2) {
        String str3 = null;
        this.f13323a = null;
        this.f13324b = null;
        if (context == null) {
            return;
        }
        this.f13323a = context.getSharedPreferences(str2, 0);
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            C3234h.m15809d("PersistentConfiguration", e, new Object[0]);
        }
        boolean z = !C3243f.m15780c(str3) && (str3.equals("mounted") || str3.equals("mounted_ro"));
        C3234h.m15808e("PersistentConfiguration", "PersistentConfiguration canRead", Boolean.valueOf(z));
        if (!z || C3243f.m15780c(str)) {
            return;
        }
        try {
            C3251d m15767b = m15767b(str);
            if (m15767b == null) {
                return;
            }
            this.f13324b = m15767b.m15759a(str2, 0);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private C3251d m15767b(String str) {
        File m15766c = m15766c(str);
        if (m15766c != null) {
            return new C3251d(m15766c.getAbsolutePath());
        }
        return null;
    }

    /* renamed from: c */
    private File m15766c(String str) {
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
    public int m15768a() {
        SharedPreferences sharedPreferences = this.f13323a;
        int i = sharedPreferences != null ? sharedPreferences.getInt("type", 0) : 0;
        C3234h.m15808e("PersistentConfiguration", "getTypeFromSp type", Integer.valueOf(i));
        return i;
    }

    /* renamed from: d */
    public void m15765d(String str, int i) {
        if (this.f13323a != null) {
            C3234h.m15808e("PersistentConfiguration", "writeUtdidToSp utdid", str);
            SharedPreferences.Editor edit = this.f13323a.edit();
            edit.putString("UTDID2", str);
            edit.putInt("type", i);
            if (this.f13323a.getLong("t2", 0L) == 0) {
                edit.putLong("t2", System.currentTimeMillis());
            }
            try {
                edit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public boolean m15764e(int i) {
        boolean z;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        if (this.f13324b != null && (sharedPreferences = this.f13323a) != null && (edit = sharedPreferences.edit()) != null) {
            edit.clear();
            edit.putString("UTDID2", this.f13324b.getString("UTDID2", ""));
            edit.putInt("type", i);
            edit.putLong("t2", this.f13324b.getLong("t2", 0L));
            try {
                z = edit.commit();
            } catch (Exception unused) {
            }
            C3234h.m15808e("PersistentConfiguration", "copyMySPToSP", Boolean.valueOf(z));
            return z;
        }
        z = false;
        C3234h.m15808e("PersistentConfiguration", "copyMySPToSP", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: f */
    public boolean m15763f() {
        boolean z;
        if (this.f13323a != null && this.f13324b != null) {
            C3234h.m15808e("PersistentConfiguration", "copySPToMySP");
            AbstractC3247b.AbstractC3248a mo15752a = this.f13324b.mo15752a();
            if (mo15752a != null) {
                mo15752a.mo15741b();
                mo15752a.mo15742a("UTDID2", this.f13323a.getString("UTDID2", ""));
                mo15752a.mo15743a("t2", this.f13323a.getLong("t2", 0L));
                try {
                    z = mo15752a.commit();
                } catch (Exception unused) {
                }
                C3234h.m15808e("PersistentConfiguration", "copySPToMySP", Boolean.valueOf(z));
                return z;
            }
        }
        z = false;
        C3234h.m15808e("PersistentConfiguration", "copySPToMySP", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: g */
    public void m15762g(String str) {
        if (this.f13323a != null) {
            C3234h.m15808e("PersistentConfiguration", "updateUtdidToSp utdid", str);
            SharedPreferences.Editor edit = this.f13323a.edit();
            edit.putString("UTDID2", str);
            if (this.f13323a.getLong("t2", 0L) == 0) {
                edit.putLong("t2", System.currentTimeMillis());
            }
            try {
                edit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: h */
    public String m15761h() {
        SharedPreferences sharedPreferences = this.f13323a;
        String str = "";
        if (sharedPreferences != null) {
            str = sharedPreferences.getString("UTDID2", str);
        }
        C3234h.m15808e("PersistentConfiguration", "getUtdidFromSp utdid", str);
        return str;
    }

    /* renamed from: i */
    public String m15760i() {
        AbstractC3247b abstractC3247b = this.f13324b;
        String str = "";
        if (abstractC3247b != null) {
            str = abstractC3247b.getString("UTDID2", str);
        }
        C3234h.m15808e("PersistentConfiguration", "getUtdidFromMySp utdid", str);
        return str;
    }
}
