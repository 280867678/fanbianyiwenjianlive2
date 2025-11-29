package p007b.p012b.p013a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* renamed from: b.b.a.F */
public class C0592F implements AbstractC0606c {

    /* renamed from: j */
    public AbstractC0710p f152j;

    /* renamed from: k */
    public LinkedList<AbstractC0596d> f153k = new LinkedList<>();

    /* renamed from: l */
    public ArrayList<Object> f154l = new ArrayList<>();

    /* renamed from: m */
    public ByteOrder f155m = ByteOrder.BIG_ENDIAN;

    /* renamed from: n */
    public C0707n f156n = new C0707n();

    /* renamed from: b.b.a.F$a */
    static class C0593a extends AbstractC0596d {

        /* renamed from: b */
        public AbstractC0594b<byte[]> f157b;

        public C0593a(int i, AbstractC0594b<byte[]> bVar) {
            super(i);
            if (i > 0) {
                this.f157b = bVar;
                return;
            }
            throw new IllegalArgumentException("length should be > 0");
        }

        @Override // p007b.p012b.p013a.C0592F.AbstractC0596d
        /* renamed from: a */
        public AbstractC0596d mo11244a(AbstractC0710p pVar, C0707n nVar) {
            byte[] bArr = new byte[this.f160a];
            nVar.mo11448a(bArr);
            this.f157b.mo11245a(bArr);
            return null;
        }
    }

    /* renamed from: b.b.a.F$b */
    public interface AbstractC0594b<T> {
        /* renamed from: a */
        void mo11245a(T t);
    }

    /* renamed from: b.b.a.F$c */
    static class C0595c extends AbstractC0596d {

        /* renamed from: b */
        public byte f158b;

        /* renamed from: c */
        public AbstractC0606c f159c;

        public C0595c(byte b, AbstractC0606c cVar) {
            super(1);
            this.f158b = b;
            this.f159c = cVar;
        }

        @Override // p007b.p012b.p013a.C0592F.AbstractC0596d
        /* renamed from: a */
        public AbstractC0596d mo11244a(AbstractC0710p pVar, C0707n nVar) {
            C0707n nVar2 = new C0707n();
            boolean z = true;
            while (true) {
                if (nVar.mo11465o() <= 0) {
                    break;
                }
                ByteBuffer n = nVar.mo11464n();
                n.mark();
                int i = 0;
                while (n.remaining() > 0) {
                    z = n.get() == this.f158b;
                    if (z) {
                        break;
                    }
                    i++;
                }
                n.reset();
                if (z) {
                    nVar.mo11451b(n);
                    nVar.mo11447a(nVar2, i);
                    nVar.mo11440a();
                    break;
                }
                nVar2.mo11441a(n);
            }
            this.f159c.mo11251a(pVar, nVar2);
            if (z) {
                return null;
            }
            return this;
        }
    }

    /* renamed from: b.b.a.F$d */
    static abstract class AbstractC0596d {

        /* renamed from: a */
        public int f160a;

        public AbstractC0596d(int i) {
            this.f160a = i;
        }

        /* renamed from: a */
        public abstract AbstractC0596d mo11244a(AbstractC0710p pVar, C0707n nVar);
    }

    static {
        new Hashtable();
    }

    public C0592F(AbstractC0710p pVar) {
        new C0720x(this, 0);
        new C0721y(this, 1);
        new C0722z(this, 2);
        new C0587A(this, 4);
        new C0588B(this, 8);
        new C0589C(this);
        new C0590D(this);
        new C0591E(this);
        this.f152j = pVar;
        this.f152j.mo11373a(this);
    }

    /* renamed from: a */
    public C0592F mo11249a(byte b, AbstractC0606c cVar) {
        this.f153k.add(new C0595c(b, cVar));
        return this;
    }

    /* renamed from: a */
    public C0592F mo11250a(int i, AbstractC0594b<byte[]> bVar) {
        this.f153k.add(new C0593a(i, bVar));
        return this;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        nVar.mo11446a(this.f156n);
        while (this.f153k.size() > 0 && this.f156n.mo11463m() >= this.f153k.peek().f160a) {
            this.f156n.mo11442a(this.f155m);
            AbstractC0596d a = this.f153k.poll().mo11244a(pVar, this.f156n);
            if (a != null) {
                this.f153k.addFirst(a);
            }
        }
        if (this.f153k.size() == 0) {
            this.f156n.mo11446a(nVar);
        }
    }
}
