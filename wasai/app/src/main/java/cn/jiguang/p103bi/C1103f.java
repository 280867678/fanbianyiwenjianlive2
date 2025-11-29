package cn.jiguang.p103bi;

/* renamed from: cn.jiguang.bi.f */
/* loaded from: classes.dex */
public class C1103f extends Exception {

    /* renamed from: a */
    public final int f5818a;

    public C1103f(int i, String str) {
        super(str);
        this.f5818a = i;
    }

    /* renamed from: a */
    public int m19971a() {
        return this.f5818a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "JException(" + this.f5818a + "):" + getLocalizedMessage();
    }
}
