package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.d.a;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: i  reason: collision with root package name */
    public byte[] f1461i;

    /* renamed from: j  reason: collision with root package name */
    int f1462j;

    /* renamed from: k  reason: collision with root package name */
    public int f1463k;
    private JSONArray l;
    private JSONArray m;
    private f n;
    private JSONArray o;
    private j p;
    private JSONObject q;
    private JSONArray r;

    /* renamed from: ًًٌٌٍَََُُُّّّّْْْْٜٜٖٖٖٖٜٕٙ٘ٞٚٝٝٚٛٚٙٛٝٛ  reason: not valid java name and contains not printable characters */
    private static int m685(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-419199701);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍُُُُّّْْٕٕٕٟٟٟٖٟٜٗٚٗٛٗٞٞٔٛٛٙٓٝٛٛٚٛ  reason: not valid java name and contains not printable characters */
    private static String m686(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18248));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2978));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33086));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2, JSONObject jSONObject, f fVar, j jVar, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4) {
        this.f1434a = j2;
        this.q = jSONObject;
        this.n = fVar;
        this.p = jVar;
        this.o = null;
        this.l = jSONArray2;
        this.m = jSONArray3;
        this.r = jSONArray4;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m686("䜡ௌ腊ﾚ䜯ே腌").intern();
        return new String[]{m686("䜤்腝ﾞ䜤\u0bfd腊ﾖ䜥ே腡ﾒ䜻").intern(), intern, m686("䜗ெ腟ﾋ䜩").intern(), m686("䜪\u0bce腑ﾝ").intern(), m686("䜗\u0bc4腟ﾖ䜤").intern(), intern, m686("䜗\u0bc4腋ﾓ䜤").intern(), intern};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m686("䜥\u0bc3腙ﾖ䜫\u0bfd腊ﾞ䜯").intern(), m686("䜻\u0bd1腡ﾞ䜸\u0bd2腡ﾓ䜧\u0bc5").intern());
        jSONObject.put(m686("䜠ே腟ﾛ䜭ௐ").intern(), this.q);
        jSONObject.put(m686("䜼ோ腓ﾚ䜗\u0bd1腇ﾑ䜫").intern(), a.f1425a);
        if (this.n != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.n.f());
            jSONObject.put(m686("䜤\u0bc3腋ﾑ䜫ொ").intern(), jSONArray);
        }
        j jVar = this.p;
        int i2 = 0;
        if (jVar != null) {
            JSONObject f2 = jVar.f();
            JSONArray jSONArray2 = this.o;
            int length = jSONArray2 != null ? jSONArray2.length() : 0;
            JSONArray jSONArray3 = new JSONArray();
            for (int i3 = 0; i3 < length; i3++) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject(new JSONObject(this.o.optString(i3)).optString(m686("䜸\u0bc3腌ﾞ䜥\u0bd1").intern()));
                jSONArray4.put(0, jSONObject2.optString(m686("䜸\u0bc3腙ﾚ䜗\u0bc9腛ﾆ").intern(), ""));
                jSONArray4.put(1, (jSONObject2.optInt(m686("䜬ௗ腌ﾞ䜼ோ腑ﾑ").intern(), 0) + 999) / 1000);
                jSONArray3.put(jSONArray4);
            }
            if (length > 0) {
                f2.put(m686("䜩ு腊ﾖ䜾ோ腊ﾚ䜻").intern(), jSONArray3);
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(f2);
            jSONObject.put(m686("䜼ே腌ﾒ䜡ௌ腟ﾋ䜭").intern(), jSONArray5);
        }
        JSONArray jSONArray6 = this.l;
        int length2 = jSONArray6 != null ? jSONArray6.length() : 0;
        if (length2 > 0) {
            jSONObject.put(m686("䜭\u0bd4腛ﾑ䜼").intern(), this.l);
        }
        JSONArray jSONArray7 = this.o;
        int length3 = jSONArray7 != null ? jSONArray7.length() : 0;
        if (this.m == null) {
            this.m = this.o;
        } else if (length3 > 0) {
            for (int i4 = 0; i4 < length3; i4++) {
                this.m.put(this.o.get(i4));
            }
        }
        JSONArray jSONArray8 = this.m;
        int length4 = jSONArray8 != null ? jSONArray8.length() : 0;
        if (length4 > 0) {
            jSONObject.put(m686("䜭\u0bd4腛ﾑ䜼\u0bfd腈ￌ").intern(), this.m);
        }
        JSONArray jSONArray9 = this.r;
        if (jSONArray9 != null) {
            i2 = jSONArray9.length();
        }
        if (i2 > 0) {
            jSONObject.put(m686("䜤்腙ﾠ䜬\u0bc3腊ﾞ").intern(), this.r);
        }
        StringBuilder sb = new StringBuilder(m686("䜿௲脞ﾄ").intern());
        Object obj = this.n;
        if (obj == null) {
            obj = m686("䜤\u0bc3").intern();
        }
        sb.append(obj);
        sb.append(m686("䝤ஂ").intern());
        Object obj2 = this.p;
        if (obj2 == null) {
            obj2 = m686("䜼ே").intern();
        }
        sb.append(obj2);
        sb.append(m686("䝤ஂ腎ￅ䝨").intern());
        sb.append(length3);
        sb.append(m686("䝤ஂ腈ￎ䝲ஂ").intern());
        sb.append(length2);
        sb.append(m686("䝤ஂ腈ￌ䝲ஂ").intern());
        sb.append(length4);
        String intern = m686("䜵").intern();
        sb.append(intern);
        sb.append(m686("䝤ஂ腓ￅ䝨").intern());
        sb.append(i2);
        sb.append(intern);
        h.d(sb.toString(), null);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m686("䜸\u0bc3腝ﾔ").intern();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String i() {
        /*
            r7 = this;
            r0 = 0
            boolean r1 = com.bytedance.embedapplog.AppLog.getEncryptAndCompress()     // Catch: all -> 0x0058, IOException -> 0x005b
            if (r1 == 0) goto L_0x001f
            byte[] r1 = r7.f1461i     // Catch: all -> 0x0058, IOException -> 0x005b
            byte[] r2 = r7.f1461i     // Catch: all -> 0x0058, IOException -> 0x005b
            int r2 = r2.length     // Catch: all -> 0x0058, IOException -> 0x005b
            byte[] r1 = com.bytedance.embedapplog.util.TTEncryptUtils.b(r1, r2)     // Catch: all -> 0x0058, IOException -> 0x005b
            r7.f1461i = r1     // Catch: all -> 0x0058, IOException -> 0x005b
            java.util.zip.GZIPInputStream r1 = new java.util.zip.GZIPInputStream     // Catch: all -> 0x0058, IOException -> 0x005b
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x0058, IOException -> 0x005b
            byte[] r3 = r7.f1461i     // Catch: all -> 0x0058, IOException -> 0x005b
            r2.<init>(r3)     // Catch: all -> 0x0058, IOException -> 0x005b
            r1.<init>(r2)     // Catch: all -> 0x0058, IOException -> 0x005b
            goto L_0x0026
        L_0x001f:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: all -> 0x0058, IOException -> 0x005b
            byte[] r2 = r7.f1461i     // Catch: all -> 0x0058, IOException -> 0x005b
            r1.<init>(r2)     // Catch: all -> 0x0058, IOException -> 0x005b
        L_0x0026:
            r2 = 8192(0x2000, float:1.14794E-41)
            byte[] r2 = new byte[r2]     // Catch: all -> 0x004d, IOException -> 0x0052
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x004d, IOException -> 0x0052
            r3.<init>()     // Catch: all -> 0x004d, IOException -> 0x0052
        L_0x002f:
            int r4 = r1.read(r2)     // Catch: all -> 0x0046, IOException -> 0x004b
            r5 = -1
            if (r4 == r5) goto L_0x003b
            r5 = 0
            r3.write(r2, r5, r4)     // Catch: all -> 0x0046, IOException -> 0x004b
            goto L_0x002f
        L_0x003b:
            java.lang.String r0 = r3.toString()     // Catch: all -> 0x0046, IOException -> 0x004b
            r1.close()     // Catch: Exception -> 0x0042
        L_0x0042:
            r3.close()     // Catch: Exception -> 0x0045
        L_0x0045:
            return r0
        L_0x0046:
            r0 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x0070
        L_0x004b:
            r2 = move-exception
            goto L_0x0054
        L_0x004d:
            r2 = move-exception
            r3 = r0
            r0 = r1
            r1 = r2
            goto L_0x0070
        L_0x0052:
            r2 = move-exception
            r3 = r0
        L_0x0054:
            r6 = r2
            r2 = r1
            r1 = r6
            goto L_0x005e
        L_0x0058:
            r1 = move-exception
            r3 = r0
            goto L_0x0070
        L_0x005b:
            r1 = move-exception
            r2 = r0
            r3 = r2
        L_0x005e:
            r1.printStackTrace()     // Catch: all -> 0x006e
            if (r2 == 0) goto L_0x0068
            r2.close()     // Catch: Exception -> 0x0067
            goto L_0x0068
        L_0x0067:
        L_0x0068:
            if (r3 == 0) goto L_0x006d
            r3.close()     // Catch: Exception -> 0x006d
        L_0x006d:
            return r0
        L_0x006e:
            r1 = move-exception
            r0 = r2
        L_0x0070:
            if (r0 == 0) goto L_0x0077
            r0.close()     // Catch: Exception -> 0x0076
            goto L_0x0077
        L_0x0076:
        L_0x0077:
            if (r3 == 0) goto L_0x007c
            r3.close()     // Catch: Exception -> 0x007c
        L_0x007c:
            goto L_0x007e
        L_0x007d:
            throw r1
        L_0x007e:
            goto L_0x007d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.e.g.i():java.lang.String");
    }

    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public a a(@NonNull Cursor cursor) {
        this.f1434a = cursor.getLong(0);
        this.f1461i = cursor.getBlob(1);
        this.f1462j = cursor.getInt(2);
        this.q = null;
        this.n = null;
        this.p = null;
        this.o = null;
        this.l = null;
        this.m = null;
        this.r = null;
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m686("䜤்腝ﾞ䜤\u0bfd腊ﾖ䜥ே腡ﾒ䜻").intern(), Long.valueOf(System.currentTimeMillis()));
        contentValues.put(m686("䜗ெ腟ﾋ䜩").intern(), AppLog.toEncryptByte(f().toString()));
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        h.a(null);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        h.a(null);
        return null;
    }
}
