package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;
import java.io.Closeable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public abstract class b implements f, Closeable {
    static final /* synthetic */ boolean d = true;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f3663a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f3664b;
    protected boolean c;
    private final byte[] e;
    private final int f;
    private byte[] g;
    private int h;
    private int i;
    private long j;
    private DeflatedChunksSet k;
    private ChunkReader l;
    private long m;
    private ErrorBehaviour n;

    public b() {
        this(n.a());
    }

    private b(byte[] bArr) {
        this.g = new byte[8];
        boolean z = false;
        this.h = 0;
        this.f3663a = false;
        this.f3664b = false;
        this.c = false;
        this.i = 0;
        this.j = 0L;
        this.n = ErrorBehaviour.STRICT;
        this.e = bArr;
        int length = bArr == null ? 0 : bArr.length;
        this.f = length;
        this.f3663a = length <= 0 ? true : z;
    }

    private ChunkReader a(String str, int i, long j, boolean z) {
        return new ChunkReader(i, str, j, z ? ChunkReader.ChunkReaderMode.SKIP : ChunkReader.ChunkReaderMode.BUFFER) { // from class: com.kwad.sdk.pngencrypt.b.2
            @Override // com.kwad.sdk.pngencrypt.ChunkReader
            protected final void a(int i2, byte[] bArr, int i3, int i4) {
                com.kwad.sdk.core.d.b.a(new PngjException("should never happen"));
            }

            @Override // com.kwad.sdk.pngencrypt.ChunkReader
            protected final void c() {
                b.this.a(this);
            }
        };
    }

    private static void a(byte[] bArr) {
        if (!Arrays.equals(bArr, n.a())) {
            com.kwad.sdk.core.d.b.a(new PngjException("Bad signature:" + Arrays.toString(bArr)));
        }
    }

    private static String e() {
        return "IHDR";
    }

    private static String f() {
        return "IEND";
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public int a(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        long j2;
        if (this.c) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            com.kwad.sdk.core.d.b.a(new PngjException("This should not happen. Bad length: " + i2));
        }
        if (this.f3663a) {
            ChunkReader chunkReader = this.l;
            if (chunkReader == null || chunkReader.b()) {
                int i4 = this.h;
                int i5 = 8 - i4;
                if (i5 <= i2) {
                    i2 = i5;
                }
                System.arraycopy(bArr, i, this.g, i4, i2);
                int i6 = this.h + i2;
                this.h = i6;
                i3 = i2 + 0;
                this.j += i2;
                if (i6 == 8) {
                    this.i++;
                    a(n.c(this.g, 0), com.kwad.sdk.pngencrypt.chunk.b.a(this.g, 4), this.j - 8);
                    this.h = 0;
                }
                return i3;
            }
            int a2 = this.l.a(bArr, i, i2);
            if (a2 < 0) {
                return -1;
            }
            i3 = a2 + 0;
            j = this.j;
            j2 = a2;
        } else {
            int i7 = this.f;
            int i8 = this.h;
            int i9 = i7 - i8;
            if (i9 <= i2) {
                i2 = i9;
            }
            System.arraycopy(bArr, i, this.g, i8, i2);
            int i10 = this.h + i2;
            this.h = i10;
            if (i10 == this.f) {
                a(this.g);
                this.h = 0;
                this.f3663a = true;
            }
            i3 = i2 + 0;
            j = this.j;
            j2 = i2;
        }
        this.j = j + j2;
        return i3;
    }

    protected abstract DeflatedChunksSet a(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, String str, long j) {
        com.kwad.sdk.core.d.b.a("PNG_ENCRYPT", "New chunk: " + str + " " + i + " off:" + j);
        if (str.length() != 4 || !com.kwad.sdk.pngencrypt.chunk.b.e.matcher(str).matches()) {
            com.kwad.sdk.core.d.b.a(new PngjException("Bad chunk id: " + str));
        }
        if (i < 0) {
            com.kwad.sdk.core.d.b.a(new PngjException("Bad chunk len: " + i));
        }
        if (str.equals("IDAT")) {
            this.m += i;
        }
        boolean a2 = a();
        boolean a3 = a(i, str);
        boolean b2 = b(str);
        DeflatedChunksSet deflatedChunksSet = this.k;
        boolean a4 = (deflatedChunksSet == null || deflatedChunksSet.d()) ? false : this.k.a(str);
        if (!b2 || a3) {
            this.l = a(str, i, j, a3);
        } else {
            if (!a4) {
                DeflatedChunksSet deflatedChunksSet2 = this.k;
                if (deflatedChunksSet2 != null && !deflatedChunksSet2.c()) {
                    com.kwad.sdk.core.d.b.a(new PngjException("new IDAT-like chunk when previous was not done"));
                }
                this.k = a(str);
            }
            this.l = new d(i, str, a2, j, this.k) { // from class: com.kwad.sdk.pngencrypt.b.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.kwad.sdk.pngencrypt.d, com.kwad.sdk.pngencrypt.ChunkReader
                public final void c() {
                    super.c();
                    b.this.a(this);
                }
            };
        }
        ChunkReader chunkReader = this.l;
        if (chunkReader == null || a2) {
            return;
        }
        chunkReader.a(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(ChunkReader chunkReader) {
        if (this.i == 1 && !e().equals(chunkReader.a().c)) {
            String str = "Bad first chunk: " + chunkReader.a().c + " expected: " + e();
            if (this.n.c < ErrorBehaviour.SUPER_LENIENT.c) {
                com.kwad.sdk.core.d.b.a(new PngjException(str));
            } else {
                com.kwad.sdk.core.d.b.a("PNG_ENCRYPT", str);
            }
        }
        f();
        if (chunkReader.a().c.equals(f())) {
            this.f3664b = true;
            close();
        }
    }

    protected boolean a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(int i, String str) {
        return false;
    }

    @Override // com.kwad.sdk.pngencrypt.f
    public final boolean b() {
        return this.f3664b;
    }

    protected boolean b(String str) {
        return false;
    }

    public final long c() {
        return this.j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        DeflatedChunksSet deflatedChunksSet = this.k;
        if (deflatedChunksSet != null) {
            deflatedChunksSet.e();
        }
        this.c = true;
    }

    public final DeflatedChunksSet d() {
        return this.k;
    }
}
