package com.okdl.movie.download;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.util.ArrayUtils;
import com.common.use.util.FileUtils;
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

public class ParallelQueueHelper {
    private final String[] EXTERNAL_GROUP = new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE};
    private List<String> localTemps = new ArrayList();

    public List<M3U8DloaderTask> queryAllSortTask() {
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != m3U8DloaderTask2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 3) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 3) {
                            return 1;
                        }
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 1) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 1) {
                            return 1;
                        }
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 8) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 8) {
                            return 1;
                        }
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 2) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 2) {
                            return 1;
                        }
                    }
                    return m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryAllTask;
    }

    public M3U8DloaderTask querySortTopWaitTask() {
        List queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != m3U8DloaderTask2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 2) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 2) {
                            return 1;
                        }
                    }
                    return m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) queryAllTask.get(0);
                if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 2)) {
                    return m3U8DloaderTask;
                }
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortTopWaitAndPauseTask() {
        List queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != m3U8DloaderTask2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 2) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 2) {
                            return 1;
                        }
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 4) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 4) {
                            return 1;
                        }
                    }
                    return m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) queryAllTask.get(0);
                int downState = m3U8DloaderTask.getmDloadTaskInfo().getDownState();
                if (downState != 4) {
                    if (downState != 2) {
                        return null;
                    }
                }
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortTopDownloadingTask() {
        List queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != m3U8DloaderTask2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 3) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 3) {
                            return 1;
                        }
                    }
                    return m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) queryAllTask.get(0);
                if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 3)) {
                    return m3U8DloaderTask;
                }
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortBottomDownloadingTask() {
        List queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != m3U8DloaderTask2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 3) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 3) {
                            return 1;
                        }
                    }
                    return -m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) queryAllTask.get(0);
                if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 3)) {
                    return m3U8DloaderTask;
                }
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortTopPlaying() {
        List queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != m3U8DloaderTask2.getmDloadTaskInfo().getDownState()) {
                        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 8) {
                            return -1;
                        }
                        if (m3U8DloaderTask2.getmDloadTaskInfo().getDownState() == 8) {
                            return 1;
                        }
                    }
                    return m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (queryAllTask != null) {
            if (queryAllTask.size() != 0) {
                M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) queryAllTask.get(0);
                if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 8)) {
                    return m3U8DloaderTask;
                }
            }
        }
        return null;
    }

    public List<M3U8DloaderTask> querySortAllCompleteTask() {
        List<M3U8DloaderTask> queryAllTaskByState = queryAllTaskByState(7);
        try {
            Collections.sort(queryAllTaskByState, new Comparator<M3U8DloaderTask>() {
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int access$000 = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (access$000 != 2) {
                        return access$000;
                    }
                    return -m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryAllTaskByState;
    }

    private int checkSortTaskIsNull(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
        if (m3U8DloaderTask == null && m3U8DloaderTask2 == null) {
            return 0;
        }
        if (m3U8DloaderTask == null) {
            return 1;
        }
        if (m3U8DloaderTask2 == null) {
            return -1;
        }
        if (m3U8DloaderTask.getmDloadTaskInfo() == null && m3U8DloaderTask2.getmDloadTaskInfo() == null) {
            return 0;
        }
        if (m3U8DloaderTask.getmDloadTaskInfo() == null) {
            return 1;
        }
        if (m3U8DloaderTask2.getmDloadTaskInfo() == null) {
            return -1;
        }
        return 2;
    }

    public List<M3U8DloaderTask> queryAllTaskByState(int i) {
        List<M3U8DloaderTask> arrayList = new ArrayList();
        for (M3U8DloaderTask m3U8DloaderTask : queryAllSortTask()) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == i) {
                arrayList.add(m3U8DloaderTask);
            }
        }
        return arrayList;
    }

    public List<M3U8DloaderTask> queryAllCompleteTask() {
        return queryAllTaskByState(7);
    }

    public List<M3U8DloaderTask> queryNotCompleteTask() {
        List<M3U8DloaderTask> arrayList = new ArrayList();
        for (M3U8DloaderTask m3U8DloaderTask : queryAllSortTask()) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != 7) {
                arrayList.add(m3U8DloaderTask);
            }
        }
        return arrayList;
    }

    public M3U8DloaderTask queryTaskByUrl(@NonNull String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return queryTaskById(M3U8Parse.generationId(str));
    }

    public M3U8DloaderTask queryTaskById(@NonNull String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            if (m3U8DloaderTask.getId().equals(str)) {
                return m3U8DloaderTask;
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
        for (M3U8DloaderTask pause : queryNotCompleteTask()) {
            pause.pause();
        }
    }

    public void noNetworkAllTask() {
        List queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            ((M3U8DloaderTask) queryNotCompleteTask.get(size)).noNetwork();
        }
    }

    public void noNetworkNotWifi() {
        List queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            ((M3U8DloaderTask) queryNotCompleteTask.get(size)).noWifi();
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
        if (str != null && M3U8ParallelDloader.with().hasRunProcess()) {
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
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DloaderTask != null) {
                int downState = m3U8DloaderTask.getmDloadTaskInfo().getDownState();
                if (!(downState == 3 || downState == 2 || downState == 8)) {
                    m3U8DloaderTask.loadM3U8();
                }
            }
        }
    }

    public boolean haveNoSpaceState() {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 11) {
                return true;
            }
        }
        return false;
    }

    public boolean haveNoNetworkState() {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 10) {
                return true;
            }
        }
        return false;
    }

    public boolean haveNotWifiState() {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 14) {
                return true;
            }
        }
        return false;
    }

    public boolean checkPermission() {
        return hasStoragePermissions(OkDownloadProvider.getBaseContext());
    }

    public boolean checkSpace() {
        return M3U8ParallelDloader.with().sdcardSpaceCheck().curSDCardFullAlarm() ^ 1;
    }

    public void changeWifiRequiredState(boolean z) {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            if (m3U8DloaderTask != null) {
                m3U8DloaderTask.setWifiRequired(z);
            }
        }
    }

    public boolean existsTask(M3U8DloaderTask m3U8DloaderTask) {
        if (m3U8DloaderTask == null) {
            return true;
        }
        m3U8DloaderTask = m3U8DloaderTask.getId();
        if (!StringUtils.isEmpty(m3U8DloaderTask) && queryTaskById(m3U8DloaderTask) == null) {
            return null;
        }
        return true;
    }

    @TaskState$ScanTaskState
    public int scanLocalMovieTask(Type type) {
        if (checkPermission()) {
            Object rootPath = M3U8ParallelDloader.with().getRootPath();
            if (StringUtils.isEmpty(rootPath)) {
                M3U8ParallelDloader.with().setScanLocalTaskState(3);
                return 3;
            }
            File file = new File(rootPath);
            if (!file.isDirectory()) {
                M3U8ParallelDloader.with().setScanLocalTaskState(3);
                return 3;
            } else if (M3U8ParallelDloader.with().getScanLocalTaskState() == 3) {
                return 3;
            } else {
                M3U8ParallelDloader.with().setScanLocalTaskState(2);
                for (File createLocalMovieTask3 : file.listFiles()) {
                    M3U8DloaderTask m3U8DloaderTask = null;
                    try {
                        m3U8DloaderTask = createLocalMovieTask3(createLocalMovieTask3, type);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (m3U8DloaderTask != null) {
                        M3U8ParallelDloader.with().addLocalTask(m3U8DloaderTask);
                    }
                }
                checkScanLocalTask();
                M3U8ParallelDloader.with().setScanLocalTaskState(3);
                return 3;
            }
        }
        M3U8ParallelDloader.with().setScanLocalTaskState(1);
        return 1;
    }

    private M3U8DloaderTask createLocalMovieTask2(File file, Type type) {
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
        file = M3U8ParallelDloader.with().getRootPath();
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
        M3U8DloaderTask builder = M3U8DloaderTask.toBuilder(dloadTaskInfo).builder();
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

    private M3U8DloaderTask createLocalMovieTask3(File file, Type type) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        DloadTaskInfo dloadTaskInfo;
        file = file.getName();
        String rootPath = M3U8ParallelDloader.with().getRootPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rootPath);
        stringBuilder.append(file);
        file = stringBuilder.toString();
        checkMovieTemp(file);
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(file), type);
        } catch (File file2) {
            file2.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        return M3U8DloaderTask.toBuilder(dloadTaskInfo).builder();
    }

    private void checkMovieTemp(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(File.separator);
        stringBuilder.append("temp");
        str = stringBuilder.toString();
        if (FileUtils.isFileExists(str)) {
            this.localTemps.add(str);
        }
    }

    private void checkNoMediaScan(String str) {
        FileUtils.delete(new File(str, ".nomedia"));
    }

    private void checkScanLocalTask() {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            if (checkTaskIsFinish(m3U8DloaderTask) != 7) {
                m3U8DloaderTask.getmDloadTaskInfo().setDownState(4);
            }
        }
        if (ArrayUtils.isNotEmpty(this.localTemps)) {
            new Thread() {
                public void run() {
                    super.run();
                    for (String delete : ParallelQueueHelper.this.localTemps) {
                        FileUtils.delete(delete);
                    }
                }
            }.start();
        }
        Tree tag = Timber.tag("DDDD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" current total task count: ");
        stringBuilder.append(M3U8ParallelDloader.with().queryAllTask().size());
        tag.i(stringBuilder.toString(), new Object[0]);
    }

    private void checkTaskIsBroken(M3U8DloaderTask m3U8DloaderTask) {
        if (m3U8DloaderTask != null) {
            DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
            if (dloadTaskInfo != null && dloadTaskInfo.getDloadTsCount() < 1) {
                M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
                Tree tag = Timber.tag("DDDD");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("delete: ");
                stringBuilder.append(m3U8DloaderTask.getmDloadTaskInfo().toString());
                tag.i(stringBuilder.toString(), new Object[0]);
            }
        }
    }

    public int checkTaskIsFinish(M3U8DloaderTask m3U8DloaderTask) {
        if (m3U8DloaderTask == null) {
            return 6;
        }
        DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
        if (dloadTaskInfo == null) {
            return 6;
        }
        MovieDloadInfo movieDloadInfo = dloadTaskInfo.getMovieDloadInfo();
        if (movieDloadInfo == null) {
            dloadTaskInfo.setDownState(6);
            return 6;
        }
        int totalTsCount = movieDloadInfo.getTotalTsCount();
        int dloadTsCount = totalTsCount - dloadTaskInfo.getDloadTsCount();
        if (dloadTaskInfo.getDownState() != 9) {
            if (totalTsCount != 0) {
                Tree tag = Timber.tag("DDDD");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("checkTaskIsFinish state:");
                stringBuilder.append(dloadTaskInfo.getDownState());
                stringBuilder.append(",totalTsCount:");
                stringBuilder.append(totalTsCount);
                stringBuilder.append(",diffTsCount: ");
                stringBuilder.append(dloadTsCount);
                stringBuilder.append(" path: ");
                stringBuilder.append(dloadTaskInfo.getMoviePath());
                tag.i(stringBuilder.toString(), new Object[0]);
                if (totalTsCount <= 10) {
                    if (dloadTsCount <= 2) {
                        m3U8DloaderTask.changeTaskState(7);
                        return 7;
                    }
                    m3U8DloaderTask.changeTaskState(6);
                    return 6;
                } else if (totalTsCount <= 20) {
                    if (dloadTsCount <= 3) {
                        m3U8DloaderTask.changeTaskState(7);
                        return 7;
                    }
                    m3U8DloaderTask.changeTaskState(6);
                    return 6;
                } else if (totalTsCount <= 35) {
                    if (dloadTsCount <= 4) {
                        m3U8DloaderTask.changeTaskState(7);
                        return 7;
                    }
                    m3U8DloaderTask.changeTaskState(6);
                    return 6;
                } else if (totalTsCount <= 50) {
                    if (dloadTsCount <= 5) {
                        m3U8DloaderTask.changeTaskState(7);
                        return 7;
                    }
                    m3U8DloaderTask.changeTaskState(6);
                    return 6;
                } else if (totalTsCount <= 100) {
                    if (dloadTsCount <= 10) {
                        m3U8DloaderTask.changeTaskState(7);
                        return 7;
                    }
                    m3U8DloaderTask.changeTaskState(6);
                    return 6;
                } else if (totalTsCount > 200) {
                    if (totalTsCount > 200) {
                        if (dloadTsCount <= 20) {
                            m3U8DloaderTask.changeTaskState(7);
                            return 7;
                        }
                        m3U8DloaderTask.changeTaskState(6);
                    }
                    return 6;
                } else if (dloadTsCount <= 15) {
                    m3U8DloaderTask.changeTaskState(7);
                    return 7;
                } else {
                    m3U8DloaderTask.changeTaskState(6);
                    return 6;
                }
            }
        }
        dloadTaskInfo.setDownState(9);
        return 9;
    }

    public int checkLocalTask(M3U8DloaderTask m3U8DloaderTask) {
        File[] listFiles = new File(m3U8DloaderTask.getmDloadTaskInfo().getMoviePath()).listFiles();
        int i = 0;
        if (listFiles == null) {
            m3U8DloaderTask.getmDloadTaskInfo().setDloadTsCount(0);
            m3U8DloaderTask.getmDloadTaskInfo().setDownState(4);
            return 4;
        }
        int length = listFiles.length;
        int i2 = 0;
        while (i < length) {
            File file = listFiles[i];
            String toLowerCase = file.getName().toLowerCase();
            if (!toLowerCase.startsWith(".")) {
                if (toLowerCase.endsWith(".ts")) {
                    i2++;
                }
                if (toLowerCase.endsWith(".download")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("isFinish delete  ");
                    stringBuilder.append(toLowerCase);
                    Log.i("DDDD", stringBuilder.toString());
                    file.delete();
                }
            }
            i++;
        }
        m3U8DloaderTask.getmDloadTaskInfo().setDloadTsCount(i2);
        return checkTaskIsFinish(m3U8DloaderTask);
    }

    private M3U8DloaderTask createLocalMovieTask(File file, Type type) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        DloadTaskInfo dloadTaskInfo;
        file = file.getName();
        String rootPath = M3U8ParallelDloader.with().getRootPath();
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
        M3U8DloaderTask builder = M3U8DloaderTask.toBuilder(dloadTaskInfo).builder();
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
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != 7) {
                return false;
            }
        }
        return true;
    }
}
