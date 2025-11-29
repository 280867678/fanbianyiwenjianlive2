package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.os.Environment;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.umeng.commonsdk.statistics.b.t */
/* loaded from: classes3.dex */
public class C16161t extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50278a = "utdid";

    /* renamed from: b */
    private static final String f50279b = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: c */
    private static final Pattern f50280c = Pattern.compile("UTDID\">([^<]+)");

    /* renamed from: d */
    private Context f50281d;

    public C16161t(Context context) {
        super("utdid");
        this.f50281d = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        try {
            return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.f50281d);
        } catch (Exception unused) {
            return m23802g();
        }
    }

    /* renamed from: g */
    private String m23802g() {
        File h = m23801h();
        if (h != null && h.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(h);
                String b = m23803b(C16114c.m23982a(fileInputStream));
                C16114c.m23975c(fileInputStream);
                return b;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    private String m23803b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f50280c.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: h */
    private File m23801h() {
        if (C16113b.m24025a(this.f50281d, f50279b) && Environment.getExternalStorageState().equals("mounted")) {
            try {
                return new File(Environment.getExternalStorageDirectory().getCanonicalPath(), ".UTSystemConfig/Global/Alvin2.xml");
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
