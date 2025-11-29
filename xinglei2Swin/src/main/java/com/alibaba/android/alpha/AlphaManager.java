package com.alibaba.android.alpha;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.android.alpha.ConfigParser.ProjectInfo;
import com.alibaba.android.alpha.Task.OnTaskFinishListener;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class AlphaManager {
    public static final int ALL_PROCESS_MODE = 3;
    public static final int MAIN_PROCESS_MODE = 1;
    public static final int SECONDARY_PROCESS_MODE = 2;
    private static byte[] sExtraTaskListLock = new byte[0];
    private static byte[] sExtraTaskMapLock = new byte[0];
    private static AlphaManager sInstance;
    private static byte[] sWaitFinishLock = new byte[0];
    public Task currentTask;
    private Context mContext;
    private List<Task> mExtraTaskList = new ArrayList();
    private ListMultiMap<String, Task> mExtraTaskMap = new ListMultiMap();
    private List<String> mFinishedTask = new ArrayList();
    private volatile boolean mIsStartupFinished = false;
    private SparseArray<Task> mProjectArray = new SparseArray();
    private OnProjectExecuteListener mProjectExecuteListener = new ProjectExecuteListener();
    private Task mProjectForCurrentProcess;

    private class ProjectExecuteListener implements OnProjectExecuteListener {
        public void onProjectStart() {
        }

        public void onTaskStart(Task task) {
        }

        private ProjectExecuteListener() {
        }

        public void onTaskFinish(String str) {
            synchronized (AlphaManager.sExtraTaskMapLock) {
                AlphaManager.this.mFinishedTask.add(str);
                if (AlphaManager.this.mExtraTaskMap.containsKey(str)) {
                    AlphaManager.this.executeTaskBindRunnable(str);
                }
            }
        }

        public void onProjectFinish() {
            synchronized (AlphaManager.sExtraTaskListLock) {
                if (!AlphaManager.this.mExtraTaskList.isEmpty()) {
                    AlphaManager.this.executeProjectBindRunnables();
                }
            }
            synchronized (AlphaManager.sExtraTaskMapLock) {
                AlphaManager.this.mFinishedTask.clear();
            }
        }
    }

    private AlphaManager(Context context) {
        if (context != null) {
            this.mContext = context;
            return;
        }
        throw new IllegalArgumentException("Context is null. ");
    }

    public static synchronized AlphaManager getInstance(Context context) {
        synchronized (AlphaManager.class) {
            if (sInstance == null) {
                sInstance = new AlphaManager(context);
            }
            context = sInstance;
        }
        return context;
    }

    public void start() {
        Task task = this.mProjectForCurrentProcess;
        Project project = task != null ? (Project) task : (!AlphaUtils.isInMainProcess(this.mContext) || this.mProjectArray.indexOfKey(1) < 0) ? (AlphaUtils.isInMainProcess(this.mContext) || this.mProjectArray.indexOfKey(2) < 0) ? this.mProjectArray.indexOfKey(3) >= 0 ? (Project) this.mProjectArray.get(3) : null : (Project) this.mProjectArray.get(2) : (Project) this.mProjectArray.get(1);
        if (project != null) {
            addListeners(project);
            project.start();
            return;
        }
        AlphaLog.e(AlphaLog.GLOBAL_TAG, "No startup project for current process.");
    }

    public void addProject(Task task) {
        addProject(task, 3);
    }

    public void addProject(Task task, String str) {
        if (AlphaUtils.isMatchProcess(this.mContext, str) != null) {
            this.mProjectForCurrentProcess = task;
        }
    }

    public void addProject(Task task, int i) {
        if (task == null) {
            throw new IllegalArgumentException("project is null");
        } else if (i < 1 || i > 3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No such mode: ");
            stringBuilder.append(i);
            throw new IllegalArgumentException(stringBuilder.toString());
        } else if (AlphaUtils.isMatchMode(this.mContext, i)) {
            this.mProjectArray.put(i, task);
        }
    }

    public void addProjectsViaFile(String str) {
        addProjectsViaFile(new File(str));
    }

    public void addProjectsViaFile(File file) {
        if (file.exists()) {
            Closeable closeable = null;
            try {
                Closeable fileInputStream = new FileInputStream(file);
                try {
                    addProjectsViaFile((InputStream) fileInputStream);
                    AlphaUtils.closeSafely(fileInputStream);
                    return;
                } catch (IOException e) {
                    file = e;
                    closeable = fileInputStream;
                    try {
                        throw new RuntimeException(file);
                    } catch (Throwable th) {
                        file = th;
                        AlphaUtils.closeSafely(closeable);
                        throw file;
                    }
                } catch (Throwable th2) {
                    file = th2;
                    closeable = fileInputStream;
                    AlphaUtils.closeSafely(closeable);
                    throw file;
                }
            } catch (IOException e2) {
                file = e2;
                throw new RuntimeException(file);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Alpha config file ");
        stringBuilder.append(file);
        stringBuilder.append(" is not exist!");
        throw new RuntimeException(stringBuilder.toString());
    }

    public void addProjectsViaFile(InputStream inputStream) {
        InputStream<ProjectInfo> parse = new ConfigParser().parse(inputStream);
        if (parse != null) {
            for (ProjectInfo projectInfo : parse) {
                if (TextUtils.isEmpty(projectInfo.processName)) {
                    addProject(projectInfo.project, projectInfo.mode);
                } else {
                    addProject(projectInfo.project, projectInfo.processName);
                }
            }
            return;
        }
        throw new RuntimeException("Parse alpha config file fail.");
    }

    public boolean isStartupFinished() {
        return this.mIsStartupFinished;
    }

    public void executeAfterStartup(Task task) {
        executeAfterStartup(task, 3);
    }

    public void executeAfterStartup(Task task, int i) {
        executeAfterStartup(task, i, 0);
    }

    public void executeAfterStartup(Task task, int i, int i2) {
        if (AlphaUtils.isMatchMode(this.mContext, i) != 0) {
            if (isStartupFinished() != 0) {
                task.start();
            } else {
                task.setExecutePriority(i2);
                addProjectBindTask(task);
            }
        }
    }

    public void executeAfterStartup(Task task, String str, int i) {
        if (AlphaUtils.isMatchProcess(this.mContext, str) != null) {
            if (isStartupFinished() != null) {
                task.start();
            } else {
                task.setExecutePriority(i);
                addProjectBindTask(task);
            }
        }
    }

    public void executeAfterStartup(Task task, String str) {
        executeAfterStartup(task, str, 0);
    }

    public void executeAfterTask(Task task, String str) {
        executeAfterTask(task, str, 3);
    }

    public void executeAfterTask(Task task, String str, int i, int i2) {
        if (AlphaUtils.isMatchMode(this.mContext, i) != 0) {
            synchronized (sExtraTaskMapLock) {
                if (!isStartupFinished()) {
                    if (!this.mFinishedTask.contains(str)) {
                        task.setExecutePriority(i2);
                        this.mExtraTaskMap.put(str, task);
                    }
                }
                task.start();
            }
        }
    }

    public void executeAfterTask(Task task, String str, int i) {
        executeAfterTask(task, str, i, 0);
    }

    public void executeAfterTask(Task task, String str, String str2, int i) {
        if (AlphaUtils.isMatchProcess(this.mContext, str2) != null) {
            synchronized (sExtraTaskMapLock) {
                if (!isStartupFinished()) {
                    if (!this.mFinishedTask.contains(str)) {
                        task.setExecutePriority(i);
                        this.mExtraTaskMap.put(str, task);
                    }
                }
                task.start();
            }
        }
    }

    public void executeAfterTask(Task task, String str, String str2) {
        executeAfterTask(task, str, str2, 0);
    }

    public void waitUntilFinish() {
        synchronized (sWaitFinishLock) {
            while (!this.mIsStartupFinished) {
                try {
                    sWaitFinishLock.wait();
                } catch (Exception e) {
                    AlphaLog.w(e);
                }
            }
        }
    }

    public boolean waitUntilFinish(long j) {
        long j2;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (sWaitFinishLock) {
            j2 = 0;
            while (!this.mIsStartupFinished && j2 < j) {
                try {
                    sWaitFinishLock.wait(j);
                } catch (Exception e) {
                    AlphaLog.w(e);
                }
                j2 = System.currentTimeMillis() - currentTimeMillis;
            }
        }
        return j2 > j ? 1 : 0;
    }

    private void addListeners(Project project) {
        project.addOnTaskFinishListener(new OnTaskFinishListener() {
            public void onTaskStart(Task task) {
            }

            public void onTaskFinish(String str) {
                AlphaManager.this.mIsStartupFinished = true;
                AlphaManager.this.recycle();
                AlphaManager.this.releaseWaitFinishLock();
            }
        });
        project.addOnProjectExecuteListener(this.mProjectExecuteListener);
    }

    private void releaseWaitFinishLock() {
        synchronized (sWaitFinishLock) {
            sWaitFinishLock.notifyAll();
        }
    }

    private void recycle() {
        this.mProjectForCurrentProcess = null;
        this.mProjectArray.clear();
    }

    private void executeTaskBindRunnable(String str) {
        List<Task> list = this.mExtraTaskMap.get(str);
        AlphaUtils.sort(list);
        for (Task task : list) {
            this.currentTask = task;
            task.start();
        }
        this.mExtraTaskMap.remove(str);
    }

    private void executeProjectBindRunnables() {
        AlphaUtils.sort(this.mExtraTaskList);
        for (Task start : this.mExtraTaskList) {
            start.start();
        }
        this.mExtraTaskList.clear();
    }

    private void addProjectBindTask(Task task) {
        synchronized (sExtraTaskListLock) {
            this.mExtraTaskList.add(task);
        }
    }
}
