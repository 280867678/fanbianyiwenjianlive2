package com.liulishuo.okdownload.core.breakpoint;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.IdentifiedTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class BreakpointStoreOnCache implements DownloadStore {
    public static final int FIRST_ID = 1;
    private final List<Integer> fileDirtyList;
    @NonNull
    private final KeyToIdMap keyToIdMap;
    private final HashMap<String, String> responseFilenameMap;
    private final List<Integer> sortedOccupiedIds;
    private final SparseArray<BreakpointInfo> storedInfos;
    private final SparseArray<IdentifiedTask> unStoredTasks;

    @Nullable
    public BreakpointInfo getAfterCompleted(int i) {
        return null;
    }

    public boolean isOnlyMemoryCache() {
        return true;
    }

    public void onTaskStart(int i) {
    }

    public BreakpointStoreOnCache() {
        this(new SparseArray(), new ArrayList(), new HashMap());
    }

    BreakpointStoreOnCache(SparseArray<BreakpointInfo> sparseArray, List<Integer> list, HashMap<String, String> hashMap, SparseArray<IdentifiedTask> sparseArray2, List<Integer> list2, KeyToIdMap keyToIdMap) {
        this.unStoredTasks = sparseArray2;
        this.fileDirtyList = list;
        this.storedInfos = sparseArray;
        this.responseFilenameMap = hashMap;
        this.sortedOccupiedIds = list2;
        this.keyToIdMap = keyToIdMap;
    }

    public BreakpointStoreOnCache(SparseArray<BreakpointInfo> sparseArray, List<Integer> list, HashMap<String, String> hashMap) {
        this.unStoredTasks = new SparseArray();
        this.storedInfos = sparseArray;
        this.fileDirtyList = list;
        this.responseFilenameMap = hashMap;
        this.keyToIdMap = new KeyToIdMap();
        HashMap<String, String> size = sparseArray.size();
        this.sortedOccupiedIds = new ArrayList(size);
        for (hashMap = null; hashMap < size; hashMap++) {
            this.sortedOccupiedIds.add(Integer.valueOf(((BreakpointInfo) sparseArray.valueAt(hashMap)).id));
        }
        Collections.sort(this.sortedOccupiedIds);
    }

    public BreakpointInfo get(int i) {
        return (BreakpointInfo) this.storedInfos.get(i);
    }

    @NonNull
    public BreakpointInfo createAndInsert(@NonNull DownloadTask downloadTask) {
        int id = downloadTask.getId();
        BreakpointInfo breakpointInfo = new BreakpointInfo(id, downloadTask.getUrl(), downloadTask.getParentFile(), downloadTask.getFilename());
        synchronized (this) {
            this.storedInfos.put(id, breakpointInfo);
            this.unStoredTasks.remove(id);
        }
        return breakpointInfo;
    }

    public void onSyncToFilesystemSuccess(@NonNull BreakpointInfo breakpointInfo, int i, long j) throws IOException {
        BreakpointInfo breakpointInfo2 = (BreakpointInfo) this.storedInfos.get(breakpointInfo.id);
        if (breakpointInfo == breakpointInfo2) {
            breakpointInfo2.getBlock(i).increaseCurrentOffset(j);
            return;
        }
        throw new IOException("Info not on store!");
    }

    public boolean update(@NonNull BreakpointInfo breakpointInfo) {
        String filename = breakpointInfo.getFilename();
        if (breakpointInfo.isTaskOnlyProvidedParentPath() && filename != null) {
            this.responseFilenameMap.put(breakpointInfo.getUrl(), filename);
        }
        BreakpointInfo breakpointInfo2 = (BreakpointInfo) this.storedInfos.get(breakpointInfo.id);
        if (breakpointInfo2 == null) {
            return null;
        }
        if (breakpointInfo2 == breakpointInfo) {
            return true;
        }
        synchronized (this) {
            this.storedInfos.put(breakpointInfo.id, breakpointInfo.copy());
        }
        return true;
    }

    public void onTaskEnd(int i, @NonNull EndCause endCause, @Nullable Exception exception) {
        if (endCause == EndCause.COMPLETED) {
            remove(i);
        }
    }

    public boolean markFileDirty(int i) {
        if (!this.fileDirtyList.contains(Integer.valueOf(i))) {
            synchronized (this.fileDirtyList) {
                if (!this.fileDirtyList.contains(Integer.valueOf(i))) {
                    this.fileDirtyList.add(Integer.valueOf(i));
                    return true;
                }
            }
        }
        return false;
    }

    public boolean markFileClear(int i) {
        synchronized (this.fileDirtyList) {
            i = this.fileDirtyList.remove(Integer.valueOf(i));
        }
        return i;
    }

    public synchronized void remove(int i) {
        this.storedInfos.remove(i);
        if (this.unStoredTasks.get(i) == null) {
            this.sortedOccupiedIds.remove(Integer.valueOf(i));
        }
        this.keyToIdMap.remove(i);
    }

    public synchronized int findOrCreateId(@NonNull DownloadTask downloadTask) {
        Integer num = this.keyToIdMap.get(downloadTask);
        if (num != null) {
            return num.intValue();
        }
        int size = this.storedInfos.size();
        int i = 0;
        while (i < size) {
            BreakpointInfo breakpointInfo = (BreakpointInfo) this.storedInfos.valueAt(i);
            if (breakpointInfo == null || !breakpointInfo.isSameFrom(downloadTask)) {
                i++;
            } else {
                return breakpointInfo.id;
            }
        }
        size = this.unStoredTasks.size();
        for (int i2 = 0; i2 < size; i2++) {
            IdentifiedTask identifiedTask = (IdentifiedTask) this.unStoredTasks.valueAt(i2);
            if (identifiedTask != null) {
                if (identifiedTask.compareIgnoreId(downloadTask)) {
                    return identifiedTask.getId();
                }
            }
        }
        size = allocateId();
        this.unStoredTasks.put(size, downloadTask.mock(size));
        this.keyToIdMap.add(downloadTask, size);
        return size;
    }

    public BreakpointInfo findAnotherInfoFromCompare(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        SparseArray clone;
        synchronized (this) {
            clone = this.storedInfos.clone();
        }
        int size = clone.size();
        for (int i = 0; i < size; i++) {
            BreakpointInfo breakpointInfo2 = (BreakpointInfo) clone.valueAt(i);
            if (breakpointInfo2 != breakpointInfo) {
                if (breakpointInfo2.isSameFrom(downloadTask)) {
                    return breakpointInfo2;
                }
            }
        }
        return null;
    }

    public boolean isFileDirty(int i) {
        return this.fileDirtyList.contains(Integer.valueOf(i));
    }

    @Nullable
    public String getResponseFilename(String str) {
        return (String) this.responseFilenameMap.get(str);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    synchronized int allocateId() {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = 0;
        r1 = 0;
        r2 = 0;
    L_0x0004:
        r3 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r3 = r3.size();	 Catch:{ all -> 0x0061 }
        r4 = 1;
        if (r1 >= r3) goto L_0x002e;
    L_0x000d:
        r3 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r3 = r3.get(r1);	 Catch:{ all -> 0x0061 }
        r3 = (java.lang.Integer) r3;	 Catch:{ all -> 0x0061 }
        if (r3 != 0) goto L_0x001a;
    L_0x0017:
        r0 = r2 + 1;
        goto L_0x002f;
    L_0x001a:
        r3 = r3.intValue();	 Catch:{ all -> 0x0061 }
        if (r2 != 0) goto L_0x0024;
    L_0x0020:
        if (r3 == r4) goto L_0x002a;
    L_0x0022:
        r0 = 1;
        goto L_0x002e;
    L_0x0024:
        r2 = r2 + 1;
        if (r3 == r2) goto L_0x002a;
    L_0x0028:
        r0 = r2;
        goto L_0x002f;
    L_0x002a:
        r1 = r1 + 1;
        r2 = r3;
        goto L_0x0004;
    L_0x002e:
        r1 = 0;
    L_0x002f:
        if (r0 != 0) goto L_0x0055;
    L_0x0031:
        r0 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r0 = r0.isEmpty();	 Catch:{ all -> 0x0061 }
        if (r0 == 0) goto L_0x003a;
    L_0x0039:
        goto L_0x0056;
    L_0x003a:
        r0 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r1 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r1 = r1.size();	 Catch:{ all -> 0x0061 }
        r1 = r1 - r4;
        r0 = r0.get(r1);	 Catch:{ all -> 0x0061 }
        r0 = (java.lang.Integer) r0;	 Catch:{ all -> 0x0061 }
        r0 = r0.intValue();	 Catch:{ all -> 0x0061 }
        r4 = r4 + r0;
        r0 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r1 = r0.size();	 Catch:{ all -> 0x0061 }
        goto L_0x0056;
    L_0x0055:
        r4 = r0;
    L_0x0056:
        r0 = r5.sortedOccupiedIds;	 Catch:{ all -> 0x0061 }
        r2 = java.lang.Integer.valueOf(r4);	 Catch:{ all -> 0x0061 }
        r0.add(r1, r2);	 Catch:{ all -> 0x0061 }
        monitor-exit(r5);
        return r4;
    L_0x0061:
        r0 = move-exception;
        monitor-exit(r5);
        goto L_0x0065;
    L_0x0064:
        throw r0;
    L_0x0065:
        goto L_0x0064;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.breakpoint.BreakpointStoreOnCache.allocateId():int");
    }
}
