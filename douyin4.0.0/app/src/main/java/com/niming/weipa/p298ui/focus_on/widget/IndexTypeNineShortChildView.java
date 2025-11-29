package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import com.niming.weipa.p298ui.profile.widget.ShortVideoItemView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeNineShortChildView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeNineShortChildView;", "Lcom/niming/weipa/ui/profile/widget/ShortVideoItemView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "initView", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeNineShortChildView */
/* loaded from: classes2.dex */
public final class IndexTypeNineShortChildView extends ShortVideoItemView {

    /* renamed from: a */
    private HashMap f30339a;

    @Override // com.niming.weipa.p298ui.profile.widget.ShortVideoItemView
    /* renamed from: a */
    public View mo7929a(int i) {
        if (this.f30339a == null) {
            this.f30339a = new HashMap();
        }
        View view = (View) this.f30339a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30339a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.weipa.p298ui.profile.widget.ShortVideoItemView
    /* renamed from: a */
    public void mo7930a() {
        HashMap hashMap = this.f30339a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeNineShortChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.p298ui.profile.widget.ShortVideoItemView, com.niming.framework.base.BaseView
    public void initView() {
        super.initView();
    }
}
