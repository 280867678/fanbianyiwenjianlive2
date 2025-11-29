package com.google.android.exoplayer2.util;

import com.bumptech.glide.load.model.LazyHeaders;
import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.t50;
import com.google.android.exoplayer2.util.z50;
import java.io.IOException;
import java.util.List;
import okio.GzipSource;
import okio.Okio;

/* loaded from: classes6.dex */
public final class c70 implements t50 {
    public final k50 OooO00o;

    public c70(k50 k50Var) {
        this.OooO00o = k50Var;
    }

    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws IOException {
        z50 OooO00o = oooO00o.OooO00o();
        z50.OooO00o OooO0oo = OooO00o.OooO0oo();
        a60 OooO00o2 = OooO00o.OooO00o();
        if (OooO00o2 != null) {
            u50 OooO0O0 = OooO00o2.OooO0O0();
            if (OooO0O0 != null) {
                OooO0oo.OooO0OO("Content-Type", OooO0O0.toString());
            }
            long OooO00o3 = OooO00o2.OooO00o();
            if (OooO00o3 != -1) {
                OooO0oo.OooO0OO("Content-Length", Long.toString(OooO00o3));
                OooO0oo.OooO0oO("Transfer-Encoding");
            } else {
                OooO0oo.OooO0OO("Transfer-Encoding", "chunked");
                OooO0oo.OooO0oO("Content-Length");
            }
        }
        boolean z = false;
        if (OooO00o.OooO0OO("Host") == null) {
            OooO0oo.OooO0OO("Host", j60.OooOOo(OooO00o.OooOO0(), false));
        }
        if (OooO00o.OooO0OO("Connection") == null) {
            OooO0oo.OooO0OO("Connection", "Keep-Alive");
        }
        if (OooO00o.OooO0OO("Accept-Encoding") == null && OooO00o.OooO0OO("Range") == null) {
            z = true;
            OooO0oo.OooO0OO("Accept-Encoding", "gzip");
        }
        List<j50> OooO0O02 = this.OooO00o.OooO0O0(OooO00o.OooOO0());
        if (!OooO0O02.isEmpty()) {
            OooO0oo.OooO0OO("Cookie", OooO0O0(OooO0O02));
        }
        if (OooO00o.OooO0OO(LazyHeaders.Builder.USER_AGENT_HEADER) == null) {
            OooO0oo.OooO0OO(LazyHeaders.Builder.USER_AGENT_HEADER, k60.OooO00o());
        }
        b60 OooO0o0 = oooO00o.OooO0o0(OooO0oo.OooO0O0());
        g70.OooO0oO(this.OooO00o, OooO00o.OooOO0(), OooO0o0.OooOO0());
        b60.OooO00o OooOOO = OooO0o0.OooOOO();
        OooOOO.OooOOo0(OooO00o);
        if (z && "gzip".equalsIgnoreCase(OooO0o0.OooO0o0("Content-Encoding")) && g70.OooO0OO(OooO0o0)) {
            GzipSource gzipSource = new GzipSource(OooO0o0.OooO00o().OooOOOO());
            r50.OooO00o OooO0o = OooO0o0.OooOO0().OooO0o();
            OooO0o.OooO0o("Content-Encoding");
            OooO0o.OooO0o("Content-Length");
            OooOOO.OooOO0(OooO0o.OooO0Oo());
            OooOOO.OooO0O0(new j70(OooO0o0.OooO0o0("Content-Type"), -1L, Okio.buffer(gzipSource)));
        }
        return OooOOO.OooO0OO();
    }

    public final String OooO0O0(List<j50> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            j50 j50Var = list.get(i);
            sb.append(j50Var.OooO0OO());
            sb.append('=');
            sb.append(j50Var.OooOO0O());
        }
        return sb.toString();
    }
}
