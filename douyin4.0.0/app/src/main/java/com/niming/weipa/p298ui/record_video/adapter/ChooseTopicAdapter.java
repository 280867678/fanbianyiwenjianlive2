package com.niming.weipa.p298ui.record_video.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.record_video.widget.ChooseTopicItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChooseTopicAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0011\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J$\u0010\u0017\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u001d\u001a\u00020\u00192\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "context", "Landroid/content/Context;", "isShowSelected", "", "(Landroid/content/Context;Z)V", "()Z", "setShowSelected", "(Z)V", "onSelectedListener", "Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;", "getOnSelectedListener", "()Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;", "setOnSelectedListener", "(Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "setOnSelectedListener2", "OnSelectedListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.record_video.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ChooseTopicAdapter extends BaseEmptyAdapter<LabelTagInfoModel> {
    @Nullable

    /* renamed from: c */
    private AbstractC6253a f31826c;

    /* renamed from: d */
    private boolean f31827d;

    /* compiled from: ChooseTopicAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;", "", "onSelected", "", "selectedNum", "", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.a.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6253a {
        /* renamed from: a */
        void m7553a(int i, int i2);
    }

    public ChooseTopicAdapter(@Nullable Context context, boolean z) {
        super(context);
        this.f31827d = z;
    }

    public /* synthetic */ ChooseTopicAdapter(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final void m7556a(boolean z) {
        this.f31827d = z;
    }

    /* renamed from: b */
    public final boolean m7555b() {
        return this.f31827d;
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: a */
    protected View mo6830a(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        ChooseTopicItemView chooseTopicItemView = new ChooseTopicItemView(context, this.f31827d);
        chooseTopicItemView.addAdapterReference(this);
        return chooseTopicItemView;
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    @NotNull
    /* renamed from: b */
    protected View mo6827b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@NotNull View itemView, int i, @Nullable LabelTagInfoModel labelTagInfoModel) {
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        if (itemView instanceof ChooseTopicItemView) {
            ((ChooseTopicItemView) itemView).setData(labelTagInfoModel);
            itemView.setOnClickListener(new View$OnClickListenerC6254b(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChooseTopicAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.a.a$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6254b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ int f31829b;

        View$OnClickListenerC6254b(int i) {
            this.f31829b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChooseTopicAdapter.this.listener.mo6818a(this.f31829b, -1, -1);
        }
    }

    @Nullable
    /* renamed from: a */
    public final AbstractC6253a m7561a() {
        return this.f31826c;
    }

    /* renamed from: a */
    public final void m7559a(@Nullable AbstractC6253a aVar) {
        this.f31826c = aVar;
    }

    /* renamed from: b */
    public final void m7554b(@Nullable AbstractC6253a aVar) {
        this.f31826c = aVar;
    }
}
