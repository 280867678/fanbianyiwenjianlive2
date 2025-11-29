package com.seven.movie.commonres.widget;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u00012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m104d2 = {"<anonymous>", "Lio/reactivex/ObservableSource;", "", "kotlin.jvm.PlatformType", "upstream", "Lio/reactivex/Observable;", "apply"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SelectPicOrVideoView$requestFeedBackToken$1<Upstream, Downstream> implements ObservableTransformer<Object, Object> {
    public static final SelectPicOrVideoView$requestFeedBackToken$1 INSTANCE = new SelectPicOrVideoView$requestFeedBackToken$1();

    SelectPicOrVideoView$requestFeedBackToken$1() {
    }

    @Override // io.reactivex.ObservableTransformer
    @NotNull
    public final ObservableSource<Object> apply(@NotNull Observable<Object> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        return upstream.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
    }
}
