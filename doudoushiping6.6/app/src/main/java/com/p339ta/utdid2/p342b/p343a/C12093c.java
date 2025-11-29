package com.p339ta.utdid2.p342b.p343a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.p339ta.utdid2.p340a.p341a.C12087g;
import com.p339ta.utdid2.p342b.p343a.AbstractC12090b;
import java.io.File;
import java.util.Map;

/* renamed from: com.ta.utdid2.b.a.c */
/* loaded from: classes5.dex */
public class C12093c {

    /* renamed from: a */
    private SharedPreferences f41020a;

    /* renamed from: a */
    private AbstractC12090b f41022a;

    /* renamed from: a */
    private C12094d f41023a;

    /* renamed from: b */
    private String f41024b;

    /* renamed from: c */
    private String f41025c;

    /* renamed from: f */
    private boolean f41026f;

    /* renamed from: g */
    private boolean f41027g;

    /* renamed from: h */
    private boolean f41028h;

    /* renamed from: i */
    private boolean f41029i;
    private Context mContext;

    /* renamed from: a */
    private SharedPreferences.Editor f41019a = null;

    /* renamed from: a */
    private AbstractC12090b.AbstractC12091a f41021a = null;

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0188 A[Catch: Exception -> 0x0194, TRY_LEAVE, TryCatch #2 {Exception -> 0x0194, blocks: (B:84:0x0184, B:86:0x0188), top: B:97:0x0184 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C12093c(android.content.Context r10, java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p339ta.utdid2.p342b.p343a.C12093c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    /* renamed from: a */
    private C12094d m31444a(String str) {
        File a = m31443a(str);
        if (a == null) {
            return null;
        }
        this.f41023a = new C12094d(a.getAbsolutePath());
        return this.f41023a;
    }

    /* renamed from: a */
    private File m31443a(String str) {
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
    private void m31446a(SharedPreferences sharedPreferences, AbstractC12090b bVar) {
        AbstractC12090b.AbstractC12091a a;
        if (sharedPreferences != null && bVar != null && (a = bVar.mo31433a()) != null) {
            a.mo31417b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a.mo31419a(key, (String) value);
                } else if (value instanceof Integer) {
                    a.mo31421a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a.mo31420a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a.mo31422a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a.mo31418a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a.commit();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m31445a(AbstractC12090b bVar, SharedPreferences sharedPreferences) {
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
    private boolean m31441c() {
        AbstractC12090b bVar = this.f41022a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.mo31426b();
        if (!b) {
            commit();
        }
        return b;
    }

    /* renamed from: b */
    private void m31442b() {
        AbstractC12090b bVar;
        SharedPreferences sharedPreferences;
        if (this.f41019a == null && (sharedPreferences = this.f41020a) != null) {
            this.f41019a = sharedPreferences.edit();
        }
        if (this.f41028h && this.f41021a == null && (bVar = this.f41022a) != null) {
            this.f41021a = bVar.mo31433a();
        }
        m31441c();
    }

    public void putString(String str, String str2) {
        if (!C12087g.m31453a(str) && !str.equals("t")) {
            m31442b();
            SharedPreferences.Editor editor = this.f41019a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            AbstractC12090b.AbstractC12091a aVar = this.f41021a;
            if (aVar != null) {
                aVar.mo31419a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!C12087g.m31453a(str) && !str.equals("t")) {
            m31442b();
            SharedPreferences.Editor editor = this.f41019a;
            if (editor != null) {
                editor.remove(str);
            }
            AbstractC12090b.AbstractC12091a aVar = this.f41021a;
            if (aVar != null) {
                aVar.mo31423a(str);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|52|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(3:56|35|(1:37)))|40|(3:54|46|(1:48)))|49))|12|13|(2:15|17)|18|52|19|22|(0)|49|(1:(7:39|40|(2:42|44)|54|46|(0)|49))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0038, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
        if (r6.f41021a.commit() == false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c A[Catch: Exception -> 0x00a6, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a6, blocks: (B:46:0x0098, B:48:0x009c), top: B:54:0x0098 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean commit() {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r6.f41019a
            r3 = 0
            if (r2 == 0) goto L20
            boolean r4 = r6.f41029i
            if (r4 != 0) goto L16
            android.content.SharedPreferences r4 = r6.f41020a
            if (r4 == 0) goto L16
            java.lang.String r4 = "t"
            r2.putLong(r4, r0)
        L16:
            android.content.SharedPreferences$Editor r0 = r6.f41019a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L20
            r0 = 0
            goto L21
        L20:
            r0 = 1
        L21:
            android.content.SharedPreferences r1 = r6.f41020a
            if (r1 == 0) goto L31
            android.content.Context r1 = r6.mContext
            if (r1 == 0) goto L31
            java.lang.String r2 = r6.f41024b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r6.f41020a = r1
        L31:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: java.lang.Exception -> L37
            goto L3b
        L37:
            r2 = move-exception
            r2.printStackTrace()
        L3b:
            boolean r2 = com.p339ta.utdid2.p340a.p341a.C12087g.m31453a(r1)
            if (r2 != 0) goto La6
            java.lang.String r2 = "mounted"
            boolean r4 = r1.equals(r2)
            if (r4 == 0) goto L86
            com.ta.utdid2.b.a.b r4 = r6.f41022a
            if (r4 != 0) goto L79
            java.lang.String r4 = r6.f41025c
            com.ta.utdid2.b.a.d r4 = r6.m31444a(r4)
            if (r4 == 0) goto L86
            java.lang.String r5 = r6.f41024b
            com.ta.utdid2.b.a.b r4 = r4.m31436a(r5, r3)
            r6.f41022a = r4
            boolean r4 = r6.f41029i
            if (r4 != 0) goto L69
            android.content.SharedPreferences r4 = r6.f41020a
            com.ta.utdid2.b.a.b r5 = r6.f41022a
            r6.m31446a(r4, r5)
            goto L70
        L69:
            com.ta.utdid2.b.a.b r4 = r6.f41022a
            android.content.SharedPreferences r5 = r6.f41020a
            r6.m31445a(r4, r5)
        L70:
            com.ta.utdid2.b.a.b r4 = r6.f41022a
            com.ta.utdid2.b.a.b$a r4 = r4.mo31433a()
            r6.f41021a = r4
            goto L86
        L79:
            com.ta.utdid2.b.a.b$a r4 = r6.f41021a     // Catch: java.lang.Exception -> L85
            if (r4 == 0) goto L86
            com.ta.utdid2.b.a.b$a r4 = r6.f41021a     // Catch: java.lang.Exception -> L85
            boolean r4 = r4.commit()     // Catch: java.lang.Exception -> L85
            if (r4 != 0) goto L86
        L85:
            r0 = 0
        L86:
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L98
            java.lang.String r2 = "mounted_ro"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto La6
            com.ta.utdid2.b.a.b r1 = r6.f41022a
            if (r1 == 0) goto La6
        L98:
            com.ta.utdid2.b.a.d r1 = r6.f41023a     // Catch: java.lang.Exception -> La6
            if (r1 == 0) goto La6
            com.ta.utdid2.b.a.d r1 = r6.f41023a     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = r6.f41024b     // Catch: java.lang.Exception -> La6
            com.ta.utdid2.b.a.b r1 = r1.m31436a(r2, r3)     // Catch: java.lang.Exception -> La6
            r6.f41022a = r1     // Catch: java.lang.Exception -> La6
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p339ta.utdid2.p342b.p343a.C12093c.commit():boolean");
    }

    public String getString(String str) {
        m31441c();
        SharedPreferences sharedPreferences = this.f41020a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C12087g.m31453a(string)) {
                return string;
            }
        }
        AbstractC12090b bVar = this.f41022a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
