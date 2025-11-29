package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends AbstractC4509i {

    /* renamed from: f */
    private final Resources f17310f;

    /* renamed from: g */
    private final String f17311g;

    /* renamed from: h */
    private Uri f17312h;

    /* renamed from: i */
    private AssetFileDescriptor f17313i;

    /* renamed from: j */
    private InputStream f17314j;

    /* renamed from: k */
    private long f17315k;

    /* renamed from: l */
    private boolean f17316l;

    /* renamed from: com.google.android.exoplayer2.upstream.RawResourceDataSource$a */
    /* loaded from: classes.dex */
    public static class C4468a extends IOException {
        public C4468a(IOException iOException) {
            super(iOException);
        }

        public C4468a(String str) {
            super(str);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f17310f = context.getResources();
        this.f17311g = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        int parseInt;
        Uri uri = c4558r.f17528a;
        this.f17312h = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) C2427f.m11766e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                parseInt = Integer.parseInt((String) C2427f.m11766e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new C4468a("Resource identifier must be an integer.");
            }
        } else if (!TextUtils.equals("android.resource", uri.getScheme())) {
            throw new C4468a("URI must either use scheme rawresource or android.resource");
        } else {
            String str = (String) C2427f.m11766e(uri.getPath());
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            String host = uri.getHost();
            String valueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(":"));
            String valueOf2 = String.valueOf(str);
            parseInt = this.f17310f.getIdentifier(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), "raw", this.f17311g);
            if (parseInt == 0) {
                throw new C4468a("Resource not found.");
            }
        }
        mo15755r(c4558r);
        AssetFileDescriptor openRawResourceFd = this.f17310f.openRawResourceFd(parseInt);
        this.f17313i = openRawResourceFd;
        if (openRawResourceFd == null) {
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf3.length() + 24);
            sb.append("Resource is compressed: ");
            sb.append(valueOf3);
            throw new C4468a(sb.toString());
        }
        FileInputStream fileInputStream = new FileInputStream(openRawResourceFd.getFileDescriptor());
        this.f17314j = fileInputStream;
        try {
            fileInputStream.skip(openRawResourceFd.getStartOffset());
            if (fileInputStream.skip(c4558r.f17534g) < c4558r.f17534g) {
                throw new EOFException();
            }
            long j = c4558r.f17535h;
            long j2 = -1;
            if (j != -1) {
                this.f17315k = j;
            } else {
                long length = openRawResourceFd.getLength();
                if (length != -1) {
                    j2 = length - c4558r.f17534g;
                }
                this.f17315k = j2;
            }
            this.f17316l = true;
            mo15756s(c4558r);
            return this.f17315k;
        } catch (IOException e) {
            throw new C4468a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        this.f17312h = null;
        try {
            try {
                InputStream inputStream = this.f17314j;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f17314j = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17313i;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f17313i = null;
                        if (this.f17316l) {
                            this.f17316l = false;
                            mo15754q();
                        }
                    }
                } catch (IOException e) {
                    throw new C4468a(e);
                }
            } catch (IOException e2) {
                throw new C4468a(e2);
            }
        } catch (Throwable th) {
            this.f17314j = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17313i;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17313i = null;
                    if (this.f17316l) {
                        this.f17316l = false;
                        mo15754q();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C4468a(e3);
                }
            } finally {
                this.f17313i = null;
                if (this.f17316l) {
                    this.f17316l = false;
                    mo15754q();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return this.f17312h;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17315k;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4468a(e);
            }
        }
        int read = ((InputStream) C2458p0.m11962i(this.f17314j)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17315k != -1) {
                throw new C4468a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17315k;
        if (j2 != -1) {
            this.f17315k = j2 - read;
        }
        mo15753p(read);
        return read;
    }
}
