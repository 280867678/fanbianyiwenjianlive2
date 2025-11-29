package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.o60;
import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.z50;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes5.dex */
public final class a50 implements Closeable, Flushable {
    public int OooO;
    public final q60 OooO0Oo;
    public int OooO0o;
    public final o60 OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public int OooOO0;

    /* loaded from: classes5.dex */
    public class OooO00o implements q60 {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.q60
        public void OooO00o() {
            a50.this.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.q60
        public void OooO0O0(n60 n60Var) {
            a50.this.OooOO0o(n60Var);
        }

        @Override // com.google.android.exoplayer2.util.q60
        public void OooO0OO(z50 z50Var) throws IOException {
            a50.this.OooO0oo(z50Var);
        }

        @Override // com.google.android.exoplayer2.util.q60
        @Nullable
        public m60 OooO0Oo(b60 b60Var) throws IOException {
            return a50.this.OooO0Oo(b60Var);
        }

        @Override // com.google.android.exoplayer2.util.q60
        public void OooO0o(b60 b60Var, b60 b60Var2) {
            a50.this.OooOOO0(b60Var, b60Var2);
        }

        @Override // com.google.android.exoplayer2.util.q60
        @Nullable
        public b60 OooO0o0(z50 z50Var) throws IOException {
            return a50.this.OooO0O0(z50Var);
        }
    }

    /* loaded from: classes5.dex */
    public final class OooO0O0 implements m60 {
        public final o60.OooO0OO OooO00o;
        public Sink OooO0O0;
        public Sink OooO0OO;
        public boolean OooO0Oo;

        /* loaded from: classes5.dex */
        public class OooO00o extends ForwardingSink {
            public final /* synthetic */ a50 OooO0Oo;
            public final /* synthetic */ o60.OooO0OO OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(Sink sink, a50 a50Var, o60.OooO0OO oooO0OO) {
                super(sink);
                this.OooO0Oo = a50Var;
                this.OooO0o0 = oooO0OO;
            }

            @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (a50.this) {
                    if (!OooO0O0.this.OooO0Oo) {
                        OooO0O0.this.OooO0Oo = true;
                        a50.this.OooO0o++;
                        super.close();
                        this.OooO0o0.OooO0O0();
                    }
                }
            }
        }

        public OooO0O0(o60.OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
            Sink OooO0Oo = oooO0OO.OooO0Oo(1);
            this.OooO0O0 = OooO0Oo;
            this.OooO0OO = new OooO00o(OooO0Oo, a50.this, oooO0OO);
        }

        @Override // com.google.android.exoplayer2.util.m60
        public void OooO00o() {
            synchronized (a50.this) {
                if (!this.OooO0Oo) {
                    this.OooO0Oo = true;
                    a50.this.OooO0oO++;
                    j60.OooO0o(this.OooO0O0);
                    try {
                        this.OooO00o.OooO00o();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.m60
        public Sink OooO0O0() {
            return this.OooO0OO;
        }
    }

    /* loaded from: classes5.dex */
    public static class OooO0OO extends c60 {
        public final BufferedSource OooO0o;
        public final o60.OooO OooO0o0;
        @Nullable
        public final String OooO0oO;
        @Nullable
        public final String OooO0oo;

        /* loaded from: classes5.dex */
        public class OooO00o extends ForwardingSource {
            public final /* synthetic */ o60.OooO OooO0Oo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(Source source, o60.OooO oooO) {
                super(source);
                this.OooO0Oo = oooO;
            }

            @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.OooO0Oo.close();
                super.close();
            }
        }

        public OooO0OO(o60.OooO oooO, String str, String str2) {
            this.OooO0o0 = oooO;
            this.OooO0oO = str;
            this.OooO0oo = str2;
            this.OooO0o = Okio.buffer(new OooO00o(oooO.OooO0O0(1), oooO));
        }

        @Override // com.google.android.exoplayer2.util.c60
        public long OooO0oo() {
            try {
                if (this.OooO0oo != null) {
                    return Long.parseLong(this.OooO0oo);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.google.android.exoplayer2.util.c60
        public u50 OooOO0() {
            String str = this.OooO0oO;
            if (str != null) {
                return u50.OooO0Oo(str);
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.util.c60
        public BufferedSource OooOOOO() {
            return this.OooO0o;
        }
    }

    public a50(File file, long j) {
        this(file, j, c80.OooO00o);
    }

    public static String OooO0OO(s50 s50Var) {
        return ByteString.encodeUtf8(s50Var.toString()).md5().hex();
    }

    public static int OooO0o0(BufferedSource bufferedSource) throws IOException {
        try {
            long readDecimalLong = bufferedSource.readDecimalLong();
            String readUtf8LineStrict = bufferedSource.readUtf8LineStrict();
            if (readDecimalLong >= 0 && readDecimalLong <= 2147483647L && readUtf8LineStrict.isEmpty()) {
                return (int) readDecimalLong;
            }
            throw new IOException("expected an int but was \"" + readDecimalLong + readUtf8LineStrict + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    public final void OooO00o(@Nullable o60.OooO0OO oooO0OO) {
        if (oooO0OO != null) {
            try {
                oooO0OO.OooO00o();
            } catch (IOException unused) {
            }
        }
    }

    @Nullable
    public b60 OooO0O0(z50 z50Var) {
        try {
            o60.OooO OooOO0o = this.OooO0o0.OooOO0o(OooO0OO(z50Var.OooOO0()));
            if (OooOO0o == null) {
                return null;
            }
            try {
                OooO0o oooO0o = new OooO0o(OooOO0o.OooO0O0(0));
                b60 OooO0Oo = oooO0o.OooO0Oo(OooOO0o);
                if (oooO0o.OooO0O0(z50Var, OooO0Oo)) {
                    return OooO0Oo;
                }
                j60.OooO0o(OooO0Oo.OooO00o());
                return null;
            } catch (IOException unused) {
                j60.OooO0o(OooOO0o);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Nullable
    public m60 OooO0Oo(b60 b60Var) {
        o60.OooO0OO oooO0OO;
        String OooO0oO = b60Var.OooOOo().OooO0oO();
        if (h70.OooO00o(b60Var.OooOOo().OooO0oO())) {
            try {
                OooO0oo(b60Var.OooOOo());
            } catch (IOException unused) {
            }
            return null;
        } else if (!OooO0oO.equals("GET") || g70.OooO0o0(b60Var)) {
            return null;
        } else {
            OooO0o oooO0o = new OooO0o(b60Var);
            try {
                oooO0OO = this.OooO0o0.OooO0oo(OooO0OO(b60Var.OooOOo().OooOO0()));
                if (oooO0OO == null) {
                    return null;
                }
                try {
                    oooO0o.OooO0o(oooO0OO);
                    return new OooO0O0(oooO0OO);
                } catch (IOException unused2) {
                    OooO00o(oooO0OO);
                    return null;
                }
            } catch (IOException unused3) {
                oooO0OO = null;
            }
        }
    }

    public void OooO0oo(z50 z50Var) throws IOException {
        this.OooO0o0.OooOo00(OooO0OO(z50Var.OooOO0()));
    }

    public synchronized void OooOO0() {
        this.OooO++;
    }

    public synchronized void OooOO0o(n60 n60Var) {
        this.OooOO0++;
        if (n60Var.OooO00o != null) {
            this.OooO0oo++;
        } else if (n60Var.OooO0O0 != null) {
            this.OooO++;
        }
    }

    public void OooOOO0(b60 b60Var, b60 b60Var2) {
        o60.OooO0OO oooO0OO;
        OooO0o oooO0o = new OooO0o(b60Var2);
        try {
            oooO0OO = ((OooO0OO) b60Var.OooO00o()).OooO0o0.OooO00o();
            if (oooO0OO != null) {
                try {
                    oooO0o.OooO0o(oooO0OO);
                    oooO0OO.OooO0O0();
                } catch (IOException unused) {
                    OooO00o(oooO0OO);
                }
            }
        } catch (IOException unused2) {
            oooO0OO = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooO0o0.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.OooO0o0.flush();
    }

    public a50(File file, long j, c80 c80Var) {
        this.OooO0Oo = new OooO00o();
        this.OooO0o0 = o60.OooO0Oo(c80Var, file, 201105, 2, j);
    }

    /* loaded from: classes5.dex */
    public static final class OooO0o {
        public static final String OooOO0O = i80.OooOOO0().OooOOO() + "-Sent-Millis";
        public static final String OooOO0o = i80.OooOOO0().OooOOO() + "-Received-Millis";
        public final long OooO;
        public final String OooO00o;
        public final r50 OooO0O0;
        public final String OooO0OO;
        public final x50 OooO0Oo;
        public final String OooO0o;
        public final int OooO0o0;
        public final r50 OooO0oO;
        @Nullable
        public final q50 OooO0oo;
        public final long OooOO0;

        public OooO0o(Source source) throws IOException {
            e60 e60Var;
            try {
                BufferedSource buffer = Okio.buffer(source);
                this.OooO00o = buffer.readUtf8LineStrict();
                this.OooO0OO = buffer.readUtf8LineStrict();
                r50.OooO00o oooO00o = new r50.OooO00o();
                int OooO0o0 = a50.OooO0o0(buffer);
                for (int i = 0; i < OooO0o0; i++) {
                    oooO00o.OooO0O0(buffer.readUtf8LineStrict());
                }
                this.OooO0O0 = oooO00o.OooO0Oo();
                m70 OooO00o = m70.OooO00o(buffer.readUtf8LineStrict());
                this.OooO0Oo = OooO00o.OooO00o;
                this.OooO0o0 = OooO00o.OooO0O0;
                this.OooO0o = OooO00o.OooO0OO;
                r50.OooO00o oooO00o2 = new r50.OooO00o();
                int OooO0o02 = a50.OooO0o0(buffer);
                for (int i2 = 0; i2 < OooO0o02; i2++) {
                    oooO00o2.OooO0O0(buffer.readUtf8LineStrict());
                }
                String OooO0o03 = oooO00o2.OooO0o0(OooOO0O);
                String OooO0o04 = oooO00o2.OooO0o0(OooOO0o);
                oooO00o2.OooO0o(OooOO0O);
                oooO00o2.OooO0o(OooOO0o);
                long j = 0;
                this.OooO = OooO0o03 != null ? Long.parseLong(OooO0o03) : 0L;
                this.OooOO0 = OooO0o04 != null ? Long.parseLong(OooO0o04) : j;
                this.OooO0oO = oooO00o2.OooO0Oo();
                if (OooO00o()) {
                    String readUtf8LineStrict = buffer.readUtf8LineStrict();
                    if (readUtf8LineStrict.length() <= 0) {
                        f50 OooO00o2 = f50.OooO00o(buffer.readUtf8LineStrict());
                        List<Certificate> OooO0OO = OooO0OO(buffer);
                        List<Certificate> OooO0OO2 = OooO0OO(buffer);
                        if (!buffer.exhausted()) {
                            e60Var = e60.OooO00o(buffer.readUtf8LineStrict());
                        } else {
                            e60Var = e60.SSL_3_0;
                        }
                        this.OooO0oo = q50.OooO0OO(e60Var, OooO00o2, OooO0OO, OooO0OO2);
                    } else {
                        throw new IOException("expected \"\" but was \"" + readUtf8LineStrict + "\"");
                    }
                } else {
                    this.OooO0oo = null;
                }
            } finally {
                source.close();
            }
        }

        public final boolean OooO00o() {
            return this.OooO00o.startsWith("https://");
        }

        public boolean OooO0O0(z50 z50Var, b60 b60Var) {
            return this.OooO00o.equals(z50Var.OooOO0().toString()) && this.OooO0OO.equals(z50Var.OooO0oO()) && g70.OooOOOO(b60Var, this.OooO0O0, z50Var);
        }

        public final List<Certificate> OooO0OO(BufferedSource bufferedSource) throws IOException {
            int OooO0o0 = a50.OooO0o0(bufferedSource);
            if (OooO0o0 == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(OooO0o0);
                for (int i = 0; i < OooO0o0; i++) {
                    String readUtf8LineStrict = bufferedSource.readUtf8LineStrict();
                    Buffer buffer = new Buffer();
                    buffer.write(ByteString.decodeBase64(readUtf8LineStrict));
                    arrayList.add(certificateFactory.generateCertificate(buffer.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        public b60 OooO0Oo(o60.OooO oooO) {
            String OooO0OO = this.OooO0oO.OooO0OO("Content-Type");
            String OooO0OO2 = this.OooO0oO.OooO0OO("Content-Length");
            z50.OooO00o oooO00o = new z50.OooO00o();
            oooO00o.OooO(this.OooO00o);
            oooO00o.OooO0o0(this.OooO0OO, null);
            oooO00o.OooO0Oo(this.OooO0O0);
            z50 OooO0O0 = oooO00o.OooO0O0();
            b60.OooO00o oooO00o2 = new b60.OooO00o();
            oooO00o2.OooOOo0(OooO0O0);
            oooO00o2.OooOOOO(this.OooO0Oo);
            oooO00o2.OooO0oO(this.OooO0o0);
            oooO00o2.OooOO0o(this.OooO0o);
            oooO00o2.OooOO0(this.OooO0oO);
            oooO00o2.OooO0O0(new OooO0OO(oooO, OooO0OO, OooO0OO2));
            oooO00o2.OooO0oo(this.OooO0oo);
            oooO00o2.OooOOo(this.OooO);
            oooO00o2.OooOOOo(this.OooOO0);
            return oooO00o2.OooO0OO();
        }

        public void OooO0o(o60.OooO0OO oooO0OO) throws IOException {
            BufferedSink buffer = Okio.buffer(oooO0OO.OooO0Oo(0));
            buffer.writeUtf8(this.OooO00o).writeByte(10);
            buffer.writeUtf8(this.OooO0OO).writeByte(10);
            buffer.writeDecimalLong(this.OooO0O0.OooO0oo()).writeByte(10);
            int OooO0oo = this.OooO0O0.OooO0oo();
            for (int i = 0; i < OooO0oo; i++) {
                buffer.writeUtf8(this.OooO0O0.OooO0o0(i)).writeUtf8(": ").writeUtf8(this.OooO0O0.OooO(i)).writeByte(10);
            }
            buffer.writeUtf8(new m70(this.OooO0Oo, this.OooO0o0, this.OooO0o).toString()).writeByte(10);
            buffer.writeDecimalLong(this.OooO0oO.OooO0oo() + 2).writeByte(10);
            int OooO0oo2 = this.OooO0oO.OooO0oo();
            for (int i2 = 0; i2 < OooO0oo2; i2++) {
                buffer.writeUtf8(this.OooO0oO.OooO0o0(i2)).writeUtf8(": ").writeUtf8(this.OooO0oO.OooO(i2)).writeByte(10);
            }
            buffer.writeUtf8(OooOO0O).writeUtf8(": ").writeDecimalLong(this.OooO).writeByte(10);
            buffer.writeUtf8(OooOO0o).writeUtf8(": ").writeDecimalLong(this.OooOO0).writeByte(10);
            if (OooO00o()) {
                buffer.writeByte(10);
                buffer.writeUtf8(this.OooO0oo.OooO00o().OooO0Oo()).writeByte(10);
                OooO0o0(buffer, this.OooO0oo.OooO0o());
                OooO0o0(buffer, this.OooO0oo.OooO0Oo());
                buffer.writeUtf8(this.OooO0oo.OooO0oO().OooO0OO()).writeByte(10);
            }
            buffer.close();
        }

        public final void OooO0o0(BufferedSink bufferedSink, List<Certificate> list) throws IOException {
            try {
                bufferedSink.writeDecimalLong(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bufferedSink.writeUtf8(ByteString.m12of(list.get(i).getEncoded()).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public OooO0o(b60 b60Var) {
            this.OooO00o = b60Var.OooOOo().OooOO0().toString();
            this.OooO0O0 = g70.OooOOO(b60Var);
            this.OooO0OO = b60Var.OooOOo().OooO0oO();
            this.OooO0Oo = b60Var.OooOOOo();
            this.OooO0o0 = b60Var.OooO0OO();
            this.OooO0o = b60Var.OooOO0o();
            this.OooO0oO = b60Var.OooOO0();
            this.OooO0oo = b60Var.OooO0Oo();
            this.OooO = b60Var.OooOOoo();
            this.OooOO0 = b60Var.OooOOo0();
        }
    }
}
