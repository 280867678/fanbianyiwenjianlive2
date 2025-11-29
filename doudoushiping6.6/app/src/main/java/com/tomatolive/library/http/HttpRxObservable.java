package com.tomatolive.library.http;

import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.http.utils.RetryWithDelayUtils;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.android.ActivityEvent;
import com.trello.rxlifecycle2.android.FragmentEvent;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;

/* loaded from: classes5.dex */
public class HttpRxObservable {
    public static AbstractC18590z getObservable(AbstractC18590z zVar) {
        return zVar.m15073u(new ServerResultFunction()).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
    }

    public static AbstractC18590z getObservable(AbstractC18590z zVar, int i, int i2) {
        return zVar.m15073u(new ServerResultFunction()).m15070v(new HttpResultFunction()).m15528A(new RetryWithDelayUtils(i, i2)).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
    }

    public static AbstractC18590z getObservable(AbstractC18590z zVar, LifecycleProvider lifecycleProvider) {
        if (lifecycleProvider != null) {
            return zVar.m15073u(new ServerResultFunction()).m15426a((AbstractC17741af) lifecycleProvider.bindToLifecycle()).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
        }
        return getObservable(zVar);
    }

    public static AbstractC18590z getObservable(AbstractC18590z zVar, LifecycleProvider lifecycleProvider, int i, int i2) {
        if (lifecycleProvider != null) {
            return zVar.m15073u(new ServerResultFunction()).m15426a((AbstractC17741af) lifecycleProvider.bindToLifecycle()).m15070v(new HttpResultFunction()).m15528A(new RetryWithDelayUtils(i, i2)).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
        }
        return getObservable(zVar, i, i2);
    }

    public static AbstractC18590z getObservable(AbstractC18590z zVar, LifecycleProvider<ActivityEvent> lifecycleProvider, ActivityEvent activityEvent) {
        if (lifecycleProvider != null) {
            return zVar.m15073u(new ServerResultFunction()).m15426a(lifecycleProvider.bindUntilEvent(activityEvent)).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
        }
        return getObservable(zVar);
    }

    public static AbstractC18590z getObservable(AbstractC18590z zVar, LifecycleProvider<FragmentEvent> lifecycleProvider, FragmentEvent fragmentEvent) {
        if (lifecycleProvider != null) {
            return zVar.m15073u(new ServerResultFunction()).m15426a(lifecycleProvider.bindUntilEvent(fragmentEvent)).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a());
        }
        return getObservable(zVar);
    }
}
