package e.r.a.a.a;

import android.animation.ValueAnimator;
import android.support.annotation.NonNull;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* compiled from: RefreshKernel.java */
/* loaded from: classes.dex */
public interface i {
    i a(int i2);

    i a(@NonNull RefreshState refreshState);

    i a(@NonNull h hVar);

    i a(@NonNull h hVar, int i2);

    i a(@NonNull h hVar, boolean z);

    ValueAnimator animSpinner(int i2);

    i finishTwoLevel();

    @NonNull
    j getRefreshLayout();

    i moveSpinner(int i2, boolean z);

    i startTwoLevel(boolean z);
}
