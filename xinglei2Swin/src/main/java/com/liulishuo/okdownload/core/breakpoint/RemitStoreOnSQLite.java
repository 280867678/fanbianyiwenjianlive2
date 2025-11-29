package com.liulishuo.okdownload.core.breakpoint;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.breakpoint.RemitSyncExecutor.RemitAgent;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import java.util.List;

public class RemitStoreOnSQLite implements RemitAgent, DownloadStore {
    private static final String TAG = "RemitStoreOnSQLite";
    @NonNull
    private final BreakpointStoreOnSQLite onSQLiteWrapper;
    @NonNull
    private final RemitSyncToDBHelper remitHelper;
    @NonNull
    private final BreakpointSQLiteHelper sqLiteHelper;
    @NonNull
    private final DownloadStore sqliteCache;

    @Nullable
    public BreakpointInfo getAfterCompleted(int i) {
        return null;
    }

    public boolean isOnlyMemoryCache() {
        return false;
    }

    RemitStoreOnSQLite(@NonNull BreakpointStoreOnSQLite breakpointStoreOnSQLite) {
        this.remitHelper = new RemitSyncToDBHelper(this);
        this.onSQLiteWrapper = breakpointStoreOnSQLite;
        breakpointStoreOnSQLite = this.onSQLiteWrapper;
        this.sqliteCache = breakpointStoreOnSQLite.onCache;
        this.sqLiteHelper = breakpointStoreOnSQLite.helper;
    }

    RemitStoreOnSQLite(@NonNull RemitSyncToDBHelper remitSyncToDBHelper, @NonNull BreakpointStoreOnSQLite breakpointStoreOnSQLite, @NonNull DownloadStore downloadStore, @NonNull BreakpointSQLiteHelper breakpointSQLiteHelper) {
        this.remitHelper = remitSyncToDBHelper;
        this.onSQLiteWrapper = breakpointStoreOnSQLite;
        this.sqliteCache = downloadStore;
        this.sqLiteHelper = breakpointSQLiteHelper;
    }

    @Nullable
    public BreakpointInfo get(int i) {
        return this.onSQLiteWrapper.get(i);
    }

    @NonNull
    public BreakpointInfo createAndInsert(@NonNull DownloadTask downloadTask) throws IOException {
        if (this.remitHelper.isNotFreeToDatabase(downloadTask.getId())) {
            return this.sqliteCache.createAndInsert(downloadTask);
        }
        return this.onSQLiteWrapper.createAndInsert(downloadTask);
    }

    public void onTaskStart(int i) {
        this.onSQLiteWrapper.onTaskStart(i);
        this.remitHelper.onTaskStart(i);
    }

    public void onSyncToFilesystemSuccess(@NonNull BreakpointInfo breakpointInfo, int i, long j) throws IOException {
        if (this.remitHelper.isNotFreeToDatabase(breakpointInfo.getId())) {
            this.sqliteCache.onSyncToFilesystemSuccess(breakpointInfo, i, j);
        } else {
            this.onSQLiteWrapper.onSyncToFilesystemSuccess(breakpointInfo, i, j);
        }
    }

    public boolean update(@NonNull BreakpointInfo breakpointInfo) throws IOException {
        if (this.remitHelper.isNotFreeToDatabase(breakpointInfo.getId())) {
            return this.sqliteCache.update(breakpointInfo);
        }
        return this.onSQLiteWrapper.update(breakpointInfo);
    }

    public void onTaskEnd(int i, @NonNull EndCause endCause, @Nullable Exception exception) {
        this.sqliteCache.onTaskEnd(i, endCause, exception);
        if (endCause == EndCause.COMPLETED) {
            this.remitHelper.discard(i);
        } else {
            this.remitHelper.endAndEnsureToDB(i);
        }
    }

    public boolean markFileDirty(int i) {
        return this.onSQLiteWrapper.markFileDirty(i);
    }

    public boolean markFileClear(int i) {
        return this.onSQLiteWrapper.markFileClear(i);
    }

    public void remove(int i) {
        this.sqliteCache.remove(i);
        this.remitHelper.discard(i);
    }

    public int findOrCreateId(@NonNull DownloadTask downloadTask) {
        return this.onSQLiteWrapper.findOrCreateId(downloadTask);
    }

    @Nullable
    public BreakpointInfo findAnotherInfoFromCompare(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        return this.onSQLiteWrapper.findAnotherInfoFromCompare(downloadTask, breakpointInfo);
    }

    public boolean isFileDirty(int i) {
        return this.onSQLiteWrapper.isFileDirty(i);
    }

    @Nullable
    public String getResponseFilename(String str) {
        return this.onSQLiteWrapper.getResponseFilename(str);
    }

    public void syncCacheToDB(List<Integer> list) throws IOException {
        SQLiteDatabase writableDatabase = this.sqLiteHelper.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            for (Integer intValue : list) {
                syncCacheToDB(intValue.intValue());
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    public void syncCacheToDB(int i) throws IOException {
        this.sqLiteHelper.removeInfo(i);
        i = this.sqliteCache.get(i);
        if (i != 0 && i.getFilename() != null) {
            if (i.getTotalOffset() > 0) {
                this.sqLiteHelper.insert(i);
            }
        }
    }

    public void removeInfo(int i) {
        this.sqLiteHelper.removeInfo(i);
    }

    public static void setRemitToDBDelayMillis(int i) {
        BreakpointStore breakpointStore = OkDownload.with().breakpointStore();
        if (breakpointStore instanceof RemitStoreOnSQLite) {
            ((RemitStoreOnSQLite) breakpointStore).remitHelper.delayMillis = (long) Math.max(0, i);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The current store is ");
        stringBuilder.append(breakpointStore);
        stringBuilder.append(" not RemitStoreOnSQLite!");
        throw new IllegalStateException(stringBuilder.toString());
    }
}
