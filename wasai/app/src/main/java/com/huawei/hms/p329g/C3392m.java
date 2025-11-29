package com.huawei.hms.p329g;

import com.huawei.hms.p329g.C3355az;
import java.io.File;
import java.io.IOException;

/* renamed from: com.huawei.hms.g.m */
/* loaded from: classes.dex */
public class C3392m {

    /* renamed from: a */
    private String f15955a = AbstractC3328ab.m8724j().getFilesDir().getPath();

    /* renamed from: a */
    private String m8393a(String str) {
        String b = m8389b(str);
        File file = new File(b, "hianalytics_" + str);
        if (m8394a(file)) {
            return C3329ac.m8722a(file);
        }
        String b2 = C3355az.m8605a().m8600b(C3355az.EnumC3357a.RSA);
        C3329ac.m8721a(file, b2);
        return b2;
    }

    /* renamed from: a */
    private void m8392a(String str, String str2) {
        File file = new File(m8389b(str));
        String b = m8389b(str);
        File file2 = new File(b, "hianalytics_" + str);
        if (!file.exists() && file.mkdirs()) {
            C3385g.m8415b("ComponentManager", "file directory is mkdirs");
        }
        if (m8394a(file2)) {
            C3329ac.m8721a(file2, str2);
        } else {
            C3385g.m8413c("ComponentManager", "refreshComponent():file is not found,and file is create failed");
        }
    }

    /* renamed from: a */
    private boolean m8394a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            C3385g.m8413c("ComponentManager", "create new file error!");
            return false;
        }
    }

    /* renamed from: a */
    private char[] m8391a(String str, String str2, String str3, String str4) {
        byte[] b = C3355az.m8605a().m8599b(str);
        byte[] b2 = C3355az.m8605a().m8599b(str2);
        byte[] b3 = C3355az.m8605a().m8599b(str3);
        byte[] b4 = C3355az.m8605a().m8599b(str4);
        int length = b.length;
        if (length > b2.length) {
            length = b2.length;
        }
        if (length > b3.length) {
            length = b3.length;
        }
        if (length > b4.length) {
            length = b4.length;
        }
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = (char) (((b[i] ^ b2[i]) ^ b3[i]) ^ b4[i]);
        }
        return cArr;
    }

    /* renamed from: b */
    private String m8389b(String str) {
        return this.f15955a + "/hms/component/".replace("component", str);
    }

    /* renamed from: b */
    private boolean m8390b() {
        long b = C3397q.m8361b(AbstractC3328ab.m8724j(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != b) {
            return System.currentTimeMillis() - b > 31536000000L;
        }
        C3385g.m8415b("ComponentManager", "First init components");
        return true;
    }

    /* renamed from: c */
    private String m8388c() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }

    /* renamed from: a */
    public String m8395a() {
        String str;
        String str2;
        String str3;
        String str4;
        String c = m8388c();
        if (m8390b()) {
            C3385g.m8415b("ComponentManager", "refresh components");
            str4 = C3355az.m8605a().m8600b(C3355az.EnumC3357a.RSA);
            m8392a("aprpap", str4);
            str3 = C3355az.m8605a().m8600b(C3355az.EnumC3357a.RSA);
            m8392a("febdoc", str3);
            str2 = C3355az.m8605a().m8600b(C3355az.EnumC3357a.RSA);
            m8392a("marfil", str2);
            str = C3355az.m8605a().m8600b(C3355az.EnumC3357a.RSA);
            m8392a("maywnj", str);
            C3397q.m8365a(AbstractC3328ab.m8724j(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            str4 = m8393a("aprpap");
            str3 = m8393a("febdoc");
            str2 = m8393a("marfil");
            str = m8393a("maywnj");
        }
        return C3355az.m8605a().m8602a(m8391a(str4, str3, str2, c), C3355az.m8605a().m8599b(str));
    }
}
