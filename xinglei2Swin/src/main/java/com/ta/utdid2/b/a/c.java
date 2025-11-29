package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Environment;
import com.ta.utdid2.a.a.g;
import com.ta.utdid2.b.a.b.a;
import java.io.File;
import java.util.Map.Entry;

public class c {
    private Editor a;
    private SharedPreferences a;
    private a a;
    private b a;
    private d a;
    private String b;
    private String c;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private Context mContext;

    public c(android.content.Context r1, java.lang.String r2, java.lang.String r3, boolean r4, boolean r5) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.ta.utdid2.b.a.c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r9.<init>();
        r0 = "";
        r9.b = r0;
        r9.c = r0;
        r0 = 0;
        r9.f = r0;
        r9.g = r0;
        r9.h = r0;
        r1 = 0;
        r9.a = r1;
        r9.a = r1;
        r9.a = r1;
        r9.a = r1;
        r9.mContext = r1;
        r9.a = r1;
        r9.i = r0;
        r9.f = r13;
        r9.i = r14;
        r9.b = r12;
        r9.c = r11;
        r9.mContext = r10;
        r13 = "t";
        r2 = 0;
        if (r10 == 0) goto L_0x003c;
        r4 = r10.getSharedPreferences(r12, r0);
        r9.a = r4;
        r4 = r9.a;
        r4 = r4.getLong(r13, r2);
        goto L_0x003d;
        r4 = r2;
        r1 = android.os.Environment.getExternalStorageState();
        goto L_0x0046;
    L_0x0042:
        r6 = move-exception;
        r6.printStackTrace();
        r6 = com.ta.utdid2.a.a.g.a(r1);
        if (r6 == 0) goto L_0x0051;
        r9.h = r0;
        r9.g = r0;
        goto L_0x0070;
        r6 = "mounted";
        r6 = r1.equals(r6);
        r7 = 1;
        if (r6 == 0) goto L_0x005f;
        r9.h = r7;
        r9.g = r7;
        goto L_0x0070;
        r6 = "mounted_ro";
        r1 = r1.equals(r6);
        if (r1 == 0) goto L_0x006c;
        r9.g = r7;
        r9.h = r0;
        goto L_0x0070;
        r9.h = r0;
        r9.g = r0;
        r1 = r9.g;
        r6 = "t2";
        if (r1 != 0) goto L_0x007a;
        r1 = r9.h;
        if (r1 == 0) goto L_0x0157;
        if (r10 == 0) goto L_0x0157;
        r1 = com.ta.utdid2.a.a.g.a(r11);
        if (r1 != 0) goto L_0x0157;
        r11 = r9.a(r11);
        r9.a = r11;
        r11 = r9.a;
        if (r11 == 0) goto L_0x0157;
        r11 = r11.a(r12, r0);
        r9.a = r11;
        r11 = r9.a;
        r7 = r11.getLong(r13, r2);
        if (r14 != 0) goto L_0x00d7;
        r11 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1));
        if (r11 <= 0) goto L_0x00af;
        r10 = r9.a;
        r11 = r9.a;
        r9.a(r10, r11);
        r10 = r9.a;
        r10 = r10.a(r12, r0);
        r9.a = r10;
        goto L_0x0158;
        r11 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1));
        if (r11 >= 0) goto L_0x00c2;
        r11 = r9.a;
        r13 = r9.a;
        r9.a(r11, r13);
        r10 = r10.getSharedPreferences(r12, r0);
        r9.a = r10;
        goto L_0x0158;
        r10 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1));
        if (r10 != 0) goto L_0x0158;
        r10 = r9.a;
        r11 = r9.a;
        r9.a(r10, r11);
        r10 = r9.a;
        r10 = r10.a(r12, r0);
        r9.a = r10;
        goto L_0x0158;
        r11 = r9.a;
        r13 = r11.getLong(r6, r2);
        r11 = r9.a;
        r4 = r11.getLong(r6, r2);
        r11 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1));
        if (r11 >= 0) goto L_0x00fb;
        r11 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1));
        if (r11 <= 0) goto L_0x00fb;
        r10 = r9.a;
        r11 = r9.a;
        r9.a(r10, r11);
        r10 = r9.a;
        r10 = r10.a(r12, r0);
        r9.a = r10;
        goto L_0x0152;
        r11 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1));
        if (r11 <= 0) goto L_0x0111;
        r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r11 <= 0) goto L_0x0111;
        r11 = r9.a;
        r1 = r9.a;
        r9.a(r11, r1);
        r10 = r10.getSharedPreferences(r12, r0);
        r9.a = r10;
        goto L_0x0152;
        r11 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1));
        if (r11 != 0) goto L_0x0127;
        r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r11 <= 0) goto L_0x0127;
        r11 = r9.a;
        r1 = r9.a;
        r9.a(r11, r1);
        r10 = r10.getSharedPreferences(r12, r0);
        r9.a = r10;
        goto L_0x0152;
        r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r10 != 0) goto L_0x013f;
        r10 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1));
        if (r10 <= 0) goto L_0x013f;
        r10 = r9.a;
        r11 = r9.a;
        r9.a(r10, r11);
        r10 = r9.a;
        r10 = r10.a(r12, r0);
        r9.a = r10;
        goto L_0x0152;
        r10 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1));
        if (r10 != 0) goto L_0x0152;
        r10 = r9.a;
        r11 = r9.a;
        r9.a(r10, r11);
        r10 = r9.a;
        r10 = r10.a(r12, r0);
        r9.a = r10;
        r7 = r4;
        r4 = r13;
        goto L_0x0158;
        goto L_0x0158;
    L_0x0157:
        r7 = r2;
        r10 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1));
        if (r10 != 0) goto L_0x0164;
        r10 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r10 != 0) goto L_0x0194;
        r10 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1));
        if (r10 != 0) goto L_0x0194;
        r10 = java.lang.System.currentTimeMillis();
        r12 = r9.i;
        if (r12 == 0) goto L_0x0176;
        if (r12 == 0) goto L_0x0194;
        r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1));
        if (r12 != 0) goto L_0x0194;
        r12 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1));
        if (r12 != 0) goto L_0x0194;
        r12 = r9.a;
        if (r12 == 0) goto L_0x0184;
        r12 = r12.edit();
        r12.putLong(r6, r10);
        r12.commit();
        r12 = r9.a;
        if (r12 == 0) goto L_0x0194;
        r12 = r9.a;
        r12 = r12.a();
        r12.a(r6, r10);
        r12.commit();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.<init>(android.content.Context, java.lang.String, java.lang.String, boolean, boolean):void");
    }

    private d a(String str) {
        str = a(str);
        if (str == null) {
            return null;
        }
        this.a = new d(str.getAbsolutePath());
        return this.a;
    }

    private File a(String str) {
        if (Environment.getExternalStorageDirectory() == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", new Object[]{Environment.getExternalStorageDirectory().getAbsolutePath(), File.separator, str}));
        if (file.exists() == null) {
            file.mkdirs();
        }
        return file;
    }

    private void a(android.content.SharedPreferences r5, com.ta.utdid2.b.a.b r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        if (r5 == 0) goto L_0x0074;
    L_0x0002:
        if (r6 == 0) goto L_0x0074;
    L_0x0004:
        r6 = r6.a();
        if (r6 == 0) goto L_0x0074;
    L_0x000a:
        r6.b();
        r5 = r5.getAll();
        r5 = r5.entrySet();
        r5 = r5.iterator();
    L_0x0019:
        r0 = r5.hasNext();
        if (r0 == 0) goto L_0x0071;
    L_0x001f:
        r0 = r5.next();
        r0 = (java.util.Map.Entry) r0;
        r1 = r0.getKey();
        r1 = (java.lang.String) r1;
        r0 = r0.getValue();
        r2 = r0 instanceof java.lang.String;
        if (r2 == 0) goto L_0x0039;
    L_0x0033:
        r0 = (java.lang.String) r0;
        r6.a(r1, r0);
        goto L_0x0019;
    L_0x0039:
        r2 = r0 instanceof java.lang.Integer;
        if (r2 == 0) goto L_0x0047;
    L_0x003d:
        r0 = (java.lang.Integer) r0;
        r0 = r0.intValue();
        r6.a(r1, r0);
        goto L_0x0019;
    L_0x0047:
        r2 = r0 instanceof java.lang.Long;
        if (r2 == 0) goto L_0x0055;
    L_0x004b:
        r0 = (java.lang.Long) r0;
        r2 = r0.longValue();
        r6.a(r1, r2);
        goto L_0x0019;
    L_0x0055:
        r2 = r0 instanceof java.lang.Float;
        if (r2 == 0) goto L_0x0063;
    L_0x0059:
        r0 = (java.lang.Float) r0;
        r0 = r0.floatValue();
        r6.a(r1, r0);
        goto L_0x0019;
    L_0x0063:
        r2 = r0 instanceof java.lang.Boolean;
        if (r2 == 0) goto L_0x0019;
    L_0x0067:
        r0 = (java.lang.Boolean) r0;
        r0 = r0.booleanValue();
        r6.a(r1, r0);
        goto L_0x0019;
    L_0x0071:
        r6.commit();	 Catch:{ Exception -> 0x0074 }
    L_0x0074:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.a(android.content.SharedPreferences, com.ta.utdid2.b.a.b):void");
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
        if (bVar != null && sharedPreferences != null) {
            sharedPreferences = sharedPreferences.edit();
            if (sharedPreferences != null) {
                sharedPreferences.clear();
                for (Entry entry : bVar.getAll().entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        sharedPreferences.putString(str, (String) value);
                    } else if (value instanceof Integer) {
                        sharedPreferences.putInt(str, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        sharedPreferences.putLong(str, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        sharedPreferences.putFloat(str, ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        sharedPreferences.putBoolean(str, ((Boolean) value).booleanValue());
                    }
                }
                sharedPreferences.commit();
            }
        }
    }

    private boolean c() {
        b bVar = this.a;
        if (bVar == null) {
            return false;
        }
        boolean b = bVar.b();
        if (!b) {
            commit();
        }
        return b;
    }

    private void b() {
        if (this.a == null) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences != null) {
                this.a = sharedPreferences.edit();
            }
        }
        if (this.h && this.a == null) {
            b bVar = this.a;
            if (bVar != null) {
                this.a = bVar.a();
            }
        }
        c();
    }

    public void putString(String str, String str2) {
        if (!g.a(str) && !str.equals("t")) {
            b();
            Editor editor = this.a;
            if (editor != null) {
                editor.putString(str, str2);
            }
            a aVar = this.a;
            if (aVar != null) {
                aVar.a(str, str2);
            }
        }
    }

    public void remove(String str) {
        if (!g.a(str) && !str.equals("t")) {
            b();
            Editor editor = this.a;
            if (editor != null) {
                editor.remove(str);
            }
            a aVar = this.a;
            if (aVar != null) {
                aVar.a(str);
            }
        }
    }

    public boolean commit() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = java.lang.System.currentTimeMillis();
        r2 = r6.a;
        r3 = 0;
        if (r2 == 0) goto L_0x0020;
    L_0x0009:
        r4 = r6.i;
        if (r4 != 0) goto L_0x0016;
    L_0x000d:
        r4 = r6.a;
        if (r4 == 0) goto L_0x0016;
    L_0x0011:
        r4 = "t";
        r2.putLong(r4, r0);
    L_0x0016:
        r0 = r6.a;
        r0 = r0.commit();
        if (r0 != 0) goto L_0x0020;
    L_0x001e:
        r0 = 0;
        goto L_0x0021;
    L_0x0020:
        r0 = 1;
    L_0x0021:
        r1 = r6.a;
        if (r1 == 0) goto L_0x0031;
    L_0x0025:
        r1 = r6.mContext;
        if (r1 == 0) goto L_0x0031;
    L_0x0029:
        r2 = r6.b;
        r1 = r1.getSharedPreferences(r2, r3);
        r6.a = r1;
    L_0x0031:
        r1 = 0;
        r1 = android.os.Environment.getExternalStorageState();	 Catch:{ Exception -> 0x0037 }
        goto L_0x003b;
    L_0x0037:
        r2 = move-exception;
        r2.printStackTrace();
    L_0x003b:
        r2 = com.ta.utdid2.a.a.g.a(r1);
        if (r2 != 0) goto L_0x00a6;
    L_0x0041:
        r2 = "mounted";
        r4 = r1.equals(r2);
        if (r4 == 0) goto L_0x0086;
    L_0x0049:
        r4 = r6.a;
        if (r4 != 0) goto L_0x0079;
    L_0x004d:
        r4 = r6.c;
        r4 = r6.a(r4);
        if (r4 == 0) goto L_0x0086;
    L_0x0055:
        r5 = r6.b;
        r4 = r4.a(r5, r3);
        r6.a = r4;
        r4 = r6.i;
        if (r4 != 0) goto L_0x0069;
    L_0x0061:
        r4 = r6.a;
        r5 = r6.a;
        r6.a(r4, r5);
        goto L_0x0070;
    L_0x0069:
        r4 = r6.a;
        r5 = r6.a;
        r6.a(r4, r5);
    L_0x0070:
        r4 = r6.a;
        r4 = r4.a();
        r6.a = r4;
        goto L_0x0086;
    L_0x0079:
        r4 = r6.a;	 Catch:{ Exception -> 0x0085 }
        if (r4 == 0) goto L_0x0086;	 Catch:{ Exception -> 0x0085 }
    L_0x007d:
        r4 = r6.a;	 Catch:{ Exception -> 0x0085 }
        r4 = r4.commit();	 Catch:{ Exception -> 0x0085 }
        if (r4 != 0) goto L_0x0086;
    L_0x0085:
        r0 = 0;
    L_0x0086:
        r2 = r1.equals(r2);
        if (r2 != 0) goto L_0x0098;
    L_0x008c:
        r2 = "mounted_ro";
        r1 = r1.equals(r2);
        if (r1 == 0) goto L_0x00a6;
    L_0x0094:
        r1 = r6.a;
        if (r1 == 0) goto L_0x00a6;
    L_0x0098:
        r1 = r6.a;	 Catch:{ Exception -> 0x00a6 }
        if (r1 == 0) goto L_0x00a6;	 Catch:{ Exception -> 0x00a6 }
    L_0x009c:
        r1 = r6.a;	 Catch:{ Exception -> 0x00a6 }
        r2 = r6.b;	 Catch:{ Exception -> 0x00a6 }
        r1 = r1.a(r2, r3);	 Catch:{ Exception -> 0x00a6 }
        r6.a = r1;	 Catch:{ Exception -> 0x00a6 }
    L_0x00a6:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.b.a.c.commit():boolean");
    }

    public String getString(String str) {
        c();
        SharedPreferences sharedPreferences = this.a;
        String str2 = "";
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, str2);
            if (!g.a(string)) {
                return string;
            }
        }
        b bVar = this.a;
        return bVar != null ? bVar.getString(str, str2) : str2;
    }
}
