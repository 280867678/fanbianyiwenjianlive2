package b.b.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class F implements b.b.a.a.c {
    public p j;
    public LinkedList<d> k = new LinkedList<>();
    public ArrayList<Object> l = new ArrayList<>();
    public ByteOrder m = ByteOrder.BIG_ENDIAN;
    public n n = new n();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class a extends d {

        /* renamed from: b */
        public b<byte[]> f55b;

        public a(int i, b<byte[]> bVar) {
            super(i);
            if (i > 0) {
                this.f55b = bVar;
                return;
            }
            throw new IllegalArgumentException("length should be > 0");
        }

        @Override // b.b.a.F.d
        public d a(p pVar, n nVar) {
            byte[] bArr = new byte[this.f57a];
            nVar.a(bArr);
            this.f55b.a(bArr);
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public interface b<T> {
        void a(T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class c extends d {

        /* renamed from: b */
        public byte f56b;
        public b.b.a.a.c c;

        public c(byte b2, b.b.a.a.c cVar) {
            super(1);
            this.f56b = b2;
            this.c = cVar;
        }

        @Override // b.b.a.F.d
        public d a(p pVar, n nVar) {
            n nVar2 = new n();
            boolean z = true;
            while (true) {
                if (nVar.o() <= 0) {
                    break;
                }
                ByteBuffer n = nVar.n();
                n.mark();
                int i = 0;
                while (n.remaining() > 0) {
                    z = n.get() == this.f56b;
                    if (z) {
                        break;
                    }
                    i++;
                }
                n.reset();
                if (z) {
                    nVar.b(n);
                    nVar.a(nVar2, i);
                    nVar.a();
                    break;
                }
                nVar2.a(n);
            }
            this.c.a(pVar, nVar2);
            if (z) {
                return null;
            }
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class d {

        /* renamed from: a */
        public int f57a;

        public d(int i) {
            this.f57a = i;
        }

        public abstract d a(p pVar, n nVar);
    }

    static {
        new Hashtable();
    }

    public F(p pVar) {
        new x(this, 0);
        new y(this, 1);
        new z(this, 2);
        new A(this, 4);
        new B(this, 8);
        new C(this);
        new D(this);
        new E(this);
        this.j = pVar;
        this.j.a(this);
    }

    public F a(byte b2, b.b.a.a.c cVar) {
        this.k.add(new c(b2, cVar));
        return this;
    }

    public F a(int i, b<byte[]> bVar) {
        this.k.add(new a(i, bVar));
        return this;
    }

    @Override // b.b.a.a.c
    public void a(p pVar, n nVar) {
        nVar.a(this.n);
        while (this.k.size() > 0 && this.n.m() >= this.k.peek().f57a) {
            this.n.a(this.m);
            d a2 = this.k.poll().a(pVar, this.n);
            if (a2 != null) {
                this.k.addFirst(a2);
            }
        }
        if (this.k.size() == 0) {
            this.n.a(nVar);
        }
    }
}
