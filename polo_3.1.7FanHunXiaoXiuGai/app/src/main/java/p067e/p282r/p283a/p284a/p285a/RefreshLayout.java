package p067e.p282r.p283a.p284a.p285a;

import android.support.annotation.FloatRange;
import android.support.annotation.NonNull;
import android.view.ViewGroup;
import com.scwang.smartrefresh.layout.constant.RefreshState;

/* renamed from: e.r.a.a.a.j */
/* loaded from: classes.dex */
public interface RefreshLayout {
    RefreshLayout closeHeaderOrFooter();

    @NonNull
    ViewGroup getLayout();

    @NonNull
    RefreshState getState();

    RefreshLayout setEnableAutoLoadMore(boolean z);

    RefreshLayout setEnableNestedScroll(boolean z);

    RefreshLayout setHeaderMaxDragRate(@FloatRange(from = 1.0d, m21587to = 10.0d) float f);
}
