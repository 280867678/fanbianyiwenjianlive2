package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.os.Environment;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMConstant;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.r */
/* loaded from: classes.dex */
public class UTDIdTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4683a = "utdid";

    /* renamed from: b */
    private static final String f4684b = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: c */
    private static final Pattern f4685c = Pattern.compile("UTDID\">([^<]+)");

    /* renamed from: d */
    private Context f4686d;

    public UTDIdTracker(Context context) {
        super(f4683a);
        this.f4686d = context;
    }

    /* renamed from: b */
    private String m10223b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f4685c.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: g */
    private String m10222g() {
        File h = m10221h();
        if (h != null && h.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(h);
                String b = m10223b(HelperUtils.readStreamToString(fileInputStream));
                HelperUtils.safeClose(fileInputStream);
                return b;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: h */
    private File m10221h() {
        if (DeviceConfig.checkPermission(this.f4686d, f4684b) && Environment.getExternalStorageState().equals("mounted")) {
            try {
                return new File(Environment.getExternalStorageDirectory().getCanonicalPath(), ".UTSystemConfig/Global/Alvin2.xml");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        try {
            if (FieldManager.allow(UMConstant.f4864u)) {
                return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.f4686d);
            }
            return null;
        } catch (Exception unused) {
            if (FieldManager.allow(UMConstant.f4864u)) {
                return m10222g();
            }
            return null;
        }
    }
}
