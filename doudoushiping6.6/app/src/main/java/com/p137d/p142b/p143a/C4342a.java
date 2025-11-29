package com.p137d.p142b.p143a;

import com.p117c.p118a.C3926e;
import java.math.BigInteger;
import java.util.Arrays;

/* renamed from: com.d.b.a.a */
/* loaded from: classes2.dex */
public class C4342a {

    /* renamed from: a */
    public byte[] f12744a = new byte[0];

    /* renamed from: b */
    public AbstractC4353j[] f12745b = null;

    /* renamed from: com.d.b.a.a$j */
    /* loaded from: classes2.dex */
    public interface AbstractC4353j {
        /* renamed from: a */
        int mo56031a();

        /* renamed from: b */
        long mo56030b();
    }

    /* renamed from: a */
    public int m56033a() {
        int length = this.f12744a.length;
        AbstractC4353j[] jVarArr = this.f12745b;
        return (jVarArr == null || jVarArr.length <= 0) ? length : length + 2 + (jVarArr.length * 6);
    }

    /* renamed from: a */
    public AbstractC4353j m56032a(int i, long j) {
        if (i <= 127) {
            if (j <= 127) {
                return new C4345b(i, j);
            }
            if (j <= 32767) {
                return new C4348e(i, j);
            }
            if (j <= 2147483647L) {
                return new C4346c(i, j);
            }
            return new C4347d(i, j);
        } else if (i <= 32767) {
            if (j <= 127) {
                return new C4354k(i, j);
            }
            if (j <= 32767) {
                return new C4357n(i, j);
            }
            if (j <= 2147483647L) {
                return new C4355l(i, j);
            }
            return new C4356m(i, j);
        } else if (j <= 127) {
            return new C4349f(i, j);
        } else {
            if (j <= 32767) {
                return new C4352i(i, j);
            }
            if (j <= 2147483647L) {
                return new C4350g(i, j);
            }
            return new C4351h(i, j);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4342a aVar = (C4342a) obj;
        if (!new BigInteger(this.f12744a).equals(new BigInteger(aVar.f12744a))) {
            return false;
        }
        AbstractC4353j[] jVarArr = this.f12745b;
        return jVarArr == null ? aVar.f12745b == null : Arrays.equals(jVarArr, aVar.f12745b);
    }

    public int hashCode() {
        byte[] bArr = this.f12744a;
        int i = 0;
        int hashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        AbstractC4353j[] jVarArr = this.f12745b;
        if (jVarArr != null) {
            i = Arrays.hashCode(jVarArr);
        }
        return hashCode + i;
    }

    public String toString() {
        return "Entry{iv=" + C3926e.m57290a(this.f12744a) + ", pairs=" + Arrays.toString(this.f12745b) + '}';
    }

    /* renamed from: com.d.b.a.a$b */
    /* loaded from: classes2.dex */
    private class C4345b extends AbstractC4344a {

        /* renamed from: c */
        private byte f12748c;

        /* renamed from: d */
        private byte f12749d;

        public C4345b(int i, long j) {
            super();
            this.f12748c = (byte) i;
            this.f12749d = (byte) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12748c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12749d;
        }
    }

    /* renamed from: com.d.b.a.a$e */
    /* loaded from: classes2.dex */
    private class C4348e extends AbstractC4344a {

        /* renamed from: c */
        private byte f12757c;

        /* renamed from: d */
        private short f12758d;

        public C4348e(int i, long j) {
            super();
            this.f12757c = (byte) i;
            this.f12758d = (short) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12757c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12758d;
        }
    }

    /* renamed from: com.d.b.a.a$c */
    /* loaded from: classes2.dex */
    private class C4346c extends AbstractC4344a {

        /* renamed from: c */
        private byte f12751c;

        /* renamed from: d */
        private int f12752d;

        public C4346c(int i, long j) {
            super();
            this.f12751c = (byte) i;
            this.f12752d = (int) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12751c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12752d;
        }
    }

    /* renamed from: com.d.b.a.a$d */
    /* loaded from: classes2.dex */
    private class C4347d extends AbstractC4344a {

        /* renamed from: c */
        private byte f12754c;

        /* renamed from: d */
        private long f12755d;

        public C4347d(int i, long j) {
            super();
            this.f12754c = (byte) i;
            this.f12755d = j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12754c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12755d;
        }
    }

    /* renamed from: com.d.b.a.a$k */
    /* loaded from: classes2.dex */
    private class C4354k extends AbstractC4344a {

        /* renamed from: c */
        private short f12772c;

        /* renamed from: d */
        private byte f12773d;

        public C4354k(int i, long j) {
            super();
            this.f12772c = (short) i;
            this.f12773d = (byte) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12772c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12773d;
        }
    }

    /* renamed from: com.d.b.a.a$n */
    /* loaded from: classes2.dex */
    private class C4357n extends AbstractC4344a {

        /* renamed from: c */
        private short f12781c;

        /* renamed from: d */
        private short f12782d;

        public C4357n(int i, long j) {
            super();
            this.f12781c = (short) i;
            this.f12782d = (short) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12781c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12782d;
        }
    }

    /* renamed from: com.d.b.a.a$l */
    /* loaded from: classes2.dex */
    private class C4355l extends AbstractC4344a {

        /* renamed from: c */
        private short f12775c;

        /* renamed from: d */
        private int f12776d;

        public C4355l(int i, long j) {
            super();
            this.f12775c = (short) i;
            this.f12776d = (int) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12775c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12776d;
        }
    }

    /* renamed from: com.d.b.a.a$m */
    /* loaded from: classes2.dex */
    private class C4356m extends AbstractC4344a {

        /* renamed from: c */
        private short f12778c;

        /* renamed from: d */
        private long f12779d;

        public C4356m(int i, long j) {
            super();
            this.f12778c = (short) i;
            this.f12779d = j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12778c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12779d;
        }
    }

    /* renamed from: com.d.b.a.a$f */
    /* loaded from: classes2.dex */
    private class C4349f extends AbstractC4344a {

        /* renamed from: c */
        private int f12760c;

        /* renamed from: d */
        private byte f12761d;

        public C4349f(int i, long j) {
            super();
            this.f12760c = i;
            this.f12761d = (byte) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12760c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12761d;
        }
    }

    /* renamed from: com.d.b.a.a$i */
    /* loaded from: classes2.dex */
    private class C4352i extends AbstractC4344a {

        /* renamed from: c */
        private int f12769c;

        /* renamed from: d */
        private short f12770d;

        public C4352i(int i, long j) {
            super();
            this.f12769c = i;
            this.f12770d = (short) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12769c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12770d;
        }
    }

    /* renamed from: com.d.b.a.a$g */
    /* loaded from: classes2.dex */
    private class C4350g extends AbstractC4344a {

        /* renamed from: c */
        private int f12763c;

        /* renamed from: d */
        private int f12764d;

        public C4350g(int i, long j) {
            super();
            this.f12763c = i;
            this.f12764d = (int) j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12763c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12764d;
        }
    }

    /* renamed from: com.d.b.a.a$h */
    /* loaded from: classes2.dex */
    private class C4351h extends AbstractC4344a {

        /* renamed from: c */
        private int f12766c;

        /* renamed from: d */
        private long f12767d;

        public C4351h(int i, long j) {
            super();
            this.f12766c = i;
            this.f12767d = j;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: a */
        public int mo56031a() {
            return this.f12766c;
        }

        @Override // com.p137d.p142b.p143a.C4342a.AbstractC4353j
        /* renamed from: b */
        public long mo56030b() {
            return this.f12767d;
        }
    }

    /* renamed from: com.d.b.a.a$a */
    /* loaded from: classes2.dex */
    private abstract class AbstractC4344a implements AbstractC4353j {
        private AbstractC4344a() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AbstractC4353j jVar = (AbstractC4353j) obj;
            return mo56031a() == jVar.mo56031a() && mo56030b() == jVar.mo56030b();
        }

        public String toString() {
            return "P(" + mo56031a() + "|" + mo56030b() + ")";
        }
    }
}
