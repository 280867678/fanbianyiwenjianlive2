package com.flurry.sdk;

import com.flurry.sdk.fm;
import com.flurry.sdk.fr;
import com.flurry.sdk.gd;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes.dex */
public final class fl extends fr {

    /* renamed from: a  reason: collision with root package name */
    public gd f2028a;

    /* renamed from: b  reason: collision with root package name */
    public jt f2029b;

    public fl() {
        super("FileWriterModule", null);
        this.f2028a = null;
        this.f2029b = null;
        this.f2028a = new ga();
        this.f2029b = new jt();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:16)(1:17)|18|(1:20)(1:21)|22|(2:25|(15:27|28|(2:31|(12:33|34|(1:36)|37|55|38|39|41|(1:43)(1:44)|45|(1:(2:48|59)(2:49|60))(2:50|58)|51))|30|34|(0)|37|55|38|39|41|(0)(0)|45|(0)(0)|51))|24|28|(0)|30|34|(0)|37|55|38|39|41|(0)(0)|45|(0)(0)|51) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fb, code lost:
        com.flurry.sdk.cy.a(4, "FileWriterModule", "Issue parsing session id into start time: ".concat(java.lang.String.valueOf(r13)));
        r20 = r14;
        r13 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.flurry.sdk.gl e() {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.fl.e():com.flurry.sdk.gl");
    }

    public static String f() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d").getInputStream()));
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null || i2 >= 1000 || sb.length() + readLine.length() > 524288) {
                    break;
                }
                sb.append(readLine);
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                i2++;
            }
            cy.a(4, "FileWriterModule", "Get Logcat lines: ".concat(String.valueOf(i2)));
            return sb.toString();
        } catch (IOException unused) {
            return "";
        }
    }

    @Override // com.flurry.sdk.fr
    public final void a_() {
        ff.a();
        File file = new File(ff.c());
        if (!file.exists()) {
            file.mkdirs();
        }
        ff.a();
        File file2 = new File(ff.b());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        gl e2 = e();
        gk a2 = e2 != null ? gk.a(e2) : null;
        if (ff.b(ff.c() + File.separator + "currentFile")) {
            if (ff.b(ff.c() + File.separator + "crashFile")) {
                js jsVar = new js(ff.c(), "currentFile");
                js jsVar2 = new js(ff.c(), "crashFile");
                if (fg.a(jsVar, jsVar2) && fg.a(jsVar.f2296a, jsVar.f2297b, jsVar2.f2296a, jsVar2.f2297b) && jt.b(jsVar, jsVar2)) {
                    jt.a(jsVar2);
                }
                jt.a(jsVar2);
            }
            this.f2028a.b();
        }
        if (a("currentFile")) {
            this.f2028a.a(iq.b(), (gd.a) null);
            if (a2 != null) {
                this.f2028a.a(a2);
            }
        }
    }

    @Override // com.flurry.sdk.fr, com.flurry.sdk.fm
    public final fm.a b(jq jqVar) {
        ga gaVar = new ga();
        if (gaVar.a(ff.c(), "crashFile")) {
            gaVar.a(jqVar);
            gaVar.a();
        } else {
            cy.a(4, "FileWriterModule", "Can't create crash file. Cannot write crash frame to disc");
        }
        return fm.a.QUEUED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (this.f2028a.c()) {
            cy.a(6, "FileWriterModule", "File was open, closing now.");
            this.f2028a.a();
        }
        return this.f2028a.a(ff.c(), str);
    }

    @Override // com.flurry.sdk.fr
    public final void a(final jq jqVar) {
        if (this.f2056e == fr.b.f2065c) {
            this.f2057f.add(jqVar);
            cy.a(4, "FileWriterModule", "In paused state, cannot process message now. " + jqVar.a());
            return;
        }
        runAsync(new eb() { // from class: com.flurry.sdk.fl.1
            @Override // com.flurry.sdk.eb
            public final void a() {
                if (!fl.this.f2028a.c()) {
                    if (fl.this.a("currentFile")) {
                        cy.a(4, "FileWriterModule", "File created. Adding counter");
                        fl.this.f2028a.a(iq.b(), (gd.a) null);
                    } else {
                        cy.a(4, "FileWriterModule", "File creation failed.");
                    }
                }
                if (jqVar.a().equals(jo.FLUSH_FRAME)) {
                    fl.this.f2056e = fr.b.f2065c;
                    cy.a(4, "FileWriterModule", "Adding flush frame:" + jqVar.e());
                    fl.this.f2028a.a(jqVar, new gd.a() { // from class: com.flurry.sdk.fl.1.1
                        @Override // com.flurry.sdk.gd.a
                        public final void a() {
                            fl flVar = fl.this;
                            flVar.f2056e = fr.b.f2065c;
                            flVar.f2028a.b();
                            fl flVar2 = fl.this;
                            flVar2.f2056e = fr.b.f2066d;
                            flVar2.d();
                        }
                    });
                    return;
                }
                cy.a(4, "FileWriterModule", "Adding frame " + jqVar.a() + ": " + jqVar.e());
                fl.this.f2028a.a(jqVar, (gd.a) null);
            }
        });
    }
}
