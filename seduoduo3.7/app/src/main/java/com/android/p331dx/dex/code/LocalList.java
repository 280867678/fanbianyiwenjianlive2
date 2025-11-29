package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecSet;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.FixedSizeList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.android.dx.dex.code.LocalList */
/* loaded from: classes.dex */
public final class LocalList extends FixedSizeList {

    /* renamed from: c */
    public static final LocalList f9874c = new LocalList(0);

    /* renamed from: com.android.dx.dex.code.LocalList$Disposition */
    /* loaded from: classes.dex */
    public enum Disposition {
        START,
        END_SIMPLY,
        END_REPLACED,
        END_MOVED,
        END_CLOBBERED_BY_PREV,
        END_CLOBBERED_BY_NEXT
    }

    /* renamed from: com.android.dx.dex.code.LocalList$MakeState */
    /* loaded from: classes.dex */
    public static class MakeState {

        /* renamed from: a */
        public final ArrayList<Entry> f9886a;

        /* renamed from: b */
        public int f9887b = 0;

        /* renamed from: c */
        public RegisterSpecSet f9888c = null;

        /* renamed from: d */
        public int[] f9889d = null;

        /* renamed from: e */
        public final int f9890e = 0;

        public MakeState(int i) {
            this.f9886a = new ArrayList<>(i);
        }

        /* renamed from: a */
        public final void m34464a(int i, int i2) {
            boolean z = this.f9889d == null;
            if (i == this.f9890e && !z) {
                return;
            }
            if (i < this.f9890e) {
                throw new RuntimeException("shouldn't happen");
            } else if (z || i2 >= this.f9889d.length) {
                int i3 = i2 + 1;
                RegisterSpecSet registerSpecSet = new RegisterSpecSet(i3);
                int[] iArr = new int[i3];
                Arrays.fill(iArr, -1);
                if (!z) {
                    registerSpecSet.m33927a(this.f9888c);
                    int[] iArr2 = this.f9889d;
                    System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                }
                this.f9888c = registerSpecSet;
                this.f9889d = iArr;
            }
        }

        /* renamed from: b */
        public void m34457b(int i, RegisterSpec registerSpec) {
            m34461a(i, registerSpec, Disposition.END_SIMPLY);
        }

        /* renamed from: c */
        public void m34456c(int i, RegisterSpec registerSpec) {
            RegisterSpec registerSpec2;
            RegisterSpec registerSpec3;
            int j = registerSpec.m33959j();
            RegisterSpec a = m34459a(registerSpec);
            m34464a(i, j);
            RegisterSpec registerSpec4 = this.f9888c.get(j);
            if (!a.m33968b(registerSpec4)) {
                RegisterSpec a2 = this.f9888c.m33928a(a);
                if (a2 != null) {
                    m34458b(i, Disposition.END_MOVED, a2);
                }
                int i2 = this.f9889d[j];
                if (registerSpec4 != null) {
                    m34463a(i, Disposition.END_REPLACED, registerSpec4);
                } else if (i2 >= 0) {
                    Entry entry = this.f9886a.get(i2);
                    if (entry.m34477a() == i) {
                        if (entry.m34474a(a)) {
                            this.f9886a.set(i2, null);
                            this.f9887b++;
                            this.f9888c.m33923c(a);
                            this.f9889d[j] = -1;
                            return;
                        }
                        this.f9886a.set(i2, entry.m34476a(Disposition.END_REPLACED));
                    }
                }
                if (j > 0 && (registerSpec3 = this.f9888c.get(j - 1)) != null && registerSpec3.m33957p()) {
                    m34458b(i, Disposition.END_CLOBBERED_BY_NEXT, registerSpec3);
                }
                if (a.m33957p() && (registerSpec2 = this.f9888c.get(j + 1)) != null) {
                    m34458b(i, Disposition.END_CLOBBERED_BY_PREV, registerSpec2);
                }
                m34463a(i, Disposition.START, a);
            }
        }

        /* renamed from: b */
        public final void m34458b(int i, Disposition disposition, RegisterSpec registerSpec) {
            if (disposition != Disposition.START) {
                int i2 = this.f9889d[registerSpec.m33959j()];
                if (i2 >= 0) {
                    Entry entry = this.f9886a.get(i2);
                    if (entry.m34477a() == i && entry.m34469f().equals(registerSpec)) {
                        this.f9886a.set(i2, entry.m34476a(disposition));
                        this.f9888c.m33922d(registerSpec);
                        return;
                    }
                }
                m34461a(i, registerSpec, disposition);
                return;
            }
            throw new RuntimeException("shouldn't happen");
        }

        /* renamed from: a */
        public void m34460a(int i, RegisterSpecSet registerSpecSet) {
            int q = registerSpecSet.m33921q();
            m34464a(i, q - 1);
            for (int i2 = 0; i2 < q; i2++) {
                RegisterSpec registerSpec = this.f9888c.get(i2);
                RegisterSpec a = m34459a(registerSpecSet.get(i2));
                if (registerSpec == null) {
                    if (a != null) {
                        m34456c(i, a);
                    }
                } else if (a == null) {
                    m34457b(i, registerSpec);
                } else if (!a.m33968b(registerSpec)) {
                    m34457b(i, registerSpec);
                    m34456c(i, a);
                }
            }
        }

        /* renamed from: a */
        public void m34461a(int i, RegisterSpec registerSpec, Disposition disposition) {
            int j = registerSpec.m33959j();
            RegisterSpec a = m34459a(registerSpec);
            m34464a(i, j);
            if (this.f9889d[j] < 0 && !m34462a(i, a)) {
                m34463a(i, disposition, a);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
            r5.f9888c.m33922d(r7);
            r4 = null;
            r5.f9886a.set(r0, null);
            r5.f9887b++;
            r7 = r7.m33959j();
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
            r0 = r0 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
            if (r0 < 0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
            r4 = r5.f9886a.get(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
            if (r4 != null) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
            if (r4.m34469f().m33959j() != r7) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
            r2 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
            if (r2 == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
            r5.f9889d[r7] = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
            if (r4.m34477a() != r6) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
            r5.f9886a.set(r0, r4.m34476a(com.android.p331dx.dex.code.LocalList.Disposition.f9876b));
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
            return true;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean m34462a(int r6, com.android.p331dx.rop.code.RegisterSpec r7) {
            /*
                r5 = this;
                java.util.ArrayList<com.android.dx.dex.code.LocalList$Entry> r0 = r5.f9886a
                int r0 = r0.size()
                r1 = 1
                int r0 = r0 - r1
            L8:
                r2 = 0
                if (r0 < 0) goto L27
                java.util.ArrayList<com.android.dx.dex.code.LocalList$Entry> r3 = r5.f9886a
                java.lang.Object r3 = r3.get(r0)
                com.android.dx.dex.code.LocalList$Entry r3 = (com.android.p331dx.dex.code.LocalList.Entry) r3
                if (r3 != 0) goto L16
                goto L24
            L16:
                int r4 = r3.m34477a()
                if (r4 == r6) goto L1d
                return r2
            L1d:
                boolean r3 = r3.m34474a(r7)
                if (r3 == 0) goto L24
                goto L27
            L24:
                int r0 = r0 + (-1)
                goto L8
            L27:
                com.android.dx.rop.code.RegisterSpecSet r3 = r5.f9888c
                r3.m33922d(r7)
                java.util.ArrayList<com.android.dx.dex.code.LocalList$Entry> r3 = r5.f9886a
                r4 = 0
                r3.set(r0, r4)
                int r3 = r5.f9887b
                int r3 = r3 + r1
                r5.f9887b = r3
                int r7 = r7.m33959j()
            L3b:
                int r0 = r0 + (-1)
                if (r0 < 0) goto L56
                java.util.ArrayList<com.android.dx.dex.code.LocalList$Entry> r3 = r5.f9886a
                java.lang.Object r3 = r3.get(r0)
                r4 = r3
                com.android.dx.dex.code.LocalList$Entry r4 = (com.android.p331dx.dex.code.LocalList.Entry) r4
                if (r4 != 0) goto L4b
                goto L3b
            L4b:
                com.android.dx.rop.code.RegisterSpec r3 = r4.m34469f()
                int r3 = r3.m33959j()
                if (r3 != r7) goto L3b
                r2 = 1
            L56:
                if (r2 == 0) goto L6d
                int[] r2 = r5.f9889d
                r2[r7] = r0
                int r7 = r4.m34477a()
                if (r7 != r6) goto L6d
                java.util.ArrayList<com.android.dx.dex.code.LocalList$Entry> r6 = r5.f9886a
                com.android.dx.dex.code.LocalList$Disposition r7 = com.android.p331dx.dex.code.LocalList.Disposition.END_SIMPLY
                com.android.dx.dex.code.LocalList$Entry r7 = r4.m34476a(r7)
                r6.set(r0, r7)
            L6d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.dex.code.LocalList.MakeState.m34462a(int, com.android.dx.rop.code.RegisterSpec):boolean");
        }

        /* renamed from: a */
        public static RegisterSpec m34459a(RegisterSpec registerSpec) {
            return (registerSpec == null || registerSpec.getType() != Type.f10907k) ? registerSpec : registerSpec.m33972a(Type.f10915s);
        }

        /* renamed from: a */
        public final void m34463a(int i, Disposition disposition, RegisterSpec registerSpec) {
            int j = registerSpec.m33959j();
            this.f9886a.add(new Entry(i, disposition, registerSpec));
            if (disposition == Disposition.START) {
                this.f9888c.m33923c(registerSpec);
                this.f9889d[j] = -1;
                return;
            }
            this.f9888c.m33922d(registerSpec);
            this.f9889d[j] = this.f9886a.size() - 1;
        }

        /* renamed from: a */
        public LocalList m34465a() {
            m34464a(Integer.MAX_VALUE, 0);
            int size = this.f9886a.size();
            int i = size - this.f9887b;
            if (i == 0) {
                return LocalList.f9874c;
            }
            Entry[] entryArr = new Entry[i];
            if (size == i) {
                this.f9886a.toArray(entryArr);
            } else {
                Iterator<Entry> it = this.f9886a.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Entry next = it.next();
                    if (next != null) {
                        i2++;
                        entryArr[i2] = next;
                    }
                }
            }
            Arrays.sort(entryArr);
            LocalList localList = new LocalList(i);
            for (int i3 = 0; i3 < i; i3++) {
                localList.m34479a(i3, entryArr[i3]);
            }
            localList.mo33273j();
            return localList;
        }
    }

    public LocalList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34479a(int i, Entry entry) {
        m33322a(i, (Object) entry);
    }

    public Entry get(int i) {
        return (Entry) m33318c(i);
    }

    /* renamed from: a */
    public static LocalList m34478a(DalvInsnList dalvInsnList) {
        int size = dalvInsnList.size();
        MakeState makeState = new MakeState(size);
        for (int i = 0; i < size; i++) {
            DalvInsn dalvInsn = dalvInsnList.get(i);
            if (dalvInsn instanceof LocalSnapshot) {
                makeState.m34460a(dalvInsn.m34532e(), ((LocalSnapshot) dalvInsn).m34455n());
            } else if (dalvInsn instanceof LocalStart) {
                makeState.m34456c(dalvInsn.m34532e(), ((LocalStart) dalvInsn).m34452n());
            }
        }
        return makeState.m34465a();
    }

    /* renamed from: com.android.dx.dex.code.LocalList$Entry */
    /* loaded from: classes.dex */
    public static class Entry implements Comparable<Entry> {

        /* renamed from: a */
        public final int f9882a;

        /* renamed from: b */
        public final Disposition f9883b;

        /* renamed from: c */
        public final RegisterSpec f9884c;

        /* renamed from: d */
        public final CstType f9885d;

        public Entry(int i, Disposition disposition, RegisterSpec registerSpec) {
            if (i < 0) {
                throw new IllegalArgumentException("address < 0");
            } else if (disposition != null) {
                try {
                    if (registerSpec.m33961h() != null) {
                        this.f9882a = i;
                        this.f9883b = disposition;
                        this.f9884c = registerSpec;
                        this.f9885d = CstType.m33764b(registerSpec.getType());
                        return;
                    }
                    throw new NullPointerException("spec.getLocalItem() == null");
                } catch (NullPointerException unused) {
                    throw new NullPointerException("spec == null");
                }
            } else {
                throw new NullPointerException("disposition == null");
            }
        }

        /* renamed from: a */
        public int compareTo(Entry entry) {
            int i = this.f9882a;
            int i2 = entry.f9882a;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            boolean i3 = m34466i();
            if (i3 != entry.m34466i()) {
                return i3 ? 1 : -1;
            }
            return this.f9884c.compareTo(entry.f9884c);
        }

        /* renamed from: b */
        public boolean m34473b(Entry entry) {
            return m34474a(entry.f9884c);
        }

        /* renamed from: c */
        public Disposition m34472c() {
            return this.f9883b;
        }

        /* renamed from: d */
        public CstString m34471d() {
            return this.f9884c.m33961h().m34000a();
        }

        /* renamed from: e */
        public int m34470e() {
            return this.f9884c.m33959j();
        }

        public boolean equals(Object obj) {
            return (obj instanceof Entry) && compareTo((Entry) obj) == 0;
        }

        /* renamed from: f */
        public RegisterSpec m34469f() {
            return this.f9884c;
        }

        /* renamed from: g */
        public CstString m34468g() {
            return this.f9884c.m33961h().m33996c();
        }

        /* renamed from: h */
        public CstType m34467h() {
            return this.f9885d;
        }

        /* renamed from: i */
        public boolean m34466i() {
            return this.f9883b == Disposition.START;
        }

        public String toString() {
            return Integer.toHexString(this.f9882a) + " " + this.f9883b + " " + this.f9884c;
        }

        /* renamed from: a */
        public int m34477a() {
            return this.f9882a;
        }

        /* renamed from: a */
        public boolean m34474a(RegisterSpec registerSpec) {
            return this.f9884c.m33968b(registerSpec);
        }

        /* renamed from: a */
        public Entry m34476a(Disposition disposition) {
            return disposition == this.f9883b ? this : new Entry(this.f9882a, disposition, this.f9884c);
        }
    }
}
