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
import com.okdl.movie.download.api.TaskState;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.data.EncryptMovieInfo;
import com.okdl.movie.download.data.M3U8Parse;
import com.okdl.movie.download.data.MovieDloadInfo;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes8.dex */
public class ParallelQueueHelper {
    private List<String> localTemps = new ArrayList();
    private final String[] EXTERNAL_GROUP = {Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE};

    public List<M3U8DloaderTask> queryAllSortTask() {
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.1
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.2
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DloaderTask m3U8DloaderTask = queryAllTask.get(0);
            if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 2)) {
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortTopWaitAndPauseTask() {
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.3
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (queryAllTask == null || queryAllTask.size() == 0) {
            return null;
        }
        M3U8DloaderTask m3U8DloaderTask = queryAllTask.get(0);
        int downState = m3U8DloaderTask.getmDloadTaskInfo().getDownState();
        if (downState == 4 || downState == 2) {
            return m3U8DloaderTask;
        }
        return null;
    }

    public M3U8DloaderTask querySortTopDownloadingTask() {
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.4
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DloaderTask m3U8DloaderTask = queryAllTask.get(0);
            if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 3)) {
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortBottomDownloadingTask() {
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.5
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DloaderTask m3U8DloaderTask = queryAllTask.get(0);
            if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 3)) {
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public M3U8DloaderTask querySortTopPlaying() {
        List<M3U8DloaderTask> queryAllTask = M3U8ParallelDloader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.6
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DloaderTask m3U8DloaderTask = queryAllTask.get(0);
            if (m3U8DloaderTask.dloadTaskHelper().isCurStateForState(m3U8DloaderTask.getmDloadTaskInfo(), 8)) {
                return m3U8DloaderTask;
            }
        }
        return null;
    }

    public List<M3U8DloaderTask> querySortAllCompleteTask() {
        List<M3U8DloaderTask> queryAllTaskByState = queryAllTaskByState(7);
        try {
            Collections.sort(queryAllTaskByState, new Comparator<M3U8DloaderTask>() { // from class: com.okdl.movie.download.ParallelQueueHelper.7
                public int compare(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
                    int checkSortTaskIsNull = ParallelQueueHelper.this.checkSortTaskIsNull(m3U8DloaderTask, m3U8DloaderTask2);
                    return checkSortTaskIsNull != 2 ? checkSortTaskIsNull : -m3U8DloaderTask.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DloaderTask2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryAllTaskByState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int checkSortTaskIsNull(M3U8DloaderTask m3U8DloaderTask, M3U8DloaderTask m3U8DloaderTask2) {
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
        return m3U8DloaderTask2.getmDloadTaskInfo() == null ? -1 : 2;
    }

    public List<M3U8DloaderTask> queryAllTaskByState(int i) {
        ArrayList arrayList = new ArrayList();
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
        ArrayList arrayList = new ArrayList();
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
        M3U8DloaderTask queryTaskById = queryTaskById(str);
        if (queryTaskById != null) {
            queryTaskById.pause();
        }
    }

    public void pauseAllTask() {
        for (M3U8DloaderTask m3U8DloaderTask : queryNotCompleteTask()) {
            m3U8DloaderTask.pause();
        }
    }

    public void noNetworkAllTask() {
        List<M3U8DloaderTask> queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            queryNotCompleteTask.get(size).noNetwork();
        }
    }

    public void noNetworkNotWifi() {
        List<M3U8DloaderTask> queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            queryNotCompleteTask.get(size).noWifi();
        }
    }

    public void pauseTaskByIds(@NonNull String[] strArr) {
        if (!(strArr == null || strArr.length == 0)) {
            for (String str : strArr) {
                pauseTaskById(str);
            }
        }
    }

    public void startTaskById(@NonNull String str) {
        M3U8DloaderTask queryTaskById = queryTaskById(str);
        if (queryTaskById != null && M3U8ParallelDloader.with().hasRunProcess()) {
            queryTaskById.restart();
        }
    }

    public void startTaskByIds(@NonNull String[] strArr) {
        if (!(strArr == null || strArr.length == 0)) {
            for (String str : strArr) {
                startTaskById(str);
            }
        }
    }

    public void startAllTask() {
        int downState;
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (!(m3U8DloaderTask == null || (downState = m3U8DloaderTask.getmDloadTaskInfo().getDownState()) == 3 || downState == 2 || downState == 8)) {
                m3U8DloaderTask.loadM3U8();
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
        return !M3U8ParallelDloader.with().sdcardSpaceCheck().curSDCardFullAlarm();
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
        String id = m3U8DloaderTask.getId();
        return StringUtils.isEmpty(id) || queryTaskById(id) != null;
    }

    @TaskState.ScanTaskState
    public int scanLocalMovieTask(Type type) {
        if (!checkPermission()) {
            M3U8ParallelDloader.with().setScanLocalTaskState(1);
            return 1;
        }
        String rootPath = M3U8ParallelDloader.with().getRootPath();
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
            for (File file2 : file.listFiles()) {
                M3U8DloaderTask m3U8DloaderTask = null;
                try {
                    m3U8DloaderTask = createLocalMovieTask3(file2, type);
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

    private M3U8DloaderTask createLocalMovieTask2(File file, Type type) {
        File[] listFiles;
        DloadTaskInfo dloadTaskInfo;
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        long j = 0;
        String str = "";
        int i = 0;
        for (File file2 : file.listFiles()) {
            String lowerCase = file2.getName().toLowerCase();
            if (lowerCase.endsWith(".m3u8")) {
                str = file2.getName();
            } else if (lowerCase.endsWith(".ts")) {
                i++;
                j += file2.length();
            }
        }
        String str2 = M3U8ParallelDloader.with().getRootPath() + name;
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(str2), type);
        } catch (Exception e) {
            e.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        dloadTaskInfo.setDloadSize((int) j);
        dloadTaskInfo.setDloadTsCount(i);
        M3U8DloaderTask builder = M3U8DloaderTask.toBuilder(dloadTaskInfo).builder();
        String str3 = str2 + File.separator + str;
        File file3 = new File(str3);
        if (!file3.exists() || !file3.isFile()) {
            dloadTaskInfo.setDownState(9);
        } else {
            dloadTaskInfo.setDownState(4);
            builder.dloadTaskHelper().attachTsInfos(dloadTaskInfo, str3);
            builder.getmDloadTaskInfo().calDloadPercent();
            builder.addTsTask();
        }
        return builder;
    }

    private M3U8DloaderTask createLocalMovieTask3(File file, Type type) {
        DloadTaskInfo dloadTaskInfo;
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        String str = M3U8ParallelDloader.with().getRootPath() + name;
        checkMovieTemp(str);
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(str), type);
        } catch (Exception e) {
            e.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        return M3U8DloaderTask.toBuilder(dloadTaskInfo).builder();
    }

    private void checkMovieTemp(String str) {
        String str2 = str + File.separator + "temp";
        if (FileUtils.isFileExists(str2)) {
            this.localTemps.add(str2);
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
            new Thread() { // from class: com.okdl.movie.download.ParallelQueueHelper.8
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    for (String str : ParallelQueueHelper.this.localTemps) {
                        FileUtils.delete(str);
                    }
                }
            }.start();
        }
        Timber.Tree tag = Timber.tag("DDDD");
        tag.mo18i(" current total task count: " + M3U8ParallelDloader.with().queryAllTask().size(), new Object[0]);
    }

    private void checkTaskIsBroken(M3U8DloaderTask m3U8DloaderTask) {
        DloadTaskInfo dloadTaskInfo;
        if (m3U8DloaderTask != null && (dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo()) != null && dloadTaskInfo.getDloadTsCount() < 1) {
            M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
            Timber.Tree tag = Timber.tag("DDDD");
            tag.mo18i("delete: " + m3U8DloaderTask.getmDloadTaskInfo().toString(), new Object[0]);
        }
    }

    public int checkTaskIsFinish(M3U8DloaderTask m3U8DloaderTask) {
        DloadTaskInfo dloadTaskInfo;
        if (m3U8DloaderTask == null || (dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo()) == null) {
            return 6;
        }
        MovieDloadInfo movieDloadInfo = dloadTaskInfo.getMovieDloadInfo();
        if (movieDloadInfo == null) {
            dloadTaskInfo.setDownState(6);
            return 6;
        }
        int totalTsCount = movieDloadInfo.getTotalTsCount();
        int dloadTsCount = dloadTaskInfo.getDloadTsCount();
        int i = totalTsCount - dloadTsCount;
        if (dloadTaskInfo.getDownState() == 9 || totalTsCount == 0 || dloadTsCount == 0) {
            dloadTaskInfo.setDownState(9);
            return 9;
        }
        Timber.Tree tag = Timber.tag("DDDD");
        tag.mo18i("checkTaskIsFinish state:" + dloadTaskInfo.getDownState() + ",totalTsCount:" + totalTsCount + ",dloadTsCount" + dloadTsCount + ",diffTsCount: " + i + " path: " + dloadTaskInfo.getMoviePath(), new Object[0]);
        if (totalTsCount <= 10) {
            if (i <= 2) {
                m3U8DloaderTask.changeTaskState(7);
                return 7;
            }
            m3U8DloaderTask.changeTaskState(6);
            return 6;
        } else if (totalTsCount <= 20) {
            if (i <= 3) {
                m3U8DloaderTask.changeTaskState(7);
                return 7;
            }
            m3U8DloaderTask.changeTaskState(6);
            return 6;
        } else if (totalTsCount <= 35) {
            if (i <= 4) {
                m3U8DloaderTask.changeTaskState(7);
                return 7;
            }
            m3U8DloaderTask.changeTaskState(6);
            return 6;
        } else if (totalTsCount <= 50) {
            if (i <= 5) {
                m3U8DloaderTask.changeTaskState(7);
                return 7;
            }
            m3U8DloaderTask.changeTaskState(6);
            return 6;
        } else if (totalTsCount <= 100) {
            if (i <= 10) {
                m3U8DloaderTask.changeTaskState(7);
                return 7;
            }
            m3U8DloaderTask.changeTaskState(6);
            return 6;
        } else if (totalTsCount > 200) {
            if (totalTsCount > 200) {
                if (i <= 20) {
                    m3U8DloaderTask.changeTaskState(7);
                    return 7;
                }
                m3U8DloaderTask.changeTaskState(6);
            }
            return 6;
        } else if (i <= 15) {
            m3U8DloaderTask.changeTaskState(7);
            return 7;
        } else {
            m3U8DloaderTask.changeTaskState(6);
            return 6;
        }
    }

    public int checkLocalTask(M3U8DloaderTask m3U8DloaderTask) {
        File[] listFiles = new File(m3U8DloaderTask.getmDloadTaskInfo().getMoviePath()).listFiles();
        if (listFiles == null) {
            m3U8DloaderTask.getmDloadTaskInfo().setDloadTsCount(0);
            m3U8DloaderTask.getmDloadTaskInfo().setDownState(4);
            return 4;
        }
        long j = 0;
        int i = 0;
        for (File file : listFiles) {
            String lowerCase = file.getName().toLowerCase();
            if (!lowerCase.startsWith(".")) {
                if (lowerCase.endsWith(".download")) {
                    Log.i("DDDD", "isFinish delete  " + lowerCase);
                    file.delete();
                }
                if (lowerCase.endsWith(".ts")) {
                    i++;
                    j += file.length();
                }
            }
        }
        m3U8DloaderTask.getmDloadTaskInfo().setDloadSize(j);
        m3U8DloaderTask.getmDloadTaskInfo().setDloadTsCount(i);
        return checkTaskIsFinish(m3U8DloaderTask);
    }

    private M3U8DloaderTask createLocalMovieTask(File file, Type type) {
        DloadTaskInfo dloadTaskInfo;
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        String str = M3U8ParallelDloader.with().getRootPath() + name;
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(str), type);
        } catch (Exception e) {
            e.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        M3U8DloaderTask builder = M3U8DloaderTask.toBuilder(dloadTaskInfo).builder();
        String movieUrl = dloadTaskInfo.getMovieUrl();
        int lastIndexOf = movieUrl.lastIndexOf("?");
        if (lastIndexOf > 0) {
            movieUrl = movieUrl.substring(0, lastIndexOf);
        }
        String str2 = str + File.separator + movieUrl.substring(movieUrl.lastIndexOf("/") + 1);
        File file2 = new File(str2);
        if (!file2.exists() || !file2.isFile()) {
            dloadTaskInfo.setDownState(9);
        } else {
            if (dloadTaskInfo.getDownState() != 7) {
                dloadTaskInfo.setDownState(4);
            }
            builder.dloadTaskHelper().attachTsInfos(dloadTaskInfo, str2);
            builder.getmDloadTaskInfo().calDloadPercent();
            builder.addTsTask();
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
        return ContextCompat.checkSelfPermission(context, str) == 0;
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
