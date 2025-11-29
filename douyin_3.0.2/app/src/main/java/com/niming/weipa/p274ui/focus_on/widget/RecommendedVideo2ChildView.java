package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.C4800R;
import com.niming.weipa.p274ui.profile.widget.ShortVideoItemView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendedVideo2ChildView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendedVideo2ChildView;", "Lcom/niming/weipa/ui/profile/widget/ShortVideoItemView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "initView", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendedVideo2ChildView */
/* loaded from: classes2.dex */
public final class RecommendedVideo2ChildView extends ShortVideoItemView {

    /* renamed from: f */
    private HashMap f27676f;

    @Override // com.niming.weipa.p274ui.profile.widget.ShortVideoItemView
    /* renamed from: a */
    public View mo7150a(int i) {
        if (this.f27676f == null) {
            this.f27676f = new HashMap();
        }
        View view = (View) this.f27676f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27676f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p274ui.profile.widget.ShortVideoItemView
    /* renamed from: a */
    public void mo7151a() {
        HashMap hashMap = this.f27676f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedVideo2ChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.p274ui.profile.widget.ShortVideoItemView, com.niming.framework.base.BaseView
    public void initView() {
        super.initView();
        ConstraintLayout clShortVideoRoot = (ConstraintLayout) mo7150a(C4800R.C4802id.clShortVideoRoot);
        Intrinsics.checkExpressionValueIsNotNull(clShortVideoRoot, "clShortVideoRoot");
        ViewGroup.LayoutParams layoutParams = clShortVideoRoot.getLayoutParams();
        if (layoutParams != null) {
            ((RelativeLayout.LayoutParams) layoutParams).leftMargin = SizeUtils.m26797a(10.0f);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }
}
