package tencent.p518pt;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;
import tencent.p518pt.Huffman;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.ByteString;
import tencent.p704vt.C5969f;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSource;

/* renamed from: tencent.pt.d */
/* loaded from: classes.dex */
public final class Hpack {

    /* renamed from: a */
    public static final C4395c[] f17400a;

    /* renamed from: b */
    public static final Map<ByteString, Integer> f17401b;

    /* compiled from: Hpack.java */
    /* renamed from: tencent.pt.d$a */
    /* loaded from: classes.dex */
    public static final class C4396a {

        /* renamed from: b */
        public final BufferedSource f17403b;

        /* renamed from: c */
        public final int f17404c;

        /* renamed from: d */
        public int f17405d;

        /* renamed from: a */
        public final List<C4395c> f17402a = new ArrayList();

        /* renamed from: e */
        public C4395c[] f17406e = new C4395c[8];

        /* renamed from: f */
        public int f17407f = 7;

        /* renamed from: g */
        public int f17408g = 0;

        /* renamed from: h */
        public int f17409h = 0;

        public C4396a(int i, AbstractC5977y yVar) {
            this.f17404c = i;
            this.f17405d = i;
            Logger logger = Okio.f22808a;
            this.f17403b = new RealBufferedSource(yVar);
        }

        /* renamed from: a */
        public final void m4885a() {
            Arrays.fill(this.f17406e, (Object) null);
            this.f17407f = this.f17406e.length - 1;
            this.f17408g = 0;
            this.f17409h = 0;
        }

        /* renamed from: b */
        public final int m4884b(int i) {
            return this.f17407f + 1 + i;
        }

        /* renamed from: c */
        public final int m4883c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f17406e.length;
                while (true) {
                    length--;
                    i2 = this.f17407f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C4395c[] cVarArr = this.f17406e;
                    i -= cVarArr[length].f17399c;
                    this.f17409h -= cVarArr[length].f17399c;
                    this.f17408g--;
                    i3++;
                }
                C4395c[] cVarArr2 = this.f17406e;
                System.arraycopy(cVarArr2, i2 + 1, cVarArr2, i2 + 1 + i3, this.f17408g);
                this.f17407f += i3;
            }
            return i3;
        }

        /* renamed from: d */
        public final ByteString m4882d(int i) {
            if (i >= 0 && i <= Hpack.f17400a.length - 1) {
                return Hpack.f17400a[i].f17397a;
            }
            int b = m4884b(i - Hpack.f17400a.length);
            if (b >= 0) {
                C4395c[] cVarArr = this.f17406e;
                if (b < cVarArr.length) {
                    return cVarArr[b].f17397a;
                }
            }
            StringBuilder T = outline.m3646T("Header index too large ");
            T.append(i + 1);
            throw new IOException(T.toString());
        }

        /* renamed from: e */
        public final void m4881e(int i, C4395c cVar) {
            this.f17402a.add(cVar);
            int i2 = cVar.f17399c;
            if (i != -1) {
                i2 -= this.f17406e[(this.f17407f + 1) + i].f17399c;
            }
            int i3 = this.f17405d;
            if (i2 > i3) {
                m4885a();
                return;
            }
            int c = m4883c((this.f17409h + i2) - i3);
            if (i == -1) {
                int i4 = this.f17408g + 1;
                C4395c[] cVarArr = this.f17406e;
                if (i4 > cVarArr.length) {
                    C4395c[] cVarArr2 = new C4395c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f17407f = this.f17406e.length - 1;
                    this.f17406e = cVarArr2;
                }
                int i5 = this.f17407f;
                this.f17407f = i5 - 1;
                this.f17406e[i5] = cVar;
                this.f17408g++;
            } else {
                this.f17406e[this.f17407f + 1 + i + c + i] = cVar;
            }
            this.f17409h += i2;
        }

        /* renamed from: f */
        public ByteString m4880f() {
            int readByte = this.f17403b.readByte() & 255;
            boolean z = (readByte & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 128;
            int g = m4879g(readByte, 127);
            if (!z) {
                return this.f17403b.mo2068m(g);
            }
            Huffman sVar = Huffman.f17524d;
            byte[] B = this.f17403b.mo2083B(g);
            Objects.requireNonNull(sVar);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 0;
            Huffman.C4419a aVar = sVar.f17525a;
            int i2 = 0;
            for (byte b : B) {
                i2 = (i2 << 8) | (b & 255);
                i += 8;
                while (i >= 8) {
                    int i3 = i - 8;
                    aVar = aVar.f17526a[(i2 >>> i3) & NeuQuant.maxnetpos];
                    if (aVar.f17526a == null) {
                        byteArrayOutputStream.write(aVar.f17527b);
                        i -= aVar.f17528c;
                        aVar = sVar.f17525a;
                    } else {
                        i = i3;
                    }
                }
            }
            while (i > 0) {
                Huffman.C4419a aVar2 = aVar.f17526a[(i2 << (8 - i)) & NeuQuant.maxnetpos];
                if (aVar2.f17526a != null || aVar2.f17528c > i) {
                    break;
                }
                byteArrayOutputStream.write(aVar2.f17527b);
                i -= aVar2.f17528c;
                aVar = sVar.f17525a;
            }
            return ByteString.m2105l(byteArrayOutputStream.toByteArray());
        }

        /* renamed from: g */
        public int m4879g(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int readByte = this.f17403b.readByte() & 255;
                if ((readByte & RecyclerView.AbstractC0155d0.FLAG_IGNORE) == 0) {
                    return i2 + (readByte << i4);
                }
                i2 += (readByte & 127) << i4;
                i4 += 7;
            }
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: tencent.pt.d$b */
    /* loaded from: classes.dex */
    public static final class C4397b {

        /* renamed from: a */
        public final C5969f f17410a;

        /* renamed from: c */
        public boolean f17412c;

        /* renamed from: b */
        public int f17411b = Integer.MAX_VALUE;

        /* renamed from: e */
        public C4395c[] f17414e = new C4395c[8];

        /* renamed from: f */
        public int f17415f = 7;

        /* renamed from: g */
        public int f17416g = 0;

        /* renamed from: h */
        public int f17417h = 0;

        /* renamed from: d */
        public int f17413d = RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT;

        public C4397b(C5969f fVar) {
            this.f17410a = fVar;
        }

        /* renamed from: a */
        public final void m4878a() {
            Arrays.fill(this.f17414e, (Object) null);
            this.f17415f = this.f17414e.length - 1;
            this.f17416g = 0;
            this.f17417h = 0;
        }

        /* renamed from: b */
        public final int m4877b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f17414e.length;
                while (true) {
                    length--;
                    i2 = this.f17415f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C4395c[] cVarArr = this.f17414e;
                    i -= cVarArr[length].f17399c;
                    this.f17417h -= cVarArr[length].f17399c;
                    this.f17416g--;
                    i3++;
                }
                C4395c[] cVarArr2 = this.f17414e;
                System.arraycopy(cVarArr2, i2 + 1, cVarArr2, i2 + 1 + i3, this.f17416g);
                C4395c[] cVarArr3 = this.f17414e;
                int i4 = this.f17415f;
                Arrays.fill(cVarArr3, i4 + 1, i4 + 1 + i3, (Object) null);
                this.f17415f += i3;
            }
            return i3;
        }

        /* renamed from: c */
        public final void m4876c(C4395c cVar) {
            int i = cVar.f17399c;
            int i2 = this.f17413d;
            if (i > i2) {
                m4878a();
                return;
            }
            m4877b((this.f17417h + i) - i2);
            int i3 = this.f17416g + 1;
            C4395c[] cVarArr = this.f17414e;
            if (i3 > cVarArr.length) {
                C4395c[] cVarArr2 = new C4395c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f17415f = this.f17414e.length - 1;
                this.f17414e = cVarArr2;
            }
            int i4 = this.f17415f;
            this.f17415f = i4 - 1;
            this.f17414e[i4] = cVar;
            this.f17416g++;
            this.f17417h += i;
        }

        /* renamed from: d */
        public void m4875d(ByteString iVar) {
            Objects.requireNonNull(Huffman.f17524d);
            long j = 0;
            int i = 0;
            long j2 = 0;
            for (int i2 = 0; i2 < iVar.mo2051o(); i2++) {
                j2 += Huffman.f17523c[iVar.mo2055j(i2) & 255];
            }
            if (((int) ((j2 + 7) >> 3)) < iVar.mo2051o()) {
                C5969f fVar = new C5969f();
                Objects.requireNonNull(Huffman.f17524d);
                byte b = 0;
                while (i < iVar.mo2051o()) {
                    int j3 = iVar.mo2055j(i) & 255;
                    int i3 = Huffman.f17522b[j3];
                    byte b2 = Huffman.f17523c[j3];
                    j = (j << b2) | i3;
                    int i4 = b + b2;
                    while (i4 >= 8) {
                        i4 = (i4 == 1 ? 1 : 0) - 8;
                        fVar.writeByte((int) (j >> i4));
                    }
                    i++;
                    b = i4;
                }
                if (b > 0) {
                    fVar.writeByte((int) ((j << (8 - b)) | (NeuQuant.maxnetpos >>> b)));
                }
                ByteString n0 = fVar.m2125n0();
                m4873f(n0.data.length, 127, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                this.f17410a.m2115v0(n0);
                return;
            }
            m4873f(iVar.mo2051o(), 127, 0);
            this.f17410a.m2115v0(iVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m4874e(java.util.List<tencent.p518pt.C4395c> r13) {
            /*
                Method dump skipped, instructions count: 239
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p518pt.Hpack.C4397b.m4874e(java.util.List):void");
        }

        /* renamed from: f */
        public void m4873f(int i, int i2, int i3) {
            if (i < i2) {
                this.f17410a.m2112y0(i | i3);
                return;
            }
            this.f17410a.m2112y0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f17410a.m2112y0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f17410a.m2112y0(i4);
        }
    }

    static {
        C4395c cVar = new C4395c(C4395c.f17396i, "");
        int i = 0;
        ByteString iVar = C4395c.f17393f;
        ByteString iVar2 = C4395c.f17394g;
        ByteString iVar3 = C4395c.f17395h;
        ByteString iVar4 = C4395c.f17392e;
        C4395c[] cVarArr = {cVar, new C4395c(iVar, "GET"), new C4395c(iVar, "POST"), new C4395c(iVar2, "/"), new C4395c(iVar2, "/index.html"), new C4395c(iVar3, "http"), new C4395c(iVar3, "https"), new C4395c(iVar4, "200"), new C4395c(iVar4, "204"), new C4395c(iVar4, "206"), new C4395c(iVar4, "304"), new C4395c(iVar4, "400"), new C4395c(iVar4, "404"), new C4395c(iVar4, "500"), new C4395c("accept-charset", ""), new C4395c("accept-encoding", "gzip, deflate"), new C4395c("accept-language", ""), new C4395c("accept-ranges", ""), new C4395c("accept", ""), new C4395c("access-control-allow-origin", ""), new C4395c("age", ""), new C4395c("allow", ""), new C4395c("authorization", ""), new C4395c("cache-control", ""), new C4395c("content-disposition", ""), new C4395c("content-encoding", ""), new C4395c("content-language", ""), new C4395c("content-length", ""), new C4395c("content-location", ""), new C4395c("content-range", ""), new C4395c("content-type", ""), new C4395c("cookie", ""), new C4395c("date", ""), new C4395c("etag", ""), new C4395c("expect", ""), new C4395c("expires", ""), new C4395c("from", ""), new C4395c("host", ""), new C4395c("if-match", ""), new C4395c("if-modified-since", ""), new C4395c("if-none-match", ""), new C4395c("if-range", ""), new C4395c("if-unmodified-since", ""), new C4395c("last-modified", ""), new C4395c("link", ""), new C4395c("location", ""), new C4395c("max-forwards", ""), new C4395c("proxy-authenticate", ""), new C4395c("proxy-authorization", ""), new C4395c("range", ""), new C4395c("referer", ""), new C4395c("refresh", ""), new C4395c("retry-after", ""), new C4395c("server", ""), new C4395c("set-cookie", ""), new C4395c("strict-transport-security", ""), new C4395c("transfer-encoding", ""), new C4395c("user-agent", ""), new C4395c("vary", ""), new C4395c("via", ""), new C4395c("www-authenticate", "")};
        f17400a = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        while (true) {
            C4395c[] cVarArr2 = f17400a;
            if (i < cVarArr2.length) {
                if (!linkedHashMap.containsKey(cVarArr2[i].f17397a)) {
                    linkedHashMap.put(cVarArr2[i].f17397a, Integer.valueOf(i));
                }
                i++;
            } else {
                f17401b = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    /* renamed from: a */
    public static ByteString m4886a(ByteString iVar) {
        int o = iVar.mo2051o();
        for (int i = 0; i < o; i++) {
            byte j = iVar.mo2055j(i);
            if (j >= 65 && j <= 90) {
                StringBuilder T = outline.m3646T("PROTOCOL_ERROR response malformed: mixed case name: ");
                T.append(iVar.mo2047s());
                throw new IOException(T.toString());
            }
        }
        return iVar;
    }
}
