package com.okdl.movie.download.m3u8;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.okdl.movie.download.api.TaskState$ScanTaskState;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.data.EncryptMovieInfo;
import com.okdl.movie.download.data.M3U8Parse;
import com.okdl.movie.download.data.MovieDloadInfo;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class ParallelQueueV2Helper {
    private final String[] EXTERNAL_GROUP = new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE};

    public List<M3U8DLoaderV2Task> queryAllSortTask() {
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 3) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 3) {
                            return 1;
                        }
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 1) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 1) {
                            return 1;
                        }
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 8) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 8) {
                            return 1;
                        }
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 2) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 2) {
                            return 1;
                        }
                    }
                    return m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryAllTask;
    }

    public M3U8DLoaderV2Task querySortTopWaitTask() {
        List queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 2) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 2) {
                            return 1;
                        }
                    }
                    return m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DLoaderV2Task m3U8DLoaderV2Task = (M3U8DLoaderV2Task) queryAllTask.get(0);
                if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 2)) {
                    return m3U8DLoaderV2Task;
                }
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortTopWaitAndPauseTask() {
        List queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 2) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 2) {
                            return 1;
                        }
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 4) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 4) {
                            return 1;
                        }
                    }
                    return m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DLoaderV2Task m3U8DLoaderV2Task = (M3U8DLoaderV2Task) queryAllTask.get(0);
                int downState = m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState();
                if (downState != 4) {
                    if (downState != 2) {
                        return null;
                    }
                }
                return m3U8DLoaderV2Task;
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortTopDownloadingTask() {
        List queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 3) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 3) {
                            return 1;
                        }
                    }
                    return m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DLoaderV2Task m3U8DLoaderV2Task = (M3U8DLoaderV2Task) queryAllTask.get(0);
                if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 3)) {
                    return m3U8DLoaderV2Task;
                }
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortBottomDownloadingTask() {
        List queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 3) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 3) {
                            return 1;
                        }
                    }
                    return -m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DLoaderV2Task m3U8DLoaderV2Task = (M3U8DLoaderV2Task) queryAllTask.get(0);
                if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 3)) {
                    return m3U8DLoaderV2Task;
                }
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortTopPlaying() {
        List queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 8) {
                            return -1;
                        }
                        if (m3U8DLoaderV2Task2.getmDloadTaskInfo().getDownState() == 8) {
                            return 1;
                        }
                    }
                    return m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DLoaderV2Task m3U8DLoaderV2Task = (M3U8DLoaderV2Task) queryAllTask.get(0);
                if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 8)) {
                    return m3U8DLoaderV2Task;
                }
            }
        }
        return null;
    }

    public List<M3U8DLoaderV2Task> querySortAllCompleteTask() {
        List<M3U8DLoaderV2Task> queryAllTaskByState = queryAllTaskByState(7);
        try {
            Collections.sort(queryAllTaskByState, new Comparator<M3U8DLoaderV2Task>() {
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int access$000 = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    return -m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryAllTaskByState;
    }

    private int checkSortTaskIsNull(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
        if (m3U8DLoaderV2Task == null && m3U8DLoaderV2Task2 == null) {
            return 0;
        }
        if (m3U8DLoaderV2Task == null) {
            return 1;
        }
        if (m3U8DLoaderV2Task2 == null) {
            return -1;
        }
        if (m3U8DLoaderV2Task.getmDloadTaskInfo() == null && m3U8DLoaderV2Task2.getmDloadTaskInfo() == null) {
            return 0;
        }
        if (m3U8DLoaderV2Task.getmDloadTaskInfo() == null) {
            return 1;
        }
        if (m3U8DLoaderV2Task2.getmDloadTaskInfo() == null) {
            return -1;
        }
        return 2;
    }

    public List<M3U8DLoaderV2Task> queryAllTaskByState(int i) {
        List<M3U8DLoaderV2Task> arrayList = new ArrayList();
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : queryAllSortTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == i) {
                arrayList.add(m3U8DLoaderV2Task);
            }
        }
        return arrayList;
    }

    public List<M3U8DLoaderV2Task> queryAllCompleteTask() {
        return queryAllTaskByState(7);
    }

    public List<M3U8DLoaderV2Task> queryNotCompleteTask() {
        List<M3U8DLoaderV2Task> arrayList = new ArrayList();
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : queryAllSortTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != 7) {
                arrayList.add(m3U8DLoaderV2Task);
            }
        }
        return arrayList;
    }

    public M3U8DLoaderV2Task queryTaskByUrl(@NonNull String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return queryTaskById(M3U8Parse.generationId(str));
    }

    public M3U8DLoaderV2Task queryTaskById(@NonNull String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().queryAllTask()) {
            if (m3U8DLoaderV2Task.getId().equals(str)) {
                return m3U8DLoaderV2Task;
            }
        }
        return null;
    }

    public void pauseTaskById(@NonNull String str) {
        str = queryTaskById(str);
        if (str != null) {
            str.pause();
        }
    }

    public void pauseAllTask() {
        for (M3U8DLoaderV2Task pause : queryNotCompleteTask()) {
            pause.pause();
        }
    }

    public void noNetworkAllTask() {
        List queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            ((M3U8DLoaderV2Task) queryNotCompleteTask.get(size)).noNetwork();
        }
    }

    public void noNetworkNotWifi() {
        List queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            ((M3U8DLoaderV2Task) queryNotCompleteTask.get(size)).noWifi();
        }
    }

    public void pauseTaskByIds(@NonNull String[] strArr) {
        if (strArr == null) {
            return;
        }
        if (strArr.length != 0) {
            for (String pauseTaskById : strArr) {
                pauseTaskById(pauseTaskById);
            }
        }
    }

    public void startTaskById(@NonNull String str) {
        str = queryTaskById(str);
        if (str != null && M3U8ParallelV2DLoader.with().hasRunProcess()) {
            str.restart();
        }
    }

    public void startTaskByIds(@NonNull String[] strArr) {
        if (strArr == null) {
            return;
        }
        if (strArr.length != 0) {
            for (String startTaskById : strArr) {
                startTaskById(startTaskById);
            }
        }
    }

    public void startAllTask() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DLoaderV2Task != null) {
                int downState = m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState();
                if (!(downState == 3 || downState == 2 || downState == 8)) {
                    m3U8DLoaderV2Task.loadM3U8();
                }
            }
        }
    }

    public boolean haveNoSpaceState() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 11) {
                return true;
            }
        }
        return false;
    }

    public boolean haveNoNetworkState() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 10) {
                return true;
            }
        }
        return false;
    }

    public boolean haveNotWifiState() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 14) {
                return true;
            }
        }
        return false;
    }

    public boolean checkPermission() {
        return hasStoragePermissions(OkDownloadProvider.getBaseContext());
    }

    public boolean checkSpace() {
        return M3U8ParallelV2DLoader.with().sdcardSpaceCheck().curSDCardFullAlarm() ^ 1;
    }

    public void changeWifiRequiredState(boolean z) {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().queryAllTask()) {
            if (m3U8DLoaderV2Task != null) {
                m3U8DLoaderV2Task.setWifiRequired(z);
            }
        }
    }

    public boolean existsTask(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        if (m3U8DLoaderV2Task == null) {
            return true;
        }
        m3U8DLoaderV2Task = m3U8DLoaderV2Task.getId();
        if (!StringUtils.isEmpty(m3U8DLoaderV2Task) && queryTaskById(m3U8DLoaderV2Task) == null) {
            return null;
        }
        return true;
    }

    @TaskState$ScanTaskState
    public int scanLocalMovieTask(Type type) {
        if (checkPermission()) {
            Object rootPath = M3U8ParallelV2DLoader.with().getRootPath();
            if (StringUtils.isEmpty(rootPath)) {
                M3U8ParallelV2DLoader.with().setScanLocalTaskState(3);
                return 3;
            }
            File file = new File(rootPath);
            if (!file.isDirectory()) {
                M3U8ParallelV2DLoader.with().setScanLocalTaskState(3);
                return 3;
            } else if (M3U8ParallelV2DLoader.with().getScanLocalTaskState() == 3) {
                return 3;
            } else {
                M3U8ParallelV2DLoader.with().setScanLocalTaskState(2);
                for (File createLocalMovieTask3 : file.listFiles()) {
                    M3U8DLoaderV2Task createLocalMovieTask32 = createLocalMovieTask3(createLocalMovieTask3, type);
                    if (createLocalMovieTask32 != null) {
                        M3U8ParallelV2DLoader.with().addLocalTask(createLocalMovieTask32);
                    }
                }
                checkLocalTask();
                M3U8ParallelV2DLoader.with().setScanLocalTaskState(3);
                return 3;
            }
        }
        M3U8ParallelV2DLoader.with().setScanLocalTaskState(1);
        return 1;
    }

    private M3U8DLoaderV2Task createLocalMovieTask2(File file, Type type) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        DloadTaskInfo dloadTaskInfo;
        String name = file.getName();
        String str = "";
        long j = 0;
        int i = 0;
        for (File file2 : file.listFiles()) {
            String toLowerCase = file2.getName().toLowerCase();
            if (toLowerCase.endsWith(".m3u8")) {
                str = file2.getName();
            } else if (toLowerCase.endsWith(".ts")) {
                i++;
                j += file2.length();
            }
        }
        file = M3U8ParallelV2DLoader.with().getRootPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file);
        stringBuilder.append(name);
        file = stringBuilder.toString();
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(file), type);
        } catch (Type type2) {
            type2.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        dloadTaskInfo.setDloadSize((long) ((int) j));
        dloadTaskInfo.setDloadTsCount(i);
        M3U8DLoaderV2Task builder = M3U8DLoaderV2Task.toBuilder(dloadTaskInfo).builder();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(file);
        stringBuilder2.append(File.separator);
        stringBuilder2.append(str);
        file = stringBuilder2.toString();
        File file3 = new File(file);
        if (file3.exists() && file3.isFile()) {
            dloadTaskInfo.setDownState(4);
            builder.dloadTaskHelper().attachTsInfos(dloadTaskInfo, file);
            builder.getmDloadTaskInfo().calDloadPercent();
            builder.addTsTask();
        } else {
            dloadTaskInfo.setDownState(9);
        }
        return builder;
    }

    private M3U8DLoaderV2Task createLocalMovieTask3(File file, Type type) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        DloadTaskInfo dloadTaskInfo;
        file = file.getName();
        String rootPath = M3U8ParallelV2DLoader.with().getRootPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rootPath);
        stringBuilder.append(file);
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(stringBuilder.toString()), type);
        } catch (File file2) {
            file2.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        type = M3U8DLoaderV2Task.toBuilder(dloadTaskInfo).builder();
        dloadTaskInfo.setDownState(4);
        return type;
    }

    private void checkLocalTask() {
        for (M3U8DLoaderV2Task checkTaskIsFinish : M3U8ParallelV2DLoader.with().queryAllTask()) {
            checkTaskIsFinish(checkTaskIsFinish);
        }
        Tree tag = Timber.tag("DDDD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" current total task count: ");
        stringBuilder.append(M3U8ParallelV2DLoader.with().queryAllTask().size());
        tag.i(stringBuilder.toString(), new Object[0]);
    }

    private void checkTaskIsBroken(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        if (m3U8DLoaderV2Task != null) {
            DloadTaskInfo dloadTaskInfo = m3U8DLoaderV2Task.getmDloadTaskInfo();
            if (dloadTaskInfo != null && dloadTaskInfo.getDloadTsCount() < 1) {
                M3U8ParallelV2DLoader.with().deleteTaskById(m3U8DLoaderV2Task.getId());
                Tree tag = Timber.tag("DDDD");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("delete: ");
                stringBuilder.append(m3U8DLoaderV2Task.getmDloadTaskInfo().toString());
                tag.i(stringBuilder.toString(), new Object[0]);
            }
        }
    }

    private void checkTaskIsFinish(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        if (m3U8DLoaderV2Task != null) {
            m3U8DLoaderV2Task = m3U8DLoaderV2Task.getmDloadTaskInfo();
            if (m3U8DLoaderV2Task != null) {
                MovieDloadInfo movieDloadInfo = m3U8DLoaderV2Task.getMovieDloadInfo();
                if (movieDloadInfo != null) {
                    int totalTsCount = movieDloadInfo.getTotalTsCount();
                    int dloadTsCount = totalTsCount - m3U8DLoaderV2Task.getDloadTsCount();
                    if (m3U8DLoaderV2Task.getDownState() != 9) {
                        if (totalTsCount != 0) {
                            if (totalTsCount <= 10 && dloadTsCount <= 1) {
                                setFinishTask(m3U8DLoaderV2Task, totalTsCount, dloadTsCount);
                            } else if (totalTsCount <= 20 && dloadTsCount <= 2) {
                                setFinishTask(m3U8DLoaderV2Task, totalTsCount, dloadTsCount);
                            } else if (totalTsCount <= 50 && dloadTsCount <= 4) {
                                setFinishTask(m3U8DLoaderV2Task, totalTsCount, dloadTsCount);
                            } else if (totalTsCount <= 100 && dloadTsCount <= 8) {
                                setFinishTask(m3U8DLoaderV2Task, totalTsCount, dloadTsCount);
                            } else if (totalTsCount > 100 && dloadTsCount <= 12) {
                                setFinishTask(m3U8DLoaderV2Task, totalTsCount, dloadTsCount);
                            }
                        }
                    }
                }
            }
        }
    }

    private void setFinishTask(DloadTaskInfo dloadTaskInfo, int i, int i2) {
        dloadTaskInfo.setDownState(7);
        Tree tag = Timber.tag("DDDD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("totalTsCount:");
        stringBuilder.append(i);
        stringBuilder.append(",diffTsCount: ");
        stringBuilder.append(i2);
        stringBuilder.append(" checkTaskIsFinish: ");
        stringBuilder.append(dloadTaskInfo.getMoviePath());
        tag.i(stringBuilder.toString(), new Object[0]);
    }

    private M3U8DLoaderV2Task createLocalMovieTask(File file, Type type) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        DloadTaskInfo dloadTaskInfo;
        file = file.getName();
        String rootPath = M3U8ParallelV2DLoader.with().getRootPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rootPath);
        stringBuilder.append(file);
        file = stringBuilder.toString();
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(file), type);
        } catch (Type type2) {
            type2.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        M3U8DLoaderV2Task builder = M3U8DLoaderV2Task.toBuilder(dloadTaskInfo).builder();
        rootPath = dloadTaskInfo.getMovieUrl();
        int lastIndexOf = rootPath.lastIndexOf("?");
        if (lastIndexOf > 0) {
            rootPath = rootPath.substring(0, lastIndexOf);
        }
        rootPath = rootPath.substring(rootPath.lastIndexOf("/") + 1);
        stringBuilder = new StringBuilder();
        stringBuilder.append(file);
        stringBuilder.append(File.separator);
        stringBuilder.append(rootPath);
        file = stringBuilder.toString();
        File file2 = new File(file);
        if (file2.exists() && file2.isFile()) {
            if (dloadTaskInfo.getDownState() != 7) {
                dloadTaskInfo.setDownState(4);
            }
            builder.dloadTaskHelper().attachTsInfos(dloadTaskInfo, file);
            builder.getmDloadTaskInfo().calDloadPercent();
            builder.addTsTask();
        } else {
            dloadTaskInfo.setDownState(9);
        }
        return builder;
    }

    public boolean hasStoragePermissions(Context context) {
        String[] strArr = this.EXTERNAL_GROUP;
        int length = strArr.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            if (!hasPermission(context, strArr[i])) {
                return false;
            }
            i++;
            z = true;
        }
        return z;
    }

    private boolean hasPermission(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == null ? true : null;
    }

    public boolean isAllFinish() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().queryAllTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != 7) {
                return false;
            }
        }
        return true;
    }
}
