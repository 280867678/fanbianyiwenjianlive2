package com.niming.weipa.p298ui.discovered.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.discovered.widget.DiscoverSortOtherTypeViewItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverTypeOtherAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J$\u0010\u0013\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J>\u0010\u0006\u001a\u00020\u000e26\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007J$\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0014R@\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/adapter/DiscoverTypeOtherAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/VideoInfo;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "itemClick", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "v", "", "position", "", "createCommonItemView", "viewType", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "method", "onBindView", "itemView", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.a.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DiscoverTypeOtherAdapter extends BaseEmptyAdapter<VideoInfo> {

    /* renamed from: c */
    private Function2<? super View, ? super Integer, Unit> f29467c;

    public DiscoverTypeOtherAdapter(@Nullable Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: a */
    protected View mo6830a(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new DiscoverSortOtherTypeViewItem(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: b */
    protected View mo6827b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable VideoInfo videoInfo) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～～");
        } else {
            boolean z = view instanceof DiscoverSortOtherTypeViewItem;
        }
    }

    /* renamed from: a */
    public final void m10948a(@NotNull Function2<? super View, ? super Integer, Unit> method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.f29467c = method;
    }
}
