package com.one.tomato.mvp.ui.mine.view;

import com.one.tomato.entity.PostList;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ChoosePostActivity.kt */
/* loaded from: classes3.dex */
final class ChoosePostActivity$initView$3 extends Lambda implements Function0<ArrayList<PostList>> {
    final /* synthetic */ ChoosePostActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChoosePostActivity$initView$3(ChoosePostActivity choosePostActivity) {
        super(0);
        this.this$0 = choosePostActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ArrayList<PostList> invoke() {
        ArrayList<PostList> arrayList;
        arrayList = this.this$0.selectListData;
        return arrayList;
    }
}
