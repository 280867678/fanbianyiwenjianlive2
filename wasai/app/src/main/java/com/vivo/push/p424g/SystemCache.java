package com.vivo.push.p424g;

import android.content.Context;
import java.util.HashMap;

/* renamed from: com.vivo.push.g.ac */
/* loaded from: classes2.dex */
public final class SystemCache implements AbstractC4597i {

    /* renamed from: a */
    private static final HashMap<String, Integer> f19198a = new HashMap<>();

    /* renamed from: b */
    private static final HashMap<String, Long> f19199b = new HashMap<>();

    /* renamed from: c */
    private static final HashMap<String, String> f19200c = new HashMap<>();

    /* renamed from: d */
    private static SystemCache f19201d;

    /* renamed from: e */
    private Context f19202e;

    /* renamed from: f */
    private AbstractC4597i f19203f;

    /* renamed from: g */
    private boolean f19204g;

    private SystemCache(Context context) {
        this.f19204g = false;
        this.f19202e = context;
        this.f19204g = mo5101a(context);
        C4598s.m5122d("SystemCache", "init status is " + this.f19204g + ";  curCache is " + this.f19203f);
    }

    /* renamed from: b */
    public static synchronized SystemCache m5218b(Context context) {
        SystemCache acVar;
        synchronized (SystemCache.class) {
            if (f19201d == null) {
                f19201d = new SystemCache(context.getApplicationContext());
            }
            acVar = f19201d;
        }
        return acVar;
    }

    /* renamed from: a */
    public final void m5219a() {
        SpCache abVar = new SpCache();
        if (abVar.mo5101a(this.f19202e)) {
            abVar.m5220a();
            C4598s.m5122d("SystemCache", "sp cache is cleared");
        }
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final boolean mo5101a(Context context) {
        this.f19203f = new SettingsCache();
        boolean a = this.f19203f.mo5101a(context);
        if (!a) {
            this.f19203f = new SdcardCache();
            a = this.f19203f.mo5101a(context);
        }
        if (!a) {
            this.f19203f = new SpCache();
            a = this.f19203f.mo5101a(context);
        }
        if (!a) {
            this.f19203f = null;
        }
        return a;
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: a */
    public final String mo5100a(String str, String str2) {
        AbstractC4597i iVar;
        String str3 = f19200c.get(str);
        return (str3 != null || (iVar = this.f19203f) == null) ? str3 : iVar.mo5100a(str, str2);
    }

    @Override // com.vivo.push.p424g.AbstractC4597i
    /* renamed from: b */
    public final void mo5099b(String str, String str2) {
        AbstractC4597i iVar;
        f19200c.put(str, str2);
        if (this.f19204g && (iVar = this.f19203f) != null) {
            iVar.mo5099b(str, str2);
        }
    }
}
