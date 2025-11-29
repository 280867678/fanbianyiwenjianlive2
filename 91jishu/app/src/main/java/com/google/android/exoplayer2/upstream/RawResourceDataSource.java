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
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends AbstractC4531i {

    /* renamed from: f */
    private final Resources f17323f;

    /* renamed from: g */
    private final String f17324g;

    /* renamed from: h */
    private Uri f17325h;

    /* renamed from: i */
    private AssetFileDescriptor f17326i;

    /* renamed from: j */
    private InputStream f17327j;

    /* renamed from: k */
    private long f17328k;

    /* renamed from: l */
    private boolean f17329l;

    /* renamed from: com.google.android.exoplayer2.upstream.RawResourceDataSource$a */
    /* loaded from: classes.dex */
    public static class C4490a extends IOException {
        public C4490a(IOException iOException) {
            super(iOException);
        }

        public C4490a(String str) {
            super(str);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f17323f = context.getResources();
        this.f17324g = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        int parseInt;
        Uri uri = c4580r.f17541a;
        this.f17325h = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) C2445f.m17560e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                parseInt = Integer.parseInt((String) C2445f.m17560e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new C4490a("Resource identifier must be an integer.");
            }
        } else if (!TextUtils.equals("android.resource", uri.getScheme())) {
            throw new C4490a("URI must either use scheme rawresource or android.resource");
        } else {
            String str = (String) C2445f.m17560e(uri.getPath());
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            String host = uri.getHost();
            String valueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(":"));
            String valueOf2 = String.valueOf(str);
            parseInt = this.f17323f.getIdentifier(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), "raw", this.f17324g);
            if (parseInt == 0) {
                throw new C4490a("Resource not found.");
            }
        }
        m11190r(c4580r);
        AssetFileDescriptor openRawResourceFd = this.f17323f.openRawResourceFd(parseInt);
        this.f17326i = openRawResourceFd;
        if (openRawResourceFd == null) {
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf3.length() + 24);
            sb.append("Resource is compressed: ");
            sb.append(valueOf3);
            throw new C4490a(sb.toString());
        }
        FileInputStream fileInputStream = new FileInputStream(openRawResourceFd.getFileDescriptor());
        this.f17327j = fileInputStream;
        try {
            fileInputStream.skip(openRawResourceFd.getStartOffset());
            if (fileInputStream.skip(c4580r.f17547g) < c4580r.f17547g) {
                throw new EOFException();
            }
            long j = c4580r.f17548h;
            long j2 = -1;
            if (j != -1) {
                this.f17328k = j;
            } else {
                long length = openRawResourceFd.getLength();
                if (length != -1) {
                    j2 = length - c4580r.f17547g;
                }
                this.f17328k = j2;
            }
            this.f17329l = true;
            m11189s(c4580r);
            return this.f17328k;
        } catch (IOException e) {
            throw new C4490a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        this.f17325h = null;
        try {
            try {
                InputStream inputStream = this.f17327j;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f17327j = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17326i;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f17326i = null;
                        if (this.f17329l) {
                            this.f17329l = false;
                            m11191q();
                        }
                    }
                } catch (IOException e) {
                    throw new C4490a(e);
                }
            } catch (IOException e2) {
                throw new C4490a(e2);
            }
        } catch (Throwable th) {
            this.f17327j = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17326i;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17326i = null;
                    if (this.f17329l) {
                        this.f17329l = false;
                        m11191q();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C4490a(e3);
                }
            } finally {
                this.f17326i = null;
                if (this.f17329l) {
                    this.f17329l = false;
                    m11191q();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return this.f17325h;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17328k;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4490a(e);
            }
        }
        int read = ((InputStream) C2476p0.m17387i(this.f17327j)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17328k != -1) {
                throw new C4490a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17328k;
        if (j2 != -1) {
            this.f17328k = j2 - read;
        }
        m11192p(read);
        return read;
    }
}
