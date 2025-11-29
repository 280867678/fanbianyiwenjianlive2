package com.github.mjdev.libaums.e.i;

import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: FatLfnDirectoryEntry.java */
/* loaded from: classes.dex */
class i {

    /* renamed from: a  reason: collision with root package name */
    private g f5265a;

    /* renamed from: b  reason: collision with root package name */
    private String f5266b;

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i a(g gVar, List<g> list) {
        StringBuilder sb = new StringBuilder(list.size() * 13);
        if (list.size() <= 0) {
            return new i(gVar, null);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).a(sb);
        }
        return new i(gVar, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i b(String str, k kVar) {
        i iVar = new i();
        iVar.f5266b = str;
        iVar.f5265a = g.t();
        iVar.f5265a.a(kVar);
        return iVar;
    }

    /* renamed from: ًٌٌٍٍََُُُُِِِِّّّْْْٟٖٟٜٟٓٓٛٗٔٙٞٚ٘ٓٚٗٞٗ  reason: not valid java name and contains not printable characters */
    private static String m4281(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59275));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18926));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48315));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍَُِِِّّّّْْٕٟٕٜٜٕٖٟٗٚٞٛٞٓٞٗٚ٘٘ٗٔٞ٘  reason: not valid java name and contains not printable characters */
    private static int m4282(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1669939739;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return this.f5265a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        String str;
        String str2 = this.f5266b;
        if (str2 != null) {
            return str2;
        }
        String b2 = this.f5265a.e().b();
        String intern = m4281("\ue7a5").intern();
        String[] split = b2.split(intern);
        if (split.length == 2) {
            String str3 = split[0];
            str = split[0];
            b2 = str3;
        } else {
            str = "";
        }
        if (this.f5265a.o()) {
            b2 = b2.toLowerCase();
        }
        if (this.f5265a.n()) {
            str = str.toLowerCase();
        }
        if (str.isEmpty()) {
            return b2;
        }
        return b2 + intern + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long e() {
        return this.f5265a.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.f5265a.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.f5265a.s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        this.f5265a.c(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        this.f5265a.d(System.currentTimeMillis());
    }

    public String toString() {
        return m4281("\ue7d0䦨볚ﾋ\ue7c7䦈볕ﾻ\ue7e2䦜볞ﾜ\ue7ff䦁볉ﾆ\ue7ce䦀볏ﾍ\ue7f2䧎볜ﾚ\ue7ff䦠볚ﾒ\ue7ee䧆벒ￂ").intern() + d() + m4281("\ue7d6").intern();
    }

    private i(g gVar, String str) {
        this.f5265a = gVar;
        this.f5266b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        String str = this.f5266b;
        if (str == null) {
            return 1;
        }
        int length = str.length();
        int i2 = 1 + (length / 13);
        return length % 13 != 0 ? i2 + 1 : i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ByteBuffer byteBuffer) {
        if (this.f5266b != null) {
            byte a2 = this.f5265a.e().a();
            int b2 = b() - 2;
            g.a(this.f5266b, b2 * 13, a2, b2 + 1, true).a(byteBuffer);
            while (true) {
                int i2 = b2 - 1;
                if (b2 <= 0) {
                    break;
                }
                g.a(this.f5266b, i2 * 13, a2, i2 + 1, false).a(byteBuffer);
                b2 = i2;
            }
        }
        this.f5265a.a(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(long j2) {
        this.f5265a.e(j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, k kVar) {
        this.f5266b = str;
        this.f5265a.a(kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        this.f5265a.b(j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g a() {
        return this.f5265a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(i iVar, i iVar2) {
        g a2 = iVar.a();
        g a3 = iVar.a();
        a3.a(a2.a());
        a3.c(a2.c());
        a3.d(a2.d());
    }
}
