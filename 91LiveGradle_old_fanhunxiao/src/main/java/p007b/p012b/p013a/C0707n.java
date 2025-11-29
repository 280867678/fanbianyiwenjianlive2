package p007b.p012b.p013a;

import android.annotation.TargetApi;
import android.os.Looper;
import com.koushikdutta.async.util.ArrayDeque;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import p007b.p012b.p013a.p021e.C0695c;

@TargetApi(9)
/* renamed from: b.b.a.n */
public class C0707n {

    /* renamed from: a */
    public static PriorityQueue<ByteBuffer> f329a = new PriorityQueue<>(8, new C0708a());

    /* renamed from: b */
    public static int f330b = 1048576;

    /* renamed from: c */
    public static int f331c = 262144;

    /* renamed from: d */
    public static int f332d = 0;

    /* renamed from: e */
    public static int f333e = 0;

    /* renamed from: f */
    public static final Object f334f = new Object();

    /* renamed from: g */
    public static final ByteBuffer f335g = ByteBuffer.allocate(0);

    /* renamed from: h */
    public static final /* synthetic */ boolean f336h = (!C0707n.class.desiredAssertionStatus());

    /* renamed from: i */
    public ArrayDeque<ByteBuffer> f337i = new ArrayDeque<>();

    /* renamed from: j */
    public ByteOrder f338j = ByteOrder.BIG_ENDIAN;

    /* renamed from: k */
    public int f339k = 0;

    /* renamed from: b.b.a.n$a */
    static class C0708a implements Comparator<ByteBuffer> {
        /* renamed from: a */
        public int compare(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
            if (byteBuffer.capacity() == byteBuffer2.capacity()) {
                return 0;
            }
            return byteBuffer.capacity() > byteBuffer2.capacity() ? 1 : -1;
        }
    }

    public C0707n() {
    }

    public C0707n(byte[] bArr) {
        mo11441a(ByteBuffer.wrap(bArr));
    }

    /* renamed from: b */
    public static ByteBuffer m343b(int i) {
        PriorityQueue<ByteBuffer> f;
        ByteBuffer remove;
        if (i <= f333e && (f = m346f()) != null) {
            synchronized (f334f) {
                do {
                    if (f.size() > 0) {
                        remove = f.remove();
                        boolean z = false;
                        if (f.size() == 0) {
                            f333e = 0;
                        }
                        f332d -= remove.capacity();
                        if (!f336h) {
                            boolean z2 = f.size() != 0;
                            if (f332d == 0) {
                                z = true;
                            }
                            if (!(z2 ^ z)) {
                                throw new AssertionError();
                            }
                        }
                    }
                } while (remove.capacity() < i);
                return remove;
            }
        }
        return ByteBuffer.allocate(Math.max(8192, i));
    }

    /* renamed from: c */
    public static void m344c(ByteBuffer byteBuffer) {
        PriorityQueue<ByteBuffer> f;
        if (byteBuffer != null && !byteBuffer.isDirect() && byteBuffer.arrayOffset() == 0 && byteBuffer.array().length == byteBuffer.capacity() && byteBuffer.capacity() >= 8192 && byteBuffer.capacity() <= f331c && (f = m346f()) != null) {
            synchronized (f334f) {
                while (f332d > f330b && f.size() > 0 && f.peek().capacity() < byteBuffer.capacity()) {
                    f332d -= f.remove().capacity();
                }
                if (f332d <= f330b) {
                    if (!f336h) {
                        if (m345d(byteBuffer)) {
                            throw new AssertionError();
                        }
                    }
                    boolean z = false;
                    byteBuffer.position(0);
                    byteBuffer.limit(byteBuffer.capacity());
                    f332d += byteBuffer.capacity();
                    f.add(byteBuffer);
                    if (!f336h) {
                        boolean z2 = f.size() != 0;
                        if (f332d == 0) {
                            z = true;
                        }
                        if (!(z2 ^ z)) {
                            throw new AssertionError();
                        }
                    }
                    f333e = Math.max(f333e, byteBuffer.capacity());
                }
            }
        }
    }

    /* renamed from: d */
    public static boolean m345d(ByteBuffer byteBuffer) {
        Iterator<ByteBuffer> it = f329a.iterator();
        while (it.hasNext()) {
            if (it.next() == byteBuffer) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static PriorityQueue<ByteBuffer> m346f() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null || Thread.currentThread() != mainLooper.getThread()) {
            return f329a;
        }
        return null;
    }

    /* renamed from: a */
    public byte mo11440a() {
        byte b = mo11454c(1).get();
        this.f339k--;
        return b;
    }

    /* renamed from: a */
    public C0707n mo11441a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            m344c(byteBuffer);
            return this;
        }
        mo11445a(byteBuffer.remaining());
        if (this.f337i.size() > 0) {
            ByteBuffer last = this.f337i.getLast();
            if (last.capacity() - last.limit() >= byteBuffer.remaining()) {
                last.mark();
                last.position(last.limit());
                last.limit(last.capacity());
                last.put(byteBuffer);
                last.limit(last.position());
                last.reset();
                m344c(byteBuffer);
                mo11466p();
                return this;
            }
        }
        this.f337i.add(byteBuffer);
        mo11466p();
        return this;
    }

    /* renamed from: a */
    public C0707n mo11442a(ByteOrder byteOrder) {
        this.f338j = byteOrder;
        return this;
    }

    /* renamed from: a */
    public C0707n mo11443a(ByteBuffer... byteBufferArr) {
        for (ByteBuffer byteBuffer : byteBufferArr) {
            mo11441a(byteBuffer);
        }
        return this;
    }

    /* renamed from: a */
    public String mo11444a(Charset charset) {
        int i;
        int i2;
        byte[] bArr;
        if (charset == null) {
            charset = C0695c.f312b;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<ByteBuffer> it = this.f337i.iterator();
        while (it.hasNext()) {
            ByteBuffer next = it.next();
            if (next.isDirect()) {
                bArr = new byte[next.remaining()];
                i2 = 0;
                i = next.remaining();
                next.get(bArr);
            } else {
                bArr = next.array();
                i2 = next.arrayOffset() + next.position();
                i = next.remaining();
            }
            sb.append(new String(bArr, i2, i, charset));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public final void mo11445a(int i) {
        if (mo11463m() >= 0) {
            this.f339k += i;
        }
    }

    /* renamed from: a */
    public void mo11446a(C0707n nVar) {
        mo11447a(nVar, mo11463m());
    }

    /* renamed from: a */
    public void mo11447a(C0707n nVar, int i) {
        if (mo11463m() >= i) {
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                }
                ByteBuffer remove = this.f337i.remove();
                int remaining = remove.remaining();
                if (remaining == 0) {
                    m344c(remove);
                } else {
                    int i3 = remaining + i2;
                    if (i3 > i) {
                        int i4 = i - i2;
                        ByteBuffer b = m343b(i4);
                        b.limit(i4);
                        remove.get(b.array(), 0, i4);
                        nVar.mo11441a(b);
                        this.f337i.addFirst(remove);
                        if (!f336h && b.capacity() < i4) {
                            throw new AssertionError();
                        } else if (!f336h && b.position() != 0) {
                            throw new AssertionError();
                        }
                    } else {
                        nVar.mo11441a(remove);
                        i2 = i3;
                    }
                }
            }
            this.f339k -= i;
            return;
        }
        throw new IllegalArgumentException("length");
    }

    /* renamed from: a */
    public void mo11448a(byte[] bArr) {
        mo11449a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void mo11449a(byte[] bArr, int i, int i2) {
        if (mo11463m() >= i2) {
            int i3 = i;
            int i4 = i2;
            while (i4 > 0) {
                ByteBuffer peek = this.f337i.peek();
                int min = Math.min(peek.remaining(), i4);
                if (bArr != null) {
                    peek.get(bArr, i3, min);
                } else {
                    peek.position(peek.position() + min);
                }
                i4 -= min;
                i3 += min;
                if (peek.remaining() == 0) {
                    ByteBuffer remove = this.f337i.remove();
                    if (f336h || peek == remove) {
                        m344c(peek);
                    } else {
                        throw new AssertionError();
                    }
                }
            }
            this.f339k -= i2;
            return;
        }
        throw new IllegalArgumentException("length");
    }

    /* renamed from: b */
    public String mo11450b(Charset charset) {
        String a = mo11444a(charset);
        mo11462l();
        return a;
    }

    /* renamed from: b */
    public void mo11451b(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            m344c(byteBuffer);
            return;
        }
        mo11445a(byteBuffer.remaining());
        if (this.f337i.size() > 0) {
            ByteBuffer first = this.f337i.getFirst();
            if (first.position() >= byteBuffer.remaining()) {
                first.position(first.position() - byteBuffer.remaining());
                first.mark();
                first.put(byteBuffer);
                first.reset();
                m344c(byteBuffer);
                return;
            }
        }
        this.f337i.addFirst(byteBuffer);
    }

    /* renamed from: b */
    public ByteBuffer[] mo11452b() {
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) this.f337i.toArray(new ByteBuffer[this.f337i.size()]);
        this.f337i.clear();
        this.f339k = 0;
        return byteBufferArr;
    }

    /* renamed from: c */
    public char mo11453c() {
        char c = (char) mo11454c(1).get();
        this.f339k--;
        return c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: c */
    public final ByteBuffer mo11454c(int i) {
        ByteBuffer peek;
        ByteBuffer byteBuffer;
        if (mo11463m() >= i) {
            while (true) {
                peek = this.f337i.peek();
                if (peek != null && !peek.hasRemaining()) {
                    m344c(this.f337i.remove());
                } else if (peek != null) {
                    return f335g;
                } else {
                    if (peek.remaining() < i) {
                        peek = m343b(i);
                        peek.limit(i);
                        byte[] array = peek.array();
                        int i2 = 0;
                        loop1:
                        while (true) {
                            byteBuffer = null;
                            while (i2 < i) {
                                byteBuffer = this.f337i.remove();
                                int min = Math.min(i - i2, byteBuffer.remaining());
                                byteBuffer.get(array, i2, min);
                                i2 += min;
                                if (byteBuffer.remaining() == 0) {
                                    m344c(byteBuffer);
                                }
                            }
                            break loop1;
                        }
                        if (byteBuffer != null && byteBuffer.remaining() > 0) {
                            this.f337i.addFirst(byteBuffer);
                        }
                        this.f337i.addFirst(peek);
                    }
                    return peek.order(this.f338j);
                }
            }
            if (peek != null) {
            }
        } else {
            throw new IllegalArgumentException("count : " + mo11463m() + "/" + i);
        }
    }

    /* renamed from: d */
    public int mo11455d() {
        int i = mo11454c(4).getInt();
        this.f339k -= 4;
        return i;
    }

    /* renamed from: e */
    public long mo11456e() {
        long j = mo11454c(8).getLong();
        this.f339k -= 8;
        return j;
    }

    /* renamed from: g */
    public short mo11457g() {
        short s = mo11454c(2).getShort();
        this.f339k -= 2;
        return s;
    }

    /* renamed from: h */
    public boolean mo11458h() {
        return mo11463m() > 0;
    }

    /* renamed from: i */
    public boolean mo11459i() {
        return this.f339k == 0;
    }

    /* renamed from: j */
    public String mo11460j() {
        return mo11444a((Charset) null);
    }

    /* renamed from: k */
    public String mo11461k() {
        return mo11450b((Charset) null);
    }

    /* renamed from: l */
    public void mo11462l() {
        while (this.f337i.size() > 0) {
            m344c(this.f337i.remove());
        }
        if (f336h || this.f337i.size() == 0) {
            this.f339k = 0;
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: m */
    public int mo11463m() {
        return this.f339k;
    }

    /* renamed from: n */
    public ByteBuffer mo11464n() {
        ByteBuffer remove = this.f337i.remove();
        this.f339k -= remove.remaining();
        return remove;
    }

    /* renamed from: o */
    public int mo11465o() {
        return this.f337i.size();
    }

    /* renamed from: p */
    public void mo11466p() {
        mo11454c(0);
    }
}
