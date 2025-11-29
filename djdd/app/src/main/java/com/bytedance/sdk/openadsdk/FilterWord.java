package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FilterWord {

    /* renamed from: a  reason: collision with root package name */
    private String f1514a;

    /* renamed from: b  reason: collision with root package name */
    private String f1515b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1516c;

    /* renamed from: d  reason: collision with root package name */
    private List<FilterWord> f1517d;

    /* renamed from: ًًًًٌٌٍٍَُُُِّّْْْٕٜٜٕٟٖٗٞٗٚٓٛٓٗٓٓٔٔٓٛٚٓ  reason: not valid java name and contains not printable characters */
    private static String m725(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32692));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38106));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 53515));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٌٍٍٍَُُّّْْْْْٟٖٟٜٖٟٙٛٛٝٓٚٚٝ٘ٙٚٞٓٛٚٝ  reason: not valid java name and contains not printable characters */
    private static int m726(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-863199143);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord != null) {
            if (this.f1517d == null) {
                this.f1517d = new ArrayList();
            }
            this.f1517d.add(filterWord);
        }
    }

    public String getId() {
        return this.f1514a;
    }

    public boolean getIsSelected() {
        return this.f1516c;
    }

    public String getName() {
        return this.f1515b;
    }

    public List<FilterWord> getOptions() {
        return this.f1517d;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.f1517d;
        return list != null && !list.isEmpty();
    }

    public boolean isValid() {
        return !TextUtils.isEmpty(this.f1514a) && !TextUtils.isEmpty(this.f1515b);
    }

    public void setId(String str) {
        this.f1514a = str;
    }

    public void setIsSelected(boolean z) {
        this.f1516c = z;
    }

    public void setName(String str) {
        this.f1515b = str;
    }
}
