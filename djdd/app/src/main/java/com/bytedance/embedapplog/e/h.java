package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h extends a {

    /* renamed from: i  reason: collision with root package name */
    public long f1464i;

    /* renamed from: j  reason: collision with root package name */
    public String f1465j;

    /* renamed from: k  reason: collision with root package name */
    public String f1466k;
    public int l;

    private JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m688("ࠊ굇ざﾚࠥ굍ごﾆ").intern(), this.f1466k);
        jSONObject.put(m688("ࠈ굃しﾚࠈ굹ぁﾞࠝ굃のﾔࠟ굟").intern(), this.f1465j);
        jSONObject.put(m688("ࠓ굕のﾝࠛ굅ず").intern(), this.l);
        return jSONObject;
    }

    /* renamed from: ًًًٌٌٌٍٍُُُُْْْْٕٖٖٖٜٜٟٖٜٗٞٞٞٓٝٞٚٔٗ٘ٝٞٛٔ  reason: not valid java name and contains not printable characters */
    private static int m687(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1314848498;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍِِِّّّْْْٕٕٕٜٜٜٕٖٜٝٝ٘ٗٓٛٗٙٞٗٛٙ٘٘ٙ٘  reason: not valid java name and contains not printable characters */
    private static String m688(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2170));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44326));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12337));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public a a(@NonNull Cursor cursor) {
        this.f1434a = cursor.getLong(0);
        this.f1435b = cursor.getLong(1);
        this.f1436c = cursor.getString(2);
        this.f1437d = cursor.getString(3);
        this.f1466k = cursor.getString(4);
        this.f1465j = cursor.getString(5);
        this.f1464i = cursor.getLong(6);
        this.l = cursor.getInt(7);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m688("ࠓ굈ぅﾚࠝ굃ぃ").intern();
        String intern2 = m688("ࠌ굇ぃﾜࠒ굇ぃ").intern();
        return new String[]{m688("ࠖ굉げﾞࠖ굹ぅﾖࠗ굃のﾒࠉ").intern(), intern, m688("ࠎ굃ぐﾠࠟ교ごﾑࠎ굹じﾑࠞ굃ぉ").intern(), intern, m688("ࠉ굃あﾌࠓ굉たﾠࠓ굂").intern(), intern2, m688("ࠏ굕ごﾍࠥ굓たﾖࠋ굓ごﾠࠓ굂").intern(), intern2, m688("ࠊ굇ざﾚࠥ굍ごﾆ").intern(), intern2, m688("ࠈ굃しﾚࠈ굹ぁﾞࠝ굃のﾔࠟ굟").intern(), intern2, m688("ࠞ굓ぃﾞࠎ굏ぞﾑ").intern(), intern, m688("ࠓ굕のﾝࠛ굅ず").intern(), intern};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        this.f1434a = jSONObject.optLong(m688("ࠖ굉げﾞࠖ굹ぅﾖࠗ굃のﾒࠉ").intern(), 0L);
        this.f1435b = jSONObject.optLong(m688("ࠎ굃ぐﾠࠟ교ごﾑࠎ굹じﾑࠞ굃ぉ").intern(), 0L);
        this.f1436c = jSONObject.optString(m688("ࠉ굃あﾌࠓ굉たﾠࠓ굂").intern(), null);
        this.f1466k = jSONObject.optString(m688("ࠊ굇ざﾚࠥ굍ごﾆ").intern(), null);
        this.f1465j = jSONObject.optString(m688("ࠈ굃しﾚࠈ굹ぁﾞࠝ굃のﾔࠟ굟").intern(), null);
        this.f1464i = jSONObject.optLong(m688("ࠞ굓ぃﾞࠎ굏ぞﾑ").intern(), 0L);
        this.l = jSONObject.optInt(m688("ࠓ굕のﾝࠛ굅ず").intern(), 0);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m688("ࠊ굇ざﾚ").intern();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.e.a
    public String h() {
        return super.h() + m688("࡚굈ぐﾒࠟ괜").intern() + this.f1466k + m688("࡚굂いﾍࠛ굒じﾐࠔ괜").intern() + this.f1464i;
    }

    public boolean i() {
        return this.f1464i == -1;
    }

    public boolean j() {
        return this.f1466k.contains(m688("ࡀ").intern());
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m688("ࠖ굉げﾞࠖ굹ぅﾖࠗ굃のﾒࠉ").intern(), this.f1434a);
        jSONObject.put(m688("ࠎ굃ぐﾠࠟ교ごﾑࠎ굹じﾑࠞ굃ぉ").intern(), this.f1435b);
        jSONObject.put(m688("ࠉ굃あﾌࠓ굉たﾠࠓ굂").intern(), this.f1436c);
        if (!TextUtils.isEmpty(this.f1437d)) {
            jSONObject.put(m688("ࠏ굕ごﾍࠥ굓たﾖࠋ굓ごﾠࠓ굂").intern(), this.f1437d);
        }
        jSONObject.put(m688("ࠟ교ごﾑࠎ").intern(), m688("࠘굇ぇￍ࠘굹ぁﾞࠝ굃").intern());
        jSONObject.put(m688("ࠓ굕のﾝࠛ교").intern(), 1);
        jSONObject.put(m688("ࠊ굇ぃﾞࠗ굕").intern(), k());
        jSONObject.put(m688("ࠞ굇ぅﾚࠎ굏ぜﾚ").intern(), this.f1440g);
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m688("ࠖ굉げﾞࠖ굹ぅﾖࠗ굃のﾒࠉ").intern(), Long.valueOf(this.f1434a));
        contentValues.put(m688("ࠎ굃ぐﾠࠟ교ごﾑࠎ굹じﾑࠞ굃ぉ").intern(), Long.valueOf(this.f1435b));
        contentValues.put(m688("ࠉ굃あﾌࠓ굉たﾠࠓ굂").intern(), this.f1436c);
        contentValues.put(m688("ࠏ굕ごﾍࠥ굓たﾖࠋ굓ごﾠࠓ굂").intern(), this.f1437d);
        contentValues.put(m688("ࠊ굇ざﾚࠥ굍ごﾆ").intern(), this.f1466k);
        contentValues.put(m688("ࠈ굃しﾚࠈ굹ぁﾞࠝ굃のﾔࠟ굟").intern(), this.f1465j);
        contentValues.put(m688("ࠞ굓ぃﾞࠎ굏ぞﾑ").intern(), Long.valueOf(this.f1464i));
        contentValues.put(m688("ࠓ굕のﾝࠛ굅ず").intern(), Integer.valueOf(this.l));
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        jSONObject.put(m688("ࠊ굇ざﾚࠥ굍ごﾆ").intern(), this.f1466k);
        jSONObject.put(m688("ࠈ굃しﾚࠈ굹ぁﾞࠝ굃のﾔࠟ굟").intern(), this.f1465j);
        jSONObject.put(m688("ࠞ굓ぃﾞࠎ굏ぞﾑ").intern(), this.f1464i);
        jSONObject.put(m688("ࠖ굉げﾞࠖ굹ぅﾖࠗ굃のﾒࠉ").intern(), this.f1434a);
        jSONObject.put(m688("ࠉ굃あﾌࠓ굉たﾠࠓ굂").intern(), this.f1436c);
        jSONObject.put(m688("ࠎ굃ぐﾠࠟ교ごﾑࠎ굹じﾑࠞ굃ぉ").intern(), this.f1435b);
        jSONObject.put(m688("ࠓ굕のﾝࠛ굅ず").intern(), this.l);
    }
}
