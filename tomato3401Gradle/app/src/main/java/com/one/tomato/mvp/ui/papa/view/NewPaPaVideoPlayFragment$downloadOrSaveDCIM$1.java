package com.one.tomato.mvp.ui.papa.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NewPaPaVideoPlayFragment.kt */
/* loaded from: classes3.dex */
public final class NewPaPaVideoPlayFragment$downloadOrSaveDCIM$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ NewPaPaVideoPlayFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPaPaVideoPlayFragment$downloadOrSaveDCIM$1(NewPaPaVideoPlayFragment newPaPaVideoPlayFragment) {
        super(0);
        this.this$0 = newPaPaVideoPlayFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.download(true);
    }
}
