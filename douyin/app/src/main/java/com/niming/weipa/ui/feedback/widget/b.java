package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FeedbackImagePickAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0012H\u0016J$\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\u0006\u0010 \u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0014J\u0017\u0010\f\u001a\u00020\u001e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\b\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter;", "Lcom/niming/baseadapter/BaseAdapter;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "context", "Landroid/content/Context;", "isVideo", "", "(Landroid/content/Context;Z)V", "feedbackImagePickAdapterListener", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "getFeedbackImagePickAdapterListener", "()Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "setFeedbackImagePickAdapterListener", "(Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;)V", "()Z", "setVideo", "(Z)V", "maxCount", "", "getMaxCount", "()I", "setMaxCount", "(I)V", "createItemView", "Landroid/view/View;", "viewType", "parent", "Landroid/view/ViewGroup;", "getItemCount", "onBindView", "", "itemView", "position", "itemData", "setFeedbackImagePickAdapterListener1", "FeedbackImagePickAdapterListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class b extends com.niming.baseadapter.a<BaseMedia> {
    private int o0;
    @Nullable
    private a p0;
    private boolean q0;

    /* compiled from: FeedbackImagePickAdapter.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void a(@Nullable BaseMedia baseMedia, int i);
    }

    /* compiled from: FeedbackImagePickAdapter.kt */
    /* renamed from: com.niming.weipa.ui.feedback.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0303b implements FeedbackImagePickItemView.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8545b;

        C0303b(int i) {
            this.f8545b = i;
        }

        @Override // com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView.b
        public void a(@Nullable BaseMedia baseMedia) {
            if (b.this.d() != null) {
                a d2 = b.this.d();
                if (d2 == null) {
                    Intrinsics.throwNpe();
                }
                d2.a();
            }
        }

        @Override // com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView.b
        public void b(@Nullable BaseMedia baseMedia) {
            b.this.remove((b) baseMedia);
        }

        @Override // com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView.b
        public void c(@Nullable BaseMedia baseMedia) {
            if (b.this.d() != null) {
                a d2 = b.this.d();
                if (d2 == null) {
                    Intrinsics.throwNpe();
                }
                d2.a(baseMedia, this.f8545b);
            }
        }
    }

    public b(@Nullable Context context, boolean z) {
        super(context);
        this.q0 = z;
        this.o0 = 3;
    }

    public final void a(boolean z) {
        this.q0 = z;
    }

    @JvmName(name = "setFeedbackImagePickAdapterListener1")
    public final void b(@Nullable a aVar) {
        this.p0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    @NotNull
    public View createItemView(@NotNull Context context, int i, @NotNull ViewGroup parent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return new FeedbackImagePickItemView(context, this.q0);
    }

    @Nullable
    public final a d() {
        return this.p0;
    }

    public final int e() {
        return this.o0;
    }

    public final boolean f() {
        return this.q0;
    }

    @Override // com.niming.baseadapter.p, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return super.getItemCount() == this.o0 ? super.getItemCount() : super.getItemCount() + 1;
    }

    public final void a(int i) {
        this.o0 = i;
    }

    public /* synthetic */ b(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(@Nullable View view, int i, @Nullable BaseMedia baseMedia) {
        if (view instanceof FeedbackImagePickItemView) {
            FeedbackImagePickItemView feedbackImagePickItemView = (FeedbackImagePickItemView) view;
            feedbackImagePickItemView.setFeedbackImagePickItemViewListener(new C0303b(i));
            if (i >= getData().size()) {
                feedbackImagePickItemView.setType(2);
                feedbackImagePickItemView.setData(null);
                return;
            }
            feedbackImagePickItemView.setType(1);
            feedbackImagePickItemView.setData(baseMedia);
        }
    }

    public final void a(@Nullable a aVar) {
        this.p0 = aVar;
    }
}
