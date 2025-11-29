package p468j.p469a.p470a.p473j;

import p468j.p469a.p470a.AbstractC7981a;
import p468j.p469a.p470a.C7984d;
import p468j.p469a.p470a.C7986f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j.a.a.j.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7998a<T> {

    /* renamed from: a */
    protected final AbstractC7981a<T, ?> f31249a;

    /* renamed from: b */
    protected final C7986f<T> f31250b;

    /* renamed from: c */
    protected final String f31251c;

    /* renamed from: d */
    protected final String[] f31252d;

    /* renamed from: e */
    protected final Thread f31253e = Thread.currentThread();

    public AbstractC7998a(AbstractC7981a<T, ?> abstractC7981a, String str, String[] strArr) {
        this.f31249a = abstractC7981a;
        this.f31250b = new C7986f<>(abstractC7981a);
        this.f31251c = str;
        this.f31252d = strArr;
    }

    /* renamed from: b */
    public static String[] m438b(Object[] objArr) {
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
    public void m439a() {
        if (Thread.currentThread() == this.f31253e) {
            return;
        }
        throw new C7984d("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
    }
}
