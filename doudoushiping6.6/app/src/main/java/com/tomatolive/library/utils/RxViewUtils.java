package com.tomatolive.library.utils;

import android.content.Context;
import android.view.View;
import com.jakewharton.rxbinding2.p260a.C7794o;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.trello.rxlifecycle2.android.ActivityEvent;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.AbstractC17741af;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class RxViewUtils {

    /* loaded from: classes5.dex */
    public interface RxViewAction {
        void action(Object obj);
    }

    private RxViewUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class SingletonHolder {
        private static final RxViewUtils INSTANCE = new RxViewUtils();

        private SingletonHolder() {
        }
    }

    public static RxViewUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void throttleFirst(View view, int i, RxViewAction rxViewAction) {
        throttleFirst(view, i, TimeUnit.MILLISECONDS, rxViewAction);
    }

    public void throttleFirst(View view, long j, TimeUnit timeUnit, final RxViewAction rxViewAction) {
        if (view != null) {
            Context context = view.getContext();
            if (context instanceof RxAppCompatActivity) {
                C7794o.m43912d(view).m15110m(j, timeUnit).m15426a((AbstractC17741af<? super Object, ? extends R>) ((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.utils.RxViewUtils.1
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                    public void accept(Object obj) {
                        RxViewAction rxViewAction2 = rxViewAction;
                        if (rxViewAction2 != null) {
                            rxViewAction2.action(obj);
                        }
                    }
                });
            } else {
                C7794o.m43912d(view).m15110m(j, timeUnit).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.utils.RxViewUtils.2
                    @Override // com.tomatolive.library.utils.live.SimpleRxObserver
                    public void accept(Object obj) {
                        RxViewAction rxViewAction2 = rxViewAction;
                        if (rxViewAction2 != null) {
                            rxViewAction2.action(obj);
                        }
                    }
                });
            }
        }
    }
}
