package p063c.p254o.p261b.p264b.p265a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import java.io.File;
import p063c.p254o.p255a.p260f.C3187h;
import p063c.p254o.p261b.p262a.p263a.C3196f;
import p063c.p254o.p261b.p264b.p265a.AbstractC3200b;

/* renamed from: c.o.b.b.a.c */
/* loaded from: classes.dex */
public class C3203c {

    /* renamed from: a */
    private SharedPreferences f13262a;

    /* renamed from: b */
    private AbstractC3200b f13263b;

    public C3203c(Context context, String str, String str2) {
        String str3 = null;
        this.f13262a = null;
        this.f13263b = null;
        if (context == null) {
            return;
        }
        this.f13262a = context.getSharedPreferences(str2, 0);
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            C3187h.m14958d("PersistentConfiguration", e, new Object[0]);
        }
        boolean z = !C3196f.m14987c(str3) && (str3.equals("mounted") || str3.equals("mounted_ro"));
        C3187h.m14959e("PersistentConfiguration", "PersistentConfiguration canRead", Boolean.valueOf(z));
        if (!z || C3196f.m14987c(str)) {
            return;
        }
        try {
            C3204d m15003b = m15003b(str);
            if (m15003b == null) {
                return;
            }
            this.f13263b = m15003b.mo10713a(str2, 0);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private C3204d m15003b(String str) {
        File m15004c = m15004c(str);
        if (m15004c != null) {
            return new C3204d(m15004c.getAbsolutePath());
        }
        return null;
    }

    /* renamed from: c */
    private File m15004c(String str) {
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
    public int mo10706a() {
        SharedPreferences sharedPreferences = this.f13262a;
        int i = sharedPreferences != null ? sharedPreferences.getInt("type", 0) : 0;
        C3187h.m14959e("PersistentConfiguration", "getTypeFromSp type", Integer.valueOf(i));
        return i;
    }

    /* renamed from: d */
    public void mo10707d(String str, int i) {
        if (this.f13262a != null) {
            C3187h.m14959e("PersistentConfiguration", "writeUtdidToSp utdid", str);
            SharedPreferences.Editor edit = this.f13262a.edit();
            edit.putString("UTDID2", str);
            edit.putInt("type", i);
            if (this.f13262a.getLong("t2", 0L) == 0) {
                edit.putLong("t2", System.currentTimeMillis());
            }
            try {
                edit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public boolean mo10708e(int i) {
        boolean z;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        if (this.f13263b != null && (sharedPreferences = this.f13262a) != null && (edit = sharedPreferences.edit()) != null) {
            edit.clear();
            edit.putString("UTDID2", this.f13263b.getString("UTDID2", ""));
            edit.putInt("type", i);
            edit.putLong("t2", this.f13263b.getLong("t2", 0L));
            try {
                z = edit.commit();
            } catch (Exception unused) {
            }
            C3187h.m14959e("PersistentConfiguration", "copyMySPToSP", Boolean.valueOf(z));
            return z;
        }
        z = false;
        C3187h.m14959e("PersistentConfiguration", "copyMySPToSP", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: f */
    public boolean mo10709f() {
        boolean z;
        if (this.f13262a != null && this.f13263b != null) {
            C3187h.m14959e("PersistentConfiguration", "copySPToMySP");
            AbstractC3200b.AbstractC3201a mo10698a = this.f13263b.mo10698a();
            if (mo10698a != null) {
                mo10698a.mo10703b();
                mo10698a.mo10702a("UTDID2", this.f13262a.getString("UTDID2", ""));
                mo10698a.mo10701a("t2", this.f13262a.getLong("t2", 0L));
                try {
                    z = mo10698a.commit();
                } catch (Exception unused) {
                }
                C3187h.m14959e("PersistentConfiguration", "copySPToMySP", Boolean.valueOf(z));
                return z;
            }
        }
        z = false;
        C3187h.m14959e("PersistentConfiguration", "copySPToMySP", Boolean.valueOf(z));
        return z;
    }

    /* renamed from: g */
    public void mo10710g(String str) {
        if (this.f13262a != null) {
            C3187h.m14959e("PersistentConfiguration", "updateUtdidToSp utdid", str);
            SharedPreferences.Editor edit = this.f13262a.edit();
            edit.putString("UTDID2", str);
            if (this.f13262a.getLong("t2", 0L) == 0) {
                edit.putLong("t2", System.currentTimeMillis());
            }
            try {
                edit.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: h */
    public String mo10711h() {
        SharedPreferences sharedPreferences = this.f13262a;
        String str = "";
        if (sharedPreferences != null) {
            str = sharedPreferences.getString("UTDID2", str);
        }
        C3187h.m14959e("PersistentConfiguration", "getUtdidFromSp utdid", str);
        return str;
    }

    /* renamed from: i */
    public String mo10712i() {
        AbstractC3200b abstractC3200b = this.f13263b;
        String str = "";
        if (abstractC3200b != null) {
            str = abstractC3200b.getString("UTDID2", str);
        }
        C3187h.m14959e("PersistentConfiguration", "getUtdidFromMySp utdid", str);
        return str;
    }
}
