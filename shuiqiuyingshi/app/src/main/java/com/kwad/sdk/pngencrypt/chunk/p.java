package com.kwad.sdk.pngencrypt.chunk;

/* loaded from: classes6.dex */
public abstract class p extends PngChunk {
    /* JADX INFO: Access modifiers changed from: protected */
    public p(String str, com.kwad.sdk.pngencrypt.k kVar) {
        super(str, kVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f3666a == null) {
            if (pVar.f3666a != null) {
                return false;
            }
        } else if (!this.f3666a.equals(pVar.f3666a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f3666a == null ? 0 : this.f3666a.hashCode()) + 31;
    }
}
