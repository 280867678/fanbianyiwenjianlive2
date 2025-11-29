package p477jc.photopicker.util;

import android.os.AsyncTask;

/* renamed from: jc.photopicker.util.BGAAsyncTask */
/* loaded from: classes.dex */
public abstract class BGAAsyncTask<Params, Result> extends AsyncTask<Params, Void, Result> {
    private Callback<Result> mCallback;

    /* renamed from: jc.photopicker.util.BGAAsyncTask$Callback */
    /* loaded from: classes.dex */
    public interface Callback<Result> {
        void onPostExecute(Result result);

        void onTaskCancelled();
    }

    public BGAAsyncTask(Callback<Result> callback) {
        this.mCallback = callback;
    }

    public void cancelTask() {
        if (getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Result result) {
        super.onPostExecute(result);
        Callback<Result> callback = this.mCallback;
        if (callback != null) {
            callback.onPostExecute(result);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        Callback<Result> callback = this.mCallback;
        if (callback != null) {
            callback.onTaskCancelled();
        }
        this.mCallback = null;
    }
}
