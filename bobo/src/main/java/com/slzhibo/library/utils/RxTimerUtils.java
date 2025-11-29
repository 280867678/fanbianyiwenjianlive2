package com.slzhibo.library.utils;

import android.content.Context;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;

public class RxTimerUtils {

    public interface RxTimerAction {
        void action(long j);
    }

    private RxTimerUtils() {
    }

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final RxTimerUtils INSTANCE = new RxTimerUtils();

        private SingletonHolder() {
        }
    }

    public static RxTimerUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void timer(Context context, long j, TimeUnit timeUnit, final RxTimerAction rxTimerAction) {
        if (context instanceof RxAppCompatActivity) {
            Observable.timer(j, timeUnit).observeOn(AndroidSchedulers.mainThread()).compose(((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).subscribe(new SimpleRxObserver<Long>() {
                /* class com.slzhibo.library.utils.RxTimerUtils.AnonymousClass1 */

                public void accept(Long l) {
                    RxTimerAction rxTimerAction = rxTimerAction;
                    if (rxTimerAction != null) {
                        rxTimerAction.action(l.longValue());
                    }
                }
            });
        } else {
            Observable.timer(j, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Long>() {
                /* class com.slzhibo.library.utils.RxTimerUtils.AnonymousClass2 */

                public void accept(Long l) {
                    RxTimerAction rxTimerAction = rxTimerAction;
                    if (rxTimerAction != null) {
                        rxTimerAction.action(l.longValue());
                    }
                }
            });
        }
    }

    public void timerBindDestroy(LifecycleProvider<ActivityEvent> lifecycleProvider, long j, TimeUnit timeUnit, final RxTimerAction rxTimerAction) {
        Observable.timer(j, timeUnit).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleProvider.bindUntilEvent(ActivityEvent.DESTROY)).subscribe(new SimpleRxObserver<Long>() {
            /* class com.slzhibo.library.utils.RxTimerUtils.AnonymousClass3 */

            public void accept(Long l) {
                RxTimerAction rxTimerAction = rxTimerAction;
                if (rxTimerAction != null) {
                    rxTimerAction.action(l.longValue());
                }
            }
        });
    }

    public void timerBindDestroyFragment(LifecycleProvider<FragmentEvent> lifecycleProvider, long j, TimeUnit timeUnit, final RxTimerAction rxTimerAction) {
        Observable.timer(j, timeUnit).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleProvider.bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Long>() {
            /* class com.slzhibo.library.utils.RxTimerUtils.AnonymousClass4 */

            public void accept(Long l) {
                RxTimerAction rxTimerAction = rxTimerAction;
                if (rxTimerAction != null) {
                    rxTimerAction.action(l.longValue());
                }
            }
        });
    }
}
