package tencent.p458o0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ViewCompat.java */
/* renamed from: tencent.o0.w */
/* loaded from: classes.dex */
public class View$OnApplyWindowInsetsListenerC3608w implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public WindowInsetsCompat f15297a = null;

    /* renamed from: b */
    public final /* synthetic */ View f15298b;

    /* renamed from: c */
    public final /* synthetic */ OnApplyWindowInsetsListener f15299c;

    public View$OnApplyWindowInsetsListenerC3608w(View view, OnApplyWindowInsetsListener lVar) {
        this.f15298b = view;
        this.f15299c = lVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowInsetsCompat k = WindowInsetsCompat.m6582k(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            View view2 = this.f15298b;
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view2.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsets);
            }
            if (k.equals(this.f15297a)) {
                return this.f15299c.mo6541a(view, k).m6584i();
            }
        }
        this.f15297a = k;
        WindowInsetsCompat a = this.f15299c.mo6541a(view, k);
        if (i >= 30) {
            return a.m6584i();
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.requestApplyInsets();
        return a.m6584i();
    }
}
