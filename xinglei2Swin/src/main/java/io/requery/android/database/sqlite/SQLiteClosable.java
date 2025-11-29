package io.requery.android.database.sqlite;

import java.io.Closeable;

public abstract class SQLiteClosable implements Closeable {
    private int mReferenceCount = 1;

    protected abstract void onAllReferencesReleased();

    public void acquireReference() {
        synchronized (this) {
            if (this.mReferenceCount > 0) {
                this.mReferenceCount++;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("attempt to re-open an already-closed object: ");
                stringBuilder.append(this);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
    }

    public void releaseReference() {
        synchronized (this) {
            int i = 1;
            int i2 = this.mReferenceCount - 1;
            this.mReferenceCount = i2;
            if (i2 != 0) {
                i = 0;
            }
        }
        if (i != 0) {
            onAllReferencesReleased();
        }
    }

    public void close() {
        releaseReference();
    }
}
