package com.one.tomato.mvp.p080ui.game.view;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$startScrollNotice$subscribe$1$titleClickSpan$1 */
/* compiled from: GameTypeScrollTabFragment.kt */
public final class C2456xe86137e9 extends ClickableSpan {
    public void onClick(View view) {
        Intrinsics.checkParameterIsNotNull(view, "widget");
    }

    C2456xe86137e9() {
    }

    public void updateDrawState(TextPaint textPaint) {
        Intrinsics.checkParameterIsNotNull(textPaint, "ds");
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setColor(Color.parseColor("#FC4C7B"));
    }
}
