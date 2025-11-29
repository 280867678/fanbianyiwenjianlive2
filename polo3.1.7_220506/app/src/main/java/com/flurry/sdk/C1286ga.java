package com.flurry.sdk;

import android.support.annotation.Nullable;
import com.flurry.sdk.AbstractC1291gd;
import com.flurry.sdk.C1050be;
import com.flurry.sdk.C1222ex;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.flurry.sdk.ga */
/* loaded from: classes.dex */
public final class C1286ga extends C1232f implements AbstractC1291gd {

    /* renamed from: a */
    public static BufferedOutputStream f2931a;

    /* renamed from: d */
    public static int f2932d;

    /* renamed from: b */
    public C1290gc f2933b;

    /* renamed from: e */
    public ReentrantLock f2934e = new ReentrantLock(true);

    public C1286ga() {
        super("BufferedFrameAppender", C1222ex.m19477a(C1222ex.EnumC1224a.CORE));
        this.f2933b = null;
        this.f2933b = new C1290gc();
    }

    @Override // com.flurry.sdk.AbstractC1291gd
    /* renamed from: b */
    public final void mo19371b() {
        this.f2934e.lock();
        try {
            if (mo19370c()) {
                mo19375a();
            }
            C1399js jsVar = new C1399js(C1242ff.m19444c(), "currentFile");
            File file = new File(jsVar.f3156a, jsVar.f3157b);
            C1050be.EnumC1052b a = C1289gb.m19379a(file);
            boolean z = false;
            if (a != C1050be.EnumC1052b.SUCCEED) {
                C1050be a2 = C1050be.m19806a();
                HashMap hashMap = new HashMap();
                hashMap.put("fl.length", String.valueOf(a.f2391h));
                hashMap.put("fl.frame.count", String.valueOf(a.f2392i));
                hashMap.put("fl.last.frame.type", String.valueOf((a.f2393j == null || a.f2393j.isEmpty()) ? EnumC1395jo.UNKNOWN : a.f2393j.get(a.f2393j.size() - 1)));
                hashMap.put("fl.failure.type", String.valueOf(a));
                hashMap.put("fl.failure.reason", a.f2390g);
                hashMap.put("fl.mandatory.frames", String.valueOf(a.f2394k));
                a.f2390g = null;
                a.f2391h = 0;
                a.f2392i = 0;
                a.f2393j = null;
                a.f2394k = null;
                a2.f2379a++;
                C1050be.m19804a("Flurry.SDKReport.PayloadError", hashMap);
                C1150cy.m19609a(5, "BufferedFrameAppender", "File deleted status: " + file.delete() + " InProgress.");
            } else {
                C1399js jsVar2 = new C1399js(C1242ff.m19446b(), String.format(Locale.US, "completed-%d", Long.valueOf(System.currentTimeMillis())));
                if (C1244fg.m19442a(jsVar, jsVar2) && C1244fg.m19441a(jsVar.f3156a, jsVar.f3157b, jsVar2.f3156a, jsVar2.f3157b)) {
                    boolean a3 = C1400jt.m19314a(jsVar, jsVar2);
                    z = a3 ? C1400jt.m19315a(jsVar) : a3;
                }
                C1150cy.m19609a(4, "BufferedFrameAppender", "File moved status: " + z + " InProgress to Completed.");
            }
        } finally {
            this.f2934e.unlock();
        }
    }

    @Override // com.flurry.sdk.AbstractC1291gd
    /* renamed from: c */
    public final boolean mo19370c() {
        return f2931a != null;
    }

    @Override // com.flurry.sdk.AbstractC1291gd
    /* renamed from: a */
    public final void mo19373a(final AbstractC1397jq jqVar, @Nullable final AbstractC1291gd.AbstractC1292a aVar) {
        C1150cy.m19609a(2, "BufferedFrameAppender", "Appending Frame:" + jqVar.mo19325a());
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ga.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1286ga.this.f2934e.lock();
                try {
                    C1286ga.m19380a(C1286ga.this, jqVar);
                    if (aVar != null) {
                        aVar.mo19369a();
                    }
                } finally {
                    C1286ga.this.f2934e.unlock();
                }
            }
        });
    }

    @Override // com.flurry.sdk.AbstractC1291gd
    /* renamed from: a */
    public final void mo19374a(final AbstractC1397jq jqVar) {
        C1150cy.m19609a(2, "BufferedFrameAppender", "Appending Frame:" + jqVar.mo19325a());
        runSync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ga.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                C1286ga.this.f2934e.lock();
                try {
                    C1286ga.m19380a(C1286ga.this, jqVar);
                } finally {
                    C1286ga.this.f2934e.unlock();
                }
            }
        });
    }

    @Override // com.flurry.sdk.AbstractC1291gd
    /* renamed from: a */
    public final void mo19375a() {
        C1150cy.m19609a(2, "BufferedFrameAppender", "Close");
        this.f2934e.lock();
        try {
            f2932d = 0;
            C1200dz.m19510a(f2931a);
            f2931a = null;
        } finally {
            this.f2934e.unlock();
        }
    }

    @Override // com.flurry.sdk.AbstractC1291gd
    /* renamed from: a */
    public final boolean mo19372a(String str, String str2) {
        IOException e;
        C1150cy.m19609a(2, "BufferedFrameAppender", "Open");
        this.f2934e.lock();
        boolean z = true;
        try {
            try {
                File file = new File(str, str2);
                if (!file.exists() && !C1198dy.m19519a(file)) {
                    throw new IOException("Frame file: Error creating directory for :" + file.getAbsolutePath());
                }
                f2931a = new BufferedOutputStream(new FileOutputStream(file, true));
                try {
                    f2932d = 0;
                } catch (IOException e2) {
                    e = e2;
                    C1150cy.m19609a(6, "BufferedFrameAppender", "Error in opening file:" + str2 + " Message:" + e.getMessage());
                    return z;
                }
            } finally {
                this.f2934e.unlock();
            }
        } catch (IOException e3) {
            e = e3;
            z = false;
        }
        return z;
    }

    /* renamed from: a */
    public static /* synthetic */ void m19380a(C1286ga gaVar, AbstractC1397jq jqVar) {
        boolean z = true;
        f2932d++;
        byte[] a = gaVar.f2933b.m19376a(jqVar);
        if (a != null) {
            try {
                f2931a.write(a);
                f2931a.flush();
            } catch (IOException e) {
                C1150cy.m19609a(2, "BufferedFrameAppender", "Error appending frame:" + e.getMessage());
            }
            C1150cy.m19609a(2, "BufferedFrameAppender", "Appending Frame " + jqVar.mo19325a() + " frameSaved:" + z + " frameCount:" + f2932d);
        }
        z = false;
        C1150cy.m19609a(2, "BufferedFrameAppender", "Appending Frame " + jqVar.mo19325a() + " frameSaved:" + z + " frameCount:" + f2932d);
    }
}
