package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1921u9;
import com.google.android.exoplayer2.util.C1996wb;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* renamed from: com.google.android.exoplayer2.util.yb */
/* loaded from: classes6.dex */
public final class C2069yb extends C2106zb implements AbstractC1534jg {
    public PriorityQueue<String> OooOO0o;

    /* renamed from: com.google.android.exoplayer2.util.yb$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends AbstractRunnableC1888tb {
        public final /* synthetic */ List OooO0o;

        public OooO00o(List list) {
            this.OooO0o = list;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() throws Exception {
            C2069yb.this.OooOO0o.addAll(this.OooO0o);
            C2069yb.this.OooOo00();
        }
    }

    public C2069yb() {
        super("FrameLogTestHandler", C1996wb.OooO00o(C1996wb.OooO0O0.CORE));
        this.OooOO0o = null;
        this.OooOO0o = new PriorityQueue<>(4, new C1426gc());
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1534jg
    public final C1921u9.OooO0OO OooO0O0() {
        C1921u9.OooO0OO oooO0OO = new C1921u9.OooO0OO();
        oooO0OO.OooO00o(this.OooOO0o.size());
        return oooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1534jg
    public final void OooO0Oo(List<String> list) {
        if (list.size() == 0) {
            C1779qa.OooO("FrameLogTestHandler", "File List is null or empty");
            return;
        }
        C1779qa.OooO("FrameLogTestHandler", "Number of files being added:" + list.toString());
        OooOO0O(new OooO00o(list));
    }

    public final synchronized void OooOOo(String str, boolean z) {
        C1779qa.OooO("FrameLogTestHandler", "File move to test folder for file: " + str + " fileMoved:" + z);
        boolean OooO0O0 = C1354ec.OooO0O0(str);
        C1779qa.OooO0OO(2, "FrameLogTestHandler", "Deleting file " + str + " deleted " + OooO0O0);
        OooOo00();
    }

    public final void OooOo00() {
        C1779qa.OooO("FrameLogTestHandler", " Starting processNextFile " + this.OooOO0o.size());
        if (this.OooOO0o.peek() == null) {
            C1779qa.OooO("FrameLogTestHandler", "No file present to process.");
            return;
        }
        String poll = this.OooOO0o.poll();
        if (C1354ec.OooO0Oo(poll)) {
            File file = new File(poll);
            File OooO00o2 = C1744pb.OooO00o();
            boolean OooO0OO = C1605lg.OooO0OO(file, new File(OooO00o2.toString() + File.separator + "fCompletedInApp", String.format(Locale.US, "completedInApp-%d", Long.valueOf(System.currentTimeMillis()))));
            if (OooO0OO) {
                OooO0OO = file.delete();
            }
            OooOOo(poll, OooO0OO);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1534jg
    /* renamed from: a */
    public final void mo940a() {
    }
}
