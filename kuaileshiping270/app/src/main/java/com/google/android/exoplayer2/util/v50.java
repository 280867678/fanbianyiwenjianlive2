package com.google.android.exoplayer2.util;

import com.bumptech.glide.disklrucache.StrictLineReader;
import com.google.android.exoplayer2.text.cea.Cea608Decoder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes5.dex */
public final class v50 extends a60 {
    public final ByteString OooO00o;
    public final u50 OooO0O0;
    public final List<OooO0O0> OooO0OO;
    public long OooO0Oo = -1;
    public static final u50 OooO0o0 = u50.OooO0OO("multipart/mixed");
    public static final u50 OooO0o = u50.OooO0OO("multipart/form-data");
    public static final byte[] OooO0oO = {58, Cea608Decoder.CTRL_RESUME_CAPTION_LOADING};
    public static final byte[] OooO0oo = {StrictLineReader.f90CR, 10};
    public static final byte[] OooO = {Cea608Decoder.CTRL_CARRIAGE_RETURN, Cea608Decoder.CTRL_CARRIAGE_RETURN};

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public final ByteString OooO00o;
        public u50 OooO0O0;
        public final List<OooO0O0> OooO0OO;

        public OooO00o() {
            this(UUID.randomUUID().toString());
        }

        public OooO00o OooO00o(@Nullable r50 r50Var, a60 a60Var) {
            OooO0O0(OooO0O0.OooO00o(r50Var, a60Var));
            return this;
        }

        public OooO00o OooO0O0(OooO0O0 oooO0O0) {
            if (oooO0O0 != null) {
                this.OooO0OO.add(oooO0O0);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public v50 OooO0OO() {
            if (!this.OooO0OO.isEmpty()) {
                return new v50(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }

        public OooO00o OooO0Oo(u50 u50Var) {
            if (u50Var == null) {
                throw new NullPointerException("type == null");
            } else if (u50Var.OooO0o0().equals("multipart")) {
                this.OooO0O0 = u50Var;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + u50Var);
            }
        }

        public OooO00o(String str) {
            this.OooO0O0 = v50.OooO0o0;
            this.OooO0OO = new ArrayList();
            this.OooO00o = ByteString.encodeUtf8(str);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 {
        @Nullable
        public final r50 OooO00o;
        public final a60 OooO0O0;

        public OooO0O0(@Nullable r50 r50Var, a60 a60Var) {
            this.OooO00o = r50Var;
            this.OooO0O0 = a60Var;
        }

        public static OooO0O0 OooO00o(@Nullable r50 r50Var, a60 a60Var) {
            if (a60Var == null) {
                throw new NullPointerException("body == null");
            } else if (r50Var != null && r50Var.OooO0OO("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (r50Var == null || r50Var.OooO0OO("Content-Length") == null) {
                return new OooO0O0(r50Var, a60Var);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }
    }

    static {
        u50.OooO0OO("multipart/alternative");
        u50.OooO0OO("multipart/digest");
        u50.OooO0OO("multipart/parallel");
    }

    public v50(ByteString byteString, u50 u50Var, List<OooO0O0> list) {
        this.OooO00o = byteString;
        this.OooO0O0 = u50.OooO0OO(u50Var + "; boundary=" + byteString.utf8());
        this.OooO0OO = j60.OooOOoo(list);
    }

    @Override // com.google.android.exoplayer2.util.a60
    public void OooO(BufferedSink bufferedSink) throws IOException {
        OooOO0(bufferedSink, false);
    }

    @Override // com.google.android.exoplayer2.util.a60
    public long OooO00o() throws IOException {
        long j = this.OooO0Oo;
        if (j != -1) {
            return j;
        }
        long OooOO0 = OooOO0(null, true);
        this.OooO0Oo = OooOO0;
        return OooOO0;
    }

    @Override // com.google.android.exoplayer2.util.a60
    public u50 OooO0O0() {
        return this.OooO0O0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long OooOO0(@Nullable BufferedSink bufferedSink, boolean z) throws IOException {
        Buffer buffer;
        if (z) {
            bufferedSink = new Buffer();
            buffer = bufferedSink;
        } else {
            buffer = 0;
        }
        int size = this.OooO0OO.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            OooO0O0 oooO0O0 = this.OooO0OO.get(i);
            r50 r50Var = oooO0O0.OooO00o;
            a60 a60Var = oooO0O0.OooO0O0;
            bufferedSink.write(OooO);
            bufferedSink.write(this.OooO00o);
            bufferedSink.write(OooO0oo);
            if (r50Var != null) {
                int OooO0oo2 = r50Var.OooO0oo();
                for (int i2 = 0; i2 < OooO0oo2; i2++) {
                    bufferedSink.writeUtf8(r50Var.OooO0o0(i2)).write(OooO0oO).writeUtf8(r50Var.OooO(i2)).write(OooO0oo);
                }
            }
            u50 OooO0O02 = a60Var.OooO0O0();
            if (OooO0O02 != null) {
                bufferedSink.writeUtf8("Content-Type: ").writeUtf8(OooO0O02.toString()).write(OooO0oo);
            }
            long OooO00o2 = a60Var.OooO00o();
            if (OooO00o2 != -1) {
                bufferedSink.writeUtf8("Content-Length: ").writeDecimalLong(OooO00o2).write(OooO0oo);
            } else if (z) {
                buffer.clear();
                return -1L;
            }
            bufferedSink.write(OooO0oo);
            if (z) {
                j += OooO00o2;
            } else {
                a60Var.OooO(bufferedSink);
            }
            bufferedSink.write(OooO0oo);
        }
        bufferedSink.write(OooO);
        bufferedSink.write(this.OooO00o);
        bufferedSink.write(OooO);
        bufferedSink.write(OooO0oo);
        if (!z) {
            return j;
        }
        long size2 = j + buffer.size();
        buffer.clear();
        return size2;
    }
}
