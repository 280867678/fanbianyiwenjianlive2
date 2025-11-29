package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeRowChildView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeRowChildView;", "Lcom/niming/weipa/ui/profile/widget/ShortVideoItemView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "initView", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeRowChildView */
/* loaded from: classes2.dex */
public final class IndexTypeRowChildView extends ShortVideoItemView {

    /* renamed from: a */
    private HashMap f30344a;

    @Override // com.niming.weipa.p298ui.profile.widget.ShortVideoItemView
    /* renamed from: a */
    public View mo7929a(int i) {
        if (this.f30344a == null) {
            this.f30344a = new HashMap();
        }
        View view = (View) this.f30344a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30344a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.profile.widget.ShortVideoItemView
    /* renamed from: a */
    public void mo7930a() {
        HashMap hashMap = this.f30344a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeRowChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.p298ui.profile.widget.ShortVideoItemView, com.niming.framework.base.BaseView
    public void initView() {
        super.initView();
        ConstraintLayout clShortVideoRoot = (ConstraintLayout) mo7929a(C5205R.C5207id.clShortVideoRoot);
        Intrinsics.checkExpressionValueIsNotNull(clShortVideoRoot, "clShortVideoRoot");
        ViewGroup.LayoutParams layoutParams = clShortVideoRoot.getLayoutParams();
        layoutParams.width = SizeUtils.m30309a(130.0f);
        ConstraintLayout clShortVideoRoot2 = (ConstraintLayout) mo7929a(C5205R.C5207id.clShortVideoRoot);
        Intrinsics.checkExpressionValueIsNotNull(clShortVideoRoot2, "clShortVideoRoot");
        clShortVideoRoot2.setLayoutParams(layoutParams);
    }
}
