package com.android.dex;

import com.android.dex.util.ByteInput;
import com.android.dex.util.ByteOutput;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.UTFDataFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class Dex {

    /* renamed from: a */
    public static final short[] f9100a = new short[0];

    /* renamed from: b */
    public ByteBuffer f9101b;

    /* renamed from: c */
    public final TableOfContents f9102c;

    /* renamed from: d */
    public final StringTable f9103d;

    /* renamed from: e */
    public final TypeIndexToDescriptorTable f9104e;

    /* renamed from: f */
    public final ProtoIdTable f9105f;

    /* renamed from: g */
    public final FieldIdTable f9106g;

    /* renamed from: h */
    public final MethodIdTable f9107h;

    /* loaded from: classes.dex */
    private final class ClassDefIterable implements Iterable<ClassDef> {
        public final /* synthetic */ Dex this$0;

        @Override // java.lang.Iterable
        public Iterator<ClassDef> iterator() {
            return !this.this$0.f9102c.f9151g.m35152a() ? Collections.emptySet().iterator() : new ClassDefIterator();
        }
    }

    /* loaded from: classes.dex */
    private final class ClassDefIterator implements Iterator<ClassDef> {

        /* renamed from: a */
        public final Section f9108a;

        /* renamed from: b */
        public int f9109b;

        public ClassDefIterator() {
            Dex dex = Dex.this;
            this.f9108a = dex.m35193b(dex.f9102c.f9151g.f9169c);
            this.f9109b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9109b < Dex.this.f9102c.f9151g.f9168b;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public ClassDef next() {
            if (hasNext()) {
                this.f9109b++;
                return this.f9108a.m35183h();
            }
            throw new NoSuchElementException();
        }
    }

    /* loaded from: classes.dex */
    private final class FieldIdTable extends AbstractList<FieldId> implements RandomAccess {
        public final /* synthetic */ Dex this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.f9102c.f9149e.f9168b;
        }

        @Override // java.util.AbstractList, java.util.List
        public FieldId get(int i) {
            Dex.m35192b(i, this.this$0.f9102c.f9149e.f9168b);
            Dex dex = this.this$0;
            return dex.m35193b(dex.f9102c.f9149e.f9169c + (i * 8)).m35182i();
        }
    }

    /* loaded from: classes.dex */
    private final class MethodIdTable extends AbstractList<MethodId> implements RandomAccess {
        public final /* synthetic */ Dex this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.f9102c.f9150f.f9168b;
        }

        @Override // java.util.AbstractList, java.util.List
        public MethodId get(int i) {
            Dex.m35192b(i, this.this$0.f9102c.f9150f.f9168b);
            Dex dex = this.this$0;
            return dex.m35193b(dex.f9102c.f9150f.f9169c + (i * 8)).m35180k();
        }
    }

    /* loaded from: classes.dex */
    private final class ProtoIdTable extends AbstractList<ProtoId> implements RandomAccess {
        public final /* synthetic */ Dex this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.f9102c.f9148d.f9168b;
        }

        @Override // java.util.AbstractList, java.util.List
        public ProtoId get(int i) {
            Dex.m35192b(i, this.this$0.f9102c.f9148d.f9168b);
            Dex dex = this.this$0;
            return dex.m35193b(dex.f9102c.f9148d.f9169c + (i * 12)).m35179l();
        }
    }

    /* loaded from: classes.dex */
    public final class Section implements ByteInput, ByteOutput {

        /* renamed from: a */
        public final String f9110a;

        /* renamed from: b */
        public final ByteBuffer f9111b;

        /* renamed from: c */
        public final int f9112c;

        /* renamed from: e */
        public short[] m35186e(int i) {
            if (i == 0) {
                return Dex.f9100a;
            }
            short[] sArr = new short[i];
            for (int i2 = 0; i2 < i; i2++) {
                sArr[i2] = m35178m();
            }
            return sArr;
        }

        /* renamed from: f */
        public void m35185f() {
            ByteBuffer byteBuffer = this.f9111b;
            byteBuffer.position((byteBuffer.position() + 3) & (-4));
        }

        /* renamed from: g */
        public int m35184g() {
            return this.f9111b.position();
        }

        /* renamed from: h */
        public ClassDef m35183h() {
            return new ClassDef(Dex.this, m35184g(), m35181j(), m35181j(), m35181j(), m35181j(), m35181j(), m35181j(), m35181j(), m35181j());
        }

        /* renamed from: i */
        public FieldId m35182i() {
            return new FieldId(Dex.this, m35174q(), m35174q(), m35181j());
        }

        /* renamed from: j */
        public int m35181j() {
            return this.f9111b.getInt();
        }

        /* renamed from: k */
        public MethodId m35180k() {
            return new MethodId(Dex.this, m35174q(), m35174q(), m35181j());
        }

        /* renamed from: l */
        public ProtoId m35179l() {
            return new ProtoId(Dex.this, m35181j(), m35181j(), m35181j());
        }

        /* renamed from: m */
        public short m35178m() {
            return this.f9111b.getShort();
        }

        /* renamed from: n */
        public String m35177n() {
            int j = m35181j();
            int position = this.f9111b.position();
            int limit = this.f9111b.limit();
            this.f9111b.position(j);
            ByteBuffer byteBuffer = this.f9111b;
            byteBuffer.limit(byteBuffer.capacity());
            try {
                try {
                    int p = m35175p();
                    String a = Mutf8.m35155a(this, new char[p]);
                    if (a.length() == p) {
                        return a;
                    }
                    throw new DexException("Declared length " + p + " doesn't match decoded length of " + a.length());
                } catch (UTFDataFormatException e) {
                    throw new DexException(e);
                }
            } finally {
                this.f9111b.position(position);
                this.f9111b.limit(limit);
            }
        }

        /* renamed from: o */
        public TypeList m35176o() {
            short[] e = m35186e(m35181j());
            m35185f();
            return new TypeList(Dex.this, e);
        }

        /* renamed from: p */
        public int m35175p() {
            return Leb128.m35161a(this);
        }

        /* renamed from: q */
        public int m35174q() {
            return m35178m() & ISelectionInterface.HELD_NOTHING;
        }

        @Override // com.android.dex.util.ByteInput
        public byte readByte() {
            return this.f9111b.get();
        }

        @Override // com.android.dex.util.ByteOutput
        public void writeByte(int i) {
            this.f9111b.put((byte) i);
        }

        public Section(String str, ByteBuffer byteBuffer) {
            this.f9110a = str;
            this.f9111b = byteBuffer;
            this.f9112c = byteBuffer.position();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class StringTable extends AbstractList<String> implements RandomAccess {
        public final /* synthetic */ Dex this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.f9102c.f9146b.f9168b;
        }

        @Override // java.util.AbstractList, java.util.List
        public String get(int i) {
            Dex.m35192b(i, this.this$0.f9102c.f9146b.f9168b);
            Dex dex = this.this$0;
            return dex.m35193b(dex.f9102c.f9146b.f9169c + (i * 4)).m35177n();
        }
    }

    /* loaded from: classes.dex */
    private final class TypeIndexToDescriptorIndexTable extends AbstractList<Integer> implements RandomAccess {
        public final /* synthetic */ Dex this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.f9102c.f9147c.f9168b;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i) {
            return Integer.valueOf(this.this$0.m35197a(i));
        }
    }

    /* loaded from: classes.dex */
    private final class TypeIndexToDescriptorTable extends AbstractList<String> implements RandomAccess {
        public final /* synthetic */ Dex this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.this$0.f9102c.f9147c.f9168b;
        }

        @Override // java.util.AbstractList, java.util.List
        public String get(int i) {
            return this.this$0.f9103d.get(this.this$0.m35197a(i));
        }
    }

    /* renamed from: c */
    public List<ProtoId> m35190c() {
        return this.f9105f;
    }

    /* renamed from: d */
    public List<String> m35188d() {
        return this.f9103d;
    }

    /* renamed from: e */
    public List<String> m35187e() {
        return this.f9104e;
    }

    /* renamed from: b */
    public static void m35192b(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index:" + i + ", length=" + i2);
        }
    }

    /* renamed from: c */
    public TypeList m35189c(int i) {
        if (i == 0) {
            return TypeList.f9171a;
        }
        return m35193b(i).m35176o();
    }

    /* renamed from: a */
    public List<FieldId> m35198a() {
        return this.f9106g;
    }

    /* renamed from: b */
    public Section m35193b(int i) {
        if (i < 0 || i >= this.f9101b.capacity()) {
            throw new IllegalArgumentException("position=" + i + " length=" + this.f9101b.capacity());
        }
        ByteBuffer duplicate = this.f9101b.duplicate();
        duplicate.order(ByteOrder.LITTLE_ENDIAN);
        duplicate.position(i);
        duplicate.limit(this.f9101b.capacity());
        return new Section("section", duplicate);
    }

    /* renamed from: a */
    public int m35197a(int i) {
        m35192b(i, this.f9102c.f9147c.f9168b);
        return this.f9101b.getInt(this.f9102c.f9147c.f9169c + (i * 4));
    }

    /* renamed from: b */
    public List<MethodId> m35194b() {
        return this.f9107h;
    }
}
