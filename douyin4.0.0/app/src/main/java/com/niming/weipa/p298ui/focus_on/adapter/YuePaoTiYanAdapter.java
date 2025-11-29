package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.FloorFeelModel;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.focus_on.widget.YuePaoTiYanItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuePaoTiYanAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J&\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0004J$\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/FloorFeelModel;", "context", "Landroid/content/Context;", "showUserInfo", "", "(Landroid/content/Context;Z)V", "getShowUserInfo", "()Z", "setShowUserInfo", "(Z)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.af  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class YuePaoTiYanAdapter extends BaseAdapter<FloorFeelModel> {

    /* renamed from: a */
    private boolean f30086a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YuePaoTiYanAdapter(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30086a = z;
    }

    public /* synthetic */ YuePaoTiYanAdapter(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final void m10120a(boolean z) {
        this.f30086a = z;
    }

    /* renamed from: a */
    public final boolean m10123a() {
        return this.f30086a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new YuePaoTiYanItemView(context, this.f30086a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable FloorFeelModel floorFeelModel) {
        if (view instanceof YuePaoTiYanItemView) {
            ((YuePaoTiYanItemView) view).setData(floorFeelModel);
        } else if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        }
    }

    @Nullable
    /* renamed from: a */
    protected final View m10122a(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }
}
