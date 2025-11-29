package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* compiled from: TotalSizeLruDiskUsage.java */
/* loaded from: classes.dex */
public class d extends b {

    /* renamed from: a  reason: collision with root package name */
    protected long f1696a = 83886080;

    /* renamed from: ًًًٌٍَََُِِِّّّْْْٖٕٕٕٕٟٕٕٚٞٝٔ٘ٔ٘ٔٗٞٔٞٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1083(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1850053916;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍٍٍٍٍََُِِِّّْْٖٖٕٟٕٝ٘ٛٞ٘ٛٞٚٚٝٞ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static String m1084(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51565));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9807));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1322));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    public File a(String str, File file) throws IOException {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(long j2, int i2) {
        return j2 < this.f1696a;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    protected boolean a(File file, long j2, int i2) {
        return j2 < this.f1696a / 2;
    }

    @Override // com.bytedance.sdk.openadsdk.b.b
    public void a(List<File> list) {
        long b2 = b(list);
        StringBuilder sb = new StringBuilder();
        sb.append(m1084("阾琂稹꒧곪梹玮鿄줞☦Րﾚ㙷").intern());
        sb.append((b2 / 1024) / 1024);
        String intern = m1084("줠☍").intern();
        sb.append(intern);
        String sb2 = sb.toString();
        String intern2 = m1084("줹☠՞ﾞ줁☜Ճﾅ줈☃\u0558ﾊ줩☦ՙﾔ줸☼Ջﾘ줈").intern();
        s.c(intern2, sb2);
        int size = list.size();
        boolean a2 = a(b2, size);
        if (a2) {
            s.c(intern2, m1084("蝠䢮袙귟弉䄮䯜ó蝠䐨赦귟弉䊂䩶ￗ줙☽՟ﾚ쥄").intern() + a2);
        } else {
            s.c(intern2, m1084("ꞌ\uabfc圊榛긌梹都ꃿ邦䐨赦귟弉䊂䩶ￗ줋☮Նﾌ줈♦").intern() + a2);
        }
        for (File file : list) {
            if (!a2) {
                s.c(intern2, m1084("ꞌ\uabfc圊榛긌梹娪\ua634魍뀫悭넉쥃♡Ԅ\uffd1쥃♡Ԅ\uffd1쥃♡Ԅ\uffd1쥃♡Ԅ\uffd1쥃♡Ԅ\uffd1쥃♡").intern());
                long length = file.length();
                if (file.delete()) {
                    size--;
                    b2 -= length;
                    s.c(intern2, m1084("魍뀫Ԋ뇿蝇♯թﾞ줎☧Տ\uffdf줋☦Նﾚ쥍礜坧鿄遊穀՞ﾐ줙☮Նﾬ줄☵Տå").intern() + ((b2 / 1024) / 1024) + intern);
                } else {
                    s.e(intern2, m1084("줨☽\u0558ﾐ줟♯Վﾚ줁☪՞ﾖ줃☨Ԋﾙ줄☣Տ\uffdf").intern() + file + m1084("쥍☩Յﾍ쥍☻\u0558ﾖ준☢Ճﾑ줊♯Չﾞ줎☧Տ").intern());
                }
                boolean a3 = a(file, b2, size);
                if (a3) {
                    s.c(intern2, m1084("阾琂攑ꛘ镢☻Յﾋ줌☣չﾖ줗☪侮").intern() + ((b2 / 1024) / 1024) + m1084("줠☍都飿遊癳干꽗蝧뀟Շﾞ줕☜Ճﾅ줈♲").intern() + ((this.f1696a / 1024) / 1024) + m1084("줠☍都ꂬ鬠䏈䯜襻\ua956罨夥ﾋ줂☻Ջﾓ줾☦Րﾚ钟穀䮤蒶蟣☢Ջﾇ줾☦Րﾚ蝭甅都꾣ꈏ瑯鍎鬲蘱\ud955Շﾖ줃☜՞ﾐ줝☋Տﾓ줈☻Տﾼ줂☡Վﾖ줙☦Յﾑ쥐").intern() + a3);
                    return;
                }
            }
        }
    }
}
