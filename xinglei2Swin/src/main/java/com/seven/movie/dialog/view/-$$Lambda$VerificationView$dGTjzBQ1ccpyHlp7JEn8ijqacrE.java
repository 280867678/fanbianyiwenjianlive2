package com.seven.movie.dialog.view;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$VerificationView$dGTjzBQ1ccpyHlp7JEn8ijqacrE implements ObservableTransformer {
    public static final /* synthetic */ -$$Lambda$VerificationView$dGTjzBQ1ccpyHlp7JEn8ijqacrE INSTANCE = new -$$Lambda$VerificationView$dGTjzBQ1ccpyHlp7JEn8ijqacrE();

    private /* synthetic */ -$$Lambda$VerificationView$dGTjzBQ1ccpyHlp7JEn8ijqacrE() {
    }

    public final ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(-$$Lambda$VerificationView$P5eJ2ZdN0HY-4O_zh8xyEs7eOp4.INSTANCE).observeOn(AndroidSchedulers.mainThread());
    }
}
