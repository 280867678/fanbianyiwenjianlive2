package b.b.a;

import android.annotation.TargetApi;
import android.os.Looper;
import b.b.a.e.c;
import com.koushikdutta.async.util.ArrayDeque;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;

@TargetApi(9)
/* loaded from: classes2.dex */
public class n {
    public ArrayDeque<ByteBuffer> i = new ArrayDeque<>();
    public ByteOrder j = ByteOrder.BIG_ENDIAN;
    public int k = 0;
    public static final /* synthetic */ boolean h = !n.class.desiredAssertionStatus();

    /* renamed from: a  reason: collision with root package name */
    public static PriorityQueue<ByteBuffer> f114a = new PriorityQueue<>(8, new a());

    /* renamed from: b  reason: collision with root package name */
    public static int f115b = 1048576;
    public static int c = 262144;
    public static int d = 0;
    public static int e = 0;
    public static final Object f = new Object();
    public static final ByteBuffer g = ByteBuffer.allocate(0);

    /* loaded from: classes2.dex */
    static class a implements Comparator<ByteBuffer> {
        /* renamed from: a */
        public int compare(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
            if (byteBuffer.capacity() == byteBuffer2.capacity()) {
                return 0;
            }
            return byteBuffer.capacity() > byteBuffer2.capacity() ? 1 : -1;
        }
    }

    public n() {
    }

    public n(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
    }

    public static ByteBuffer b(int i) {
        PriorityQueue<ByteBuffer> f2;
        ByteBuffer remove;
        if (i <= e && (f2 = f()) != null) {
            synchronized (f) {
                do {
                    if (f2.size() > 0) {
                        remove = f2.remove();
                        boolean z = false;
                        if (f2.size() == 0) {
                            e = 0;
                        }
                        d -= remove.capacity();
                        if (!h) {
                            boolean z2 = f2.size() != 0;
                            if (d == 0) {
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

    public static void c(ByteBuffer byteBuffer) {
        PriorityQueue<ByteBuffer> f2;
        if (byteBuffer != null && !byteBuffer.isDirect() && byteBuffer.arrayOffset() == 0 && byteBuffer.array().length == byteBuffer.capacity() && byteBuffer.capacity() >= 8192 && byteBuffer.capacity() <= c && (f2 = f()) != null) {
            synchronized (f) {
                while (d > f115b && f2.size() > 0 && f2.peek().capacity() < byteBuffer.capacity()) {
                    d -= f2.remove().capacity();
                }
                if (d <= f115b) {
                    if (!h && d(byteBuffer)) {
                        throw new AssertionError();
                    }
                    boolean z = false;
                    byteBuffer.position(0);
                    byteBuffer.limit(byteBuffer.capacity());
                    d += byteBuffer.capacity();
                    f2.add(byteBuffer);
                    if (!h) {
                        boolean z2 = f2.size() != 0;
                        if (d == 0) {
                            z = true;
                        }
                        if (!(z2 ^ z)) {
                            throw new AssertionError();
                        }
                    }
                    e = Math.max(e, byteBuffer.capacity());
                }
            }
        }
    }

    public static boolean d(ByteBuffer byteBuffer) {
        Iterator<ByteBuffer> it2 = f114a.iterator();
        while (it2.hasNext()) {
            if (it2.next() == byteBuffer) {
                return true;
            }
        }
        return false;
    }

    public static PriorityQueue<ByteBuffer> f() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null || Thread.currentThread() != mainLooper.getThread()) {
            return f114a;
        }
        return null;
    }

    public byte a() {
        byte b2 = c(1).get();
        this.k--;
        return b2;
    }

    public n a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            c(byteBuffer);
            return this;
        }
        a(byteBuffer.remaining());
        if (this.i.size() > 0) {
            ByteBuffer last = this.i.getLast();
            if (last.capacity() - last.limit() >= byteBuffer.remaining()) {
                last.mark();
                last.position(last.limit());
                last.limit(last.capacity());
                last.put(byteBuffer);
                last.limit(last.position());
                last.reset();
                c(byteBuffer);
                p();
                return this;
            }
        }
        this.i.add(byteBuffer);
        p();
        return this;
    }

    public n a(ByteOrder byteOrder) {
        this.j = byteOrder;
        return this;
    }

    public n a(ByteBuffer... byteBufferArr) {
        for (ByteBuffer byteBuffer : byteBufferArr) {
            a(byteBuffer);
        }
        return this;
    }

    public String a(Charset charset) {
        int i;
        int i2;
        byte[] bArr;
        if (charset == null) {
            charset = c.f106b;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<ByteBuffer> it2 = this.i.iterator();
        while (it2.hasNext()) {
            ByteBuffer next = it2.next();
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

    public final void a(int i) {
        if (m() >= 0) {
            this.k += i;
        }
    }

    public void a(n nVar) {
        a(nVar, m());
    }

    public void a(n nVar, int i) {
        if (m() >= i) {
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                }
                ByteBuffer remove = this.i.remove();
                int remaining = remove.remaining();
                if (remaining == 0) {
                    c(remove);
                } else {
                    int i3 = remaining + i2;
                    if (i3 > i) {
                        int i4 = i - i2;
                        ByteBuffer b2 = b(i4);
                        b2.limit(i4);
                        remove.get(b2.array(), 0, i4);
                        nVar.a(b2);
                        this.i.addFirst(remove);
                        if (!h && b2.capacity() < i4) {
                            throw new AssertionError();
                        } else if (!h && b2.position() != 0) {
                            throw new AssertionError();
                        }
                    } else {
                        nVar.a(remove);
                        i2 = i3;
                    }
                }
            }
            this.k -= i;
            return;
        }
        throw new IllegalArgumentException("length");
    }

    public void a(byte[] bArr) {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i, int i2) {
        if (m() >= i2) {
            int i3 = i;
            int i4 = i2;
            while (i4 > 0) {
                ByteBuffer peek = this.i.peek();
                int min = Math.min(peek.remaining(), i4);
                if (bArr != null) {
                    peek.get(bArr, i3, min);
                } else {
                    peek.position(peek.position() + min);
                }
                i4 -= min;
                i3 += min;
                if (peek.remaining() == 0) {
                    ByteBuffer remove = this.i.remove();
                    if (h || peek == remove) {
                        c(peek);
                    } else {
                        throw new AssertionError();
                    }
                }
            }
            this.k -= i2;
            return;
        }
        throw new IllegalArgumentException("length");
    }

    public String b(Charset charset) {
        String a2 = a(charset);
        l();
        return a2;
    }

    public void b(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= 0) {
            c(byteBuffer);
            return;
        }
        a(byteBuffer.remaining());
        if (this.i.size() > 0) {
            ByteBuffer first = this.i.getFirst();
            if (first.position() >= byteBuffer.remaining()) {
                first.position(first.position() - byteBuffer.remaining());
                first.mark();
                first.put(byteBuffer);
                first.reset();
                c(byteBuffer);
                return;
            }
        }
        this.i.addFirst(byteBuffer);
    }

    public ByteBuffer[] b() {
        ByteBuffer[] byteBufferArr = (ByteBuffer[]) this.i.toArray(new ByteBuffer[this.i.size()]);
        this.i.clear();
        this.k = 0;
        return byteBufferArr;
    }

    public char c() {
        char c2 = (char) c(1).get();
        this.k--;
        return c2;
    }

    public final ByteBuffer c(int i) {
        ByteBuffer peek;
        if (m() >= i) {
            while (true) {
                peek = this.i.peek();
                if (peek == null || peek.hasRemaining()) {
                    break;
                }
                c(this.i.remove());
            }
            if (peek == null) {
                return g;
            }
            if (peek.remaining() < i) {
                peek = b(i);
                peek.limit(i);
                byte[] array = peek.array();
                int i2 = 0;
                ByteBuffer byteBuffer = null;
                loop1: while (true) {
                    while (i2 < i) {
                        byteBuffer = this.i.remove();
                        int min = Math.min(i - i2, byteBuffer.remaining());
                        byteBuffer.get(array, i2, min);
                        i2 += min;
                        if (byteBuffer.remaining() == 0) {
                            break;
                        }
                    }
                    c(byteBuffer);
                }
                if (byteBuffer != null && byteBuffer.remaining() > 0) {
                    this.i.addFirst(byteBuffer);
                }
                this.i.addFirst(peek);
            }
            return peek.order(this.j);
        }
        throw new IllegalArgumentException("count : " + m() + "/" + i);
    }

    public int d() {
        int i = c(4).getInt();
        this.k -= 4;
        return i;
    }

    public long e() {
        long j = c(8).getLong();
        this.k -= 8;
        return j;
    }

    public short g() {
        short s = c(2).getShort();
        this.k -= 2;
        return s;
    }

    public boolean h() {
        return m() > 0;
    }

    public boolean i() {
        return this.k == 0;
    }

    public String j() {
        return a((Charset) null);
    }

    public String k() {
        return b((Charset) null);
    }

    public void l() {
        while (this.i.size() > 0) {
            c(this.i.remove());
        }
        if (h || this.i.size() == 0) {
            this.k = 0;
            return;
        }
        throw new AssertionError();
    }

    public int m() {
        return this.k;
    }

    public ByteBuffer n() {
        ByteBuffer remove = this.i.remove();
        this.k -= remove.remaining();
        return remove;
    }

    public int o() {
        return this.i.size();
    }

    public void p() {
        c(0);
    }
}
