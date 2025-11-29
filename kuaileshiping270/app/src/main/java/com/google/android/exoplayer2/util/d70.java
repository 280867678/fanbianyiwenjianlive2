package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.t50;
import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSink;
import okio.Okio;

/* loaded from: classes6.dex */
public final class d70 implements t50 {
    public final boolean OooO00o;

    public d70(boolean z) {
        this.OooO00o = z;
    }

    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws IOException {
        boolean z;
        b60 b60Var;
        i70 i70Var = (i70) oooO00o;
        u60 OooO0oO = i70Var.OooO0oO();
        z50 OooO00o = i70Var.OooO00o();
        long currentTimeMillis = System.currentTimeMillis();
        OooO0oO.OooOOOo(OooO00o);
        b60.OooO00o oooO00o2 = null;
        if (!h70.OooO0O0(OooO00o.OooO0oO()) || OooO00o.OooO00o() == null) {
            OooO0oO.OooOO0();
            z = false;
        } else {
            if ("100-continue".equalsIgnoreCase(OooO00o.OooO0OO("Expect"))) {
                OooO0oO.OooO0oO();
                OooO0oO.OooOOO();
                oooO00o2 = OooO0oO.OooOO0o(true);
                z = true;
            } else {
                z = false;
            }
            if (oooO00o2 != null) {
                OooO0oO.OooOO0();
                if (!OooO0oO.OooO0OO().OooOOOO()) {
                    OooO0oO.OooO();
                }
            } else if (OooO00o.OooO00o().OooO0oO()) {
                OooO0oO.OooO0oO();
                OooO00o.OooO00o().OooO(Okio.buffer(OooO0oO.OooO0Oo(OooO00o, true)));
            } else {
                BufferedSink buffer = Okio.buffer(OooO0oO.OooO0Oo(OooO00o, false));
                OooO00o.OooO00o().OooO(buffer);
                buffer.close();
            }
        }
        if (OooO00o.OooO00o() == null || !OooO00o.OooO00o().OooO0oO()) {
            OooO0oO.OooO0o();
        }
        if (!z) {
            OooO0oO.OooOOO();
        }
        if (oooO00o2 == null) {
            oooO00o2 = OooO0oO.OooOO0o(false);
        }
        oooO00o2.OooOOo0(OooO00o);
        oooO00o2.OooO0oo(OooO0oO.OooO0OO().OooOO0o());
        oooO00o2.OooOOo(currentTimeMillis);
        oooO00o2.OooOOOo(System.currentTimeMillis());
        b60 OooO0OO = oooO00o2.OooO0OO();
        int OooO0OO2 = OooO0OO.OooO0OO();
        if (OooO0OO2 == 100) {
            b60.OooO00o OooOO0o = OooO0oO.OooOO0o(false);
            OooOO0o.OooOOo0(OooO00o);
            OooOO0o.OooO0oo(OooO0oO.OooO0OO().OooOO0o());
            OooOO0o.OooOOo(currentTimeMillis);
            OooOO0o.OooOOOo(System.currentTimeMillis());
            OooO0OO = OooOO0o.OooO0OO();
            OooO0OO2 = OooO0OO.OooO0OO();
        }
        OooO0oO.OooOOO0(OooO0OO);
        if (!this.OooO00o || OooO0OO2 != 101) {
            b60.OooO00o OooOOO = OooO0OO.OooOOO();
            OooOOO.OooO0O0(OooO0oO.OooOO0O(OooO0OO));
            b60Var = OooOOO.OooO0OO();
        } else {
            b60.OooO00o OooOOO2 = OooO0OO.OooOOO();
            OooOOO2.OooO0O0(j60.OooO0Oo);
            b60Var = OooOOO2.OooO0OO();
        }
        if ("close".equalsIgnoreCase(b60Var.OooOOo().OooO0OO("Connection")) || "close".equalsIgnoreCase(b60Var.OooO0o0("Connection"))) {
            OooO0oO.OooO();
        }
        if ((OooO0OO2 != 204 && OooO0OO2 != 205) || b60Var.OooO00o().OooO0oo() <= 0) {
            return b60Var;
        }
        throw new ProtocolException("HTTP " + OooO0OO2 + " had non-zero Content-Length: " + b60Var.OooO00o().OooO0oo());
    }
}
