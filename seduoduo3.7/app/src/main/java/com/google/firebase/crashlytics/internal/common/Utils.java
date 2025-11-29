package com.google.firebase.crashlytics.internal.common;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class Utils {

    /* renamed from: a */
    public static final FilenameFilter f27054a = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.Utils.1
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return true;
        }
    };

    /* renamed from: b */
    public static final ExecutorService f27055b = ExecutorUtils.m16285a("awaitEvenIfOnMainThread task continuation executor");

    /* renamed from: a */
    public static int m16227a(File file, File file2, int i, Comparator<File> comparator) {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file.listFiles();
        File[] listFiles2 = file2.listFiles(f27054a);
        if (listFiles == null) {
            listFiles = new File[0];
        }
        if (listFiles2 == null) {
            listFiles2 = new File[0];
        }
        arrayList.addAll(Arrays.asList(listFiles));
        arrayList.addAll(Arrays.asList(listFiles2));
        return m16225a(arrayList, i, comparator);
    }

    /* renamed from: a */
    public static int m16228a(File file, int i, Comparator<File> comparator) {
        return m16226a(file, f27054a, i, comparator);
    }

    /* renamed from: a */
    public static int m16226a(File file, FilenameFilter filenameFilter, int i, Comparator<File> comparator) {
        File[] listFiles = file.listFiles(filenameFilter);
        if (listFiles == null) {
            return 0;
        }
        return m16225a(Arrays.asList(listFiles), i, comparator);
    }

    /* renamed from: a */
    public static int m16225a(List<File> list, int i, Comparator<File> comparator) {
        int size = list.size();
        Collections.sort(list, comparator);
        for (File file : list) {
            if (size <= i) {
                return size;
            }
            m16229a(file);
            size--;
        }
        return size;
    }

    /* renamed from: a */
    public static <T> Task<T> m16230a(Task<T> task, Task<T> task2) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Continuation continuation = (Continuation<T, Void>) new Continuation<T, Void>() { // from class: com.google.firebase.crashlytics.internal.common.Utils.2
            @Override // com.google.android.gms.tasks.Continuation
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Void mo16221a(@NonNull Task<T> task3) throws Exception {
                if (task3.mo21837e()) {
                    TaskCompletionSource.this.m21884b((TaskCompletionSource) task3.mo21843b());
                    return null;
                }
                TaskCompletionSource.this.m21885b(task3.mo21853a());
                return null;
            }
        };
        task.mo21852a(continuation);
        task2.mo21852a(continuation);
        return taskCompletionSource.m21889a();
    }

    /* renamed from: a */
    public static <T> Task<T> m16223a(Executor executor, final Callable<Task<T>> callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        executor.execute(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.Utils.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ((Task) callable.call()).mo21852a((Continuation) new Continuation<T, Void>() { // from class: com.google.firebase.crashlytics.internal.common.Utils.3.1
                        @Override // com.google.android.gms.tasks.Continuation
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public Void mo16221a(@NonNull Task<T> task) throws Exception {
                            if (task.mo21837e()) {
                                taskCompletionSource.m21886a((TaskCompletionSource) task.mo21843b());
                                return null;
                            }
                            taskCompletionSource.m21887a(task.mo21853a());
                            return null;
                        }
                    });
                } catch (Exception e) {
                    taskCompletionSource.m21887a(e);
                }
            }
        });
        return taskCompletionSource.m21889a();
    }

    /* renamed from: a */
    public static <T> T m16231a(Task<T> task) throws InterruptedException, TimeoutException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        task.mo21848a(f27055b, Utils$$Lambda$1.m16222a(countDownLatch));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } else {
            countDownLatch.await();
        }
        if (task.mo21837e()) {
            return task.mo21843b();
        }
        if (task.mo21839c()) {
            throw new CancellationException("Task is already canceled");
        } else if (task.mo21838d()) {
            throw new IllegalStateException(task.mo21853a());
        } else {
            throw new TimeoutException();
        }
    }

    /* renamed from: a */
    public static void m16229a(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m16229a(file2);
            }
        }
        file.delete();
    }
}
