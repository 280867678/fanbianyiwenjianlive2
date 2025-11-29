package com.one.tomato.mvp.ui.topic.view;

import android.widget.EditText;
import com.one.tomato.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopicPublishActivity.kt */
/* loaded from: classes3.dex */
final class TopicPublishActivity$initPublishView$$inlined$let$lambda$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $its;
    final /* synthetic */ TopicPublishActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicPublishActivity$initPublishView$$inlined$let$lambda$1(String str, TopicPublishActivity topicPublishActivity) {
        super(0);
        this.$its = str;
        this.this$0 = topicPublishActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EditText editText = (EditText) this.this$0._$_findCachedViewById(R$id.et_title);
        String str = this.$its;
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = str.charAt(!z ? i : length) <= ' ';
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        editText.setSelection(str.subSequence(i, length + 1).toString().length());
    }
}
