package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes5.dex */
public final class p50 extends a60 {
    public static final u50 OooO0OO = u50.OooO0OO("application/x-www-form-urlencoded");
    public final List<String> OooO00o;
    public final List<String> OooO0O0;

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public final List<String> OooO00o;
        public final List<String> OooO0O0;
        @Nullable
        public final Charset OooO0OO;

        public OooO00o() {
            this(null);
        }

        public OooO00o OooO00o(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.OooO00o.add(s50.OooO0OO(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.OooO0OO));
                this.OooO0O0.add(s50.OooO0OO(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.OooO0OO));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public OooO00o OooO0O0(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (str2 != null) {
                this.OooO00o.add(s50.OooO0OO(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.OooO0OO));
                this.OooO0O0.add(s50.OooO0OO(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.OooO0OO));
                return this;
            } else {
                throw new NullPointerException("value == null");
            }
        }

        public p50 OooO0OO() {
            return new p50(this.OooO00o, this.OooO0O0);
        }

        public OooO00o(@Nullable Charset charset) {
            this.OooO00o = new ArrayList();
            this.OooO0O0 = new ArrayList();
            this.OooO0OO = charset;
        }
    }

    public p50(List<String> list, List<String> list2) {
        this.OooO00o = j60.OooOOoo(list);
        this.OooO0O0 = j60.OooOOoo(list2);
    }

    @Override // com.google.android.exoplayer2.util.a60
    public void OooO(BufferedSink bufferedSink) throws IOException {
        OooOOOO(bufferedSink, false);
    }

    @Override // com.google.android.exoplayer2.util.a60
    public long OooO00o() {
        return OooOOOO(null, true);
    }

    @Override // com.google.android.exoplayer2.util.a60
    public u50 OooO0O0() {
        return OooO0OO;
    }

    public String OooOO0(int i) {
        return this.OooO00o.get(i);
    }

    public String OooOO0O(int i) {
        return this.OooO0O0.get(i);
    }

    public String OooOO0o(int i) {
        return s50.OooOo0(OooOO0(i), true);
    }

    public String OooOOO(int i) {
        return s50.OooOo0(OooOO0O(i), true);
    }

    public int OooOOO0() {
        return this.OooO00o.size();
    }

    public final long OooOOOO(@Nullable BufferedSink bufferedSink, boolean z) {
        Buffer buffer;
        if (z) {
            buffer = new Buffer();
        } else {
            buffer = bufferedSink.buffer();
        }
        int size = this.OooO00o.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                buffer.writeByte(38);
            }
            buffer.writeUtf8(this.OooO00o.get(i));
            buffer.writeByte(61);
            buffer.writeUtf8(this.OooO0O0.get(i));
        }
        if (!z) {
            return 0L;
        }
        long size2 = buffer.size();
        buffer.clear();
        return size2;
    }
}
