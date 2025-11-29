package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.a.a.g;
import com.ta.utdid2.b.a.b;
import java.io.File;
import java.util.Map;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f30a;

    /* renamed from: a  reason: collision with other field name */
    private b f32a;

    /* renamed from: a  reason: collision with other field name */
    private d f33a;

    /* renamed from: b  reason: collision with root package name */
    private String f6071b;

    /* renamed from: c  reason: collision with root package name */
    private String f6072c;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6073f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f6074g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6075h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f6076i;
    private Context mContext;

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences.Editor f6070a = null;

    /* renamed from: a  reason: collision with other field name */
    private b.a f31a = null;

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a8 A[Catch: Exception -> 0x01b4, TRY_LEAVE, TryCatch #3 {Exception -> 0x01b4, blocks: (B:84:0x01a4, B:86:0x01a8), top: B:99:0x01a4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(android.content.Context r10, java.lang.String r11, java.lang.String r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    private d a(String str) {
        File a2 = m5194a(str);
        if (a2 == null) {
            return null;
        }
        this.f33a = new d(a2.getAbsolutePath());
        return this.f33a;
    }

    private void b() {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.f6070a == null && (sharedPreferences = this.f30a) != null) {
            this.f6070a = sharedPreferences.edit();
        }
        if (this.f6075h && this.f31a == null && (bVar = this.f32a) != null) {
            this.f31a = bVar.a();
        }
        c();
    }

    private boolean c() {
        b bVar = this.f32a;
        if (bVar == null) {
            return false;
        }
        boolean b2 = bVar.b();
        if (!b2) {
            commit();
        }
        return b2;
    }

    /* renamed from: ًًٌٌٌٍُُُُُّْْْْٖٕٖٕٟٕٟٟٚٓٙٓٙٛ٘ٓ٘ٗٔٚٙٓ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m5192(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2337));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 874));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61939));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌَََُِّّْٕٟٖٜٜٕٚٙٓٔٚٗٚٓٛٗٓٞٚ٘ٔٗٗٗٝٛٞ  reason: not valid java name and contains not printable characters */
    private static int m5193(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 928487569;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:2|(4:4|(1:8)|9|(9:11|13|(1:17)|18|52|19|22|(4:24|(2:26|(2:28|(3:30|(1:32)(1:33)|34))(3:56|35|(1:37)))|40|(3:54|46|(1:48)))|49))|12|13|(2:15|17)|18|52|19|22|(0)|49|(1:(7:39|40|(2:42|44)|54|46|(0)|49))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0093, code lost:
        if (r6.f31a.commit() == false) goto L_0x0095;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4 A[Catch: Exception -> 0x00be, TRY_LEAVE, TryCatch #1 {Exception -> 0x00be, blocks: (B:46:0x00b0, B:48:0x00b4), top: B:54:0x00b0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean commit() {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            android.content.SharedPreferences$Editor r2 = r6.f6070a
            r3 = 0
            if (r2 == 0) goto L_0x0028
            boolean r4 = r6.f6076i
            if (r4 != 0) goto L_0x001e
            android.content.SharedPreferences r4 = r6.f30a
            if (r4 == 0) goto L_0x001e
            java.lang.String r4 = "ॕ"
            java.lang.String r4 = m5192(r4)
            java.lang.String r4 = r4.intern()
            r2.putLong(r4, r0)
        L_0x001e:
            android.content.SharedPreferences$Editor r0 = r6.f6070a
            boolean r0 = r0.commit()
            if (r0 != 0) goto L_0x0028
            r0 = 0
            goto L_0x0029
        L_0x0028:
            r0 = 1
        L_0x0029:
            android.content.SharedPreferences r1 = r6.f30a
            if (r1 == 0) goto L_0x0039
            android.content.Context r1 = r6.mContext
            if (r1 == 0) goto L_0x0039
            java.lang.String r2 = r6.f6071b
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r3)
            r6.f30a = r1
        L_0x0039:
            r1 = 0
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: Exception -> 0x003f
            goto L_0x0043
        L_0x003f:
            r2 = move-exception
            r2.printStackTrace()
        L_0x0043:
            boolean r2 = com.ta.utdid2.a.a.g.m5181a(r1)
            if (r2 != 0) goto L_0x00be
            java.lang.String r2 = "ौ̅\uf186ﾑॕ̏\uf197"
            java.lang.String r2 = m5192(r2)
            java.lang.String r2 = r2.intern()
            boolean r4 = r1.equals(r2)
            if (r4 == 0) goto L_0x0096
            com.ta.utdid2.b.a.b r4 = r6.f32a
            if (r4 != 0) goto L_0x0089
            java.lang.String r4 = r6.f6072c
            com.ta.utdid2.b.a.d r4 = r6.a(r4)
            if (r4 == 0) goto L_0x0096
            java.lang.String r5 = r6.f6071b
            com.ta.utdid2.b.a.b r4 = r4.a(r5, r3)
            r6.f32a = r4
            boolean r4 = r6.f6076i
            if (r4 != 0) goto L_0x0079
            android.content.SharedPreferences r4 = r6.f30a
            com.ta.utdid2.b.a.b r5 = r6.f32a
            r6.a(r4, r5)
            goto L_0x0080
        L_0x0079:
            com.ta.utdid2.b.a.b r4 = r6.f32a
            android.content.SharedPreferences r5 = r6.f30a
            r6.a(r4, r5)
        L_0x0080:
            com.ta.utdid2.b.a.b r4 = r6.f32a
            com.ta.utdid2.b.a.b$a r4 = r4.a()
            r6.f31a = r4
            goto L_0x0096
        L_0x0089:
            com.ta.utdid2.b.a.b$a r4 = r6.f31a     // Catch: Exception -> 0x0095
            if (r4 == 0) goto L_0x0096
            com.ta.utdid2.b.a.b$a r4 = r6.f31a     // Catch: Exception -> 0x0095
            boolean r4 = r4.commit()     // Catch: Exception -> 0x0095
            if (r4 != 0) goto L_0x0096
        L_0x0095:
            r0 = 0
        L_0x0096:
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L_0x00b0
            java.lang.String r2 = "ौ̅\uf186ﾑॕ̏\uf197ﾠ॓̅"
            java.lang.String r2 = m5192(r2)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00be
            com.ta.utdid2.b.a.b r1 = r6.f32a
            if (r1 == 0) goto L_0x00be
        L_0x00b0:
            com.ta.utdid2.b.a.d r1 = r6.f33a     // Catch: Exception -> 0x00be
            if (r1 == 0) goto L_0x00be
            com.ta.utdid2.b.a.d r1 = r6.f33a     // Catch: Exception -> 0x00be
            java.lang.String r2 = r6.f6071b     // Catch: Exception -> 0x00be
            com.ta.utdid2.b.a.b r1 = r1.a(r2, r3)     // Catch: Exception -> 0x00be
            r6.f32a = r1     // Catch: Exception -> 0x00be
        L_0x00be:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.commit():boolean");
    }

    public String getString(String str) {
        c();
        SharedPreferences sharedPreferences = this.f30a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!g.m5181a(string)) {
                return string;
            }
        }
        b bVar = this.f32a;
        return bVar != null ? bVar.getString(str, "") : "";
    }

    public void putString(String str, String str2) {
        if (!g.m5181a(str) && !str.equals(m5192("ॕ").intern())) {
            b();
            SharedPreferences.Editor editor = this.f6070a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            b.a aVar = this.f31a;
            if (aVar != null) {
                aVar.a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!g.m5181a(str) && !str.equals(m5192("ॕ").intern())) {
            b();
            SharedPreferences.Editor editor = this.f6070a;
            if (editor != null) {
                editor.remove(str);
            }
            b.a aVar = this.f31a;
            if (aVar != null) {
                aVar.a(str);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private File m5194a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format(m5192("ऄ̙\uf1d6ﾌऄ̙").intern(), externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private void a(SharedPreferences sharedPreferences, b bVar) {
        b.a a2;
        if (sharedPreferences != null && bVar != null && (a2 = bVar.a()) != null) {
            a2.b();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    a2.a(key, (String) value);
                } else if (value instanceof Integer) {
                    a2.a(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    a2.a(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    a2.a(key, ((Float) value).floatValue());
                } else if (value instanceof Boolean) {
                    a2.a(key, ((Boolean) value).booleanValue());
                }
            }
            try {
                a2.commit();
            } catch (Exception unused) {
            }
        }
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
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
}
