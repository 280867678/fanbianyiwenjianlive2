package org.jdeferred.android;

import android.os.AsyncTask;
import java.util.concurrent.CancellationException;
import org.jdeferred.DeferredManager;
import org.jdeferred.impl.DeferredObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes3.dex */
public abstract class DeferredAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {

    /* renamed from: a */
    public final Logger f44363a = LoggerFactory.m285a(DeferredAsyncTask.class);

    /* renamed from: b */
    public final DeferredObject<Result, Throwable, Progress> f44364b = new DeferredObject<>();

    /* renamed from: c */
    public final DeferredManager.StartPolicy f44365c = DeferredManager.StartPolicy.DEFAULT;

    /* renamed from: d */
    public Throwable f44366d;

    /* renamed from: a */
    public abstract Result m349a(Params... paramsArr) throws Exception;

    @Override // android.os.AsyncTask
    public final Result doInBackground(Params... paramsArr) {
        try {
            return m349a(paramsArr);
        } catch (Throwable th) {
            this.f44366d = th;
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.f44364b.mo331b((DeferredObject<Result, Throwable, Progress>) new CancellationException());
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Result result) {
        Throwable th = this.f44366d;
        if (th != null) {
            this.f44364b.mo331b((DeferredObject<Result, Throwable, Progress>) th);
        } else {
            this.f44364b.mo332a((DeferredObject<Result, Throwable, Progress>) result);
        }
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Progress... progressArr) {
        if (progressArr == null || progressArr.length == 0) {
            this.f44364b.m330f(null);
        } else if (progressArr.length > 0) {
            this.f44363a.mo269a("There were multiple progress values.  Only the first one was used!");
            this.f44364b.m330f(progressArr[0]);
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Result result) {
        this.f44364b.mo331b((DeferredObject<Result, Throwable, Progress>) new CancellationException());
    }
}
