package com.niming.weipa.ui.record_video.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.record_video.widget.ChooseTopicItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChooseTopicAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0011\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J$\u0010\u0017\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\u001d\u001a\u00020\u00192\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter;", "Lcom/niming/baseadapter/BaseEmptyAdapter;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "context", "Landroid/content/Context;", "isShowSelected", "", "(Landroid/content/Context;Z)V", "()Z", "setShowSelected", "(Z)V", "onSelectedListener", "Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;", "getOnSelectedListener", "()Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;", "setOnSelectedListener", "(Lcom/niming/weipa/ui/record_video/adapter/ChooseTopicAdapter$OnSelectedListener;)V", "createCommonItemView", "Landroid/view/View;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "createNullItemView", "onBindView", "", "itemView", "position", "itemData", "setOnSelectedListener2", "OnSelectedListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.baseadapter.b<LabelTagInfoModel> {
    @Nullable
    private AbstractC0333a q0;
    private boolean r0;

    /* compiled from: ChooseTopicAdapter.kt */
    /* renamed from: com.niming.weipa.ui.record_video.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0333a {
        void a(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChooseTopicAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ int p0;

        b(int i) {
            this.p0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.niming.baseadapter.a) a.this).listener.a(this.p0, -1, -1);
        }
    }

    public a(@Nullable Context context, boolean z) {
        super(context);
        this.r0 = z;
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View b(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    @Nullable
    public final AbstractC0333a d() {
        return this.q0;
    }

    public final boolean e() {
        return this.r0;
    }

    public /* synthetic */ a(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    public final void b(@Nullable AbstractC0333a aVar) {
        this.q0 = aVar;
    }

    public final void a(boolean z) {
        this.r0 = z;
    }

    @Override // com.niming.baseadapter.b
    @NotNull
    protected View a(@Nullable Context context, int i, @Nullable ViewGroup viewGroup) {
        ChooseTopicItemView chooseTopicItemView = new ChooseTopicItemView(context, this.r0);
        chooseTopicItemView.addAdapterReference(this);
        return chooseTopicItemView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@NotNull View itemView, int i, @Nullable LabelTagInfoModel labelTagInfoModel) {
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        if (itemView instanceof ChooseTopicItemView) {
            ((ChooseTopicItemView) itemView).setData(labelTagInfoModel);
            itemView.setOnClickListener(new b(i));
        }
    }

    public final void a(@Nullable AbstractC0333a aVar) {
        this.q0 = aVar;
    }
}
