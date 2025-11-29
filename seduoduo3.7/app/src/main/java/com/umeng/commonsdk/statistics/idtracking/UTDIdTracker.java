package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.os.Environment;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.r */
/* loaded from: classes2.dex */
public class UTDIdTracker extends AbstractIdTracker {

    /* renamed from: f */
    public static final Pattern f34849f = Pattern.compile("UTDID\">([^<]+)");

    /* renamed from: g */
    public Context f34850g;

    public UTDIdTracker(Context context) {
        super("utdid");
        this.f34850g = context;
    }

    /* renamed from: b */
    public final String m6525b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f34849f.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        try {
            if (FieldManager.m7128b("header_tracking_utdid")) {
                return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.f34850g);
            }
            return null;
        } catch (Exception unused) {
            if (FieldManager.m7128b("header_tracking_utdid")) {
                return m6524g();
            }
            return null;
        }
    }

    /* renamed from: g */
    public final String m6524g() {
        File h = m6523h();
        if (h != null && h.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(h);
                String b = m6525b(HelperUtils.m6637b(fileInputStream));
                HelperUtils.m6635c(fileInputStream);
                return b;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: h */
    public final File m6523h() {
        if (DeviceConfig.m6683a(this.f34850g, "android.permission.WRITE_EXTERNAL_STORAGE") && Environment.getExternalStorageState().equals("mounted")) {
            try {
                return new File(Environment.getExternalStorageDirectory().getCanonicalPath(), ".UTSystemConfig/Global/Alvin2.xml");
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
