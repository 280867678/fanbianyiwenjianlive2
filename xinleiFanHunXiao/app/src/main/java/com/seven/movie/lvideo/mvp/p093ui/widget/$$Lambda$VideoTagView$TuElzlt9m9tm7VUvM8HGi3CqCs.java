package com.seven.movie.lvideo.mvp.p093ui.widget;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout;

/* compiled from: lambda */
/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$VideoTagView$TuElzlt9m9tm-7VUvM8HGi3CqCs  reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class $$Lambda$VideoTagView$TuElzlt9m9tm7VUvM8HGi3CqCs implements TagFlowLayout.onTagTipMessageListener {
    public static final /* synthetic */ $$Lambda$VideoTagView$TuElzlt9m9tm7VUvM8HGi3CqCs INSTANCE = new $$Lambda$VideoTagView$TuElzlt9m9tm7VUvM8HGi3CqCs();

    private /* synthetic */ $$Lambda$VideoTagView$TuElzlt9m9tm7VUvM8HGi3CqCs() {
    }

    @Override // com.seven.movie.commonres.widget.flowlayout.TagFlowLayout.onTagTipMessageListener
    public final void setMessage() {
        ToastUtils.showShort("最多只能添加5个标签");
    }
}
