package com.shizhefei.view.largeimage;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TaskQueue {
    private static final ExecutorService executorService = Executors.newSingleThreadExecutor();

    TaskQueue() {
    }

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

    /* access modifiers changed from: package-private */
    public static abstract class Task extends AsyncTask<Void, Void, Void> {
        /* access modifiers changed from: protected */
        public abstract void doInBackground();

        /* access modifiers changed from: protected */
        public void onCancelled() {
        }

        /* access modifiers changed from: protected */
        public void onPostExecute() {
        }

        Task() {
        }

        /* access modifiers changed from: protected */
        @TargetApi(11)
        public final void onCancelled(Void r1) {
            super.onCancelled((Object) r1);
        }

        /* access modifiers changed from: protected */
        public final Void doInBackground(Void... voidArr) {
            doInBackground();
            return null;
        }

        /* access modifiers changed from: protected */
        public final void onPostExecute(Void r1) {
            super.onPostExecute((Object) r1);
            onPostExecute();
        }
    }
}
