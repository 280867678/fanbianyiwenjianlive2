package cd;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.support.p019v4.util.LruCache;

/* renamed from: cd.̗̖̖̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22671 extends LruCache<Integer, PorterDuffColorFilter> {
    public C22671(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙ */
    public PorterDuffColorFilter m69229(int i, PorterDuff.Mode mode) {
        return get(Integer.valueOf(m69230(i, mode)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public PorterDuffColorFilter m69231(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
        return put(Integer.valueOf(m69230(i, mode)), porterDuffColorFilter);
    }

    /* renamed from: ̗̗ */
    private static int m69230(int i, PorterDuff.Mode mode) {
        return ((i + 31) * 31) + mode.hashCode();
    }
}
