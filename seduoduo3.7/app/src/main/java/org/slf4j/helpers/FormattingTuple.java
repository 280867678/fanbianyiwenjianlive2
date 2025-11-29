package org.slf4j.helpers;

/* loaded from: classes3.dex */
public class FormattingTuple {

    /* renamed from: a */
    public static FormattingTuple f44435a = new FormattingTuple(null);

    /* renamed from: b */
    public String f44436b;

    /* renamed from: c */
    public Throwable f44437c;

    /* renamed from: d */
    public Object[] f44438d;

    public FormattingTuple(String str) {
        this(str, null, null);
    }

    /* renamed from: a */
    public static Object[] m270a(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        return objArr2;
    }

    public FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.f44436b = str;
        this.f44437c = th;
        if (th == null) {
            this.f44438d = objArr;
        } else {
            this.f44438d = m270a(objArr);
        }
    }
}
