package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.upstream.j */
/* loaded from: classes.dex */
public final class C4533j extends AbstractC4531i {

    /* renamed from: f */
    private final ContentResolver f17402f;

    /* renamed from: g */
    private Uri f17403g;

    /* renamed from: h */
    private AssetFileDescriptor f17404h;

    /* renamed from: i */
    private FileInputStream f17405i;

    /* renamed from: j */
    private long f17406j;

    /* renamed from: k */
    private boolean f17407k;

    /* renamed from: com.google.android.exoplayer2.upstream.j$a */
    /* loaded from: classes.dex */
    public static class C4534a extends IOException {
        public C4534a(IOException iOException) {
            super(iOException);
        }
    }

    public C4533j(Context context) {
        super(false);
        this.f17402f = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        try {
            Uri uri = c4580r.f17541a;
            this.f17403g = uri;
            m11190r(c4580r);
            AssetFileDescriptor openAssetFileDescriptor = this.f17402f.openAssetFileDescriptor(uri, "r");
            this.f17404h = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(valueOf.length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(valueOf);
                throw new FileNotFoundException(sb.toString());
            }
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f17405i = fileInputStream;
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(c4580r.f17547g + startOffset) - startOffset;
            if (skip != c4580r.f17547g) {
                throw new EOFException();
            }
            long j = c4580r.f17548h;
            if (j != -1) {
                this.f17406j = j;
            } else {
                long length = openAssetFileDescriptor.getLength();
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f17406j = -1L;
                    } else {
                        long position = size - channel.position();
                        this.f17406j = position;
                        if (position < 0) {
                            throw new EOFException();
                        }
                    }
                } else {
                    long j2 = length - skip;
                    this.f17406j = j2;
                    if (j2 < 0) {
                        throw new EOFException();
                    }
                }
            }
            this.f17407k = true;
            m11189s(c4580r);
            return this.f17406j;
        } catch (IOException e) {
            throw new C4534a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17403g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f17405i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f17405i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17404h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f17404h = null;
                        if (this.f17407k) {
                            this.f17407k = false;
                            m11191q();
                        }
                    }
                } catch (IOException e) {
                    throw new C4534a(e);
                }
            } catch (IOException e2) {
                throw new C4534a(e2);
            }
        } catch (Throwable th) {
            this.f17405i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17404h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17404h = null;
                    if (this.f17407k) {
                        this.f17407k = false;
                        m11191q();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C4534a(e3);
                }
            } finally {
                this.f17404h = null;
                if (this.f17407k) {
                    this.f17407k = false;
                    m11191q();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17403g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17406j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4534a(e);
            }
        }
        int read = ((FileInputStream) C2476p0.m17387i(this.f17405i)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17406j != -1) {
                throw new C4534a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17406j;
        if (j2 != -1) {
            this.f17406j = j2 - read;
        }
        m11192p(read);
        return read;
    }
}
