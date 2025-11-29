package com.p168a.p169a.p171b;

/* renamed from: com.a.a.b.b */
/* loaded from: classes.dex */
public class ClassWriter {

    /* renamed from: a */
    int f7394a;

    /* renamed from: b */
    int f7395b;

    /* renamed from: c */
    final ByteVector f7396c;

    /* renamed from: d */
    Item[] f7397d;

    /* renamed from: e */
    int f7398e;

    /* renamed from: f */
    final Item f7399f;

    /* renamed from: g */
    final Item f7400g;

    /* renamed from: h */
    final Item f7401h;

    /* renamed from: i */
    String f7402i;

    /* renamed from: j */
    FieldWriter f7403j;

    /* renamed from: k */
    FieldWriter f7404k;

    /* renamed from: l */
    MethodWriter f7405l;

    /* renamed from: m */
    MethodWriter f7406m;

    /* renamed from: n */
    private int f7407n;

    /* renamed from: o */
    private int f7408o;

    /* renamed from: p */
    private int f7409p;

    /* renamed from: q */
    private int f7410q;

    /* renamed from: r */
    private int[] f7411r;

    public ClassWriter() {
        this(0);
    }

    private ClassWriter(int i) {
        this.f7395b = 1;
        this.f7396c = new ByteVector();
        this.f7397d = new Item[256];
        this.f7398e = (int) (this.f7397d.length * 0.75d);
        this.f7399f = new Item();
        this.f7400g = new Item();
        this.f7401h = new Item();
    }

    /* renamed from: a */
    public void m17386a(int i, int i2, String str, String str2, String[] strArr) {
        this.f7394a = i;
        this.f7407n = i2;
        this.f7408o = m17378b(str).f7416a;
        this.f7402i = str;
        this.f7409p = str2 == null ? 0 : m17378b(str2).f7416a;
        if (strArr != null && strArr.length > 0) {
            this.f7410q = strArr.length;
            this.f7411r = new int[this.f7410q];
            for (int i3 = 0; i3 < this.f7410q; i3++) {
                this.f7411r[i3] = m17378b(strArr[i3]).f7416a;
            }
        }
    }

    /* renamed from: a */
    public byte[] m17387a() {
        int i = (this.f7410q * 2) + 24;
        int i2 = 0;
        for (FieldWriter cVar = this.f7403j; cVar != null; cVar = cVar.f7412a) {
            i2++;
            i += cVar.m17374b();
        }
        int i3 = 0;
        for (MethodWriter gVar = this.f7405l; gVar != null; gVar = gVar.f7429a) {
            i3++;
            i += gVar.m17358b();
        }
        ByteVector aVar = new ByteVector(i + this.f7396c.f7393b);
        aVar.m17389c(-889275714).m17389c(this.f7394a);
        aVar.m17391b(this.f7395b).m17392a(this.f7396c.f7392a, 0, this.f7396c.f7393b);
        aVar.m17391b(this.f7407n & (-393217)).m17391b(this.f7408o).m17391b(this.f7409p);
        aVar.m17391b(this.f7410q);
        for (int i4 = 0; i4 < this.f7410q; i4++) {
            aVar.m17391b(this.f7411r[i4]);
        }
        aVar.m17391b(i2);
        for (FieldWriter cVar2 = this.f7403j; cVar2 != null; cVar2 = cVar2.f7412a) {
            cVar2.m17375a(aVar);
        }
        aVar.m17391b(i3);
        for (MethodWriter gVar2 = this.f7405l; gVar2 != null; gVar2 = gVar2.f7429a) {
            gVar2.m17361a(aVar);
        }
        aVar.m17391b(0);
        return aVar.f7392a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Item m17384a(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            this.f7399f.m17373a(intValue);
            Item a = m17385a(this.f7399f);
            if (a != null) {
                return a;
            }
            this.f7396c.m17395a(3).m17389c(intValue);
            int i = this.f7395b;
            this.f7395b = i + 1;
            Item dVar = new Item(i, this.f7399f);
            m17379b(dVar);
            return dVar;
        } else if (obj instanceof String) {
            return m17377c((String) obj);
        } else {
            if (obj instanceof Type) {
                Type hVar = (Type) obj;
                return m17378b(hVar.f7448j == 10 ? hVar.m17353a() : hVar.m17350b());
            }
            throw new IllegalArgumentException("value " + obj);
        }
    }

    /* renamed from: a */
    public int m17383a(String str) {
        this.f7399f.m17372a(1, str, null, null);
        Item a = m17385a(this.f7399f);
        if (a == null) {
            this.f7396c.m17395a(1).m17393a(str);
            int i = this.f7395b;
            this.f7395b = i + 1;
            a = new Item(i, this.f7399f);
            m17379b(a);
        }
        return a.f7416a;
    }

    /* renamed from: b */
    public Item m17378b(String str) {
        this.f7400g.m17372a(7, str, null, null);
        Item a = m17385a(this.f7400g);
        if (a != null) {
            return a;
        }
        this.f7396c.m17390b(7, m17383a(str));
        int i = this.f7395b;
        this.f7395b = i + 1;
        Item dVar = new Item(i, this.f7400g);
        m17379b(dVar);
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Item m17381a(String str, String str2, String str3) {
        this.f7401h.m17372a(9, str, str2, str3);
        Item a = m17385a(this.f7401h);
        if (a != null) {
            return a;
        }
        int i = m17378b(str).f7416a;
        this.f7396c.m17390b(9, i).m17391b(m17382a(str2, str3).f7416a);
        int i2 = this.f7395b;
        this.f7395b = i2 + 1;
        Item dVar = new Item(i2, this.f7401h);
        m17379b(dVar);
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Item m17380a(String str, String str2, String str3, boolean z) {
        int i = z ? 11 : 10;
        this.f7401h.m17372a(i, str, str2, str3);
        Item a = m17385a(this.f7401h);
        if (a != null) {
            return a;
        }
        this.f7396c.m17390b(i, m17378b(str).f7416a).m17391b(m17382a(str2, str3).f7416a);
        int i2 = this.f7395b;
        this.f7395b = i2 + 1;
        Item dVar = new Item(i2, this.f7401h);
        m17379b(dVar);
        return dVar;
    }

    /* renamed from: c */
    private Item m17377c(String str) {
        this.f7400g.m17372a(8, str, null, null);
        Item a = m17385a(this.f7400g);
        if (a != null) {
            return a;
        }
        this.f7396c.m17390b(8, m17383a(str));
        int i = this.f7395b;
        this.f7395b = i + 1;
        Item dVar = new Item(i, this.f7400g);
        m17379b(dVar);
        return dVar;
    }

    /* renamed from: a */
    public Item m17382a(String str, String str2) {
        this.f7400g.m17372a(12, str, str2, null);
        Item a = m17385a(this.f7400g);
        if (a != null) {
            return a;
        }
        int a2 = m17383a(str);
        this.f7396c.m17390b(12, a2).m17391b(m17383a(str2));
        int i = this.f7395b;
        this.f7395b = i + 1;
        Item dVar = new Item(i, this.f7400g);
        m17379b(dVar);
        return dVar;
    }

    /* renamed from: a */
    private Item m17385a(Item dVar) {
        Item dVar2 = this.f7397d[dVar.f7423h % this.f7397d.length];
        while (dVar2 != null && (dVar2.f7417b != dVar.f7417b || !dVar.m17371a(dVar2))) {
            dVar2 = dVar2.f7424i;
        }
        return dVar2;
    }

    /* renamed from: b */
    private void m17379b(Item dVar) {
        if (this.f7395b > this.f7398e) {
            int length = this.f7397d.length;
            int i = (length * 2) + 1;
            Item[] dVarArr = new Item[i];
            for (int i2 = length - 1; i2 >= 0; i2--) {
                Item dVar2 = this.f7397d[i2];
                while (dVar2 != null) {
                    int length2 = dVar2.f7423h % dVarArr.length;
                    Item dVar3 = dVar2.f7424i;
                    dVar2.f7424i = dVarArr[length2];
                    dVarArr[length2] = dVar2;
                    dVar2 = dVar3;
                }
            }
            this.f7397d = dVarArr;
            this.f7398e = (int) (i * 0.75d);
        }
        int i3 = dVar.f7423h;
        Item[] dVarArr2 = this.f7397d;
        int length3 = i3 % dVarArr2.length;
        dVar.f7424i = dVarArr2[length3];
        dVarArr2[length3] = dVar;
    }
}
