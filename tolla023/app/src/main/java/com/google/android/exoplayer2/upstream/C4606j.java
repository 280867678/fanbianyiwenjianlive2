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
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.upstream.j */
/* loaded from: classes.dex */
public final class C4606j extends AbstractC4604i {

    /* renamed from: f */
    private final ContentResolver f17575f;

    /* renamed from: g */
    private Uri f17576g;

    /* renamed from: h */
    private AssetFileDescriptor f17577h;

    /* renamed from: i */
    private FileInputStream f17578i;

    /* renamed from: j */
    private long f17579j;

    /* renamed from: k */
    private boolean f17580k;

    /* renamed from: com.google.android.exoplayer2.upstream.j$a */
    /* loaded from: classes.dex */
    public static class C4607a extends IOException {
        public C4607a(IOException iOException) {
            super(iOException);
        }
    }

    public C4606j(Context context) {
        super(false);
        this.f17575f = context.getContentResolver();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        try {
            Uri uri = c4653r.f17714a;
            this.f17576g = uri;
            m12100r(c4653r);
            AssetFileDescriptor openAssetFileDescriptor = this.f17575f.openAssetFileDescriptor(uri, "r");
            this.f17577h = openAssetFileDescriptor;
            if (openAssetFileDescriptor == null) {
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(valueOf.length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(valueOf);
                throw new FileNotFoundException(sb.toString());
            }
            FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            this.f17578i = fileInputStream;
            long startOffset = openAssetFileDescriptor.getStartOffset();
            long skip = fileInputStream.skip(c4653r.f17720g + startOffset) - startOffset;
            if (skip != c4653r.f17720g) {
                throw new EOFException();
            }
            long j = c4653r.f17721h;
            if (j != -1) {
                this.f17579j = j;
            } else {
                long length = openAssetFileDescriptor.getLength();
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f17579j = -1L;
                    } else {
                        long position = size - channel.position();
                        this.f17579j = position;
                        if (position < 0) {
                            throw new EOFException();
                        }
                    }
                } else {
                    long j2 = length - skip;
                    this.f17579j = j2;
                    if (j2 < 0) {
                        throw new EOFException();
                    }
                }
            }
            this.f17580k = true;
            m12099s(c4653r);
            return this.f17579j;
        } catch (IOException e) {
            throw new C4607a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17576g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f17578i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f17578i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17577h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f17577h = null;
                        if (this.f17580k) {
                            this.f17580k = false;
                            m12101q();
                        }
                    }
                } catch (IOException e) {
                    throw new C4607a(e);
                }
            } catch (IOException e2) {
                throw new C4607a(e2);
            }
        } catch (Throwable th) {
            this.f17578i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17577h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17577h = null;
                    if (this.f17580k) {
                        this.f17580k = false;
                        m12101q();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C4607a(e3);
                }
            } finally {
                this.f17577h = null;
                if (this.f17580k) {
                    this.f17580k = false;
                    m12101q();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17576g;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17579j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4607a(e);
            }
        }
        int read = ((FileInputStream) C2500p0.m18394i(this.f17578i)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17579j != -1) {
                throw new C4607a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17579j;
        if (j2 != -1) {
            this.f17579j = j2 - read;
        }
        m12102p(read);
        return read;
    }
}
