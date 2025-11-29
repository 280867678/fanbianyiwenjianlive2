package com.kwad.sdk.pngencrypt;

/* loaded from: classes6.dex */
public abstract class ChunkReader implements f {

    /* renamed from: a  reason: collision with root package name */
    public final ChunkReaderMode f3657a;
    private final com.kwad.sdk.pngencrypt.chunk.d d;
    private boolean f;

    /* renamed from: b  reason: collision with root package name */
    protected int f3658b = 0;
    private int e = 0;
    protected ErrorBehaviour c = ErrorBehaviour.STRICT;

    /* loaded from: classes6.dex */
    public enum ChunkReaderMode {
        BUFFER,
        PROCESS,
        SKIP
    }

    public ChunkReader(int i, String str, long j, ChunkReaderMode chunkReaderMode) {
        boolean z = false;
        if (chunkReaderMode == null || str.length() != 4 || i < 0) {
            com.kwad.sdk.core.d.b.a(new PngjException("Bad chunk paramenters: " + chunkReaderMode));
        }
        this.f3657a = chunkReaderMode;
        com.kwad.sdk.pngencrypt.chunk.d dVar = new com.kwad.sdk.pngencrypt.chunk.d(i, str, chunkReaderMode == ChunkReaderMode.BUFFER);
        this.d = dVar;
        dVar.a(j);
        this.f = chunkReaderMode != ChunkReaderMode.SKIP ? true : z;
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public final int a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        boolean z = false;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            com.kwad.sdk.core.d.b.a(new PngjException("negative length??"));
        }
        if (this.f3658b == 0 && this.e == 0 && this.f) {
            com.kwad.sdk.pngencrypt.chunk.d dVar = this.d;
            dVar.a(dVar.f3672b, 0, 4);
        }
        int i4 = this.d.f3671a - this.f3658b;
        if (i4 > i2) {
            i4 = i2;
        }
        if (i4 > 0 || this.e == 0) {
            if (this.f && this.f3657a != ChunkReaderMode.BUFFER && i4 > 0) {
                this.d.a(bArr, i, i4);
            }
            if (this.f3657a == ChunkReaderMode.BUFFER) {
                if (this.d.d != bArr && i4 > 0) {
                    System.arraycopy(bArr, i, this.d.d, this.f3658b, i4);
                }
            } else if (this.f3657a == ChunkReaderMode.PROCESS) {
                a(this.f3658b, bArr, i, i4);
            }
            this.f3658b += i4;
            i += i4;
            i2 -= i4;
        }
        if (this.f3658b == this.d.f3671a) {
            int i5 = 4 - this.e;
            if (i5 <= i2) {
                i2 = i5;
            }
            if (i2 > 0) {
                if (bArr != this.d.e) {
                    System.arraycopy(bArr, i, this.d.e, this.e, i2);
                }
                int i6 = this.e + i2;
                this.e = i6;
                if (i6 == 4) {
                    if (this.f) {
                        if (this.f3657a == ChunkReaderMode.BUFFER) {
                            com.kwad.sdk.pngencrypt.chunk.d dVar2 = this.d;
                            dVar2.a(dVar2.d, 0, this.d.f3671a);
                        }
                        com.kwad.sdk.pngencrypt.chunk.d dVar3 = this.d;
                        if (this.c == ErrorBehaviour.STRICT) {
                            z = true;
                        }
                        dVar3.a(z);
                    }
                    com.kwad.sdk.core.d.b.a("PNG_ENCRYPT", "Chunk done");
                    c();
                }
            }
            i3 = i2;
        }
        if (i4 <= 0 && i3 <= 0) {
            return -1;
        }
        return i4 + i3;
    }

    public final com.kwad.sdk.pngencrypt.chunk.d a() {
        return this.d;
    }

    protected abstract void a(int i, byte[] bArr, int i2, int i3);

    public final void a(boolean z) {
        this.f = false;
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public final boolean b() {
        return this.e == 4;
    }

    protected abstract void c();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.kwad.sdk.pngencrypt.chunk.d dVar = this.d;
        com.kwad.sdk.pngencrypt.chunk.d dVar2 = ((ChunkReader) obj).d;
        if (dVar == null) {
            if (dVar2 != null) {
                return false;
            }
        } else if (!dVar.equals(dVar2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.kwad.sdk.pngencrypt.chunk.d dVar = this.d;
        return (dVar == null ? 0 : dVar.hashCode()) + 31;
    }

    public String toString() {
        return this.d.toString();
    }
}
