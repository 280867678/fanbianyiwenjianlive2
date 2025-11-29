package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: i  reason: collision with root package name */
    private String f1450i;

    /* renamed from: j  reason: collision with root package name */
    private String f1451j;

    /* renamed from: k  reason: collision with root package name */
    private String f1452k;
    private String l;
    private long m;
    private long n;

    public c(String str, String str2, String str3, long j2, long j3, String str4) {
        this.f1450i = str;
        this.f1451j = str2;
        this.f1452k = str3;
        this.m = j2;
        this.n = j3;
        this.l = str4;
    }

    /* renamed from: ٌٌٌٍٍََُِِِْْٖٟٕٕٜٟٕٟٟٟٟٔٙٓٗٞٔٔٞٓٔٓٚٔٝٛٝ  reason: not valid java name and contains not printable characters */
    private static String m677(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22258));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57288));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33247));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍٍََُُُُِّّْْٕٕٖٟٟٖٖٕٞٗٞٚٗٝٚٞٗٚ  reason: not valid java name and contains not printable characters */
    private static int m678(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1328039569;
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
        this.f1450i = cursor.getString(4);
        this.f1451j = cursor.getString(5);
        this.m = cursor.getInt(6);
        this.n = cursor.getInt(7);
        this.l = cursor.getString(8);
        this.f1452k = cursor.getString(9);
        this.f1438e = cursor.getString(10);
        this.f1439f = cursor.getString(11);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m677("嚛\udfa6膫ﾚ嚕\udfad膭").intern();
        String intern2 = m677("嚄\udfa9膭ﾜ嚚\udfa9膭").intern();
        return new String[]{m677("嚞\udfa7膼ﾞ嚞\udf97膫ﾖ嚟\udfad膀ﾒ嚁").intern(), intern, m677("嚆\udfad膾ﾠ嚗\udfbe膺ﾑ嚆\udf97膶ﾑ嚖\udfad膧").intern(), intern, m677("嚁\udfad膬ﾌ嚛\udfa7膱ﾠ嚛\udfac").intern(), intern2, m677("嚇\udfbb膺ﾍ嚭\udfbd膱ﾖ嚃\udfbd膺ﾠ嚛\udfac").intern(), intern2, m677("嚑\udfa9膫ﾚ嚕\udfa7膭ﾆ").intern(), intern2, m677("嚆\udfa9膸").intern(), intern2, m677("嚄\udfa9膳ﾊ嚗").intern(), intern, m677("嚗\udfb0膫ﾠ嚄\udfa9膳ﾊ嚗").intern(), intern, m677("嚂\udfa9膭ﾞ嚟\udfbb").intern(), intern2, m677("嚞\udfa9膽ﾚ嚞").intern(), intern2, m677("嚓\udfaa膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), intern2, m677("嚓\udfaa膀ﾌ嚖\udfa3膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), intern2};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = !TextUtils.isEmpty(this.l) ? new JSONObject(this.l) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put(m677("嚞\udfa7膼ﾞ嚞\udf97膫ﾖ嚟\udfad膀ﾒ嚁").intern(), this.f1434a);
        jSONObject.put(m677("嚆\udfad膾ﾠ嚗\udfbe膺ﾑ嚆\udf97膶ﾑ嚖\udfad膧").intern(), this.f1435b);
        jSONObject.put(m677("嚁\udfad膬ﾌ嚛\udfa7膱ﾠ嚛\udfac").intern(), this.f1436c);
        if (!TextUtils.isEmpty(this.f1437d)) {
            jSONObject.put(m677("嚇\udfbb膺ﾍ嚭\udfbd膱ﾖ嚃\udfbd膺ﾠ嚛\udfac").intern(), this.f1437d);
        }
        jSONObject.put(m677("嚑\udfa9膫ﾚ嚕\udfa7膭ﾆ").intern(), this.f1450i);
        jSONObject.put(m677("嚆\udfa9膸").intern(), this.f1451j);
        jSONObject.put(m677("嚄\udfa9膳ﾊ嚗").intern(), this.m);
        jSONObject.put(m677("嚗\udfb0膫ﾠ嚄\udfa9膳ﾊ嚗").intern(), this.n);
        jSONObject.put(m677("嚞\udfa9膽ﾚ嚞").intern(), this.f1452k);
        jSONObject.put(m677("嚖\udfa9膫ﾚ嚆\udfa1膲ﾚ").intern(), this.f1440g);
        if (!TextUtils.isEmpty(this.f1438e)) {
            jSONObject.put(m677("嚓\udfaa膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), this.f1438e);
        }
        if (!TextUtils.isEmpty(this.f1439f)) {
            jSONObject.put(m677("嚓\udfaa膀ﾌ嚖\udfa3膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), this.f1439f);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m677("嚗\udfbe膺ﾑ嚆").intern();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.e.a
    public String h() {
        return "" + this.f1451j + m677("回\udfe8").intern() + this.f1452k;
    }

    public String i() {
        return this.f1451j;
    }

    public String j() {
        return this.f1452k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c() {
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m677("嚞\udfa7膼ﾞ嚞\udf97膫ﾖ嚟\udfad膀ﾒ嚁").intern(), Long.valueOf(this.f1434a));
        contentValues.put(m677("嚆\udfad膾ﾠ嚗\udfbe膺ﾑ嚆\udf97膶ﾑ嚖\udfad膧").intern(), Long.valueOf(this.f1435b));
        contentValues.put(m677("嚁\udfad膬ﾌ嚛\udfa7膱ﾠ嚛\udfac").intern(), this.f1436c);
        contentValues.put(m677("嚇\udfbb膺ﾍ嚭\udfbd膱ﾖ嚃\udfbd膺ﾠ嚛\udfac").intern(), this.f1437d);
        contentValues.put(m677("嚑\udfa9膫ﾚ嚕\udfa7膭ﾆ").intern(), this.f1450i);
        contentValues.put(m677("嚆\udfa9膸").intern(), this.f1451j);
        contentValues.put(m677("嚄\udfa9膳ﾊ嚗").intern(), Long.valueOf(this.m));
        contentValues.put(m677("嚗\udfb0膫ﾠ嚄\udfa9膳ﾊ嚗").intern(), Long.valueOf(this.n));
        contentValues.put(m677("嚂\udfa9膭ﾞ嚟\udfbb").intern(), this.l);
        contentValues.put(m677("嚞\udfa9膽ﾚ嚞").intern(), this.f1452k);
        contentValues.put(m677("嚓\udfaa膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), this.f1438e);
        contentValues.put(m677("嚓\udfaa膀ﾌ嚖\udfa3膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), this.f1439f);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        this.f1434a = jSONObject.optLong(m677("嚞\udfa7膼ﾞ嚞\udf97膫ﾖ嚟\udfad膀ﾒ嚁").intern(), 0L);
        this.f1435b = jSONObject.optLong(m677("嚆\udfad膾ﾠ嚗\udfbe膺ﾑ嚆\udf97膶ﾑ嚖\udfad膧").intern(), 0L);
        this.f1436c = jSONObject.optString(m677("嚁\udfad膬ﾌ嚛\udfa7膱ﾠ嚛\udfac").intern(), null);
        this.f1437d = jSONObject.optString(m677("嚇\udfbb膺ﾍ嚭\udfbd膱ﾖ嚃\udfbd膺ﾠ嚛\udfac").intern(), null);
        this.f1450i = jSONObject.optString(m677("嚑\udfa9膫ﾚ嚕\udfa7膭ﾆ").intern(), null);
        this.f1451j = jSONObject.optString(m677("嚆\udfa9膸").intern(), null);
        this.m = jSONObject.optLong(m677("嚄\udfa9膳ﾊ嚗").intern(), 0L);
        this.n = jSONObject.optLong(m677("嚗\udfb0膫ﾠ嚄\udfa9膳ﾊ嚗").intern(), 0L);
        this.l = jSONObject.optString(m677("嚂\udfa9膭ﾞ嚟\udfbb").intern(), null);
        this.f1452k = jSONObject.optString(m677("嚞\udfa9膽ﾚ嚞").intern(), null);
        this.f1438e = jSONObject.optString(m677("嚓\udfaa膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), null);
        this.f1439f = jSONObject.optString(m677("嚓\udfaa膀ﾌ嚖\udfa3膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), null);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        jSONObject.put(m677("嚞\udfa7膼ﾞ嚞\udf97膫ﾖ嚟\udfad膀ﾒ嚁").intern(), this.f1434a);
        jSONObject.put(m677("嚆\udfad膾ﾠ嚗\udfbe膺ﾑ嚆\udf97膶ﾑ嚖\udfad膧").intern(), this.f1435b);
        jSONObject.put(m677("嚁\udfad膬ﾌ嚛\udfa7膱ﾠ嚛\udfac").intern(), this.f1436c);
        jSONObject.put(m677("嚇\udfbb膺ﾍ嚭\udfbd膱ﾖ嚃\udfbd膺ﾠ嚛\udfac").intern(), this.f1437d);
        jSONObject.put(m677("嚑\udfa9膫ﾚ嚕\udfa7膭ﾆ").intern(), this.f1450i);
        jSONObject.put(m677("嚆\udfa9膸").intern(), this.f1451j);
        jSONObject.put(m677("嚄\udfa9膳ﾊ嚗").intern(), this.m);
        jSONObject.put(m677("嚗\udfb0膫ﾠ嚄\udfa9膳ﾊ嚗").intern(), this.n);
        jSONObject.put(m677("嚂\udfa9膭ﾞ嚟\udfbb").intern(), this.l);
        jSONObject.put(m677("嚞\udfa9膽ﾚ嚞").intern(), this.f1452k);
        jSONObject.put(m677("嚓\udfaa膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), this.f1438e);
        jSONObject.put(m677("嚓\udfaa膀ﾌ嚖\udfa3膀ﾉ嚗\udfba膬ﾖ嚝\udfa6").intern(), this.f1439f);
    }
}
