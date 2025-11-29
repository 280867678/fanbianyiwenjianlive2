package io.requery.android.database.sqlite;

import io.requery.android.database.sqlite.SQLiteDatabase;

/* loaded from: classes11.dex */
public class SQLiteFunction {
    private final MyArgs args;
    public final SQLiteDatabase.Function callback;
    final int flags;
    public final String name;
    public final int numArgs;
    private final MyResult result;

    static native byte[] nativeGetArgBlob(long j, int i);

    static native double nativeGetArgDouble(long j, int i);

    static native int nativeGetArgInt(long j, int i);

    static native long nativeGetArgLong(long j, int i);

    static native String nativeGetArgString(long j, int i);

    static native void nativeSetResultBlob(long j, byte[] bArr);

    static native void nativeSetResultDouble(long j, double d);

    static native void nativeSetResultError(long j, String str);

    static native void nativeSetResultInt(long j, int i);

    static native void nativeSetResultLong(long j, long j2);

    static native void nativeSetResultNull(long j);

    static native void nativeSetResultString(long j, String str);

    public SQLiteFunction(String str, int i, SQLiteDatabase.Function function) {
        this(str, i, function, 0);
    }

    public SQLiteFunction(String str, int i, SQLiteDatabase.Function function, int i2) {
        this.args = new MyArgs();
        this.result = new MyResult();
        if (str != null) {
            this.name = str;
            this.numArgs = i;
            this.callback = function;
            this.flags = i2;
            return;
        }
        throw new IllegalArgumentException("name must not be null.");
    }

    private void dispatchCallback(long j, long j2, int i) {
        MyResult myResult = this.result;
        myResult.contextPtr = j;
        MyArgs myArgs = this.args;
        myArgs.argsPtr = j2;
        myArgs.argsCount = i;
        try {
            this.callback.callback(myArgs, myResult);
            if (!this.result.isSet) {
                this.result.setNull();
            }
        } finally {
            MyResult myResult2 = this.result;
            myResult2.contextPtr = 0L;
            myResult2.isSet = false;
            MyArgs myArgs2 = this.args;
            myArgs2.argsPtr = 0L;
            myArgs2.argsCount = 0;
        }
    }

    /* loaded from: classes11.dex */
    private static class MyArgs implements SQLiteDatabase.Function.Args {
        int argsCount;
        long argsPtr;

        private MyArgs() {
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Args
        public byte[] getBlob(int i) {
            return SQLiteFunction.nativeGetArgBlob(this.argsPtr, checkArg(i));
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Args
        public String getString(int i) {
            return SQLiteFunction.nativeGetArgString(this.argsPtr, checkArg(i));
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Args
        public double getDouble(int i) {
            return SQLiteFunction.nativeGetArgDouble(this.argsPtr, checkArg(i));
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Args
        public int getInt(int i) {
            return SQLiteFunction.nativeGetArgInt(this.argsPtr, checkArg(i));
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Args
        public long getLong(int i) {
            return SQLiteFunction.nativeGetArgLong(this.argsPtr, checkArg(i));
        }

        private int checkArg(int i) {
            if (i >= 0 && i < this.argsCount) {
                return i;
            }
            throw new IllegalArgumentException("Requested arg " + i + " but had " + this.argsCount);
        }
    }

    /* loaded from: classes11.dex */
    private static class MyResult implements SQLiteDatabase.Function.Result {
        long contextPtr;
        boolean isSet;

        private MyResult() {
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void set(byte[] bArr) {
            checkSet();
            SQLiteFunction.nativeSetResultBlob(this.contextPtr, bArr);
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void set(double d) {
            checkSet();
            SQLiteFunction.nativeSetResultDouble(this.contextPtr, d);
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void set(int i) {
            checkSet();
            SQLiteFunction.nativeSetResultInt(this.contextPtr, i);
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void set(long j) {
            checkSet();
            SQLiteFunction.nativeSetResultLong(this.contextPtr, j);
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void set(String str) {
            checkSet();
            SQLiteFunction.nativeSetResultString(this.contextPtr, str);
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void setError(String str) {
            checkSet();
            SQLiteFunction.nativeSetResultError(this.contextPtr, str);
        }

        @Override // io.requery.android.database.sqlite.SQLiteDatabase.Function.Result
        public void setNull() {
            checkSet();
            SQLiteFunction.nativeSetResultNull(this.contextPtr);
        }

        private void checkSet() {
            if (!this.isSet) {
                this.isSet = true;
                return;
            }
            throw new IllegalStateException("Result is already set");
        }
    }
}
