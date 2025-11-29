package com.duoduo.util.r0;

import android.text.TextUtils;
import com.duoduo.util.i;
import com.duoduo.util.p;
import com.duoduo.util.t;
import com.duoduo.util.v0.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Random;

/* compiled from: CacheMgrImpl.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    private static String f4971b = "CacheMgrImpl";

    /* renamed from: c  reason: collision with root package name */
    private static String f4972c = i.a(3);

    /* renamed from: d  reason: collision with root package name */
    private static String f4973d = m4073("⽛\ufd45ᅂﾆ⽽ﵣᅶﾲ⽛ﵘᅟﾠ⽌ﵴᅤﾒ⽩ﵣᅈﾌ").intern();

    /* renamed from: e  reason: collision with root package name */
    private static String f4974e = m4073("⼪ﵘᅚﾋ").intern();

    /* renamed from: f  reason: collision with root package name */
    private static String f4975f = m4073("⼪ﵘᅞﾓ⽥\ufd45").intern();

    /* renamed from: g  reason: collision with root package name */
    private static String[] f4976g = {f4974e};

    /* renamed from: h  reason: collision with root package name */
    private static String[] f4977h = {f4975f};

    /* renamed from: a  reason: collision with root package name */
    private Random f4978a = new Random(System.currentTimeMillis());

    private File h(String str, String str2) {
        String b2 = b(str2);
        File[] a2 = p.a(f4972c + str, b2, (String) null);
        if (a2 == null || a2.length <= 0) {
            return null;
        }
        return a2[0];
    }

    /* renamed from: ًًًًًٌٌٌَُُُِِّْٜٖٖٜٟٟٙٛٝٚٓٛٝٛٞٗٝٙٓٛٞٛٙٙ  reason: not valid java name and contains not printable characters */
    private static String m4073(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12036));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64828));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4411));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍُُِِّّّْْْٖٖٟٕٜٕٜٕٜٝٔٛٔٓٞٛٔٓ٘ٝ٘ٛٛ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m4074(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-655776026);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(String str, int i2, int i3, String str2, String str3) {
        a(str, i2, i3, str2, str3.getBytes());
    }

    public String b(String str, int i2, int i3, String str2, String str3) {
        p.q(f4972c + str);
        File h2 = h(str, str2);
        if (h2 != null && p.p(h2.getPath())) {
            e(h2.getPath());
        }
        String a2 = a(str, str2, i2, i3);
        p.b(str3, a2);
        return a2;
    }

    public String c(String str, String str2) {
        File h2 = h(str, str2);
        if (h2 == null || !p.p(h2.getPath())) {
            return null;
        }
        return h2.getPath();
    }

    public boolean d(String str, String str2) {
        File h2 = h(str, str2);
        if (h2 == null) {
            return false;
        }
        return p.p(h2.getPath());
    }

    public boolean e(String str, String str2) {
        File h2 = h(str, str2);
        if (h2 == null || !p.p(h2.getPath())) {
            return true;
        }
        return c(h2.getPath()).before(new t());
    }

    public String f(String str, String str2) {
        byte[] g2 = g(str, str2);
        if (g2 == null) {
            return null;
        }
        return new String(g2);
    }

    public byte[] g(String str, String str2) {
        File h2 = h(str, str2);
        if (h2 != null && p.p(h2.getPath())) {
            try {
                FileInputStream fileInputStream = new FileInputStream(h2.getPath());
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public void a(String str, int i2, int i3, String str2, byte[] bArr) {
        p.q(f4972c + str);
        File h2 = h(str, str2);
        if (h2 != null && p.p(h2.getPath())) {
            e(h2.getPath());
        }
        String a2 = a(str, str2, i2, i3);
        File file = new File(a2);
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
            e(a2);
        }
    }

    private int d(String str) {
        try {
            return Integer.parseInt(p.h(str.substring(0, (str.length() - f4973d.length()) - f4974e.length())));
        } catch (Exception e2) {
            a.a(f4971b, e2);
            return 0;
        }
    }

    private t c(String str) {
        String substring = str.substring((str.length() - f4973d.length()) - f4974e.length(), str.length() - f4974e.length());
        t tVar = new t();
        tVar.a(substring, f4973d);
        return tVar;
    }

    private void e(String str) {
        p.d(str);
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : p.a(str, f4976g)) {
                e(file2.getPath());
            }
            return;
        }
        String str2 = this.f4978a.nextInt() + f4975f;
        while (true) {
            if (p.p((p.l(str) + File.separator) + str2)) {
                str2 = this.f4978a.nextInt() + str2;
            } else {
                file.renameTo(new File(str2));
                return;
            }
        }
    }

    public t b(String str, String str2) {
        File h2 = h(str, str2);
        if (h2 == null || !p.p(h2.getPath())) {
            return null;
        }
        return c(h2.getPath());
    }

    public void b() {
        File[] a2;
        Iterator<File> it = p.f(f4972c).iterator();
        while (it.hasNext()) {
            for (File file : p.a(it.next().getPath(), f4976g)) {
                String path = file.getPath();
                t c2 = c(path);
                int d2 = d(path);
                if (d2 < 2592000) {
                    d2 = t.T_MONTH;
                }
                c2.b(d2);
                if (c2.before(new t())) {
                    e(file.getPath());
                }
            }
        }
    }

    public void a(String str, String str2) {
        File h2 = h(str, str2);
        if (h2 != null && p.p(h2.getPath())) {
            e(h2.getPath());
        }
    }

    public void a(String str) {
        String str2 = f4972c;
        if (str != null && !TextUtils.isEmpty(str)) {
            str2 = str2 + str;
        }
        e(str2);
    }

    private String b(String str) {
        return m4073("⽚").intern() + str.hashCode() + m4073("⼪ﵠᅟﾄ⼵ﴐᄊￏ⽹ﵣᅧﾛ⽿ﴈᅆﾠ⽘ﵘᅀￍ⽹ﵣᅧﾛ⽿ﴎᅆﾠ⽘ﵘᅀￍ⽹ﵣᅧﾛ⽿ﴎᅆﾠ⽘ﵘᅀￍ⽹ﵠ").intern() + f4974e;
    }

    public void a() {
        Iterator<File> it = p.f(f4972c).iterator();
        while (it.hasNext()) {
            for (File file : p.a(it.next().getPath(), f4977h)) {
                file.delete();
            }
        }
    }

    private String a(String str, String str2, int i2, int i3) {
        StringBuilder sb = new StringBuilder(f4972c);
        sb.append(str);
        sb.append(File.separator);
        sb.append(str2.hashCode());
        sb.append(m4073("⼪").intern());
        sb.append(i2 * i3);
        t tVar = new t();
        tVar.b(i2, i3);
        sb.append(tVar.c(f4973d));
        sb.append(f4974e);
        return sb.toString();
    }
}
