package com.one.tomato.mvp.ui.topic.view;

import android.widget.CheckBox;
import com.one.tomato.R$id;
import com.one.tomato.utils.PreferencesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TopicPublishActivity.kt */
/* loaded from: classes3.dex */
public final class TopicPublishActivity$updateCheckTip$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TopicPublishActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicPublishActivity$updateCheckTip$1(TopicPublishActivity topicPublishActivity) {
        super(0);
        this.this$0 = topicPublishActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke */
    public final void invoke2() {
        if (PreferencesUtil.getInstance().getBoolean("publish_tip_check", true)) {
            PreferencesUtil.getInstance().putBoolean("publish_tip_check", true);
            CheckBox check_tip = (CheckBox) this.this$0._$_findCachedViewById(R$id.check_tip);
            Intrinsics.checkExpressionValueIsNotNull(check_tip, "check_tip");
            check_tip.setChecked(true);
            return;
        }
        CheckBox check_tip2 = (CheckBox) this.this$0._$_findCachedViewById(R$id.check_tip);
        Intrinsics.checkExpressionValueIsNotNull(check_tip2, "check_tip");
        check_tip2.setChecked(false);
    }
}
