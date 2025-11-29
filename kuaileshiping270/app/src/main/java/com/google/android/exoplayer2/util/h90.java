package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.g90;
import java.io.IOException;

/* loaded from: classes6.dex */
public class h90 extends l90 {
    public h90(String str, String str2, String str3) {
        z80.OooOO0(str);
        z80.OooOO0(str2);
        z80.OooOO0(str3);
        OooO("name", str);
        OooO("publicId", str2);
        if (o000oOoO("publicId")) {
            OooO("pubSysKey", "PUBLIC");
        }
        OooO("systemId", str3);
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooOoO() {
        return "#doctype";
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOooO(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException {
        if (oooO00o.OooOOO() != g90.OooO00o.EnumC3019OooO00o.html || o000oOoO("publicId") || o000oOoO("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (o000oOoO("name")) {
            appendable.append(" ").append(OooO0oo("name"));
        }
        if (o000oOoO("pubSysKey")) {
            appendable.append(" ").append(OooO0oo("pubSysKey"));
        }
        if (o000oOoO("publicId")) {
            appendable.append(" \"").append(OooO0oo("publicId")).append('\"');
        }
        if (o000oOoO("systemId")) {
            appendable.append(" \"").append(OooO0oo("systemId")).append('\"');
        }
        appendable.append(WebvttCueParser.CHAR_GREATER_THAN);
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOooo(Appendable appendable, int i, g90.OooO00o oooO00o) {
    }

    public void OoooOOO(String str) {
        if (str != null) {
            OooO("pubSysKey", str);
        }
    }

    public final boolean o000oOoO(String str) {
        return !y80.OooO0o0(OooO0oo(str));
    }
}
