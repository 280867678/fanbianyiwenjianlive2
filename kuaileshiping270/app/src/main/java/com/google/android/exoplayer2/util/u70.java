package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.t50;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okio.Sink;
import okio.Source;

/* loaded from: classes6.dex */
public final class u70 implements e70 {
    public static final List<String> OooO0oO = j60.OooOo00("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List<String> OooO0oo = j60.OooOo00("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final t50.OooO00o OooO00o;
    public final w60 OooO0O0;
    public final t70 OooO0OO;
    public volatile w70 OooO0Oo;
    public volatile boolean OooO0o;
    public final x50 OooO0o0;

    public u70(w50 w50Var, w60 w60Var, t50.OooO00o oooO00o, t70 t70Var) {
        x50 x50Var;
        this.OooO0O0 = w60Var;
        this.OooO00o = oooO00o;
        this.OooO0OO = t70Var;
        if (w50Var.OooOoO0().contains(x50.H2_PRIOR_KNOWLEDGE)) {
            x50Var = x50.H2_PRIOR_KNOWLEDGE;
        } else {
            x50Var = x50.HTTP_2;
        }
        this.OooO0o0 = x50Var;
    }

    public static List<q70> OooO(z50 z50Var) {
        r50 OooO0o0 = z50Var.OooO0o0();
        ArrayList arrayList = new ArrayList(OooO0o0.OooO0oo() + 4);
        arrayList.add(new q70(q70.OooO0o, z50Var.OooO0oO()));
        arrayList.add(new q70(q70.OooO0oO, k70.OooO0OO(z50Var.OooOO0())));
        String OooO0OO = z50Var.OooO0OO("Host");
        if (OooO0OO != null) {
            arrayList.add(new q70(q70.OooO, OooO0OO));
        }
        arrayList.add(new q70(q70.OooO0oo, z50Var.OooOO0().OooOooO()));
        int OooO0oo2 = OooO0o0.OooO0oo();
        for (int i = 0; i < OooO0oo2; i++) {
            String lowerCase = OooO0o0.OooO0o0(i).toLowerCase(Locale.US);
            if (!OooO0oO.contains(lowerCase) || (lowerCase.equals("te") && OooO0o0.OooO(i).equals("trailers"))) {
                arrayList.add(new q70(lowerCase, OooO0o0.OooO(i)));
            }
        }
        return arrayList;
    }

    public static b60.OooO00o OooOO0(r50 r50Var, x50 x50Var) throws IOException {
        r50.OooO00o oooO00o = new r50.OooO00o();
        int OooO0oo2 = r50Var.OooO0oo();
        m70 m70Var = null;
        for (int i = 0; i < OooO0oo2; i++) {
            String OooO0o0 = r50Var.OooO0o0(i);
            String OooO = r50Var.OooO(i);
            if (OooO0o0.equals(":status")) {
                m70Var = m70.OooO00o("HTTP/1.1 " + OooO);
            } else if (!OooO0oo.contains(OooO0o0)) {
                h60.OooO00o.OooO0O0(oooO00o, OooO0o0, OooO);
            }
        }
        if (m70Var != null) {
            b60.OooO00o oooO00o2 = new b60.OooO00o();
            oooO00o2.OooOOOO(x50Var);
            oooO00o2.OooO0oO(m70Var.OooO0O0);
            oooO00o2.OooOO0o(m70Var.OooO0OO);
            oooO00o2.OooOO0(oooO00o.OooO0Oo());
            return oooO00o2;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void OooO00o() throws IOException {
        this.OooO0Oo.OooO0oo().close();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public w60 OooO0O0() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void OooO0OO(z50 z50Var) throws IOException {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = this.OooO0OO.OooOo0O(OooO(z50Var), z50Var.OooO00o() != null);
            if (!this.OooO0o) {
                this.OooO0Oo.OooOO0o().timeout(this.OooO00o.OooO0OO(), TimeUnit.MILLISECONDS);
                this.OooO0Oo.OooOOo().timeout(this.OooO00o.OooO0Oo(), TimeUnit.MILLISECONDS);
                return;
            }
            this.OooO0Oo.OooO0o(p70.CANCEL);
            throw new IOException("Canceled");
        }
    }

    @Override // com.google.android.exoplayer2.util.e70
    public Source OooO0Oo(b60 b60Var) {
        return this.OooO0Oo.OooO();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void OooO0o() throws IOException {
        this.OooO0OO.flush();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public b60.OooO00o OooO0o0(boolean z) throws IOException {
        b60.OooO00o OooOO0 = OooOO0(this.OooO0Oo.OooOOOo(), this.OooO0o0);
        if (!z || h60.OooO00o.OooO0Oo(OooOO0) != 100) {
            return OooOO0;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.e70
    public long OooO0oO(b60 b60Var) {
        return g70.OooO0O0(b60Var);
    }

    @Override // com.google.android.exoplayer2.util.e70
    public Sink OooO0oo(z50 z50Var, long j) {
        return this.OooO0Oo.OooO0oo();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void cancel() {
        this.OooO0o = true;
        if (this.OooO0Oo != null) {
            this.OooO0Oo.OooO0o(p70.CANCEL);
        }
    }
}
