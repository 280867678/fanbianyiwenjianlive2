package com.flurry.sdk;

import com.flurry.sdk.AbstractC1254fm;
import com.flurry.sdk.AbstractC1264fr;
import com.flurry.sdk.AbstractC1291gd;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: com.flurry.sdk.fl */
/* loaded from: classes.dex */
public final class C1251fl extends AbstractC1264fr {

    /* renamed from: a */
    public AbstractC1291gd f2830a;

    /* renamed from: b */
    public C1400jt f2831b;

    public C1251fl() {
        super("FileWriterModule", null);
        this.f2830a = null;
        this.f2831b = null;
        this.f2830a = new C1286ga();
        this.f2831b = new C1400jt();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:16)(1:17)|18|(1:20)(1:21)|22|(2:25|(15:27|28|(2:31|(12:33|34|(1:36)|37|55|38|39|41|(1:43)(1:44)|45|(1:(2:48|59)(2:49|60))(2:50|58)|51))|30|34|(0)|37|55|38|39|41|(0)(0)|45|(0)(0)|51))|24|28|(0)|30|34|(0)|37|55|38|39|41|(0)(0)|45|(0)(0)|51) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fb, code lost:
        com.flurry.sdk.C1150cy.m19609a(4, "FileWriterModule", "Issue parsing session id into start time: ".concat(java.lang.String.valueOf(r13)));
        r20 = r14;
        r13 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ab  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.flurry.sdk.C1303gl m19429e() {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.C1251fl.m19429e():com.flurry.sdk.gl");
    }

    /* renamed from: f */
    public static String m19428f() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d").getInputStream()));
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null || i >= 1000 || sb.length() + readLine.length() > 524288) {
                    break;
                }
                sb.append(readLine);
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                i++;
            }
            C1150cy.m19609a(4, "FileWriterModule", "Get Logcat lines: ".concat(String.valueOf(i)));
            return sb.toString();
        } catch (IOException unused) {
            return "";
        }
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: a_ */
    public final void mo19414a_() {
        C1242ff.m19448a();
        File file = new File(C1242ff.m19444c());
        if (!file.exists()) {
            file.mkdirs();
        }
        C1242ff.m19448a();
        File file2 = new File(C1242ff.m19446b());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        C1303gl e = m19429e();
        C1300gk a = e != null ? C1300gk.m19366a(e) : null;
        if (C1242ff.m19445b(C1242ff.m19444c() + File.separator + "currentFile")) {
            if (C1242ff.m19445b(C1242ff.m19444c() + File.separator + "crashFile")) {
                C1399js jsVar = new C1399js(C1242ff.m19444c(), "currentFile");
                C1399js jsVar2 = new C1399js(C1242ff.m19444c(), "crashFile");
                if (C1244fg.m19442a(jsVar, jsVar2) && C1244fg.m19441a(jsVar.f3156a, jsVar.f3157b, jsVar2.f3156a, jsVar2.f3157b) && C1400jt.m19312b(jsVar, jsVar2)) {
                    C1400jt.m19315a(jsVar2);
                }
                C1400jt.m19315a(jsVar2);
            }
            this.f2830a.mo19371b();
        }
        if (m19430a("currentFile")) {
            this.f2830a.mo19373a(C1369iq.m19341b(), (AbstractC1291gd.AbstractC1292a) null);
            if (a != null) {
                this.f2830a.mo19374a(a);
            }
        }
    }

    @Override // com.flurry.sdk.AbstractC1264fr, com.flurry.sdk.AbstractC1254fm
    /* renamed from: b */
    public final AbstractC1254fm.EnumC1255a mo19411b(AbstractC1397jq jqVar) {
        C1286ga gaVar = new C1286ga();
        if (gaVar.mo19372a(C1242ff.m19444c(), "crashFile")) {
            gaVar.mo19374a(jqVar);
            gaVar.mo19375a();
        } else {
            C1150cy.m19609a(4, "FileWriterModule", "Can't create crash file. Cannot write crash frame to disc");
        }
        return AbstractC1254fm.EnumC1255a.QUEUED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m19430a(String str) {
        if (this.f2830a.mo19370c()) {
            C1150cy.m19609a(6, "FileWriterModule", "File was open, closing now.");
            this.f2830a.mo19375a();
        }
        return this.f2830a.mo19372a(C1242ff.m19444c(), str);
    }

    @Override // com.flurry.sdk.AbstractC1264fr
    /* renamed from: a */
    public final void mo19415a(final AbstractC1397jq jqVar) {
        if (this.f2858e == AbstractC1264fr.EnumC1269b.f2867c) {
            this.f2859f.add(jqVar);
            C1150cy.m19609a(4, "FileWriterModule", "In paused state, cannot process message now. " + jqVar.mo19325a());
            return;
        }
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.fl.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                if (!C1251fl.this.f2830a.mo19370c()) {
                    if (C1251fl.this.m19430a("currentFile")) {
                        C1150cy.m19609a(4, "FileWriterModule", "File created. Adding counter");
                        C1251fl.this.f2830a.mo19373a(C1369iq.m19341b(), (AbstractC1291gd.AbstractC1292a) null);
                    } else {
                        C1150cy.m19609a(4, "FileWriterModule", "File creation failed.");
                    }
                }
                if (jqVar.mo19325a().equals(EnumC1395jo.FLUSH_FRAME)) {
                    C1251fl.this.f2858e = AbstractC1264fr.EnumC1269b.f2867c;
                    C1150cy.m19609a(4, "FileWriterModule", "Adding flush frame:" + jqVar.mo19322e());
                    C1251fl.this.f2830a.mo19373a(jqVar, new AbstractC1291gd.AbstractC1292a() { // from class: com.flurry.sdk.fl.1.1
                        @Override // com.flurry.sdk.AbstractC1291gd.AbstractC1292a
                        /* renamed from: a */
                        public final void mo19369a() {
                            C1251fl flVar = C1251fl.this;
                            flVar.f2858e = AbstractC1264fr.EnumC1269b.f2867c;
                            flVar.f2830a.mo19371b();
                            C1251fl flVar2 = C1251fl.this;
                            flVar2.f2858e = AbstractC1264fr.EnumC1269b.f2868d;
                            flVar2.m19408d();
                        }
                    });
                    return;
                }
                C1150cy.m19609a(4, "FileWriterModule", "Adding frame " + jqVar.mo19325a() + ": " + jqVar.mo19322e());
                C1251fl.this.f2830a.mo19373a(jqVar, (AbstractC1291gd.AbstractC1292a) null);
            }
        });
    }
}
