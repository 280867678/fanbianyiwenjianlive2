package com.alexii.j2v8debugger;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m104d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "invoke", "()Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Debugger$runStethoAndV8Safely$1 extends Lambda implements Function0<T> {
    final /* synthetic */ Function0 $action;
    final /* synthetic */ Debugger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Debugger$runStethoAndV8Safely$1(Debugger debugger, Function0 function0) {
        super(0);
        this.this$0 = debugger;
        this.$action = function0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        this.this$0.validateV8Initialized();
        return this.$action.invoke();
    }
}
