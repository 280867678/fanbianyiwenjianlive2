package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FeedbackImagePickView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aJ\u0010\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0007R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter;)V", "chipsLayoutManagerInput", "Lcom/beloo/widget/chipslayoutmanager/ChipsLayoutManager;", "is_video", "", "()Z", "set_video", "(Z)V", "initView", "", "setData", "datas", "", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "setFeedbackImagePickAdapterListener", "feedbackImagePickAdapterListener", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "setMaxCount", "maxCount", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickView */
/* loaded from: classes2.dex */
public final class FeedbackImagePickView extends RelativeLayout {
    @NotNull

    /* renamed from: a */
    public FeedbackImagePickAdapter f29733a;

    /* renamed from: b */
    private ChipsLayoutManager f29734b;

    /* renamed from: c */
    private boolean f29735c;

    /* renamed from: d */
    private HashMap f29736d;

    @JvmOverloads
    public FeedbackImagePickView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public FeedbackImagePickView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m10711a(int i) {
        if (this.f29736d == null) {
            this.f29736d = new HashMap();
        }
        View view = (View) this.f29736d.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29736d.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m10709b() {
        HashMap hashMap = this.f29736d;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ FeedbackImagePickView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FeedbackImagePickView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f29735c = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.FeedbackImagePickView, i, 0);
        this.f29735c = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        m10710a(context);
    }

    @NotNull
    public final FeedbackImagePickAdapter getAdapter() {
        FeedbackImagePickAdapter bVar = this.f29733a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return bVar;
    }

    public final void setAdapter(@NotNull FeedbackImagePickAdapter bVar) {
        Intrinsics.checkParameterIsNotNull(bVar, "<set-?>");
        this.f29733a = bVar;
    }

    /* renamed from: a */
    public final boolean m10712a() {
        return this.f29735c;
    }

    public final void set_video(boolean z) {
        this.f29735c = z;
    }

    /* renamed from: a */
    private final void m10710a(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_feed_back_image_pick, this);
        this.f29734b = ChipsLayoutManager.m32304a(getContext()).m32267a();
        RecyclerView recycler_view = (RecyclerView) m10711a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        recycler_view.setLayoutManager(new GridLayoutManager(context, 3));
        ((RecyclerView) m10711a(C5205R.C5207id.recycler_view)).addItemDecoration(new SpacingItemDecoration(ConvertUtils.m29091a(9.0f), ConvertUtils.m29091a(11.0f)));
        this.f29733a = new FeedbackImagePickAdapter(context, this.f29735c);
        RecyclerView recycler_view2 = (RecyclerView) m10711a(C5205R.C5207id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view2, "recycler_view");
        FeedbackImagePickAdapter bVar = this.f29733a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recycler_view2.setAdapter(bVar);
    }

    public final void setMaxCount(int i) {
        FeedbackImagePickAdapter bVar = this.f29733a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar.m10694a(i);
    }

    public final void setFeedbackImagePickAdapterListener(@Nullable FeedbackImagePickAdapter.AbstractC5441a aVar) {
        FeedbackImagePickAdapter bVar = this.f29733a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar.m10692a(aVar);
    }

    public final void setData(@NotNull List<? extends BaseMedia> datas) {
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        FeedbackImagePickAdapter bVar = this.f29733a;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar.addAll(datas);
        FeedbackImagePickAdapter bVar2 = this.f29733a;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        bVar2.notifyDataSetChanged();
    }
}
