package com.tomatolive.library.utils;

import android.annotation.SuppressLint;
import com.tomatolive.library.utils.MainThreadUtils;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;

/* loaded from: classes5.dex */
public class MainThreadUtils {

    /* loaded from: classes5.dex */
    public interface Action {
        void action();
    }

    /* loaded from: classes5.dex */
    private static class SingletonHolder {
        private static final MainThreadUtils INSTANCE = new MainThreadUtils();

        private SingletonHolder() {
        }
    }

    public static MainThreadUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    @SuppressLint({"CheckResult"})
    public void executeOnMainThread(final Action action) {
        AbstractC18590z.m15369a(true).m15425a(C17730a.m17310a()).m15250c(C17730a.m17310a()).m15126j(new AbstractC17773g() { // from class: com.tomatolive.library.utils.-$$Lambda$MainThreadUtils$gYfsaas7ze0SrhEu0d-2R7M17oA
            @Override // io.reactivex.p468c.AbstractC17773g
            public final void accept(Object obj) {
                MainThreadUtils.lambda$executeOnMainThread$0(MainThreadUtils.Action.this, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$executeOnMainThread$0(Action action, Boolean bool) throws Exception {
        if (action != null) {
            action.action();
        }
    }
}
