package com.niming.weipa.p298ui.feedback.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.niming.weipa.p298ui.feedback.widget.FeedbackReceiveBootChildItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FeedbackReceiveBootAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\"\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/adapter/FeedbackReceiveBootAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/niming/weipa/model/FeedbackReplyBotModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "itemView", "position", "itemData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.feedback.a.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FeedbackReceiveBootAdapter extends BaseAdapter<FeedbackReplyBotModel> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReceiveBootAdapter(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new FeedbackReceiveBootChildItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @NotNull FeedbackReplyBotModel itemData) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        if (view instanceof FeedbackReceiveBootChildItemView) {
            ((FeedbackReceiveBootChildItemView) view).setData(itemData);
            view.setOnClickListener(new View$OnClickListenerC5423a(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeedbackReceiveBootAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.a.b$a */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5423a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f29695b;

        View$OnClickListenerC5423a(int i) {
            this.f29695b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FeedbackReceiveBootAdapter.this.listener.mo6818a(this.f29695b, -1, -1);
        }
    }
}
