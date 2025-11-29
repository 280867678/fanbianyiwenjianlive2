package com.alexii.j2v8debugger;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
final class Debugger$runStethoAndV8Safely$1 extends Lambda implements Function0<T> {
    final /* synthetic */ Function0 $action;
    final /* synthetic */ Debugger this$0;

    Debugger$runStethoAndV8Safely$1(Debugger debugger, Function0 function0) {
        this.this$0 = debugger;
        this.$action = function0;
        super(0);
    }

    public final T invoke() {
        this.this$0.validateV8Initialized();
        return this.$action.invoke();
    }
}
