package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FeedbackImagePickItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0017\u0010\f\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u001b\u001a\u00020\u0015H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "context", "Landroid/content/Context;", "isVideo", "", "(Landroid/content/Context;Z)V", "feedbackImagePickItemViewListener", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;", "getFeedbackImagePickItemViewListener", "()Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;", "setFeedbackImagePickItemViewListener", "(Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;)V", "()Z", "setVideo", "(Z)V", "type", "", "getViewRes", "initView", "", "onClick", "v", "Landroid/view/View;", "setFeedbackImagePickItemViewListener1", "setType", "update", "Companion", "FeedbackImagePickItemViewListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView */
/* loaded from: classes2.dex */
public final class FeedbackImagePickItemView extends BaseView<BaseMedia> {

    /* renamed from: a */
    public static final int f29726a = 1;

    /* renamed from: b */
    public static final int f29727b = 2;

    /* renamed from: c */
    public static final C5432a f29728c = new C5432a(null);

    /* renamed from: d */
    private int f29729d;
    @Nullable

    /* renamed from: e */
    private AbstractC5433b f29730e;

    /* renamed from: f */
    private boolean f29731f;

    /* renamed from: g */
    private HashMap f29732g;

    /* compiled from: FeedbackImagePickItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;", "", "clickAdd", "", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "clickCell", "clickDelete", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5433b {
        /* renamed from: a */
        void mo10687a(@Nullable BaseMedia baseMedia);

        /* renamed from: b */
        void mo10686b(@Nullable BaseMedia baseMedia);

        /* renamed from: c */
        void mo10685c(@Nullable BaseMedia baseMedia);
    }

    /* renamed from: a */
    public View m10714a(int i) {
        if (this.f29732g == null) {
            this.f29732g = new HashMap();
        }
        View view = (View) this.f29732g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29732g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m10713b() {
        HashMap hashMap = this.f29732g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_feedback_image_pick;
    }

    public FeedbackImagePickItemView(@Nullable Context context, boolean z) {
        super(context);
        this.f29731f = z;
    }

    public /* synthetic */ FeedbackImagePickItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final boolean m10715a() {
        return this.f29731f;
    }

    public final void setVideo(boolean z) {
        this.f29731f = z;
    }

    public final void setType(int i) {
        this.f29729d = i;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        FeedbackImagePickItemView feedbackImagePickItemView = this;
        ((ImageView) m10714a(C5205R.C5207id.iv_delete)).setOnClickListener(feedbackImagePickItemView);
        ((ImageView) m10714a(C5205R.C5207id.iv_image)).setOnClickListener(feedbackImagePickItemView);
        ((ConstraintLayout) m10714a(C5205R.C5207id.clAddContainer)).setOnClickListener(feedbackImagePickItemView);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.f29729d == 2) {
            ((ImageView) m10714a(C5205R.C5207id.iv_image)).setImageDrawable(ContextCompat.m39737a(this.context, (int) R.drawable.icon_pick_image_add));
            ImageView iv_delete = (ImageView) m10714a(C5205R.C5207id.iv_delete);
            Intrinsics.checkExpressionValueIsNotNull(iv_delete, "iv_delete");
            iv_delete.setVisibility(8);
            ConstraintLayout clContentContainer = (ConstraintLayout) m10714a(C5205R.C5207id.clContentContainer);
            Intrinsics.checkExpressionValueIsNotNull(clContentContainer, "clContentContainer");
            clContentContainer.setVisibility(8);
            ConstraintLayout clAddContainer = (ConstraintLayout) m10714a(C5205R.C5207id.clAddContainer);
            Intrinsics.checkExpressionValueIsNotNull(clAddContainer, "clAddContainer");
            clAddContainer.setVisibility(0);
            if (this.f29731f) {
                ((ImageView) m10714a(C5205R.C5207id.ivAddIcon)).setImageResource(R.drawable.add_video);
                TextView tvAddContent = (TextView) m10714a(C5205R.C5207id.tvAddContent);
                Intrinsics.checkExpressionValueIsNotNull(tvAddContent, "tvAddContent");
                tvAddContent.setText("上传视频");
                return;
            }
            ((ImageView) m10714a(C5205R.C5207id.ivAddIcon)).setImageResource(R.drawable.add_image);
            TextView tvAddContent2 = (TextView) m10714a(C5205R.C5207id.tvAddContent);
            Intrinsics.checkExpressionValueIsNotNull(tvAddContent2, "tvAddContent");
            tvAddContent2.setText("上传照片");
            return;
        }
        ImageView iv_delete2 = (ImageView) m10714a(C5205R.C5207id.iv_delete);
        Intrinsics.checkExpressionValueIsNotNull(iv_delete2, "iv_delete");
        iv_delete2.setVisibility(0);
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m11504c(applicationContext, ((BaseMedia) data).getPath(), (ImageView) m10714a(C5205R.C5207id.iv_image));
        ConstraintLayout clContentContainer2 = (ConstraintLayout) m10714a(C5205R.C5207id.clContentContainer);
        Intrinsics.checkExpressionValueIsNotNull(clContentContainer2, "clContentContainer");
        clContentContainer2.setVisibility(0);
        ConstraintLayout clAddContainer2 = (ConstraintLayout) m10714a(C5205R.C5207id.clAddContainer);
        Intrinsics.checkExpressionValueIsNotNull(clAddContainer2, "clAddContainer");
        clAddContainer2.setVisibility(8);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        AbstractC5433b bVar;
        Intrinsics.checkParameterIsNotNull(v, "v");
        int id = v.getId();
        if (id == R.id.clAddContainer) {
            AbstractC5433b bVar2 = this.f29730e;
            if (bVar2 != null) {
                bVar2.mo10687a((BaseMedia) this.data);
            }
        } else if (id == R.id.iv_delete) {
            AbstractC5433b bVar3 = this.f29730e;
            if (bVar3 != null && bVar3 != null) {
                bVar3.mo10685c((BaseMedia) this.data);
            }
        } else if (id != R.id.iv_image || (bVar = this.f29730e) == null) {
        } else {
            if (this.f29729d == 2) {
                if (bVar != null) {
                    bVar.mo10687a((BaseMedia) this.data);
                }
            } else if (bVar != null) {
                bVar.mo10686b((BaseMedia) this.data);
            }
        }
    }

    @Nullable
    public final AbstractC5433b getFeedbackImagePickItemViewListener() {
        return this.f29730e;
    }

    public final void setFeedbackImagePickItemViewListener(@Nullable AbstractC5433b bVar) {
        this.f29730e = bVar;
    }

    @JvmName(name = "setFeedbackImagePickItemViewListener1")
    public final void setFeedbackImagePickItemViewListener1(@Nullable AbstractC5433b bVar) {
        this.f29730e = bVar;
    }

    /* compiled from: FeedbackImagePickItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$Companion;", "", "()V", "TYPE_ADD", "", "TYPE_COMMON", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickItemView$a */
    /* loaded from: classes2.dex */
    public static final class C5432a {
        private C5432a() {
        }

        public /* synthetic */ C5432a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
