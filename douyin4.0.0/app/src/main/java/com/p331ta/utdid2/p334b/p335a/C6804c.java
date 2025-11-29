package com.p331ta.utdid2.p334b.p335a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p331ta.utdid2.p332a.p333a.C6798g;
import com.p331ta.utdid2.p334b.p335a.AbstractC6801b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
/* loaded from: classes2.dex */
public class C6804c {

    /* renamed from: a */
    private SharedPreferences f34360a;

    /* renamed from: a */
    private AbstractC6801b f34362a;

    /* renamed from: a */
    private C6805d f34363a;

    /* renamed from: b */
    private String f34364b;

    /* renamed from: c */
    private String f34365c;

    /* renamed from: f */
    private boolean f34366f;

    /* renamed from: g */
    private boolean f34367g;

    /* renamed from: h */
    private boolean f34368h;

    /* renamed from: i */
    private boolean f34369i;
    private Context mContext;

    /* renamed from: a */
    private SharedPreferences.Editor f34359a = null;

    /* renamed from: a */
    private AbstractC6801b.AbstractC6802a f34361a = null;

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018c A[Catch: Exception -> 0x019a, TRY_LEAVE, TryCatch #1 {Exception -> 0x019a, blocks: (B:81:0x0188, B:83:0x018c), top: B:90:0x0188 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C6804c(android.content.Context r9, java.lang.String r10, java.lang.String r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p331ta.utdid2.p334b.p335a.C6804c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: a */
    private C6805d m4848a(String str) {
        File a = m4847a(str);
        if (a == null) {
            return null;
        }
        this.f34363a = new C6805d(a.getAbsolutePath());
        return this.f34363a;
    }

    /* renamed from: a */
    private File m4847a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: a */
    private void m4850a(SharedPreferences sharedPreferences, AbstractC6801b bVar) {
        AbstractC6801b.AbstractC6802a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.mo4837a()) != null) {
            a.mo4821b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo4823a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo4825a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo4824a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo4826a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo4822a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m4849a(AbstractC6801b bVar, SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit;
        if (!(bVar == null || sharedPreferences == null || (edit = sharedPreferences.edit()) == null)) {
            edit.clear();
            for (Map.Entry<String, ?> entry : bVar.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    edit.putString(key, (String) value);
                } else if (value instanceof Integer) {
                    edit.putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    edit.putLong(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    edit.putFloat(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    edit.putBoolean(key, ((Boolean) value).booleanValue());
                }
            }
            edit.commit();
        }
    }

    /* renamed from: c */
    private boolean m4845c() {
        AbstractC6801b bVar = this.f34362a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.mo4830b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* renamed from: b */
    private void m4846b() {
        AbstractC6801b bVar;
        SharedPreferences sharedPreferences;
        if (this.f34359a == null && (sharedPreferences = this.f34360a) != null) {
            this.f34359a = sharedPreferences.edit();
        }
        if (this.f34368h && this.f34361a == null && (bVar = this.f34362a) != null) {
            this.f34361a = bVar.mo4837a();
        }
        m4845c();
    }

    public void putString(String str, String str2) {
        if (!C6798g.m4857a(str) && !str.equals("t")) {
            m4846b();
            SharedPreferences.Editor editor = this.f34359a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC6801b.AbstractC6802a aVar = this.f34361a;
            if (aVar != null) {
                aVar.mo4823a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C6798g.m4857a(str) && !str.equals("t")) {
            m4846b();
            SharedPreferences.Editor editor = this.f34359a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC6801b.AbstractC6802a aVar = this.f34361a;
            if (aVar != null) {
                aVar.mo4827a(str);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|56|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(3:54|35|(2:37|(1:39))))|41|(3:52|47|(1:49)))|50))|12|13|(2:15|17)|18|56|19|22|(0)|50) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean commit() {
        /*
            r5 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r5.f34359a
            r3 = 0
            if (r2 == 0) goto L_0x0020
            boolean r4 = r5.f34369i
            if (r4 != 0) goto L_0x0016
            android.content.SharedPreferences r4 = r5.f34360a
            if (r4 == 0) goto L_0x0016
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L_0x0016:
            android.content.SharedPreferences$Editor r0 = r5.f34359a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L_0x0020
            r0 = 0
            goto L_0x0021
        L_0x0020:
            r0 = 1
        L_0x0021:
            android.content.SharedPreferences r1 = r5.f34360a
            if (r1 == 0) goto L_0x0031
            android.content.Context r1 = r5.mContext
            if (r1 == 0) goto L_0x0031
            java.lang.String r2 = r5.f34364b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r5.f34360a = r1
        L_0x0031:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: Exception -> 0x0037
            goto L_0x003b
        L_0x0037:
            r2 = move-exception
            r2.printStackTrace()
        L_0x003b:
            boolean r2 = com.p331ta.utdid2.p332a.p333a.C6798g.m4857a(r1)
            if (r2 != 0) goto L_0x00aa
            java.lang.String r2 = "mounted"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0088
            com.ta.utdid2.b.a.b r2 = r5.f34362a
            if (r2 != 0) goto L_0x0079
            java.lang.String r2 = r5.f34365c
            com.ta.utdid2.b.a.d r2 = r5.m4848a(r2)
            if (r2 == 0) goto L_0x0088
            java.lang.String r4 = r5.f34364b
            com.ta.utdid2.b.a.b r2 = r2.m4840a(r4, r3)
            r5.f34362a = r2
            boolean r2 = r5.f34369i
            if (r2 != 0) goto L_0x0069
            android.content.SharedPreferences r2 = r5.f34360a
            com.ta.utdid2.b.a.b r4 = r5.f34362a
            r5.m4850a(r2, r4)
            goto L_0x0070
        L_0x0069:
            com.ta.utdid2.b.a.b r2 = r5.f34362a
            android.content.SharedPreferences r4 = r5.f34360a
            r5.m4849a(r2, r4)
        L_0x0070:
            com.ta.utdid2.b.a.b r2 = r5.f34362a
            com.ta.utdid2.b.a.b$a r2 = r2.mo4837a()
            r5.f34361a = r2
            goto L_0x0088
        L_0x0079:
            com.ta.utdid2.b.a.b$a r2 = r5.f34361a     // Catch: Exception -> 0x0087
            if (r2 == 0) goto L_0x0088
            com.ta.utdid2.b.a.b$a r2 = r5.f34361a     // Catch: Exception -> 0x0087
            boolean r2 = r2.commit()     // Catch: Exception -> 0x0087
            if (r2 != 0) goto L_0x0088
            r0 = 0
            goto L_0x0088
        L_0x0087:
            r0 = 0
        L_0x0088:
            java.lang.String r2 = "mounted"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x009c
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00aa
            com.ta.utdid2.b.a.b r1 = r5.f34362a
            if (r1 == 0) goto L_0x00aa
        L_0x009c:
            com.ta.utdid2.b.a.d r1 = r5.f34363a     // Catch: Exception -> 0x00aa
            if (r1 == 0) goto L_0x00aa
            com.ta.utdid2.b.a.d r1 = r5.f34363a     // Catch: Exception -> 0x00aa
            java.lang.String r2 = r5.f34364b     // Catch: Exception -> 0x00aa
            com.ta.utdid2.b.a.b r1 = r1.m4840a(r2, r3)     // Catch: Exception -> 0x00aa
            r5.f34362a = r1     // Catch: Exception -> 0x00aa
        L_0x00aa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p331ta.utdid2.p334b.p335a.C6804c.commit():boolean");
    }

    public String getString(String str) {
        m4845c();
        SharedPreferences sharedPreferences = this.f34360a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C6798g.m4857a(string)) {
                return string;
            }
        }
        AbstractC6801b bVar = this.f34362a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
