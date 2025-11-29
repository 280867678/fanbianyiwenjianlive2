package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.statistics.p407a.C16112a;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import java.io.File;

/* renamed from: com.umeng.commonsdk.statistics.b.k */
/* loaded from: classes3.dex */
public class C16152k extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50258a = "oldumid";

    /* renamed from: b */
    private Context f50259b;

    /* renamed from: c */
    private String f50260c = null;

    /* renamed from: d */
    private String f50261d = null;

    public C16152k(Context context) {
        super(f50258a);
        this.f50259b = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        return this.f50260c;
    }

    /* renamed from: g */
    public boolean m23809g() {
        return m23808h();
    }

    /* renamed from: h */
    public boolean m23808h() {
        this.f50261d = C15970a.m24685a(this.f50259b, "umid", (String) null);
        if (TextUtils.isEmpty(this.f50261d)) {
            return false;
        }
        this.f50261d = C16112a.m24038c(this.f50261d);
        String b = C16114c.m23978b(new File("/sdcard/Android/data/.um/sysid.dat"));
        String b2 = C16114c.m23978b(new File("/sdcard/Android/obj/.um/sysid.dat"));
        String b3 = C16114c.m23978b(new File("/data/local/tmp/.um/sysid.dat"));
        if (TextUtils.isEmpty(b)) {
            m23804l();
        } else if (!this.f50261d.equals(b)) {
            this.f50260c = b;
            return true;
        }
        if (TextUtils.isEmpty(b2)) {
            m23805k();
        } else if (!this.f50261d.equals(b2)) {
            this.f50260c = b2;
            return true;
        }
        if (TextUtils.isEmpty(b3)) {
            m23806j();
            return false;
        } else if (this.f50261d.equals(b3)) {
            return false;
        } else {
            this.f50260c = b3;
            return true;
        }
    }

    /* renamed from: i */
    public void m23807i() {
        try {
            m23804l();
            m23805k();
            m23806j();
        } catch (Exception unused) {
        }
    }

    /* renamed from: j */
    private void m23806j() {
        try {
            m23810b("/data/local/tmp/.um");
            C16114c.m23984a(new File("/data/local/tmp/.um/sysid.dat"), this.f50261d);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    private void m23805k() {
        try {
            m23810b("/sdcard/Android/obj/.um");
            C16114c.m23984a(new File("/sdcard/Android/obj/.um/sysid.dat"), this.f50261d);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: l */
    private void m23804l() {
        try {
            m23810b("/sdcard/Android/data/.um");
            C16114c.m23984a(new File("/sdcard/Android/data/.um/sysid.dat"), this.f50261d);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private void m23810b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }
}
