package com.kwad.sdk.pngencrypt.chunk;

/* loaded from: classes6.dex */
public final class a implements com.kwad.sdk.pngencrypt.g {

    /* renamed from: a */
    boolean f3668a;

    public a() {
        this(true);
    }

    private a(boolean z) {
        this.f3668a = true;
    }

    private static PngChunk a(String str, com.kwad.sdk.pngencrypt.k kVar) {
        if (str.equals("IDAT")) {
            return new g(kVar);
        }
        if (str.equals("IHDR")) {
            return new i(kVar);
        }
        if (str.equals("PLTE")) {
            return new m(kVar);
        }
        if (str.equals("IEND")) {
            return new h(kVar);
        }
        if (str.equals("tEXt")) {
            return new q(kVar);
        }
        if (str.equals("iTXt")) {
            return new j(kVar);
        }
        if (str.equals("zTXt")) {
            return new v(kVar);
        }
        if (str.equals("tIME")) {
            return new r(kVar);
        }
        if (str.equals("tRNS")) {
            return new s(kVar);
        }
        if (!str.equals("sPLT")) {
            return null;
        }
        return new n(kVar);
    }

    private static PngChunk b(String str, com.kwad.sdk.pngencrypt.k kVar) {
        return new u(str, kVar);
    }

    private static PngChunk c(String str, com.kwad.sdk.pngencrypt.k kVar) {
        if (str.equals("oFFs")) {
            return new l(kVar);
        }
        if (!str.equals("sTER")) {
            return null;
        }
        return new o(kVar);
    }

    @Override // com.kwad.sdk.pngencrypt.g
    public final PngChunk a(d dVar, com.kwad.sdk.pngencrypt.k kVar) {
        PngChunk a2 = a(dVar.c, kVar);
        if (a2 == null) {
            a2 = c(dVar.c, kVar);
        }
        if (a2 == null) {
            a2 = b(dVar.c, kVar);
        }
        a2.b(dVar);
        if (this.f3668a && dVar.d != null) {
            a2.a(dVar);
        }
        return a2;
    }
}
