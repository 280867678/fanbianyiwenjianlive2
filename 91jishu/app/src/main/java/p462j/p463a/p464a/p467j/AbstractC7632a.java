package p462j.p463a.p464a.p467j;

import p462j.p463a.p464a.AbstractC7615a;
import p462j.p463a.p464a.C7618d;
import p462j.p463a.p464a.C7620f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j.a.a.j.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7632a<T> {

    /* renamed from: a */
    protected final AbstractC7615a<T, ?> f30377a;

    /* renamed from: b */
    protected final C7620f<T> f30378b;

    /* renamed from: c */
    protected final String f30379c;

    /* renamed from: d */
    protected final String[] f30380d;

    /* renamed from: e */
    protected final Thread f30381e = Thread.currentThread();

    public AbstractC7632a(AbstractC7615a<T, ?> abstractC7615a, String str, String[] strArr) {
        this.f30377a = abstractC7615a;
        this.f30378b = new C7620f<>(abstractC7615a);
        this.f30379c = str;
        this.f30380d = strArr;
    }

    /* renamed from: b */
    public static String[] m406b(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return strArr;
    }

    /* renamed from: a */
    public void m407a() {
        if (Thread.currentThread() == this.f30381e) {
            return;
        }
        throw new C7618d("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
    }
}
