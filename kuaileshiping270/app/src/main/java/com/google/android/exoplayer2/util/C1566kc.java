package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1355ed;
import com.google.android.exoplayer2.util.AbstractC1601lc;
import com.google.android.exoplayer2.util.AbstractC1781qc;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: com.google.android.exoplayer2.util.kc */
/* loaded from: classes6.dex */
public final class C1566kc extends AbstractC1781qc {
    public AbstractC1355ed OooOOOo;

    /* renamed from: com.google.android.exoplayer2.util.kc$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ AbstractC1499ig OooO0o;

        /* renamed from: com.google.android.exoplayer2.util.kc$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3026OooO00o implements AbstractC1355ed.OooO00o {
            public C3026OooO00o() {
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1355ed.OooO00o
            /* renamed from: a */
            public final void mo959a() {
                C1566kc.this.OooOOO0 = AbstractC1781qc.OooO0OO.OooO0o;
                C1566kc.this.OooOOOo.OooO0O0();
                C1566kc.this.OooOOO0 = AbstractC1781qc.OooO0OO.OooO0oO;
                C1566kc.this.OooOo00();
            }
        }

        public OooO00o(AbstractC1499ig igVar) {
            this.OooO0o = igVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            if (!C1566kc.this.OooOOOo.mo963c()) {
                if (C1566kc.this.OooOo0o("currentFile")) {
                    C1779qa.OooO0OO(4, "FileWriterModule", "File created. Adding counter");
                    C1566kc.this.OooOOOo.OooO0o0(C1498if.OooO0o0(), null);
                } else {
                    C1779qa.OooO0OO(4, "FileWriterModule", "File creation failed.");
                }
            }
            if (this.OooO0o.mo938a().equals(EnumC1430gg.FLUSH_FRAME)) {
                C1566kc.this.OooOOO0 = AbstractC1781qc.OooO0OO.OooO0o;
                C1779qa.OooO0OO(4, "FileWriterModule", "Adding flush frame:" + this.OooO0o.OooO0O0());
                C1566kc.this.OooOOOo.OooO0o0(this.OooO0o, new C3026OooO00o());
                return;
            }
            C1779qa.OooO0OO(4, "FileWriterModule", "Adding frame " + this.OooO0o.mo938a() + ": " + this.OooO0o.OooO0O0());
            C1566kc.this.OooOOOo.OooO0o0(this.OooO0o, null);
        }
    }

    public C1566kc() {
        super("FileWriterModule", null);
        this.OooOOOo = null;
        this.OooOOOo = new C1245bd();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:16)(1:17)|18|(1:20)(1:21)|22|(2:25|(15:27|28|(2:31|(12:33|34|(1:36)|37|55|38|39|41|(1:43)(1:44)|45|(1:(2:48|59)(2:49|60))(2:50|58)|51))|30|34|(0)|37|55|38|39|41|(0)(0)|45|(0)(0)|51))|24|28|(0)|30|34|(0)|37|55|38|39|41|(0)(0)|45|(0)(0)|51) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fa, code lost:
        com.google.android.exoplayer2.util.C1779qa.OooO0OO(4, "FileWriterModule", "Issue parsing session id into start time: ".concat(java.lang.String.valueOf(r13)));
        r19 = r14;
        r12 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.C1496id OooOo() {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1566kc.OooOo():com.google.android.exoplayer2.util.id");
    }

    public static String OooOoO0() {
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
                sb.append("\n");
                i++;
            }
            C1779qa.OooO0OO(4, "FileWriterModule", "Get Logcat lines: ".concat(String.valueOf(i)));
            return sb.toString();
        } catch (IOException unused) {
            return "";
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc
    public final void OooO00o(AbstractC1499ig igVar) {
        if (this.OooOOO0 == AbstractC1781qc.OooO0OO.OooO0o) {
            this.OooOOO.add(igVar);
            C1779qa.OooO0OO(4, "FileWriterModule", "In paused state, cannot process message now. " + igVar.mo938a());
            return;
        }
        OooOO0O(new OooO00o(igVar));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc, com.google.android.exoplayer2.util.AbstractC1601lc
    public final AbstractC1601lc.OooO00o OooO0OO(AbstractC1499ig igVar) {
        C1245bd bdVar = new C1245bd();
        if (bdVar.OooO0oO(C1354ec.OooO0o0(), "crashFile")) {
            bdVar.OooO00o(igVar);
            bdVar.mo964a();
        } else {
            C1779qa.OooO0OO(4, "FileWriterModule", "Can't create crash file. Cannot write crash frame to disc");
        }
        return AbstractC1601lc.OooO00o.QUEUED;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1781qc
    public final void OooOOo() {
        C1354ec.OooO00o();
        File file = new File(C1354ec.OooO0o0());
        if (!file.exists()) {
            file.mkdirs();
        }
        C1354ec.OooO00o();
        File file2 = new File(C1354ec.OooO0OO());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        C1496id OooOo = OooOo();
        C1462hd OooO0o = OooOo != null ? C1462hd.OooO0o(OooOo) : null;
        if (C1354ec.OooO0Oo(C1354ec.OooO0o0() + File.separator + "currentFile")) {
            if (C1354ec.OooO0Oo(C1354ec.OooO0o0() + File.separator + "crashFile")) {
                C1570kg kgVar = new C1570kg(C1354ec.OooO0o0(), "currentFile");
                C1570kg kgVar2 = new C1570kg(C1354ec.OooO0o0(), "crashFile");
                if (C1391fc.OooO00o(kgVar, kgVar2) && C1391fc.OooO0O0(kgVar.OooO00o, kgVar.OooO0O0, kgVar2.OooO00o, kgVar2.OooO0O0) && C1605lg.OooO0Oo(kgVar, kgVar2)) {
                    C1605lg.OooO00o(kgVar2);
                }
                C1605lg.OooO00o(kgVar2);
            }
            this.OooOOOo.OooO0O0();
        }
        if (OooOo0o("currentFile")) {
            this.OooOOOo.OooO0o0(C1498if.OooO0o0(), null);
            if (OooO0o != null) {
                this.OooOOOo.OooO00o(OooO0o);
            }
        }
    }

    public final boolean OooOo0o(String str) {
        if (this.OooOOOo.mo963c()) {
            C1779qa.OooO0OO(6, "FileWriterModule", "File was open, closing now.");
            this.OooOOOo.mo964a();
        }
        return this.OooOOOo.OooO0oO(C1354ec.OooO0o0(), str);
    }
}
