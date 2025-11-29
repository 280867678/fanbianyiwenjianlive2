package io.requery.android.database.sqlite;

import io.requery.android.database.sqlite.SQLiteDatabase.Function;
import io.requery.android.database.sqlite.SQLiteDatabase.Function.Args;
import io.requery.android.database.sqlite.SQLiteDatabase.Function.Result;

public class SQLiteFunction {
    private final MyArgs args;
    public final Function callback;
    final int flags;
    public final String name;
    public final int numArgs;
    private final MyResult result;

    private static class MyArgs implements Args {
        int argsCount;
        long argsPtr;

        private MyArgs() {
        }

        public byte[] getBlob(int i) {
            return SQLiteFunction.nativeGetArgBlob(this.argsPtr, checkArg(i));
        }

        public String getString(int i) {
            return SQLiteFunction.nativeGetArgString(this.argsPtr, checkArg(i));
        }

        public double getDouble(int i) {
            return SQLiteFunction.nativeGetArgDouble(this.argsPtr, checkArg(i));
        }

        public int getInt(int i) {
            return SQLiteFunction.nativeGetArgInt(this.argsPtr, checkArg(i));
        }

        public long getLong(int i) {
            return SQLiteFunction.nativeGetArgLong(this.argsPtr, checkArg(i));
        }

        private int checkArg(int i) {
            if (i >= 0 && i < this.argsCount) {
                return i;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requested arg ");
            stringBuilder.append(i);
            stringBuilder.append(" but had ");
            stringBuilder.append(this.argsCount);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private static class MyResult implements Result {
        long contextPtr;
        boolean isSet;

        private MyResult() {
        }

        public void set(byte[] bArr) {
            checkSet();
            SQLiteFunction.nativeSetResultBlob(this.contextPtr, bArr);
        }

        public void set(double d) {
            checkSet();
            SQLiteFunction.nativeSetResultDouble(this.contextPtr, d);
        }

        public void set(int i) {
            checkSet();
            SQLiteFunction.nativeSetResultInt(this.contextPtr, i);
        }

        public void set(long j) {
            checkSet();
            SQLiteFunction.nativeSetResultLong(this.contextPtr, j);
        }

        public void set(String str) {
            checkSet();
            SQLiteFunction.nativeSetResultString(this.contextPtr, str);
        }

        public void setError(String str) {
            checkSet();
            SQLiteFunction.nativeSetResultError(this.contextPtr, str);
        }

        public void setNull() {
            checkSet();
            SQLiteFunction.nativeSetResultNull(this.contextPtr);
        }

        private void checkSet() {
            if (this.isSet) {
                throw new IllegalStateException("Result is already set");
            }
            this.isSet = true;
        }
    }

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

    public SQLiteFunction(String str, int i, Function function) {
        this(str, i, function, 0);
    }

    public SQLiteFunction(String str, int i, Function function, int i2) {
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
        Result result = this.result;
        result.contextPtr = j;
        j = this.args;
        j.argsPtr = j2;
        j.argsCount = i;
        try {
            this.callback.callback(j, result);
            if (this.result.isSet == null) {
                this.result.setNull();
            }
            j = this.result;
            j.contextPtr = 0;
            j.isSet = false;
            j = this.args;
            j.argsPtr = 0;
            j.argsCount = 0;
        } catch (Throwable th) {
            i = this.result;
            i.contextPtr = 0;
            i.isSet = false;
            i = this.args;
            i.argsPtr = 0;
            i.argsCount = 0;
        }
    }
}
