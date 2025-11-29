package cn.jiguang.api;

/* loaded from: classes.dex */
public abstract class BaseLogger {
    public static void flushCached2File() {
    }

    private void log(int i, boolean z, String str, String str2, Throwable th) {
        JCoreManager.onEvent(null, getCommonTag(), 18, str, null, Integer.valueOf(i), Boolean.valueOf(z), str2, th);
    }

    /* renamed from: _d */
    public void m20764_d(String str, String str2, Object... objArr) {
    }

    /* renamed from: d */
    public void m20763d(String str, String str2) {
        log(3, true, str, str2, null);
    }

    /* renamed from: d */
    public void m20762d(String str, String str2, Throwable th) {
        log(3, true, str, str2, th);
    }

    /* renamed from: dd */
    public void m20761dd(String str, String str2) {
        log(3, false, str, str2, null);
    }

    /* renamed from: dd */
    public void m20760dd(String str, String str2, Throwable th) {
        log(3, false, str, str2, th);
    }

    /* renamed from: e */
    public void m20759e(String str, String str2) {
        log(6, true, str, str2, null);
    }

    /* renamed from: e */
    public void m20758e(String str, String str2, Throwable th) {
        log(6, true, str, str2, th);
    }

    /* renamed from: ee */
    public void m20757ee(String str, String str2) {
        log(6, false, str, str2, null);
    }

    /* renamed from: ee */
    public void m20756ee(String str, String str2, Throwable th) {
        log(6, false, str, str2, th);
    }

    public abstract String getCommonTag();

    /* renamed from: i */
    public void m20755i(String str, String str2) {
        log(4, true, str, str2, null);
    }

    /* renamed from: i */
    public void m20754i(String str, String str2, Throwable th) {
        log(4, true, str, str2, th);
    }

    /* renamed from: ii */
    public void m20753ii(String str, String str2) {
        log(4, false, str, str2, null);
    }

    /* renamed from: ii */
    public void m20752ii(String str, String str2, Throwable th) {
        log(4, false, str, str2, th);
    }

    /* renamed from: v */
    public void m20751v(String str, String str2) {
        log(2, true, str, str2, null);
    }

    /* renamed from: v */
    public void m20750v(String str, String str2, Throwable th) {
        log(2, true, str, str2, th);
    }

    /* renamed from: vv */
    public void m20749vv(String str, String str2) {
        log(2, false, str, str2, null);
    }

    /* renamed from: vv */
    public void m20748vv(String str, String str2, Throwable th) {
        log(2, false, str, str2, th);
    }

    /* renamed from: w */
    public void m20747w(String str, String str2) {
        log(5, true, str, str2, null);
    }

    /* renamed from: w */
    public void m20746w(String str, String str2, Throwable th) {
        log(5, true, str, str2, th);
    }

    /* renamed from: ww */
    public void m20745ww(String str, String str2) {
        log(5, false, str, str2, null);
    }

    /* renamed from: ww */
    public void m20744ww(String str, String str2, Throwable th) {
        log(5, false, str, str2, th);
    }
}
