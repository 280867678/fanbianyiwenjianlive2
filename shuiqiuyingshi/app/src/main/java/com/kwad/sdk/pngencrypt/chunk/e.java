package com.kwad.sdk.pngencrypt.chunk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    final com.kwad.sdk.pngencrypt.k f3674b;

    /* renamed from: a  reason: collision with root package name */
    List<PngChunk> f3673a = new ArrayList();
    boolean c = false;

    public e(com.kwad.sdk.pngencrypt.k kVar) {
        this.f3674b = kVar;
    }

    private static List<PngChunk> a(List<PngChunk> list, final String str, final String str2) {
        return str2 == null ? b.a(list, new c() { // from class: com.kwad.sdk.pngencrypt.chunk.e.1
            @Override // com.kwad.sdk.pngencrypt.chunk.c
            public final boolean a(PngChunk pngChunk) {
                return pngChunk.f3666a.equals(str);
            }
        }) : b.a(list, new c() { // from class: com.kwad.sdk.pngencrypt.chunk.e.2
            @Override // com.kwad.sdk.pngencrypt.chunk.c
            public final boolean a(PngChunk pngChunk) {
                if (!pngChunk.f3666a.equals(str)) {
                    return false;
                }
                if ((pngChunk instanceof t) && !((t) pngChunk).a().equals(str2)) {
                    return false;
                }
                return !(pngChunk instanceof n) || ((n) pngChunk).a().equals(str2);
            }
        });
    }

    public final List<PngChunk> a() {
        return this.f3673a;
    }

    public final List<? extends PngChunk> a(String str, String str2) {
        return a(this.f3673a, str, str2);
    }

    public final void a(PngChunk pngChunk, int i) {
        pngChunk.a(i);
        this.f3673a.add(pngChunk);
        if (pngChunk.f3666a.equals("PLTE")) {
            this.c = true;
        }
    }

    public String toString() {
        return "ChunkList: read: " + this.f3673a.size();
    }
}
