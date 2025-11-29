package p465j.p466a.p467a.p470j;

import p465j.p466a.p467a.AbstractC7588a;
import p465j.p466a.p467a.C7591d;
import p465j.p466a.p467a.C7593f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j.a.a.j.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7605a<T> {

    /* renamed from: a */
    protected final AbstractC7588a<T, ?> f27528a;

    /* renamed from: b */
    protected final C7593f<T> f27529b;

    /* renamed from: c */
    protected final String f27530c;

    /* renamed from: d */
    protected final String[] f27531d;

    /* renamed from: e */
    protected final Thread f27532e = Thread.currentThread();

    public AbstractC7605a(AbstractC7588a<T, ?> abstractC7588a, String str, String[] strArr) {
        this.f27528a = abstractC7588a;
        this.f27529b = new C7593f<>(abstractC7588a);
        this.f27530c = str;
        this.f27531d = strArr;
    }

    /* renamed from: b */
    public static String[] m32367b(Object[] objArr) {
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
    public void mo26222a() {
        if (Thread.currentThread() == this.f27532e) {
            return;
        }
        throw new C7591d("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
    }
}
