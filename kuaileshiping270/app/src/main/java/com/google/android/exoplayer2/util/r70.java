package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* loaded from: classes6.dex */
public final class r70 {
    public static final q70[] OooO00o = {new q70(q70.OooO, ""), new q70(q70.OooO0o, "GET"), new q70(q70.OooO0o, "POST"), new q70(q70.OooO0oO, "/"), new q70(q70.OooO0oO, "/index.html"), new q70(q70.OooO0oo, "http"), new q70(q70.OooO0oo, "https"), new q70(q70.OooO0o0, "200"), new q70(q70.OooO0o0, "204"), new q70(q70.OooO0o0, "206"), new q70(q70.OooO0o0, "304"), new q70(q70.OooO0o0, "400"), new q70(q70.OooO0o0, "404"), new q70(q70.OooO0o0, "500"), new q70("accept-charset", ""), new q70("accept-encoding", "gzip, deflate"), new q70("accept-language", ""), new q70("accept-ranges", ""), new q70("accept", ""), new q70("access-control-allow-origin", ""), new q70("age", ""), new q70("allow", ""), new q70("authorization", ""), new q70("cache-control", ""), new q70("content-disposition", ""), new q70("content-encoding", ""), new q70("content-language", ""), new q70("content-length", ""), new q70("content-location", ""), new q70("content-range", ""), new q70("content-type", ""), new q70("cookie", ""), new q70("date", ""), new q70("etag", ""), new q70("expect", ""), new q70("expires", ""), new q70("from", ""), new q70("host", ""), new q70("if-match", ""), new q70("if-modified-since", ""), new q70("if-none-match", ""), new q70("if-range", ""), new q70("if-unmodified-since", ""), new q70("last-modified", ""), new q70("link", ""), new q70("location", ""), new q70("max-forwards", ""), new q70("proxy-authenticate", ""), new q70("proxy-authorization", ""), new q70("range", ""), new q70("referer", ""), new q70("refresh", ""), new q70("retry-after", ""), new q70("server", ""), new q70("set-cookie", ""), new q70("strict-transport-security", ""), new q70("transfer-encoding", ""), new q70("user-agent", ""), new q70("vary", ""), new q70("via", ""), new q70("www-authenticate", "")};
    public static final Map<ByteString, Integer> OooO0O0 = OooO0O0();

    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public final List<q70> OooO00o;
        public final BufferedSource OooO0O0;
        public final int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public q70[] OooO0o0;
        public int OooO0oO;
        public int OooO0oo;

        public OooO00o(int i, Source source) {
            this(i, i, source);
        }

        public final int OooO() throws IOException {
            return this.OooO0O0.readByte() & 255;
        }

        public final void OooO00o() {
            int i = this.OooO0Oo;
            int i2 = this.OooO0oo;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                OooO0O0();
            } else {
                OooO0Oo(i2 - i);
            }
        }

        public final void OooO0O0() {
            Arrays.fill(this.OooO0o0, (Object) null);
            this.OooO0o = this.OooO0o0.length - 1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
        }

        public final int OooO0OO(int i) {
            return this.OooO0o + 1 + i;
        }

        public final int OooO0Oo(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.OooO0o0.length;
                while (true) {
                    length--;
                    if (length < this.OooO0o || i <= 0) {
                        break;
                    }
                    q70[] q70VarArr = this.OooO0o0;
                    i -= q70VarArr[length].OooO0OO;
                    this.OooO0oo -= q70VarArr[length].OooO0OO;
                    this.OooO0oO--;
                    i2++;
                }
                q70[] q70VarArr2 = this.OooO0o0;
                int i3 = this.OooO0o;
                System.arraycopy(q70VarArr2, i3 + 1, q70VarArr2, i3 + 1 + i2, this.OooO0oO);
                this.OooO0o += i2;
            }
            return i2;
        }

        public final ByteString OooO0o(int i) throws IOException {
            if (OooO0oo(i)) {
                return r70.OooO00o[i].OooO00o;
            }
            int OooO0OO = OooO0OO(i - r70.OooO00o.length);
            if (OooO0OO >= 0) {
                q70[] q70VarArr = this.OooO0o0;
                if (OooO0OO < q70VarArr.length) {
                    return q70VarArr[OooO0OO].OooO00o;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        public List<q70> OooO0o0() {
            ArrayList arrayList = new ArrayList(this.OooO00o);
            this.OooO00o.clear();
            return arrayList;
        }

        public final void OooO0oO(int i, q70 q70Var) {
            this.OooO00o.add(q70Var);
            int i2 = q70Var.OooO0OO;
            if (i != -1) {
                i2 -= this.OooO0o0[OooO0OO(i)].OooO0OO;
            }
            int i3 = this.OooO0Oo;
            if (i2 > i3) {
                OooO0O0();
                return;
            }
            int OooO0Oo = OooO0Oo((this.OooO0oo + i2) - i3);
            if (i == -1) {
                int i4 = this.OooO0oO + 1;
                q70[] q70VarArr = this.OooO0o0;
                if (i4 > q70VarArr.length) {
                    q70[] q70VarArr2 = new q70[q70VarArr.length * 2];
                    System.arraycopy(q70VarArr, 0, q70VarArr2, q70VarArr.length, q70VarArr.length);
                    this.OooO0o = this.OooO0o0.length - 1;
                    this.OooO0o0 = q70VarArr2;
                }
                int i5 = this.OooO0o;
                this.OooO0o = i5 - 1;
                this.OooO0o0[i5] = q70Var;
                this.OooO0oO++;
            } else {
                this.OooO0o0[i + OooO0OO(i) + OooO0Oo] = q70Var;
            }
            this.OooO0oo += i2;
        }

        public final boolean OooO0oo(int i) {
            return i >= 0 && i <= r70.OooO00o.length - 1;
        }

        public ByteString OooOO0() throws IOException {
            int OooO = OooO();
            boolean z = (OooO & 128) == 128;
            int OooOOO0 = OooOOO0(OooO, 127);
            if (z) {
                return ByteString.m12of(y70.OooO0o().OooO0OO(this.OooO0O0.readByteArray(OooOOO0)));
            }
            return this.OooO0O0.readByteString(OooOOO0);
        }

        public void OooOO0O() throws IOException {
            while (!this.OooO0O0.exhausted()) {
                int readByte = this.OooO0O0.readByte() & 255;
                if (readByte == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & 128) == 128) {
                    OooOO0o(OooOOO0(readByte, 127) - 1);
                } else if (readByte == 64) {
                    OooOOOO();
                } else if ((readByte & 64) == 64) {
                    OooOOO(OooOOO0(readByte, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    int OooOOO0 = OooOOO0(readByte, 31);
                    this.OooO0Oo = OooOOO0;
                    if (OooOOO0 < 0 || OooOOO0 > this.OooO0OO) {
                        throw new IOException("Invalid dynamic table size update " + this.OooO0Oo);
                    }
                    OooO00o();
                } else if (readByte == 16 || readByte == 0) {
                    OooOOo0();
                } else {
                    OooOOOo(OooOOO0(readByte, 15) - 1);
                }
            }
        }

        public final void OooOO0o(int i) throws IOException {
            if (OooO0oo(i)) {
                this.OooO00o.add(r70.OooO00o[i]);
                return;
            }
            int OooO0OO = OooO0OO(i - r70.OooO00o.length);
            if (OooO0OO >= 0) {
                q70[] q70VarArr = this.OooO0o0;
                if (OooO0OO < q70VarArr.length) {
                    this.OooO00o.add(q70VarArr[OooO0OO]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        public final void OooOOO(int i) throws IOException {
            OooO0oO(-1, new q70(OooO0o(i), OooOO0()));
        }

        public int OooOOO0(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int OooO = OooO();
                if ((OooO & 128) == 0) {
                    return i2 + (OooO << i4);
                }
                i2 += (OooO & 127) << i4;
                i4 += 7;
            }
        }

        public final void OooOOOO() throws IOException {
            ByteString OooOO0 = OooOO0();
            r70.OooO00o(OooOO0);
            OooO0oO(-1, new q70(OooOO0, OooOO0()));
        }

        public final void OooOOOo(int i) throws IOException {
            this.OooO00o.add(new q70(OooO0o(i), OooOO0()));
        }

        public final void OooOOo0() throws IOException {
            ByteString OooOO0 = OooOO0();
            r70.OooO00o(OooOO0);
            this.OooO00o.add(new q70(OooOO0, OooOO0()));
        }

        public OooO00o(int i, int i2, Source source) {
            this.OooO00o = new ArrayList();
            q70[] q70VarArr = new q70[8];
            this.OooO0o0 = q70VarArr;
            this.OooO0o = q70VarArr.length - 1;
            this.OooO0oO = 0;
            this.OooO0oo = 0;
            this.OooO0OO = i;
            this.OooO0Oo = i2;
            this.OooO0O0 = Okio.buffer(source);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 {
        public int OooO;
        public final Buffer OooO00o;
        public final boolean OooO0O0;
        public int OooO0OO;
        public boolean OooO0Oo;
        public q70[] OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public int OooO0oo;

        public OooO0O0(Buffer buffer) {
            this(4096, true, buffer);
        }

        public final void OooO00o() {
            int i = this.OooO0o0;
            int i2 = this.OooO;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                OooO0O0();
            } else {
                OooO0OO(i2 - i);
            }
        }

        public final void OooO0O0() {
            Arrays.fill(this.OooO0o, (Object) null);
            this.OooO0oO = this.OooO0o.length - 1;
            this.OooO0oo = 0;
            this.OooO = 0;
        }

        public final int OooO0OO(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.OooO0o.length;
                while (true) {
                    length--;
                    if (length < this.OooO0oO || i <= 0) {
                        break;
                    }
                    q70[] q70VarArr = this.OooO0o;
                    i -= q70VarArr[length].OooO0OO;
                    this.OooO -= q70VarArr[length].OooO0OO;
                    this.OooO0oo--;
                    i2++;
                }
                q70[] q70VarArr2 = this.OooO0o;
                int i3 = this.OooO0oO;
                System.arraycopy(q70VarArr2, i3 + 1, q70VarArr2, i3 + 1 + i2, this.OooO0oo);
                q70[] q70VarArr3 = this.OooO0o;
                int i4 = this.OooO0oO;
                Arrays.fill(q70VarArr3, i4 + 1, i4 + 1 + i2, (Object) null);
                this.OooO0oO += i2;
            }
            return i2;
        }

        public final void OooO0Oo(q70 q70Var) {
            int i = q70Var.OooO0OO;
            int i2 = this.OooO0o0;
            if (i > i2) {
                OooO0O0();
                return;
            }
            OooO0OO((this.OooO + i) - i2);
            int i3 = this.OooO0oo + 1;
            q70[] q70VarArr = this.OooO0o;
            if (i3 > q70VarArr.length) {
                q70[] q70VarArr2 = new q70[q70VarArr.length * 2];
                System.arraycopy(q70VarArr, 0, q70VarArr2, q70VarArr.length, q70VarArr.length);
                this.OooO0oO = this.OooO0o.length - 1;
                this.OooO0o = q70VarArr2;
            }
            int i4 = this.OooO0oO;
            this.OooO0oO = i4 - 1;
            this.OooO0o[i4] = q70Var;
            this.OooO0oo++;
            this.OooO += i;
        }

        public void OooO0o(ByteString byteString) throws IOException {
            if (!this.OooO0O0 || y70.OooO0o().OooO0o0(byteString) >= byteString.size()) {
                OooO0oo(byteString.size(), 127, 0);
                this.OooO00o.write(byteString);
                return;
            }
            Buffer buffer = new Buffer();
            y70.OooO0o().OooO0Oo(byteString, buffer);
            ByteString readByteString = buffer.readByteString();
            OooO0oo(readByteString.size(), 127, 128);
            this.OooO00o.write(readByteString);
        }

        public void OooO0o0(int i) {
            int min = Math.min(i, 16384);
            int i2 = this.OooO0o0;
            if (i2 != min) {
                if (min < i2) {
                    this.OooO0OO = Math.min(this.OooO0OO, min);
                }
                this.OooO0Oo = true;
                this.OooO0o0 = min;
                OooO00o();
            }
        }

        public void OooO0oO(List<q70> list) throws IOException {
            int i;
            int i2;
            if (this.OooO0Oo) {
                int i3 = this.OooO0OO;
                if (i3 < this.OooO0o0) {
                    OooO0oo(i3, 31, 32);
                }
                this.OooO0Oo = false;
                this.OooO0OO = Integer.MAX_VALUE;
                OooO0oo(this.OooO0o0, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                q70 q70Var = list.get(i4);
                ByteString asciiLowercase = q70Var.OooO00o.toAsciiLowercase();
                ByteString byteString = q70Var.OooO0O0;
                Integer num = r70.OooO0O0.get(asciiLowercase);
                if (num != null) {
                    i2 = num.intValue() + 1;
                    if (i2 > 1 && i2 < 8) {
                        if (Objects.equals(r70.OooO00o[i2 - 1].OooO0O0, byteString)) {
                            i = i2;
                        } else if (Objects.equals(r70.OooO00o[i2].OooO0O0, byteString)) {
                            i2++;
                            i = i2;
                        }
                    }
                    i = i2;
                    i2 = -1;
                } else {
                    i2 = -1;
                    i = -1;
                }
                if (i2 == -1) {
                    int i5 = this.OooO0oO + 1;
                    int length = this.OooO0o.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (Objects.equals(this.OooO0o[i5].OooO00o, asciiLowercase)) {
                            if (Objects.equals(this.OooO0o[i5].OooO0O0, byteString)) {
                                i2 = r70.OooO00o.length + (i5 - this.OooO0oO);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.OooO0oO) + r70.OooO00o.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    OooO0oo(i2, 127, 128);
                } else if (i == -1) {
                    this.OooO00o.writeByte(64);
                    OooO0o(asciiLowercase);
                    OooO0o(byteString);
                    OooO0Oo(q70Var);
                } else if (!asciiLowercase.startsWith(q70.OooO0Oo) || q70.OooO.equals(asciiLowercase)) {
                    OooO0oo(i, 63, 64);
                    OooO0o(byteString);
                    OooO0Oo(q70Var);
                } else {
                    OooO0oo(i, 15, 0);
                    OooO0o(byteString);
                }
            }
        }

        public void OooO0oo(int i, int i2, int i3) {
            if (i < i2) {
                this.OooO00o.writeByte(i | i3);
                return;
            }
            this.OooO00o.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.OooO00o.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.OooO00o.writeByte(i4);
        }

        public OooO0O0(int i, boolean z, Buffer buffer) {
            this.OooO0OO = Integer.MAX_VALUE;
            q70[] q70VarArr = new q70[8];
            this.OooO0o = q70VarArr;
            this.OooO0oO = q70VarArr.length - 1;
            this.OooO0oo = 0;
            this.OooO = 0;
            this.OooO0o0 = i;
            this.OooO0O0 = z;
            this.OooO00o = buffer;
        }
    }

    public static ByteString OooO00o(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i = 0; i < size; i++) {
            byte b = byteString.getByte(i);
            if (b >= 65 && b <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    public static Map<ByteString, Integer> OooO0O0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(OooO00o.length);
        int i = 0;
        while (true) {
            q70[] q70VarArr = OooO00o;
            if (i >= q70VarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(q70VarArr[i].OooO00o)) {
                linkedHashMap.put(OooO00o[i].OooO00o, Integer.valueOf(i));
            }
            i++;
        }
    }
}
