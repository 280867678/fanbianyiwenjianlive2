package p067e.p282r.p283a.p284a.p285a;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: e.r.a.a.a.i */
/* loaded from: classes.dex */
public interface RefreshKernel {
    /* renamed from: a */
    RefreshKernel mo4744a(int i);

    /* renamed from: a */
    RefreshKernel mo4743a(@NonNull RefreshState refreshState);

    /* renamed from: a */
    RefreshKernel mo4742a(@NonNull RefreshInternal hVar);

    /* renamed from: a */
    RefreshKernel mo4741a(@NonNull RefreshInternal hVar, int i);

    /* renamed from: a */
    RefreshKernel mo4740a(@NonNull RefreshInternal hVar, boolean z);

    ValueAnimator animSpinner(int i);

    RefreshKernel finishTwoLevel();

    @NonNull
    RefreshLayout getRefreshLayout();

    RefreshKernel moveSpinner(int i, boolean z);

    RefreshKernel startTwoLevel(boolean z);
}
