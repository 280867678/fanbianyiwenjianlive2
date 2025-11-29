package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* loaded from: classes2.dex */
public class OldUMIDTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34839f;

    /* renamed from: g */
    public String f34840g = null;

    /* renamed from: h */
    public String f34841h = null;

    public OldUMIDTracker(Context context) {
        super("oldumid");
        this.f34839f = context;
    }

    /* renamed from: b */
    public final void m6532b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        return this.f34840g;
    }

    /* renamed from: g */
    public boolean m6531g() {
        return m6530h();
    }

    /* renamed from: h */
    public boolean m6530h() {
        this.f34841h = UMEnvelopeBuild.m7100a(this.f34839f, "umid", (String) null);
        if (TextUtils.isEmpty(this.f34841h)) {
            return false;
        }
        this.f34841h = DataHelper.m6691c(this.f34841h);
        String a = HelperUtils.m6644a(new File("/sdcard/Android/data/.um/sysid.dat"));
        String a2 = HelperUtils.m6644a(new File("/sdcard/Android/obj/.um/sysid.dat"));
        String a3 = HelperUtils.m6644a(new File("/data/local/tmp/.um/sysid.dat"));
        if (TextUtils.isEmpty(a)) {
            m6526l();
        } else if (!this.f34841h.equals(a)) {
            this.f34840g = a;
            return true;
        }
        if (TextUtils.isEmpty(a2)) {
            m6527k();
        } else if (!this.f34841h.equals(a2)) {
            this.f34840g = a2;
            return true;
        }
        if (TextUtils.isEmpty(a3)) {
            m6528j();
            return false;
        } else if (this.f34841h.equals(a3)) {
            return false;
        } else {
            this.f34840g = a3;
            return true;
        }
    }

    /* renamed from: i */
    public void m6529i() {
        try {
            m6526l();
            m6527k();
            m6528j();
        } catch (Exception unused) {
        }
    }

    /* renamed from: j */
    public final void m6528j() {
        try {
            m6532b("/data/local/tmp/.um");
            HelperUtils.m6643a(new File("/data/local/tmp/.um/sysid.dat"), this.f34841h);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    public final void m6527k() {
        try {
            m6532b("/sdcard/Android/obj/.um");
            HelperUtils.m6643a(new File("/sdcard/Android/obj/.um/sysid.dat"), this.f34841h);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: l */
    public final void m6526l() {
        try {
            m6532b("/sdcard/Android/data/.um");
            HelperUtils.m6643a(new File("/sdcard/Android/data/.um/sysid.dat"), this.f34841h);
        } catch (Throwable unused) {
        }
    }
}
