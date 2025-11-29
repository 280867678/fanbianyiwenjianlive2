package com.shizhefei.view.largeimage;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
class TaskQueue {
    private static final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public void addTask(Task task) {
        if (task != null) {
            task.executeOnExecutor(executorService, new Void[0]);
        }
    }

    public void cancelTask(Task task) {
        if (task != null) {
            task.cancel(true);
        }
    }

    /* loaded from: classes3.dex */
    static abstract class Task extends AsyncTask<Void, Void, Void> {
        protected abstract void doInBackground();

        @Override // android.os.AsyncTask
        public void onCancelled() {
        }

        public void onPostExecute() {
        }

        @TargetApi(11)
        public final void onCancelled(Void r1) {
            super.onCancelled((Task) r1);
        }

        public final Void doInBackground(Void... voidArr) {
            doInBackground();
            return null;
        }

        public final void onPostExecute(Void r1) {
            super.onPostExecute((Task) r1);
            onPostExecute();
        }
    }
}
