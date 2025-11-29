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
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends AbstractC4604i {

    /* renamed from: f */
    private final Resources f17496f;

    /* renamed from: g */
    private final String f17497g;

    /* renamed from: h */
    private Uri f17498h;

    /* renamed from: i */
    private AssetFileDescriptor f17499i;

    /* renamed from: j */
    private InputStream f17500j;

    /* renamed from: k */
    private long f17501k;

    /* renamed from: l */
    private boolean f17502l;

    /* renamed from: com.google.android.exoplayer2.upstream.RawResourceDataSource$a */
    /* loaded from: classes.dex */
    public static class C4563a extends IOException {
        public C4563a(IOException iOException) {
            super(iOException);
        }

        public C4563a(String str) {
            super(str);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f17496f = context.getResources();
        this.f17497g = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        int parseInt;
        Uri uri = c4653r.f17714a;
        this.f17498h = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) C2469f.m18567e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                parseInt = Integer.parseInt((String) C2469f.m18567e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new C4563a("Resource identifier must be an integer.");
            }
        } else if (!TextUtils.equals("android.resource", uri.getScheme())) {
            throw new C4563a("URI must either use scheme rawresource or android.resource");
        } else {
            String str = (String) C2469f.m18567e(uri.getPath());
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            String host = uri.getHost();
            String valueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(":"));
            String valueOf2 = String.valueOf(str);
            parseInt = this.f17496f.getIdentifier(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), "raw", this.f17497g);
            if (parseInt == 0) {
                throw new C4563a("Resource not found.");
            }
        }
        m12100r(c4653r);
        AssetFileDescriptor openRawResourceFd = this.f17496f.openRawResourceFd(parseInt);
        this.f17499i = openRawResourceFd;
        if (openRawResourceFd == null) {
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(valueOf3.length() + 24);
            sb.append("Resource is compressed: ");
            sb.append(valueOf3);
            throw new C4563a(sb.toString());
        }
        FileInputStream fileInputStream = new FileInputStream(openRawResourceFd.getFileDescriptor());
        this.f17500j = fileInputStream;
        try {
            fileInputStream.skip(openRawResourceFd.getStartOffset());
            if (fileInputStream.skip(c4653r.f17720g) < c4653r.f17720g) {
                throw new EOFException();
            }
            long j = c4653r.f17721h;
            long j2 = -1;
            if (j != -1) {
                this.f17501k = j;
            } else {
                long length = openRawResourceFd.getLength();
                if (length != -1) {
                    j2 = length - c4653r.f17720g;
                }
                this.f17501k = j2;
            }
            this.f17502l = true;
            m12099s(c4653r);
            return this.f17501k;
        } catch (IOException e) {
            throw new C4563a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        this.f17498h = null;
        try {
            try {
                InputStream inputStream = this.f17500j;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f17500j = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f17499i;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f17499i = null;
                        if (this.f17502l) {
                            this.f17502l = false;
                            m12101q();
                        }
                    }
                } catch (IOException e) {
                    throw new C4563a(e);
                }
            } catch (IOException e2) {
                throw new C4563a(e2);
            }
        } catch (Throwable th) {
            this.f17500j = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f17499i;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f17499i = null;
                    if (this.f17502l) {
                        this.f17502l = false;
                        m12101q();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C4563a(e3);
                }
            } finally {
                this.f17499i = null;
                if (this.f17502l) {
                    this.f17502l = false;
                    m12101q();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return this.f17498h;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17501k;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C4563a(e);
            }
        }
        int read = ((InputStream) C2500p0.m18394i(this.f17500j)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17501k != -1) {
                throw new C4563a(new EOFException());
            }
            return -1;
        }
        long j2 = this.f17501k;
        if (j2 != -1) {
            this.f17501k = j2 - read;
        }
        m12102p(read);
        return read;
    }
}
