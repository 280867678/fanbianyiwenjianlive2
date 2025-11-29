package com.tomatolive.library.utils;

import android.content.Context;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.android.ActivityEvent;
import com.trello.rxlifecycle2.android.FragmentEvent;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class RxTimerUtils {

    /* loaded from: classes5.dex */
    public interface RxTimerAction {
        void action(long j);
    }

    private RxTimerUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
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
            AbstractC18590z.m15326b(j, timeUnit).m15425a(C17730a.m17310a()).m15426a(((RxAppCompatActivity) context).bindUntilEvent(ActivityEvent.DESTROY)).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.utils.RxTimerUtils.1
                public void accept(Long l) {
                    RxTimerAction rxTimerAction2 = rxTimerAction;
                    if (rxTimerAction2 != null) {
                        rxTimerAction2.action(l.longValue());
                    }
                }
            });
        } else {
            AbstractC18590z.m15326b(j, timeUnit).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.utils.RxTimerUtils.2
                public void accept(Long l) {
                    RxTimerAction rxTimerAction2 = rxTimerAction;
                    if (rxTimerAction2 != null) {
                        rxTimerAction2.action(l.longValue());
                    }
                }
            });
        }
    }

    public void timerBindDestroy(LifecycleProvider<ActivityEvent> lifecycleProvider, long j, TimeUnit timeUnit, final RxTimerAction rxTimerAction) {
        AbstractC18590z.m15326b(j, timeUnit).m15425a(C17730a.m17310a()).m15426a(lifecycleProvider.bindUntilEvent(ActivityEvent.DESTROY)).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.utils.RxTimerUtils.3
            public void accept(Long l) {
                RxTimerAction rxTimerAction2 = rxTimerAction;
                if (rxTimerAction2 != null) {
                    rxTimerAction2.action(l.longValue());
                }
            }
        });
    }

    public void timerBindDestroyFragment(LifecycleProvider<FragmentEvent> lifecycleProvider, long j, TimeUnit timeUnit, final RxTimerAction rxTimerAction) {
        AbstractC18590z.m15326b(j, timeUnit).m15425a(C17730a.m17310a()).m15426a(lifecycleProvider.bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Long>() { // from class: com.tomatolive.library.utils.RxTimerUtils.4
            public void accept(Long l) {
                RxTimerAction rxTimerAction2 = rxTimerAction;
                if (rxTimerAction2 != null) {
                    rxTimerAction2.action(l.longValue());
                }
            }
        });
    }
}
