package com.slzhibo.library.utils;

import android.content.Context;
import android.view.View;
import com.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.concurrent.TimeUnit;

public class RxViewUtils {

    public interface RxViewAction {
        void action(Object obj);
    }

    private RxViewUtils() {
    }

    private static class SingletonHolder {
        private static final RxViewUtils INSTANCE = new RxViewUtils();

        private SingletonHolder() {
        }
    }

    public static RxViewUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void throttleFirst(View view, int i, RxViewAction rxViewAction) {
        throttleFirst(view, (long) i, TimeUnit.MILLISECONDS, rxViewAction);
    }

    public void throttleFirst(View view, long j, TimeUnit timeUnit, final RxViewAction rxViewAction) {
        if (view != null) {
            Context context = view.getContext();
            if (context instanceof RxAppCompatActivity) {
                RxView.clicks(view).throttleFirst(j, timeUnit).compose(((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>() {
                    /* class com.slzhibo.library.utils.RxViewUtils.AnonymousClass1 */

                    @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                    public void accept(Object obj) {
                        RxViewAction rxViewAction = rxViewAction;
                        if (rxViewAction != null) {
                            rxViewAction.action(obj);
                        }
                    }
                });
            } else {
                RxView.clicks(view).throttleFirst(j, timeUnit).subscribe(new SimpleRxObserver<Object>() {
                    /* class com.slzhibo.library.utils.RxViewUtils.AnonymousClass2 */

                    @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                    public void accept(Object obj) {
                        RxViewAction rxViewAction = rxViewAction;
                        if (rxViewAction != null) {
                            rxViewAction.action(obj);
                        }
                    }
                });
            }
        }
    }
}
