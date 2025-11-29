package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes5.dex */
public abstract class a60 {

    /* loaded from: classes5.dex */
    public class OooO00o extends a60 {
        public final /* synthetic */ u50 OooO00o;
        public final /* synthetic */ ByteString OooO0O0;

        public OooO00o(u50 u50Var, ByteString byteString) {
            this.OooO00o = u50Var;
            this.OooO0O0 = byteString;
        }

        @Override // com.google.android.exoplayer2.util.a60
        public void OooO(BufferedSink bufferedSink) throws IOException {
            bufferedSink.write(this.OooO0O0);
        }

        @Override // com.google.android.exoplayer2.util.a60
        public long OooO00o() throws IOException {
            return this.OooO0O0.size();
        }

        @Override // com.google.android.exoplayer2.util.a60
        @Nullable
        public u50 OooO0O0() {
            return this.OooO00o;
        }
    }

    /* loaded from: classes5.dex */
    public class OooO0O0 extends a60 {
        public final /* synthetic */ u50 OooO00o;
        public final /* synthetic */ int OooO0O0;
        public final /* synthetic */ byte[] OooO0OO;
        public final /* synthetic */ int OooO0Oo;

        public OooO0O0(u50 u50Var, int i, byte[] bArr, int i2) {
            this.OooO00o = u50Var;
            this.OooO0O0 = i;
            this.OooO0OO = bArr;
            this.OooO0Oo = i2;
        }

        @Override // com.google.android.exoplayer2.util.a60
        public void OooO(BufferedSink bufferedSink) throws IOException {
            bufferedSink.write(this.OooO0OO, this.OooO0Oo, this.OooO0O0);
        }

        @Override // com.google.android.exoplayer2.util.a60
        public long OooO00o() {
            return this.OooO0O0;
        }

        @Override // com.google.android.exoplayer2.util.a60
        @Nullable
        public u50 OooO0O0() {
            return this.OooO00o;
        }
    }

    public static a60 OooO0OO(@Nullable u50 u50Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (u50Var != null && (charset = u50Var.OooO00o()) == null) {
            charset = StandardCharsets.UTF_8;
            u50Var = u50.OooO0Oo(u50Var + "; charset=utf-8");
        }
        return OooO0o0(u50Var, str.getBytes(charset));
    }

    public static a60 OooO0Oo(@Nullable u50 u50Var, ByteString byteString) {
        return new OooO00o(u50Var, byteString);
    }

    public static a60 OooO0o(@Nullable u50 u50Var, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            j60.OooO0o0(bArr.length, i, i2);
            return new OooO0O0(u50Var, i2, bArr, i);
        }
        throw new NullPointerException("content == null");
    }

    public static a60 OooO0o0(@Nullable u50 u50Var, byte[] bArr) {
        return OooO0o(u50Var, bArr, 0, bArr.length);
    }

    public abstract void OooO(BufferedSink bufferedSink) throws IOException;

    public long OooO00o() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract u50 OooO0O0();

    public boolean OooO0oO() {
        return false;
    }

    public boolean OooO0oo() {
        return false;
    }
}
