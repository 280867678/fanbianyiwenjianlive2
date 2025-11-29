package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* loaded from: classes.dex */
public class OldUMIDTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4663a = "oldumid";

    /* renamed from: b */
    private Context f4664b;

    /* renamed from: c */
    private String f4665c = null;

    /* renamed from: d */
    private String f4666d = null;

    public OldUMIDTracker(Context context) {
        super(f4663a);
        this.f4664b = context;
    }

    /* renamed from: b */
    private void m10230b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    /* renamed from: j */
    private void m10226j() {
        try {
            m10230b("/data/local/tmp/.um");
            HelperUtils.writeFile(new File("/data/local/tmp/.um/sysid.dat"), this.f4666d);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    private void m10225k() {
        try {
            m10230b("/sdcard/Android/obj/.um");
            HelperUtils.writeFile(new File("/sdcard/Android/obj/.um/sysid.dat"), this.f4666d);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: l */
    private void m10224l() {
        try {
            m10230b("/sdcard/Android/data/.um");
            HelperUtils.writeFile(new File("/sdcard/Android/data/.um/sysid.dat"), this.f4666d);
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        return this.f4665c;
    }

    /* renamed from: g */
    public boolean m10229g() {
        return m10228h();
    }

    /* renamed from: h */
    public boolean m10228h() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f4664b, UMCommonContent.f4368f, null);
        this.f4666d = imprintProperty;
        if (TextUtils.isEmpty(imprintProperty)) {
            return false;
        }
        this.f4666d = DataHelper.encryptBySHA1(this.f4666d);
        String readFile = HelperUtils.readFile(new File("/sdcard/Android/data/.um/sysid.dat"));
        String readFile2 = HelperUtils.readFile(new File("/sdcard/Android/obj/.um/sysid.dat"));
        String readFile3 = HelperUtils.readFile(new File("/data/local/tmp/.um/sysid.dat"));
        if (TextUtils.isEmpty(readFile)) {
            m10224l();
        } else if (!this.f4666d.equals(readFile)) {
            this.f4665c = readFile;
            return true;
        }
        if (TextUtils.isEmpty(readFile2)) {
            m10225k();
        } else if (!this.f4666d.equals(readFile2)) {
            this.f4665c = readFile2;
            return true;
        }
        if (TextUtils.isEmpty(readFile3)) {
            m10226j();
            return false;
        } else if (this.f4666d.equals(readFile3)) {
            return false;
        } else {
            this.f4665c = readFile3;
            return true;
        }
    }

    /* renamed from: i */
    public void m10227i() {
        try {
            m10224l();
            m10225k();
            m10226j();
        } catch (Exception unused) {
        }
    }
}
