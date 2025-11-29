package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.c;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.niming.framework.base.BaseView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FeedbackImagePickItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0017\u0010\f\u001a\u00020\u00152\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u001b\u001a\u00020\u0015H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "context", "Landroid/content/Context;", "isVideo", "", "(Landroid/content/Context;Z)V", "feedbackImagePickItemViewListener", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;", "getFeedbackImagePickItemViewListener", "()Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;", "setFeedbackImagePickItemViewListener", "(Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickItemView$FeedbackImagePickItemViewListener;)V", "()Z", "setVideo", "(Z)V", "type", "", "getViewRes", "initView", "", "onClick", "v", "Landroid/view/View;", "setFeedbackImagePickItemViewListener1", "setType", "update", "Companion", "FeedbackImagePickItemViewListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FeedbackImagePickItemView extends BaseView<BaseMedia> {
    public static final int s0 = 1;
    public static final int t0 = 2;
    public static final a u0 = new a(null);
    private int o0;
    @Nullable
    private b p0;
    private boolean q0;
    private HashMap r0;

    /* compiled from: FeedbackImagePickItemView.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: FeedbackImagePickItemView.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(@Nullable BaseMedia baseMedia);

        void b(@Nullable BaseMedia baseMedia);

        void c(@Nullable BaseMedia baseMedia);
    }

    public FeedbackImagePickItemView(@Nullable Context context, boolean z) {
        super(context);
        this.q0 = z;
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final boolean b() {
        return this.q0;
    }

    @Nullable
    public final b getFeedbackImagePickItemViewListener() {
        return this.p0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_feedback_image_pick;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ImageView) a(com.niming.weipa.R.id.iv_delete)).setOnClickListener(this);
        ((ImageView) a(com.niming.weipa.R.id.iv_image)).setOnClickListener(this);
        ((ConstraintLayout) a(com.niming.weipa.R.id.clAddContainer)).setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        b bVar;
        Intrinsics.checkParameterIsNotNull(v, "v");
        int id = v.getId();
        if (id == R.id.clAddContainer) {
            b bVar2 = this.p0;
            if (bVar2 != null) {
                bVar2.a((BaseMedia) this.data);
            }
        } else if (id == R.id.iv_delete) {
            b bVar3 = this.p0;
            if (bVar3 != null && bVar3 != null) {
                bVar3.b((BaseMedia) this.data);
            }
        } else if (id != R.id.iv_image || (bVar = this.p0) == null) {
        } else {
            if (this.o0 == 2) {
                if (bVar != null) {
                    bVar.a((BaseMedia) this.data);
                }
            } else if (bVar != null) {
                bVar.c((BaseMedia) this.data);
            }
        }
    }

    public final void setFeedbackImagePickItemViewListener(@Nullable b bVar) {
        this.p0 = bVar;
    }

    @JvmName(name = "setFeedbackImagePickItemViewListener1")
    public final void setFeedbackImagePickItemViewListener1(@Nullable b bVar) {
        this.p0 = bVar;
    }

    public final void setType(int i) {
        this.o0 = i;
    }

    public final void setVideo(boolean z) {
        this.q0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.o0 == 2) {
            ((ImageView) a(com.niming.weipa.R.id.iv_image)).setImageDrawable(c.c(this.context, R.drawable.icon_pick_image_add));
            ImageView iv_delete = (ImageView) a(com.niming.weipa.R.id.iv_delete);
            Intrinsics.checkExpressionValueIsNotNull(iv_delete, "iv_delete");
            iv_delete.setVisibility(8);
            ConstraintLayout clContentContainer = (ConstraintLayout) a(com.niming.weipa.R.id.clContentContainer);
            Intrinsics.checkExpressionValueIsNotNull(clContentContainer, "clContentContainer");
            clContentContainer.setVisibility(8);
            ConstraintLayout clAddContainer = (ConstraintLayout) a(com.niming.weipa.R.id.clAddContainer);
            Intrinsics.checkExpressionValueIsNotNull(clAddContainer, "clAddContainer");
            clAddContainer.setVisibility(0);
            if (this.q0) {
                ((ImageView) a(com.niming.weipa.R.id.ivAddIcon)).setImageResource(R.drawable.add_video);
                TextView tvAddContent = (TextView) a(com.niming.weipa.R.id.tvAddContent);
                Intrinsics.checkExpressionValueIsNotNull(tvAddContent, "tvAddContent");
                tvAddContent.setText("上传视频");
                return;
            }
            ((ImageView) a(com.niming.weipa.R.id.ivAddIcon)).setImageResource(R.drawable.add_image);
            TextView tvAddContent2 = (TextView) a(com.niming.weipa.R.id.tvAddContent);
            Intrinsics.checkExpressionValueIsNotNull(tvAddContent2, "tvAddContent");
            tvAddContent2.setText("上传照片");
            return;
        }
        ImageView iv_delete2 = (ImageView) a(com.niming.weipa.R.id.iv_delete);
        Intrinsics.checkExpressionValueIsNotNull(iv_delete2, "iv_delete");
        iv_delete2.setVisibility(0);
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        com.niming.weipa.c.a.b(applicationContext, ((BaseMedia) data).getPath(), (ImageView) a(com.niming.weipa.R.id.iv_image));
        ConstraintLayout clContentContainer2 = (ConstraintLayout) a(com.niming.weipa.R.id.clContentContainer);
        Intrinsics.checkExpressionValueIsNotNull(clContentContainer2, "clContentContainer");
        clContentContainer2.setVisibility(0);
        ConstraintLayout clAddContainer2 = (ConstraintLayout) a(com.niming.weipa.R.id.clAddContainer);
        Intrinsics.checkExpressionValueIsNotNull(clAddContainer2, "clAddContainer");
        clAddContainer2.setVisibility(8);
    }

    public /* synthetic */ FeedbackImagePickItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }
}
