package com.one.tomato.mvp.ui.post.view;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NewCommentHeadView.kt */
/* loaded from: classes3.dex */
public final class NewCommentHeadView$addSerializeItem$2 extends Lambda implements Function0<FragmentManager> {
    final /* synthetic */ NewCommentHeadView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCommentHeadView$addSerializeItem$2(NewCommentHeadView newCommentHeadView) {
        super(0);
        this.this$0 = newCommentHeadView;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final FragmentManager invoke() {
        Fragment fragment;
        fragment = this.this$0.fragment;
        if (fragment != null) {
            return fragment.getChildFragmentManager();
        }
        return null;
    }
}
