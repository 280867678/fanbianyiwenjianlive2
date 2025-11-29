package com.heytap.mcssdk.n;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: d  reason: collision with root package name */
    private String f5326d;

    /* renamed from: e  reason: collision with root package name */
    private String f5327e;

    /* renamed from: f  reason: collision with root package name */
    private long f5328f;

    /* renamed from: g  reason: collision with root package name */
    private long f5329g;

    /* renamed from: h  reason: collision with root package name */
    private int f5330h;

    /* renamed from: j  reason: collision with root package name */
    private String f5332j;

    /* renamed from: i  reason: collision with root package name */
    private String f5331i = m4373("賎賰￭ￏ賎賥￥ￍ賄賸\uffe7").intern();

    /* renamed from: k  reason: collision with root package name */
    private int f5333k = 0;
    private int l = 0;

    /* renamed from: ٌٌٍٍُُُُِِْٕٟٖٟٟٖٕٕٕٟٓٓٙٓٓٓٞٞٞٓٞٚٔٓٞٔٔٛٝ  reason: not valid java name and contains not printable characters */
    private static String m4373(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36094));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36040));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65495));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌَُُُُِِّّّٖٜٟٖٖٟٕٟٟٗٞٚٗ٘ٓٓٚٙٙٞٚٚٚٚٚٞٛ  reason: not valid java name and contains not printable characters */
    private static int m4374(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1625010418);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(long j2) {
        this.f5329g = j2;
    }

    public void b(long j2) {
        this.f5328f = j2;
    }

    public void c(int i2) {
        this.f5330h = i2;
    }

    public void c(String str) {
        this.f5327e = str;
    }

    @Override // com.heytap.mcssdk.n.d
    public int d() {
        return d.MESSAGE_APP;
    }

    public void d(int i2) {
        this.l = i2;
    }

    public void d(String str) {
        this.f5332j = str;
    }

    public int e() {
        return this.f5330h;
    }

    public void e(int i2) {
        this.f5333k = i2;
    }

    public void e(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f5331i = str;
        }
    }

    public String f() {
        return this.f5327e;
    }

    public void f(String str) {
        this.f5326d = str;
    }

    public int g() {
        return this.l;
    }

    public long h() {
        return this.f5329g;
    }

    public int i() {
        return this.f5333k;
    }

    public String j() {
        return this.f5332j;
    }

    public long k() {
        return this.f5328f;
    }

    public String l() {
        return this.f5331i;
    }

    public String m() {
        return this.f5326d;
    }

    public String toString() {
        return m4373("貿貸ﾧﾲ貛費ﾤﾞ貙貭ﾬﾒ貪財ﾣﾓ貛賵\ufff0").intern() + this.f5326d + '\'' + m4373("賒賨ﾺﾼ貑貦ﾣﾚ貐貼￪\uffd8").intern() + this.f5327e + '\'' + m4373("賒賨ﾺﾬ貊販ﾥﾋ貺販ﾣﾚ賃").intern() + this.f5328f + m4373("賒賨ﾺﾺ貐責ﾓﾞ貊貭￪").intern() + this.f5329g + m4373("賒賨ﾺﾽ貟貤ﾶﾑ貝貭ﾃﾖ貓貭￪").intern() + this.f5330h + m4373("賒賨ﾺﾫ貗貥ﾲﾭ貟貦ﾰﾚ貍賵\ufff0").intern() + this.f5331i + '\'' + m4373("賒賨ﾺﾭ貋貤ﾲￂ賙").intern() + this.f5332j + '\'' + m4373("賒賨ﾺﾹ貑貺ﾴﾚ貚貌ﾲﾓ貗貾ﾲﾍ貇賵").intern() + this.f5333k + m4373("賒賨ﾺﾻ貗費ﾣﾖ貐貫ﾣﾽ貇貫ﾸﾑ貊貭ﾹﾋ賃").intern() + this.l + '}';
    }
}
