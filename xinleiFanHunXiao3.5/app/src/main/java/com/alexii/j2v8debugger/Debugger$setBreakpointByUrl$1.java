package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m104d2 = {"<anonymous>", "", "invoke", "()Lkotlin/Unit;"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
final class Debugger$setBreakpointByUrl$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SetBreakpointByUrlRequest $request;
    final /* synthetic */ Debugger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Debugger$setBreakpointByUrl$1(Debugger debugger, SetBreakpointByUrlRequest setBreakpointByUrlRequest) {
        super(0);
        this.this$0 = debugger;
        this.$request = setBreakpointByUrlRequest;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Unit invoke() {
        ExecutorService executorService;
        executorService = this.this$0.v8Executor;
        if (executorService == null) {
            return null;
        }
        executorService.execute(new Runnable() { // from class: com.alexii.j2v8debugger.Debugger$setBreakpointByUrl$1.1
            @Override // java.lang.Runnable
            public final void run() {
                V8Messenger v8Messenger;
                v8Messenger = Debugger$setBreakpointByUrl$1.this.this$0.v8Messenger;
                if (v8Messenger != null) {
                    V8Messenger.sendMessage$default(v8Messenger, Protocol.Debugger.INSTANCE.getSetBreakpointByUrl(), (JSONObject) Debugger$setBreakpointByUrl$1.this.this$0.getDtoMapper().convertValue(Debugger$setBreakpointByUrl$1.this.$request, JSONObject.class), false, 4, null);
                }
            }
        });
        return Unit.INSTANCE;
    }
}
