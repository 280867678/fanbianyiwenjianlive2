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
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.upstream.j */
/* loaded from: classes.dex */
public final class C4511j extends AbstractC4509i {

    /* renamed from: f */
    private final ContentResolver f17389f;

    /* renamed from: g */
    private Uri f17390g;

    /* renamed from: h */
    private AssetFileDescriptor f17391h;

    /* renamed from: i */
    private FileInputStream f17392i;

    /* renamed from: j */
    private long f17393j;

    /* renamed from: k */
    private boolean f17394k;

    /* renamed from: com.google.android.exoplayer2.upstream.j$a */
    /* loaded from: classes.dex */
    public static class C4512a extends IOException {
        public C4512a(IOException iOException) {
            super(iOException);
        }
    }

    public C4511j(Context context) {
        super(false);
        this.f17389f = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        try {
            Uri uri = c4558r.f17528a;
            this.f17390g = uri;
            mo15755r(c4558r);
            AssetFileDescriptor openAssetFileDescriptor = this.f17389f.openAssetFileDescriptor(uri, "r");
            this.f17391h = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(valueOf.length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(valueOf);
                throw new FileNotFoundException(sb.toString());
            }
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f17392i = fileInputStream;
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(c4558r.f17534g + startOffset) - startOffset;
            if (skip != c4558r.f17534g) {
                throw new EOFException();
            }
            long j = c4558r.f17535h;
            if (j != -1) {
                this.f17393j = j;
            } else {
                long length = openAssetFileDescriptor.getLength();
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f17393j = -1L;
                    } else {
                        long position = size - channel.position();
                        this.f17393j = position;
                        if (position < 0) {
                            throw new EOFException();
                        }
                    }
                } else {
                    long j2 = length - skip;
                    this.f17393j = j2;
                    if (j2 < 0) {
                        throw new EOFException();
                    }
                }
            }
            this.f17394k = true;
            mo15756s(c4558r);
            return this.f17393j;
        } catch (IOException e) {
            throw new C4512a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17390g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f17392i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f17392i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17391h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f17391h = null;
                        if (this.f17394k) {
                            this.f17394k = false;
                            mo15754q();
                        }
                    }
                } catch (IOException e) {
                    throw new C4512a(e);
                }
            } catch (IOException e2) {
                throw new C4512a(e2);
            }
        } catch (Throwable th) {
            this.f17392i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17391h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17391h = null;
                    if (this.f17394k) {
                        this.f17394k = false;
                        mo15754q();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C4512a(e3);
                }
            } finally {
                this.f17391h = null;
                if (this.f17394k) {
                    this.f17394k = false;
                    mo15754q();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17390g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17393j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4512a(e);
            }
        }
        int read = ((FileInputStream) C2458p0.m11962i(this.f17392i)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17393j != -1) {
                throw new C4512a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17393j;
        if (j2 != -1) {
            this.f17393j = j2 - read;
        }
        mo15753p(read);
        return read;
    }
}
