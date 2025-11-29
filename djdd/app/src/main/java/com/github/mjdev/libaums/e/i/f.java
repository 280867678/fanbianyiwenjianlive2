package com.github.mjdev.libaums.e.i;

import android.util.Log;
import com.github.mjdev.libaums.e.a;
import com.github.mjdev.libaums.e.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: FatDirectory.java */
/* loaded from: classes.dex */
public class f extends a {
    private static String m = f.class.getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private a f5238b;

    /* renamed from: c  reason: collision with root package name */
    private com.github.mjdev.libaums.d.a f5239c;

    /* renamed from: d  reason: collision with root package name */
    private b f5240d;

    /* renamed from: e  reason: collision with root package name */
    private c f5241e;

    /* renamed from: f  reason: collision with root package name */
    private List<i> f5242f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, i> f5243g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private Map<k, g> f5244h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    private f f5245i;

    /* renamed from: j  reason: collision with root package name */
    private i f5246j;

    /* renamed from: k  reason: collision with root package name */
    private String f5247k;
    private boolean l;

    private f(com.github.mjdev.libaums.d.a aVar, b bVar, c cVar, f fVar) {
        this.f5239c = aVar;
        this.f5240d = bVar;
        this.f5241e = cVar;
        this.f5245i = fVar;
    }

    static f a(i iVar, com.github.mjdev.libaums.d.a aVar, b bVar, c cVar, f fVar) {
        f fVar2 = new f(aVar, bVar, cVar, fVar);
        fVar2.f5246j = iVar;
        return fVar2;
    }

    private void d() throws IOException {
        g b2;
        ByteBuffer allocate = ByteBuffer.allocate((int) this.f5238b.b());
        this.f5238b.a(0L, allocate);
        ArrayList arrayList = new ArrayList();
        allocate.flip();
        while (allocate.remaining() > 0 && (b2 = g.b(allocate)) != null) {
            if (b2.l()) {
                arrayList.add(b2);
            } else if (b2.r()) {
                if (!v()) {
                    Log.w(m, m4276("\ue114闧ꐪﾊ\ue10f闭ꑦﾓ\ue103闪ꐣﾓ\ue142闡ꐨ\uffdf\ue10c闧ꐨ\uffdf\ue110闧ꐩﾋ\ue142闬ꐯﾍ\ue143").intern());
                }
                this.f5247k = b2.g();
                String str = m;
                Log.d(str, m4276("\ue114闧ꐪﾊ\ue10f闭ꑦﾓ\ue103闪ꐣﾓ\ue158閨").intern() + this.f5247k);
            } else if (b2.i()) {
                arrayList.clear();
            } else {
                a(i.a(b2, arrayList), b2);
                arrayList.clear();
            }
        }
    }

    /* renamed from: ًًٌٌٍََُُِِِّٜٕٟٜٕٕٕٟٟٕٟ٘ٝٞٝٞٔ٘ٔ٘ٓٓٗٚ٘ٛٓ  reason: not valid java name and contains not printable characters */
    private static int m4275(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1972065565);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍَُُُِِِِّْْٕٟٜٙ٘ٔٛٛٓ٘ٚٛٞٝٛٗٝٙٓٚٓٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4276(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57698));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38280));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42054));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.e.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw new UnsupportedOperationException(m4276("\ue136闠ꐯﾌ\ue142闡ꐵ\uffdf\ue103閨ꐢﾖ\ue110闭ꐥﾋ\ue10d闺ꐿ\uffde").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public void delete() throws IOException {
        if (!v()) {
            c();
            for (e eVar : w()) {
                eVar.delete();
            }
            this.f5245i.a(this.f5246j);
            this.f5245i.b();
            this.f5238b.a(0L);
            return;
        }
        throw new IllegalStateException(m4276("\ue130闧ꐩﾋ\ue142闬ꐯﾍ\ue142闫ꐧﾑ\ue10c闧ꐲ\uffdf\ue100闭ꑦﾛ\ue107闤ꐣﾋ\ue107闬ꑧ").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public void flush() throws IOException {
        throw new UnsupportedOperationException(m4276("\ue136闠ꐯﾌ\ue142闡ꐵ\uffdf\ue103閨ꐢﾖ\ue110闭ꐥﾋ\ue10d闺ꐿ\uffde").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public long getLength() {
        throw new UnsupportedOperationException(m4276("\ue136闠ꐯﾌ\ue142闡ꐵ\uffdf\ue103閨ꐢﾖ\ue110闭ꐥﾋ\ue10d闺ꐿ\uffde").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public String getName() {
        i iVar = this.f5246j;
        return iVar != null ? iVar.d() : m4276("\ue14d").intern();
    }

    @Override // com.github.mjdev.libaums.e.e
    public e getParent() {
        return this.f5245i;
    }

    @Override // com.github.mjdev.libaums.e.e
    public long r() {
        if (!v()) {
            return this.f5246j.a().c();
        }
        throw new IllegalStateException(m4276("\ue110闧ꐩﾋ\ue142闬ꐯﾍ\ue143").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public void setLength(long j2) {
        throw new UnsupportedOperationException(m4276("\ue136闠ꐯﾌ\ue142闡ꐵ\uffdf\ue103閨ꐢﾖ\ue110闭ꐥﾋ\ue10d闺ꐿ\uffde").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public void setName(String str) throws IOException {
        if (!v()) {
            this.f5245i.a(this.f5246j, str);
            return;
        }
        throw new IllegalStateException(m4276("\ue121闩ꐨﾑ\ue10d闼ꑦﾍ\ue107闦ꐧﾒ\ue107閨ꐴﾐ\ue10d闼ꑦﾛ\ue10b闺ꑧ").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public boolean t() {
        return true;
    }

    @Override // com.github.mjdev.libaums.e.e
    public String[] u() throws IOException {
        c();
        ArrayList arrayList = new ArrayList(this.f5242f.size());
        for (int i2 = 0; i2 < this.f5242f.size(); i2++) {
            String d2 = this.f5242f.get(i2).d();
            if (!d2.equals(m4276("\ue14c").intern()) && !d2.equals(m4276("\ue14c閦").intern())) {
                arrayList.add(d2);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // com.github.mjdev.libaums.e.e
    public boolean v() {
        return this.f5246j == null;
    }

    @Override // com.github.mjdev.libaums.e.e
    public e[] w() throws IOException {
        c();
        ArrayList arrayList = new ArrayList(this.f5242f.size());
        for (int i2 = 0; i2 < this.f5242f.size(); i2++) {
            i iVar = this.f5242f.get(i2);
            String d2 = iVar.d();
            if (!d2.equals(m4276("\ue14c").intern()) && !d2.equals(m4276("\ue14c閦").intern())) {
                if (iVar.f()) {
                    arrayList.add(a(iVar, this.f5239c, this.f5240d, this.f5241e, this));
                } else {
                    arrayList.add(h.a(iVar, this.f5239c, this.f5240d, this.f5241e, this));
                }
            }
        }
        return (e[]) arrayList.toArray(new e[arrayList.size()]);
    }

    @Override // com.github.mjdev.libaums.e.e
    public long x() {
        if (!v()) {
            return this.f5246j.a().d();
        }
        throw new IllegalStateException(m4276("\ue110闧ꐩﾋ\ue142闬ꐯﾍ\ue143").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public long y() {
        if (!v()) {
            return this.f5246j.a().a();
        }
        throw new IllegalStateException(m4276("\ue110闧ꐩﾋ\ue142闬ꐯﾍ\ue143").intern());
    }

    private void c() throws IOException {
        if (this.f5238b == null) {
            this.f5238b = new a(this.f5246j.e(), this.f5239c, this.f5240d, this.f5241e);
        }
        if (this.f5242f == null) {
            this.f5242f = new ArrayList();
        }
        if (this.f5242f.size() == 0 && !this.l) {
            d();
        }
        this.l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() throws IOException {
        c();
        int i2 = 0;
        boolean z = v() && this.f5247k != null;
        for (i iVar : this.f5242f) {
            i2 += iVar.b();
        }
        if (z) {
            i2++;
        }
        long j2 = i2 * 32;
        this.f5238b.a(j2);
        ByteBuffer allocate = ByteBuffer.allocate((int) this.f5238b.b());
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (z) {
            g.a(this.f5247k).a(allocate);
        }
        for (i iVar2 : this.f5242f) {
            iVar2.a(allocate);
        }
        if (j2 % this.f5241e.a() != 0 || j2 == 0) {
            allocate.put(new byte[allocate.remaining()]);
        }
        allocate.flip();
        this.f5238b.b(0L, allocate);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f a(com.github.mjdev.libaums.d.a aVar, b bVar, c cVar) throws IOException {
        f fVar = new f(aVar, bVar, cVar, null);
        fVar.f5238b = new a(cVar.g(), aVar, bVar, cVar);
        fVar.c();
        return fVar;
    }

    private void a(i iVar, g gVar) {
        this.f5242f.add(iVar);
        this.f5243g.put(iVar.d().toLowerCase(Locale.getDefault()), iVar);
        this.f5244h.put(gVar.e(), gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(i iVar) {
        this.f5242f.remove(iVar);
        this.f5243g.remove(iVar.d().toLowerCase(Locale.getDefault()));
        this.f5244h.remove(iVar.a().e());
    }

    @Override // com.github.mjdev.libaums.e.e
    public h c(String str) throws IOException {
        if (!this.f5243g.containsKey(str.toLowerCase(Locale.getDefault()))) {
            c();
            k a2 = l.a(str, this.f5244h.keySet());
            i b2 = i.b(str, a2);
            b2.b(this.f5240d.a(new Long[0], 1)[0].longValue());
            String str2 = m;
            Log.d(str2, m4276("\ue103闬ꐢﾖ\ue10c闯ꑦﾚ\ue10c闼ꐴﾆ\ue158閨").intern() + b2 + m4276("\ue142闿ꐯﾋ\ue10a閨ꐵﾗ\ue10d闺ꐲ\uffdf\ue10c闩ꐫﾚ\ue158閨").intern() + a2);
            a(b2, b2.a());
            b();
            return h.a(b2, this.f5239c, this.f5240d, this.f5241e, this);
        }
        throw new IOException(m4276("\ue12b闼ꐣﾒ\ue142闩ꐪﾍ\ue107闩ꐢﾆ\ue142闭ꐾﾖ\ue111闼ꐵ\uffde").intern());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(i iVar, String str) throws IOException {
        if (!iVar.d().equals(str)) {
            a(iVar);
            iVar.a(str, l.a(str, this.f5244h.keySet()));
            a(iVar, iVar.a());
            b();
        }
    }

    @Override // com.github.mjdev.libaums.e.e
    public f b(String str) throws IOException {
        if (!this.f5243g.containsKey(str.toLowerCase(Locale.getDefault()))) {
            c();
            k a2 = l.a(str, this.f5244h.keySet());
            i b2 = i.b(str, a2);
            b2.g();
            long longValue = this.f5240d.a(new Long[0], 1)[0].longValue();
            b2.b(longValue);
            String str2 = m;
            Log.d(str2, m4276("\ue103闬ꐢﾖ\ue10c闯ꑦﾚ\ue10c闼ꐴﾆ\ue158閨").intern() + b2 + m4276("\ue142闿ꐯﾋ\ue10a閨ꐵﾗ\ue10d闺ꐲ\uffdf\ue10c闩ꐫﾚ\ue158閨").intern() + a2);
            a(b2, b2.a());
            b();
            f a3 = a(b2, this.f5239c, this.f5240d, this.f5241e, this);
            a3.l = true;
            a3.f5242f = new ArrayList();
            i b3 = i.b(null, new k(m4276("\ue14c").intern(), ""));
            b3.g();
            b3.b(longValue);
            i.a(b2, b3);
            a3.a(b3, b3.a());
            i b4 = i.b(null, new k(m4276("\ue14c閦").intern(), ""));
            b4.g();
            b4.b(v() ? 0L : this.f5246j.e());
            i.a(b2, b4);
            a3.a(b4, b4.a());
            a3.b();
            return a3;
        }
        throw new IOException(m4276("\ue12b闼ꐣﾒ\ue142闩ꐪﾍ\ue107闩ꐢﾆ\ue142闭ꐾﾖ\ue111闼ꐵ\uffde").intern());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        return this.f5247k;
    }

    @Override // com.github.mjdev.libaums.e.e
    public void a(long j2, ByteBuffer byteBuffer) throws IOException {
        throw new UnsupportedOperationException(m4276("\ue136闠ꐯﾌ\ue142闡ꐵ\uffdf\ue103閨ꐢﾖ\ue110闭ꐥﾋ\ue10d闺ꐿ\uffde").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public void a(e eVar) throws IOException {
        if (v()) {
            throw new IllegalStateException(m4276("\ue101闩ꐨﾑ\ue10d闼ꑦﾒ\ue10d闾ꐣ\uffdf\ue110闧ꐩﾋ\ue142闬ꐯﾍ\ue143").intern());
        } else if (!eVar.t()) {
            throw new IllegalStateException(m4276("\ue106闭ꐵﾋ\ue10b闦ꐧﾋ\ue10b闧ꐨ\uffdf\ue101闩ꐨﾑ\ue10d闼ꑦﾝ\ue107閨ꐧ\uffdf\ue104闡ꐪﾚ\ue143").intern());
        } else if (eVar instanceof f) {
            f fVar = (f) eVar;
            if (!fVar.f5243g.containsKey(this.f5246j.d().toLowerCase(Locale.getDefault()))) {
                c();
                fVar.c();
                this.f5245i.a(this.f5246j);
                i iVar = this.f5246j;
                fVar.a(iVar, iVar.a());
                this.f5245i.b();
                fVar.b();
                this.f5245i = fVar;
                return;
            }
            throw new IOException(m4276("\ue10b闼ꐣﾒ\ue142闩ꐪﾍ\ue107闩ꐢﾆ\ue142闭ꐾﾖ\ue111闼ꐵ\uffdf\ue10b闦ꑦﾛ\ue107闻ꐲﾖ\ue10c闩ꐲﾖ\ue10d闦ꑧ").intern());
        } else {
            throw new IllegalStateException(m4276("\ue101闩ꐨﾑ\ue10d闼ꑦﾒ\ue10d闾ꐣ\uffdf\ue100闭ꐲﾈ\ue107闭ꐨ\uffdf\ue106闡ꐠﾙ\ue107闺ꐣﾑ\ue116閨ꐠﾖ\ue10e闭ꐵﾆ\ue111闼ꐣﾒ\ue111閩").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(i iVar, e eVar) throws IOException {
        if (!eVar.t()) {
            throw new IllegalStateException(m4276("\ue106闭ꐵﾋ\ue10b闦ꐧﾋ\ue10b闧ꐨ\uffdf\ue101闩ꐨﾑ\ue10d闼ꑦﾝ\ue107閨ꐧ\uffdf\ue104闡ꐪﾚ\ue143").intern());
        } else if (eVar instanceof f) {
            f fVar = (f) eVar;
            if (!fVar.f5243g.containsKey(iVar.d().toLowerCase(Locale.getDefault()))) {
                c();
                fVar.c();
                a(iVar);
                fVar.a(iVar, iVar.a());
                b();
                fVar.b();
                return;
            }
            throw new IOException(m4276("\ue10b闼ꐣﾒ\ue142闩ꐪﾍ\ue107闩ꐢﾆ\ue142闭ꐾﾖ\ue111闼ꐵ\uffdf\ue10b闦ꑦﾛ\ue107闻ꐲﾖ\ue10c闩ꐲﾖ\ue10d闦ꑧ").intern());
        } else {
            throw new IllegalStateException(m4276("\ue101闩ꐨﾑ\ue10d闼ꑦﾒ\ue10d闾ꐣ\uffdf\ue100闭ꐲﾈ\ue107闭ꐨ\uffdf\ue106闡ꐠﾙ\ue107闺ꐣﾑ\ue116閨ꐠﾖ\ue10e闭ꐵﾆ\ue111闼ꐣﾒ\ue111閩").intern());
        }
    }

    @Override // com.github.mjdev.libaums.e.e
    public void b(long j2, ByteBuffer byteBuffer) throws IOException {
        throw new UnsupportedOperationException(m4276("\ue136闠ꐯﾌ\ue142闡ꐵ\uffdf\ue103閨ꐢﾖ\ue110闭ꐥﾋ\ue10d闺ꐿ\uffde").intern());
    }
}
