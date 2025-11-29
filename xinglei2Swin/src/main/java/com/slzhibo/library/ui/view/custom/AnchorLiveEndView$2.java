package com.slzhibo.library.ui.view.custom;

import android.text.TextUtils;
import io.reactivex.functions.Function;

class AnchorLiveEndView$2 implements Function<CharSequence, Boolean> {
    final /* synthetic */ AnchorLiveEndView this$0;

    AnchorLiveEndView$2(AnchorLiveEndView anchorLiveEndView) {
        this.this$0 = anchorLiveEndView;
    }

    public Boolean apply(CharSequence charSequence) throws Exception {
        return Boolean.valueOf(TextUtils.isEmpty(charSequence) ^ 1);
    }
}
