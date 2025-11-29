package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickItemView;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FeedbackImagePickAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0012H\u0016J$\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\u0006\u0010 \u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0014J\u0017\u0010\f\u001a\u00020\u001e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\b\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "context", "Landroid/content/Context;", "isVideo", "", "(Landroid/content/Context;Z)V", "feedbackImagePickAdapterListener", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "getFeedbackImagePickAdapterListener", "()Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "setFeedbackImagePickAdapterListener", "(Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;)V", "()Z", "setVideo", "(Z)V", "maxCount", "", "getMaxCount", "()I", "setMaxCount", "(I)V", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "getItemCount", "onBindView", "", "itemView", "position", "itemData", "setFeedbackImagePickAdapterListener1", "FeedbackImagePickAdapterListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.feedback.widget.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FeedbackImagePickAdapter extends BaseAdapter<BaseMedia> {

    /* renamed from: a */
    private int f29768a;
    @Nullable

    /* renamed from: b */
    private AbstractC5441a f29769b;

    /* renamed from: c */
    private boolean f29770c;

    /* compiled from: FeedbackImagePickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "", "clickAdd", "", "clickCell", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.widget.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5441a {
        /* renamed from: a */
        void mo7633a();

        /* renamed from: a */
        void mo7632a(@Nullable BaseMedia baseMedia, int i);
    }

    public FeedbackImagePickAdapter(@Nullable Context context, boolean z) {
        super(context);
        this.f29770c = z;
        this.f29768a = 3;
    }

    public /* synthetic */ FeedbackImagePickAdapter(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final void m10691a(boolean z) {
        this.f29770c = z;
    }

    /* renamed from: c */
    public final boolean m10688c() {
        return this.f29770c;
    }

    /* renamed from: a */
    public final int m10695a() {
        return this.f29768a;
    }

    /* renamed from: a */
    public final void m10694a(int i) {
        this.f29768a = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    @NotNull
    public View createItemView(@NotNull Context context, int i, @NotNull ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new FeedbackImagePickItemView(context, this.f29770c);
    }

    /* compiled from: FeedbackImagePickAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$onBindView$1", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;", "clickAdd", "", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "clickCell", "clickDelete", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.widget.b$b */
    /* loaded from: classes2.dex */
    public static final class C5442b implements FeedbackImagePickItemView.AbstractC5433b {

        /* renamed from: b */
        final /* synthetic */ int f29772b;

        C5442b(int i) {
            this.f29772b = i;
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickItemView.AbstractC5433b
        /* renamed from: a */
        public void mo10687a(@Nullable BaseMedia baseMedia) {
            if (FeedbackImagePickAdapter.this.m10690b() != null) {
                AbstractC5441a b = FeedbackImagePickAdapter.this.m10690b();
                if (b == null) {
                    Intrinsics.throwNpe();
                }
                b.mo7633a();
            }
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickItemView.AbstractC5433b
        /* renamed from: b */
        public void mo10686b(@Nullable BaseMedia baseMedia) {
            if (FeedbackImagePickAdapter.this.m10690b() != null) {
                AbstractC5441a b = FeedbackImagePickAdapter.this.m10690b();
                if (b == null) {
                    Intrinsics.throwNpe();
                }
                b.mo7632a(baseMedia, this.f29772b);
            }
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickItemView.AbstractC5433b
        /* renamed from: c */
        public void mo10685c(@Nullable BaseMedia baseMedia) {
            FeedbackImagePickAdapter.this.remove((FeedbackImagePickAdapter) baseMedia);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable BaseMedia baseMedia) {
        if (view instanceof FeedbackImagePickItemView) {
            FeedbackImagePickItemView feedbackImagePickItemView = (FeedbackImagePickItemView) view;
            feedbackImagePickItemView.setFeedbackImagePickItemViewListener(new C5442b(i));
            if (i >= getData().size()) {
                feedbackImagePickItemView.setType(2);
                feedbackImagePickItemView.setData(null);
                return;
            }
            feedbackImagePickItemView.setType(1);
            feedbackImagePickItemView.setData(baseMedia);
        }
    }

    /* renamed from: a */
    public final void m10692a(@Nullable AbstractC5441a aVar) {
        this.f29769b = aVar;
    }

    @Nullable
    /* renamed from: b */
    public final AbstractC5441a m10690b() {
        return this.f29769b;
    }

    @JvmName(name = "setFeedbackImagePickAdapterListener1")
    /* renamed from: b */
    public final void m10689b(@Nullable AbstractC5441a aVar) {
        this.f29769b = aVar;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return super.getItemCount() == this.f29768a ? super.getItemCount() : super.getItemCount() + 1;
    }
}
