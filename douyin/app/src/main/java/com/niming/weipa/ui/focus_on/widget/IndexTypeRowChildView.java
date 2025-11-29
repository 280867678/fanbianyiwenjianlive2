package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.z0;
import com.niming.weipa.R;
import com.niming.weipa.ui.profile.widget.ShortVideoItemView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeRowChildView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeRowChildView;", "Lcom/niming/weipa/ui/profile/widget/ShortVideoItemView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "initView", "", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypeRowChildView extends ShortVideoItemView {
    private HashMap p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeRowChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.weipa.ui.profile.widget.ShortVideoItemView
    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.ui.profile.widget.ShortVideoItemView
    public void a() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.ui.profile.widget.ShortVideoItemView, com.niming.framework.base.BaseView
    public void initView() {
        super.initView();
        ConstraintLayout clShortVideoRoot = (ConstraintLayout) a(R.id.clShortVideoRoot);
        Intrinsics.checkExpressionValueIsNotNull(clShortVideoRoot, "clShortVideoRoot");
        ViewGroup.LayoutParams layoutParams = clShortVideoRoot.getLayoutParams();
        layoutParams.width = z0.a(130.0f);
        ConstraintLayout clShortVideoRoot2 = (ConstraintLayout) a(R.id.clShortVideoRoot);
        Intrinsics.checkExpressionValueIsNotNull(clShortVideoRoot2, "clShortVideoRoot");
        clShortVideoRoot2.setLayoutParams(layoutParams);
    }
}
