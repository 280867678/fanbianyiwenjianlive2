package com.facebook.datasource;

import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

class RetainingDataSourceSupplier$RetainingDataSource<T> extends AbstractDataSource<T> {
    @GuardedBy("RetainingDataSource.this")
    @Nullable
    private DataSource<T> mDataSource;

    private void onDataSourceFailed(DataSource<T> dataSource) {
    }

    public boolean hasMultipleResults() {
        return true;
    }

    private RetainingDataSourceSupplier$RetainingDataSource() {
        this.mDataSource = null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setSupplier(@javax.annotation.Nullable com.facebook.common.internal.Supplier<com.facebook.datasource.DataSource<T>> r4) {
        /*
        r3 = this;
        r0 = r3.isClosed();
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = 0;
        if (r4 == 0) goto L_0x0011;
    L_0x000a:
        r4 = r4.get();
        r4 = (com.facebook.datasource.DataSource) r4;
        goto L_0x0012;
    L_0x0011:
        r4 = r0;
    L_0x0012:
        monitor-enter(r3);
        r1 = r3.isClosed();	 Catch:{ all -> 0x0035 }
        if (r1 == 0) goto L_0x001e;
    L_0x0019:
        closeSafely(r4);	 Catch:{ all -> 0x0035 }
        monitor-exit(r3);	 Catch:{ all -> 0x0035 }
        return;
    L_0x001e:
        r1 = r3.mDataSource;	 Catch:{ all -> 0x0035 }
        r3.mDataSource = r4;	 Catch:{ all -> 0x0035 }
        monitor-exit(r3);	 Catch:{ all -> 0x0035 }
        if (r4 == 0) goto L_0x0031;
    L_0x0025:
        r2 = new com.facebook.datasource.RetainingDataSourceSupplier$RetainingDataSource$InternalDataSubscriber;
        r2.<init>(r3, r0);
        r0 = com.facebook.common.executors.CallerThreadExecutor.getInstance();
        r4.subscribe(r2, r0);
    L_0x0031:
        closeSafely(r1);
        return;
    L_0x0035:
        r4 = move-exception;
        monitor-exit(r3);	 Catch:{ all -> 0x0035 }
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.RetainingDataSourceSupplier$RetainingDataSource.setSupplier(com.facebook.common.internal.Supplier):void");
    }

    @Nullable
    public synchronized T getResult() {
        return this.mDataSource != null ? this.mDataSource.getResult() : null;
    }

    public synchronized boolean hasResult() {
        boolean z;
        z = this.mDataSource != null && this.mDataSource.hasResult();
        return z;
    }

    public boolean close() {
        synchronized (this) {
            if (super.close()) {
                DataSource dataSource = this.mDataSource;
                this.mDataSource = null;
                closeSafely(dataSource);
                return true;
            }
            return false;
        }
    }

    private void onDataSourceNewResult(DataSource<T> dataSource) {
        if (dataSource == this.mDataSource) {
            setResult(null, false);
        }
    }

    private void onDatasourceProgress(DataSource<T> dataSource) {
        if (dataSource == this.mDataSource) {
            setProgress(dataSource.getProgress());
        }
    }

    private static <T> void closeSafely(DataSource<T> dataSource) {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
