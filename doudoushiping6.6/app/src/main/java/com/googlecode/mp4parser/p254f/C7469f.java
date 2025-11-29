package com.googlecode.mp4parser.p254f;

/* renamed from: com.googlecode.mp4parser.f.f */
/* loaded from: classes4.dex */
public class C7469f {

    /* renamed from: a */
    private transient C7470a[] f24935a;

    /* renamed from: b */
    private transient int f24936b;

    /* renamed from: c */
    private int f24937c;

    /* renamed from: d */
    private float f24938d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.googlecode.mp4parser.f.f$a */
    /* loaded from: classes4.dex */
    public static class C7470a {

        /* renamed from: a */
        int f24939a;

        /* renamed from: b */
        int f24940b;

        /* renamed from: c */
        Object f24941c;

        /* renamed from: d */
        C7470a f24942d;

        protected C7470a(int i, int i2, Object obj, C7470a aVar) {
            this.f24939a = i;
            this.f24940b = i2;
            this.f24941c = obj;
            this.f24942d = aVar;
        }
    }

    public C7469f() {
        this(20, 0.75f);
    }

    public C7469f(int i) {
        this(i, 0.75f);
    }

    public C7469f(int i, float f) {
        if (i < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i);
        } else if (f > 0.0f) {
            i = i == 0 ? 1 : i;
            this.f24938d = f;
            this.f24935a = new C7470a[i];
            this.f24937c = (int) (i * f);
        } else {
            throw new IllegalArgumentException("Illegal Load: " + f);
        }
    }

    /* renamed from: a */
    public int m45132a() {
        return this.f24936b;
    }

    /* renamed from: b */
    public boolean m45128b() {
        return this.f24936b == 0;
    }

    /* renamed from: a */
    public boolean m45129a(Object obj) {
        if (obj != null) {
            C7470a[] aVarArr = this.f24935a;
            int length = aVarArr.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    return false;
                }
                for (C7470a aVar = aVarArr[i]; aVar != null; aVar = aVar.f24942d) {
                    if (aVar.f24941c.equals(obj)) {
                        return true;
                    }
                }
                length = i;
            }
        } else {
            throw new NullPointerException();
        }
    }

    /* renamed from: b */
    public boolean m45126b(Object obj) {
        return m45129a(obj);
    }

    /* renamed from: a */
    public boolean m45131a(int i) {
        C7470a[] aVarArr = this.f24935a;
        for (C7470a aVar = aVarArr[(Integer.MAX_VALUE & i) % aVarArr.length]; aVar != null; aVar = aVar.f24942d) {
            if (aVar.f24939a == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public Object m45127b(int i) {
        C7470a[] aVarArr = this.f24935a;
        for (C7470a aVar = aVarArr[(Integer.MAX_VALUE & i) % aVarArr.length]; aVar != null; aVar = aVar.f24942d) {
            if (aVar.f24939a == i) {
                return aVar.f24941c;
            }
        }
        return null;
    }

    /* renamed from: c */
    protected void m45125c() {
        C7470a[] aVarArr = this.f24935a;
        int length = aVarArr.length;
        int i = (length * 2) + 1;
        C7470a[] aVarArr2 = new C7470a[i];
        this.f24937c = (int) (i * this.f24938d);
        this.f24935a = aVarArr2;
        while (true) {
            int i2 = length - 1;
            if (length > 0) {
                C7470a aVar = aVarArr[i2];
                while (aVar != null) {
                    C7470a aVar2 = aVar.f24942d;
                    int i3 = (aVar.f24939a & Integer.MAX_VALUE) % i;
                    aVar.f24942d = aVarArr2[i3];
                    aVarArr2[i3] = aVar;
                    aVar = aVar2;
                }
                length = i2;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public Object m45130a(int i, Object obj) {
        C7470a[] aVarArr = this.f24935a;
        int i2 = Integer.MAX_VALUE & i;
        int length = i2 % aVarArr.length;
        for (C7470a aVar = aVarArr[length]; aVar != null; aVar = aVar.f24942d) {
            if (aVar.f24939a == i) {
                Object obj2 = aVar.f24941c;
                aVar.f24941c = obj;
                return obj2;
            }
        }
        if (this.f24936b >= this.f24937c) {
            m45125c();
            aVarArr = this.f24935a;
            length = i2 % aVarArr.length;
        }
        aVarArr[length] = new C7470a(i, i, obj, aVarArr[length]);
        this.f24936b++;
        return null;
    }

    /* renamed from: c */
    public Object m45124c(int i) {
        C7470a[] aVarArr = this.f24935a;
        int length = (Integer.MAX_VALUE & i) % aVarArr.length;
        C7470a aVar = null;
        for (C7470a aVar2 = aVarArr[length]; aVar2 != null; aVar2 = aVar2.f24942d) {
            if (aVar2.f24939a == i) {
                if (aVar != null) {
                    aVar.f24942d = aVar2.f24942d;
                } else {
                    aVarArr[length] = aVar2.f24942d;
                }
                this.f24936b--;
                Object obj = aVar2.f24941c;
                aVar2.f24941c = null;
                return obj;
            }
            aVar = aVar2;
        }
        return null;
    }

    /* renamed from: d */
    public synchronized void m45123d() {
        C7470a[] aVarArr = this.f24935a;
        int length = aVarArr.length;
        while (true) {
            length--;
            if (length >= 0) {
                aVarArr[length] = null;
            } else {
                this.f24936b = 0;
            }
        }
    }
}
