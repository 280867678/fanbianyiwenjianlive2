package com.seven.movie.hotfix.so;

import com.seven.movie.commonservice.common.BizCallback;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class InstallLibrary$checkLibrary$1 implements Runnable {
    final /* synthetic */ BizCallback $callback;
    final /* synthetic */ InstallLibrary this$0;

    InstallLibrary$checkLibrary$1(InstallLibrary installLibrary, BizCallback bizCallback) {
        this.this$0 = installLibrary;
        this.$callback = bizCallback;
    }

    public final void run() {
        BizCallback bizCallback;
        if (!this.this$0.checkSoZip()) {
            bizCallback = this.$callback;
            if (bizCallback != null) {
                bizCallback.onError(10);
            }
        } else if (!this.this$0.checkSo()) {
            bizCallback = this.$callback;
            if (bizCallback != null) {
                bizCallback.onError(10);
            }
        } else if (this.this$0.moveLibraryToAppSpace()) {
            this.this$0.install(this.$callback);
        } else {
            bizCallback = this.$callback;
            if (bizCallback != null) {
                bizCallback.onError(10);
            }
        }
    }
}
