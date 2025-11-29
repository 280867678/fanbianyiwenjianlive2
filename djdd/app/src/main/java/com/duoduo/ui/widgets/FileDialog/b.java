package com.duoduo.ui.widgets.FileDialog;

import com.duoduo.util.o;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.net.URI;

/* compiled from: FileItem.java */
/* loaded from: classes.dex */
public class b extends File {

    /* renamed from: e  reason: collision with root package name */
    private static final long f4465e = 2675728441786325207L;

    /* renamed from: a  reason: collision with root package name */
    private int f4466a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4467b;

    /* renamed from: c  reason: collision with root package name */
    private int f4468c;

    /* renamed from: d  reason: collision with root package name */
    private String f4469d;

    public b(File file) {
        this(file.getAbsolutePath());
    }

    private void e() {
        a(o.g(this));
    }

    /* renamed from: ًٍََُُِِّّْْْْْٕٖٜٜٜٜٞٔٝ٘ٗٞٔٝٛٛٛٝٔٓٞٙٔٔٞ  reason: not valid java name and contains not printable characters */
    private static String m3567(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31631));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36617));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33506));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍََُُّّّْْٖٜٜٟٟٔٚٚٚٚٙٓٔ٘ٞٗ٘ٞٓٝٓٞٗٔ  reason: not valid java name and contains not printable characters */
    private static int m3568(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 668388852;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(boolean z) {
        this.f4467b = z;
    }

    public int b() {
        return this.f4466a;
    }

    public String c() {
        return this.f4469d;
    }

    public boolean d() {
        return this.f4467b;
    }

    public b(String str) {
        super(str);
        this.f4466a = m3568(-1946356031);
        this.f4467b = false;
        this.f4468c = 0;
        this.f4469d = "";
        e();
    }

    public int a() {
        return this.f4468c;
    }

    public void b(int i2) {
        this.f4466a = i2;
    }

    public void a(int i2) {
        this.f4468c = i2;
        int i3 = m3568(-1946356340);
        switch (i2) {
            case 0:
                b(i3);
                return;
            case 1:
                b(m3568(-1946356328));
                return;
            case 2:
                b(m3568(-1946356347));
                return;
            case 3:
                b(m3568(-1946356345));
                return;
            case 4:
                b(m3568(-1946356325));
                return;
            case 5:
                b(m3568(-1946356335));
                return;
            case 6:
                b(m3568(-1946356350));
                return;
            case 7:
                b(m3568(-1946356338));
                return;
            case 8:
                b(m3568(-1946356326));
                return;
            case 9:
                b(m3568(-1946356339));
                return;
            case 10:
                b(m3568(-1946356322));
                return;
            case 11:
                b(m3568(-1946356351));
                return;
            case 12:
                b(m3568(-1946356346));
                return;
            case 13:
                b(m3568(-1946356323));
                return;
            case 14:
                b(m3568(-1946356349));
                return;
            case 15:
                b(m3568(-1946356324));
                return;
            default:
                b(i3);
                return;
        }
    }

    public b(URI uri) {
        super(uri);
        this.f4466a = m3568(-1946356031);
        this.f4467b = false;
        this.f4468c = 0;
        this.f4469d = "";
        e();
    }

    public b(File file, String str) {
        super(file, str);
        this.f4466a = m3568(-1946356031);
        this.f4467b = false;
        this.f4468c = 0;
        this.f4469d = "";
        e();
    }

    public b(String str, String str2) {
        super(str, str2);
        this.f4466a = m3568(-1946356031);
        this.f4467b = false;
        this.f4468c = 0;
        this.f4469d = "";
        e();
    }

    public void a(String str) {
        this.f4469d = str;
    }
}
