package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d extends a {
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private String f1453i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private String f1454j;

    public d(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.f1454j = str;
        this.f1453i = jSONObject.toString();
    }

    /* renamed from: ًٌٍٍٍََُُِِّّْٖٜٜٜٕٟٜٖٕٟٖٟٟٖٟٙٔٛٞٛٝٝٞٝ٘٘  reason: not valid java name and contains not printable characters */
    private static String m679(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64047));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2546));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12704));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍََِِّّْْٜٟٖٜٜٟٕٕٓٝٛٔٔٝٞٞٝٞٞٙٗٔٙ٘ٞٞٗ٘  reason: not valid java name and contains not printable characters */
    private static int m680(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2132131061;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public a a(@NonNull Cursor cursor) {
        this.f1434a = cursor.getLong(0);
        this.f1435b = cursor.getLong(1);
        this.f1436c = cursor.getString(2);
        this.f1437d = cursor.getString(3);
        this.f1453i = cursor.getString(4);
        this.f1454j = cursor.getString(5);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m679("渚জ㇔ﾚ煮গ㇒").intern();
        String intern2 = m679("繁ও㇒ﾜ漢ও㇒").intern();
        return new String[]{m679("暑ঝ㇃ﾞ暑ভ㇔ﾖ既গㇿﾒ臭").intern(), intern, m679("者গ㇁ﾠ琢\u0984㇅ﾑ者ভ㇉ﾑ碑গ㇘").intern(), intern, m679("臭গ㇓ﾌ渚ঝ㇎ﾠ渚খ").intern(), intern2, m679("署ঁ㇅ﾍ並ই㇎ﾖ艹ই㇅ﾠ渚খ").intern(), intern2, m679("著ও㇒ﾞ既ঁ").intern(), intern2, m679("暑ঝ㇇ﾠ者ঋ㇐ﾚ").intern(), intern2};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m679("暑ঝ㇃ﾞ暑ভ㇔ﾖ既গㇿﾒ臭").intern(), this.f1434a);
        jSONObject.put(m679("者গ㇁ﾠ琢\u0984㇅ﾑ者ভ㇉ﾑ碑গ㇘").intern(), this.f1435b);
        jSONObject.put(m679("臭গ㇓ﾌ渚ঝ㇎ﾠ渚খ").intern(), this.f1436c);
        if (!TextUtils.isEmpty(this.f1437d)) {
            jSONObject.put(m679("署ঁ㇅ﾍ並ই㇎ﾖ艹ই㇅ﾠ渚খ").intern(), this.f1437d);
        }
        jSONObject.put(m679("暑ঝ㇇ﾠ者ঋ㇐ﾚ").intern(), this.f1454j);
        try {
            JSONObject jSONObject2 = new JSONObject(this.f1453i);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    h.b(m679("既ছ㇓ﾜ뒤䜄櫸꣗毢僿䜤ﾔ琢ঋ").intern(), null);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e2) {
            h.c(m679("珌湢ㆀﾚ繁গ㇎ﾋ﨏ট㇉ﾌ社\u09d2梑狚").intern(), e2);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m679("琢\u0984㇅ﾑ者ভ㇍ﾖ臭\u0991").intern();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.e.a
    public String h() {
        return m679("著ও㇒ﾞ既ৈ").intern() + this.f1453i + m679("﨏ঞ㇏ﾘ嗢ঋ㇐ﾚ凞").intern() + this.f1454j;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m679("暑ঝ㇃ﾞ暑ভ㇔ﾖ既গㇿﾒ臭").intern(), Long.valueOf(this.f1434a));
        contentValues.put(m679("者গ㇁ﾠ琢\u0984㇅ﾑ者ভ㇉ﾑ碑গ㇘").intern(), Long.valueOf(this.f1435b));
        contentValues.put(m679("臭গ㇓ﾌ渚ঝ㇎ﾠ渚খ").intern(), this.f1436c);
        contentValues.put(m679("署ঁ㇅ﾍ並ই㇎ﾖ艹ই㇅ﾠ渚খ").intern(), this.f1437d);
        contentValues.put(m679("著ও㇒ﾞ既ঁ").intern(), this.f1453i);
        contentValues.put(m679("暑ঝ㇇ﾠ者ঋ㇐ﾚ").intern(), this.f1454j);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        jSONObject.put(m679("暑ঝ㇃ﾞ暑ভ㇔ﾖ既গㇿﾒ臭").intern(), this.f1434a);
        jSONObject.put(m679("者গ㇁ﾠ琢\u0984㇅ﾑ者ভ㇉ﾑ碑গ㇘").intern(), this.f1435b);
        jSONObject.put(m679("臭গ㇓ﾌ渚ঝ㇎ﾠ渚খ").intern(), this.f1436c);
        jSONObject.put(m679("署ঁ㇅ﾍ並ই㇎ﾖ艹ই㇅ﾠ渚খ").intern(), this.f1437d);
        jSONObject.put(m679("著ও㇒ﾞ既ঁ").intern(), this.f1453i);
        jSONObject.put(m679("暑ঝ㇇ﾠ者ঋ㇐ﾚ").intern(), this.f1454j);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        this.f1434a = jSONObject.optLong(m679("暑ঝ㇃ﾞ暑ভ㇔ﾖ既গㇿﾒ臭").intern(), 0L);
        this.f1435b = jSONObject.optLong(m679("者গ㇁ﾠ琢\u0984㇅ﾑ者ভ㇉ﾑ碑গ㇘").intern(), 0L);
        this.f1436c = jSONObject.optString(m679("臭গ㇓ﾌ渚ঝ㇎ﾠ渚খ").intern(), null);
        this.f1437d = jSONObject.optString(m679("署ঁ㇅ﾍ並ই㇎ﾖ艹ই㇅ﾠ渚খ").intern(), null);
        this.f1453i = jSONObject.optString(m679("著ও㇒ﾞ既ঁ").intern(), null);
        this.f1454j = jSONObject.optString(m679("暑ঝ㇇ﾠ者ঋ㇐ﾚ").intern(), null);
        return this;
    }
}
