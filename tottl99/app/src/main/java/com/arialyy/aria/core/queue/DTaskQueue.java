package com.arialyy.aria.core.queue;

import com.arialyy.aria.core.AriaConfig;
import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.event.DMaxNumEvent;
import com.arialyy.aria.core.event.Event;
import com.arialyy.aria.core.event.EventMsgUtil;
import com.arialyy.aria.core.scheduler.TaskSchedulers;
import com.arialyy.aria.core.task.DownloadTask;
import com.arialyy.aria.util.ALog;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public class DTaskQueue extends AbsTaskQueue<DownloadTask, DTaskWrapper> {
    private static volatile DTaskQueue INSTANCE = null;
    private static final String TAG = "DownloadTaskQueue";

    private DTaskQueue() {
    }

    public static DTaskQueue getInstance() {
        if (INSTANCE == null) {
            synchronized (DTaskQueue.class) {
                INSTANCE = new DTaskQueue();
                EventMsgUtil.getDefault().register(INSTANCE);
            }
        }
        return INSTANCE;
    }

    @Override // com.arialyy.aria.core.queue.AbsTaskQueue, com.arialyy.aria.core.queue.ITaskQueue
    /* renamed from: createTask */
    public DownloadTask mo33064createTask(DTaskWrapper dTaskWrapper) {
        super.mo33064createTask((DTaskQueue) dTaskWrapper);
        if (this.mCachePool.taskExits(dTaskWrapper.getKey()) || this.mExecutePool.taskExits(dTaskWrapper.getKey())) {
            ALog.m15171w(TAG, "任务已存在");
            return null;
        }
        DownloadTask downloadTask = (DownloadTask) TaskFactory.getInstance().createTask(dTaskWrapper, TaskSchedulers.getInstance());
        addTask(downloadTask);
        return downloadTask;
    }

    @Override // com.arialyy.aria.core.queue.ITaskQueue
    public int getMaxTaskNum() {
        return AriaConfig.getInstance().getDConfig().getMaxTaskNum();
    }

    @Override // com.arialyy.aria.core.queue.AbsTaskQueue
    public int getOldMaxNum() {
        return AriaConfig.getInstance().getDConfig().oldMaxTaskNum;
    }

    @Override // com.arialyy.aria.core.queue.AbsTaskQueue
    int getQueueType() {
        return 1;
    }

    @Event
    public void maxTaskNum(DMaxNumEvent dMaxNumEvent) {
        setMaxTaskNum(dMaxNumEvent.maxNum);
    }

    public void setTaskHighestPriority(DownloadTask downloadTask) {
        downloadTask.setHighestPriority(true);
        List allTask = this.mExecutePool.getAllTask();
        if (allTask == null || allTask.isEmpty()) {
            return;
        }
        Iterator it = allTask.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                int maxTaskNum = AriaConfig.getInstance().getDConfig().getMaxTaskNum();
                int size = this.mExecutePool.size();
                if (size == 0 || size < maxTaskNum) {
                    startTask((DTaskQueue) downloadTask);
                    return;
                }
                LinkedHashSet<DownloadTask> linkedHashSet = new LinkedHashSet();
                while (true) {
                    if (i >= maxTaskNum) {
                        break;
                    }
                    DownloadTask downloadTask2 = (DownloadTask) this.mExecutePool.pollTask();
                    if (downloadTask2 != null && downloadTask2.isRunning()) {
                        if (i == maxTaskNum - 1) {
                            downloadTask2.stop(3);
                            this.mCachePool.putTaskToFirst(downloadTask2);
                            break;
                        }
                        linkedHashSet.add(downloadTask2);
                    }
                    i++;
                }
                startTask((DTaskQueue) downloadTask);
                for (DownloadTask downloadTask3 : linkedHashSet) {
                    this.mExecutePool.putTask(downloadTask3);
                }
                return;
            }
            DownloadTask downloadTask4 = (DownloadTask) it.next();
            if (downloadTask4 != null && downloadTask4.isRunning() && downloadTask4.isHighestPriorityTask() && !downloadTask4.getKey().equals(downloadTask.getKey())) {
                ALog.m15165e(TAG, "设置最高优先级任务失败，失败原因【任务中已经有最高优先级任务，请等待上一个最高优先级任务完成，或手动暂停该任务】");
                downloadTask.setHighestPriority(false);
                return;
            }
        }
    }

    @Override // com.arialyy.aria.core.queue.AbsTaskQueue, com.arialyy.aria.core.queue.ITaskQueue
    public void stopTask(DownloadTask downloadTask) {
        downloadTask.setHighestPriority(false);
        super.stopTask((DTaskQueue) downloadTask);
    }
}
