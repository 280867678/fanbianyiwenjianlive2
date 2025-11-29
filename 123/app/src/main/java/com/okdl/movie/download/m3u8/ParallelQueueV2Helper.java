package com.okdl.movie.download.m3u8;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.OkDownloadProvider;
import com.okdl.movie.download.api.TaskState;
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

/* loaded from: classes7.dex */
public class ParallelQueueV2Helper {
    private final String[] EXTERNAL_GROUP = {Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE};

    public List<M3U8DLoaderV2Task> queryAllSortTask() {
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.1
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.2
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DLoaderV2Task m3U8DLoaderV2Task = queryAllTask.get(0);
            if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 2)) {
                return m3U8DLoaderV2Task;
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortTopWaitAndPauseTask() {
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.3
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (queryAllTask == null || queryAllTask.size() == 0) {
            return null;
        }
        M3U8DLoaderV2Task m3U8DLoaderV2Task = queryAllTask.get(0);
        int downState = m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState();
        if (downState == 4 || downState == 2) {
            return m3U8DLoaderV2Task;
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortTopDownloadingTask() {
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.4
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DLoaderV2Task m3U8DLoaderV2Task = queryAllTask.get(0);
            if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 3)) {
                return m3U8DLoaderV2Task;
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortBottomDownloadingTask() {
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.5
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DLoaderV2Task m3U8DLoaderV2Task = queryAllTask.get(0);
            if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 3)) {
                return m3U8DLoaderV2Task;
            }
        }
        return null;
    }

    public M3U8DLoaderV2Task querySortTopPlaying() {
        List<M3U8DLoaderV2Task> queryAllTask = M3U8ParallelV2DLoader.with().queryAllTask();
        try {
            Collections.sort(queryAllTask, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.6
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    if (checkSortTaskIsNull != 2) {
                        return checkSortTaskIsNull;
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
        if (!(queryAllTask == null || queryAllTask.size() == 0)) {
            M3U8DLoaderV2Task m3U8DLoaderV2Task = queryAllTask.get(0);
            if (m3U8DLoaderV2Task.dloadTaskHelper().isCurStateForState(m3U8DLoaderV2Task.getmDloadTaskInfo(), 8)) {
                return m3U8DLoaderV2Task;
            }
        }
        return null;
    }

    public List<M3U8DLoaderV2Task> querySortAllCompleteTask() {
        List<M3U8DLoaderV2Task> queryAllTaskByState = queryAllTaskByState(7);
        try {
            Collections.sort(queryAllTaskByState, new Comparator<M3U8DLoaderV2Task>() { // from class: com.okdl.movie.download.m3u8.ParallelQueueV2Helper.7
                public int compare(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
                    int checkSortTaskIsNull = ParallelQueueV2Helper.this.checkSortTaskIsNull(m3U8DLoaderV2Task, m3U8DLoaderV2Task2);
                    return checkSortTaskIsNull != 2 ? checkSortTaskIsNull : -m3U8DLoaderV2Task.getmDloadTaskInfo().getCreateTaskTime().compareTo(m3U8DLoaderV2Task2.getmDloadTaskInfo().getCreateTaskTime());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return queryAllTaskByState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int checkSortTaskIsNull(M3U8DLoaderV2Task m3U8DLoaderV2Task, M3U8DLoaderV2Task m3U8DLoaderV2Task2) {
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
        return m3U8DLoaderV2Task2.getmDloadTaskInfo() == null ? -1 : 2;
    }

    public List<M3U8DLoaderV2Task> queryAllTaskByState(int i) {
        ArrayList arrayList = new ArrayList();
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
        ArrayList arrayList = new ArrayList();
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
        M3U8DLoaderV2Task queryTaskById = queryTaskById(str);
        if (queryTaskById != null) {
            queryTaskById.pause();
        }
    }

    public void pauseAllTask() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : queryNotCompleteTask()) {
            m3U8DLoaderV2Task.pause();
        }
    }

    public void noNetworkAllTask() {
        List<M3U8DLoaderV2Task> queryNotCompleteTask = queryNotCompleteTask();
        for (int size = queryNotCompleteTask.size() - 1; size >= 0; size--) {
            queryNotCompleteTask.get(size).noNetwork();
        }
    }

    public void noNetworkNotWifi() {
        List<M3U8DLoaderV2Task> queryNotCompleteTask = queryNotCompleteTask();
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
        M3U8DLoaderV2Task queryTaskById = queryTaskById(str);
        if (queryTaskById != null && M3U8ParallelV2DLoader.with().hasRunProcess()) {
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
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().parallelQueueHelper().queryNotCompleteTask()) {
            if (!(m3U8DLoaderV2Task == null || (downState = m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState()) == 3 || downState == 2 || downState == 8)) {
                m3U8DLoaderV2Task.loadM3U8();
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
        return !M3U8ParallelV2DLoader.with().sdcardSpaceCheck().curSDCardFullAlarm();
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
        String id = m3U8DLoaderV2Task.getId();
        return StringUtils.isEmpty(id) || queryTaskById(id) != null;
    }

    @TaskState.ScanTaskState
    public int scanLocalMovieTask(Type type) {
        if (!checkPermission()) {
            M3U8ParallelV2DLoader.with().setScanLocalTaskState(1);
            return 1;
        }
        String rootPath = M3U8ParallelV2DLoader.with().getRootPath();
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
            for (File file2 : file.listFiles()) {
                M3U8DLoaderV2Task createLocalMovieTask3 = createLocalMovieTask3(file2, type);
                if (createLocalMovieTask3 != null) {
                    M3U8ParallelV2DLoader.with().addLocalTask(createLocalMovieTask3);
                }
            }
            checkLocalTask();
            M3U8ParallelV2DLoader.with().setScanLocalTaskState(3);
            return 3;
        }
    }

    private M3U8DLoaderV2Task createLocalMovieTask2(File file, Type type) {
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
        String str2 = M3U8ParallelV2DLoader.with().getRootPath() + name;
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
        M3U8DLoaderV2Task builder = M3U8DLoaderV2Task.toBuilder(dloadTaskInfo).builder();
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

    private M3U8DLoaderV2Task createLocalMovieTask3(File file, Type type) {
        DloadTaskInfo dloadTaskInfo;
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(M3U8ParallelV2DLoader.with().getRootPath() + name), type);
        } catch (Exception e) {
            e.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        M3U8DLoaderV2Task builder = M3U8DLoaderV2Task.toBuilder(dloadTaskInfo).builder();
        dloadTaskInfo.setDownState(4);
        return builder;
    }

    private void checkLocalTask() {
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().queryAllTask()) {
            checkTaskIsFinish(m3U8DLoaderV2Task);
        }
        Timber.Tree tag = Timber.tag("DDDD");
        tag.i(" current total task count: " + M3U8ParallelV2DLoader.with().queryAllTask().size(), new Object[0]);
    }

    private void checkTaskIsBroken(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        DloadTaskInfo dloadTaskInfo;
        if (m3U8DLoaderV2Task != null && (dloadTaskInfo = m3U8DLoaderV2Task.getmDloadTaskInfo()) != null && dloadTaskInfo.getDloadTsCount() < 1) {
            M3U8ParallelV2DLoader.with().deleteTaskById(m3U8DLoaderV2Task.getId());
            Timber.Tree tag = Timber.tag("DDDD");
            tag.i("delete: " + m3U8DLoaderV2Task.getmDloadTaskInfo().toString(), new Object[0]);
        }
    }

    private void checkTaskIsFinish(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        DloadTaskInfo dloadTaskInfo;
        MovieDloadInfo movieDloadInfo;
        if (m3U8DLoaderV2Task != null && (dloadTaskInfo = m3U8DLoaderV2Task.getmDloadTaskInfo()) != null && (movieDloadInfo = dloadTaskInfo.getMovieDloadInfo()) != null) {
            int totalTsCount = movieDloadInfo.getTotalTsCount();
            int dloadTsCount = totalTsCount - dloadTaskInfo.getDloadTsCount();
            if (dloadTaskInfo.getDownState() != 9 && totalTsCount != 0) {
                if (totalTsCount <= 10 && dloadTsCount <= 1) {
                    setFinishTask(dloadTaskInfo, totalTsCount, dloadTsCount);
                } else if (totalTsCount <= 20 && dloadTsCount <= 2) {
                    setFinishTask(dloadTaskInfo, totalTsCount, dloadTsCount);
                } else if (totalTsCount <= 50 && dloadTsCount <= 4) {
                    setFinishTask(dloadTaskInfo, totalTsCount, dloadTsCount);
                } else if (totalTsCount <= 100 && dloadTsCount <= 8) {
                    setFinishTask(dloadTaskInfo, totalTsCount, dloadTsCount);
                } else if (totalTsCount > 100 && dloadTsCount <= 12) {
                    setFinishTask(dloadTaskInfo, totalTsCount, dloadTsCount);
                }
            }
        }
    }

    private void setFinishTask(DloadTaskInfo dloadTaskInfo, int i, int i2) {
        dloadTaskInfo.setDownState(7);
        Timber.Tree tag = Timber.tag("DDDD");
        tag.i("totalTsCount:" + i + ",diffTsCount: " + i2 + " checkTaskIsFinish: " + dloadTaskInfo.getMoviePath(), new Object[0]);
    }

    private M3U8DLoaderV2Task createLocalMovieTask(File file, Type type) {
        DloadTaskInfo dloadTaskInfo;
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String name = file.getName();
        String str = M3U8ParallelV2DLoader.with().getRootPath() + name;
        try {
            dloadTaskInfo = (DloadTaskInfo) GsonUtils.fromJson(new EncryptMovieInfo().readMovieInfoSDCard(str), type);
        } catch (Exception e) {
            e.printStackTrace();
            dloadTaskInfo = null;
        }
        if (dloadTaskInfo == null) {
            return null;
        }
        M3U8DLoaderV2Task builder = M3U8DLoaderV2Task.toBuilder(dloadTaskInfo).builder();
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
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : M3U8ParallelV2DLoader.with().queryAllTask()) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() != 7) {
                return false;
            }
        }
        return true;
    }
}
