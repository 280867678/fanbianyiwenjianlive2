package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.t50;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;

/* loaded from: classes6.dex */
public final class p80 implements t50 {
    public static final Charset OooO0OO = Charset.forName("UTF-8");
    public final OooO0O0 OooO00o;
    public volatile OooO00o OooO0O0;

    /* loaded from: classes6.dex */
    public enum OooO00o {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    /* loaded from: classes6.dex */
    public interface OooO0O0 {
        public static final OooO0O0 OooO00o = new OooO00o();

        /* loaded from: classes6.dex */
        public class OooO00o implements OooO0O0 {
            @Override // com.google.android.exoplayer2.util.p80.OooO0O0
            public void OooO00o(String str) {
                i80.OooOOO0().OooOo0(4, str, null);
            }
        }

        void OooO00o(String str);
    }

    public p80() {
        this(OooO0O0.OooO00o);
    }

    public static boolean OooO0OO(Buffer buffer) {
        try {
            Buffer buffer2 = new Buffer();
            buffer.copyTo(buffer2, 0L, buffer.size() < 64 ? buffer.size() : 64L);
            for (int i = 0; i < 16; i++) {
                if (buffer2.exhausted()) {
                    return true;
                }
                int readUtf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(readUtf8CodePoint) && !Character.isWhitespace(readUtf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws IOException {
        boolean z;
        long j;
        String str;
        char c;
        Throwable th;
        GzipSource gzipSource;
        boolean z2;
        OooO00o oooO00o2 = this.OooO0O0;
        z50 OooO00o2 = oooO00o.OooO00o();
        if (oooO00o2 == OooO00o.NONE) {
            return oooO00o.OooO0o0(OooO00o2);
        }
        boolean z3 = true;
        boolean z4 = oooO00o2 == OooO00o.BODY;
        boolean z5 = z4 || oooO00o2 == OooO00o.HEADERS;
        a60 OooO00o3 = OooO00o2.OooO00o();
        if (OooO00o3 == null) {
            z3 = false;
        }
        g50 OooO0O02 = oooO00o.OooO0O0();
        StringBuilder sb = new StringBuilder();
        sb.append("--> ");
        sb.append(OooO00o2.OooO0oO());
        sb.append(WebvttCueParser.CHAR_SPACE);
        sb.append(OooO00o2.OooOO0());
        sb.append(OooO0O02 != null ? " " + OooO0O02.OooO00o() : "");
        String sb2 = sb.toString();
        if (!z5 && z3) {
            sb2 = sb2 + " (" + OooO00o3.OooO00o() + "-byte body)";
        }
        this.OooO00o.OooO00o(sb2);
        if (z5) {
            if (z3) {
                if (OooO00o3.OooO0O0() != null) {
                    this.OooO00o.OooO00o("Content-Type: " + OooO00o3.OooO0O0());
                }
                if (OooO00o3.OooO00o() != -1) {
                    this.OooO00o.OooO00o("Content-Length: " + OooO00o3.OooO00o());
                }
            }
            r50 OooO0o0 = OooO00o2.OooO0o0();
            int OooO0oo = OooO0o0.OooO0oo();
            int i = 0;
            while (i < OooO0oo) {
                String OooO0o02 = OooO0o0.OooO0o0(i);
                OooO0oo = OooO0oo;
                if ("Content-Type".equalsIgnoreCase(OooO0o02) || "Content-Length".equalsIgnoreCase(OooO0o02)) {
                    z2 = z5;
                } else {
                    z2 = z5;
                    this.OooO00o.OooO00o(OooO0o02 + ": " + OooO0o0.OooO(i));
                }
                i++;
                z5 = z2;
            }
            z = z5;
            if (!z4 || !z3) {
                this.OooO00o.OooO00o("--> END " + OooO00o2.OooO0oO());
            } else if (OooO0O0(OooO00o2.OooO0o0())) {
                this.OooO00o.OooO00o("--> END " + OooO00o2.OooO0oO() + " (encoded body omitted)");
            } else {
                Buffer buffer = new Buffer();
                OooO00o3.OooO(buffer);
                Charset charset = OooO0OO;
                u50 OooO0O03 = OooO00o3.OooO0O0();
                if (OooO0O03 != null) {
                    charset = OooO0O03.OooO0O0(OooO0OO);
                }
                this.OooO00o.OooO00o("");
                if (OooO0OO(buffer)) {
                    this.OooO00o.OooO00o(buffer.readString(charset));
                    this.OooO00o.OooO00o("--> END " + OooO00o2.OooO0oO() + " (" + OooO00o3.OooO00o() + "-byte body)");
                } else {
                    this.OooO00o.OooO00o("--> END " + OooO00o2.OooO0oO() + " (binary " + OooO00o3.OooO00o() + "-byte body omitted)");
                }
            }
        } else {
            z = z5;
        }
        long nanoTime = System.nanoTime();
        try {
            b60 OooO0o03 = oooO00o.OooO0o0(OooO00o2);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            c60 OooO00o4 = OooO0o03.OooO00o();
            long OooO0oo2 = OooO00o4.OooO0oo();
            String str2 = OooO0oo2 != -1 ? OooO0oo2 + "-byte" : "unknown-length";
            OooO0O0 oooO0O0 = this.OooO00o;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("<-- ");
            sb3.append(OooO0o03.OooO0OO());
            if (OooO0o03.OooOO0o().isEmpty()) {
                j = OooO0oo2;
                str = "";
                c = WebvttCueParser.CHAR_SPACE;
            } else {
                StringBuilder sb4 = new StringBuilder();
                j = OooO0oo2;
                c = WebvttCueParser.CHAR_SPACE;
                sb4.append(WebvttCueParser.CHAR_SPACE);
                sb4.append(OooO0o03.OooOO0o());
                str = sb4.toString();
            }
            sb3.append(str);
            sb3.append(c);
            sb3.append(OooO0o03.OooOOo().OooOO0());
            sb3.append(" (");
            sb3.append(millis);
            sb3.append("ms");
            sb3.append(!z ? ", " + str2 + " body" : "");
            sb3.append(')');
            oooO0O0.OooO00o(sb3.toString());
            if (z) {
                r50 OooOO0 = OooO0o03.OooOO0();
                int OooO0oo3 = OooOO0.OooO0oo();
                for (int i2 = 0; i2 < OooO0oo3; i2++) {
                    this.OooO00o.OooO00o(OooOO0.OooO0o0(i2) + ": " + OooOO0.OooO(i2));
                }
                if (!z4 || !g70.OooO0OO(OooO0o03)) {
                    this.OooO00o.OooO00o("<-- END HTTP");
                } else if (OooO0O0(OooO0o03.OooOO0())) {
                    this.OooO00o.OooO00o("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource OooOOOO = OooO00o4.OooOOOO();
                    OooOOOO.request(Long.MAX_VALUE);
                    Buffer buffer2 = OooOOOO.buffer();
                    Long l = null;
                    GzipSource gzipSource2 = null;
                    if ("gzip".equalsIgnoreCase(OooOO0.OooO0OO("Content-Encoding"))) {
                        l = Long.valueOf(buffer2.size());
                        try {
                            gzipSource = new GzipSource(buffer2.clone());
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            buffer2 = new Buffer();
                            buffer2.writeAll(gzipSource);
                            gzipSource.close();
                        } catch (Throwable th3) {
                            th = th3;
                            gzipSource2 = gzipSource;
                            if (gzipSource2 != null) {
                                gzipSource2.close();
                            }
                            throw th;
                        }
                    }
                    Charset charset2 = OooO0OO;
                    u50 OooOO02 = OooO00o4.OooOO0();
                    if (OooOO02 != null) {
                        charset2 = OooOO02.OooO0O0(OooO0OO);
                    }
                    if (!OooO0OO(buffer2)) {
                        this.OooO00o.OooO00o("");
                        this.OooO00o.OooO00o("<-- END HTTP (binary " + buffer2.size() + "-byte body omitted)");
                        return OooO0o03;
                    }
                    if (j != 0) {
                        this.OooO00o.OooO00o("");
                        this.OooO00o.OooO00o(buffer2.clone().readString(charset2));
                    }
                    if (l != null) {
                        this.OooO00o.OooO00o("<-- END HTTP (" + buffer2.size() + "-byte, " + l + "-gzipped-byte body)");
                    } else {
                        this.OooO00o.OooO00o("<-- END HTTP (" + buffer2.size() + "-byte body)");
                    }
                }
            }
            return OooO0o03;
        } catch (Exception e) {
            this.OooO00o.OooO00o("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    public final boolean OooO0O0(r50 r50Var) {
        String OooO0OO2 = r50Var.OooO0OO("Content-Encoding");
        return OooO0OO2 != null && !OooO0OO2.equalsIgnoreCase(HlsPlaylistParser.KEYFORMAT_IDENTITY) && !OooO0OO2.equalsIgnoreCase("gzip");
    }

    public p80 OooO0Oo(OooO00o oooO00o) {
        if (oooO00o != null) {
            this.OooO0O0 = oooO00o;
            return this;
        }
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }

    public p80(OooO0O0 oooO0O0) {
        this.OooO0O0 = OooO00o.NONE;
        this.OooO00o = oooO0O0;
    }
}
