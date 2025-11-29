package net.sqlcipher;

import android.database.CharArrayBuffer;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class CursorWindow extends android.database.CursorWindow implements Parcelable {
    public static final Creator<CursorWindow> CREATOR = new Creator<CursorWindow>() {
        public CursorWindow createFromParcel(Parcel parcel) {
            return new CursorWindow(parcel, 0);
        }

        public CursorWindow[] newArray(int i) {
            return new CursorWindow[i];
        }
    };
    private static CursorWindowAllocation allocation = new DefaultCursorWindowAllocation();
    private int mRequiredPos;
    private int mStartPos;
    private long nWindow;

    private native boolean allocRow_native();

    private native void close_native();

    private native char[] copyStringToBuffer_native(int i, int i2, int i3, CharArrayBuffer charArrayBuffer);

    private native void freeLastRow_native();

    private native byte[] getBlob_native(int i, int i2);

    private native double getDouble_native(int i, int i2);

    private native long getLong_native(int i, int i2);

    private native int getNumRows_native();

    private native String getString_native(int i, int i2);

    private native int getType_native(int i, int i2);

    private native boolean isBlob_native(int i, int i2);

    private native boolean isFloat_native(int i, int i2);

    private native boolean isInteger_native(int i, int i2);

    private native boolean isNull_native(int i, int i2);

    private native boolean isString_native(int i, int i2);

    private native void native_clear();

    private native IBinder native_getBinder();

    private native void native_init(IBinder iBinder);

    private native void native_init(boolean z, long j, long j2, long j3);

    private native boolean putBlob_native(byte[] bArr, int i, int i2);

    private native boolean putDouble_native(double d, int i, int i2);

    private native boolean putLong_native(long j, int i, int i2);

    private native boolean putNull_native(int i, int i2);

    private native boolean putString_native(String str, int i, int i2);

    private native boolean setNumColumns_native(int i);

    public int describeContents() {
        return 0;
    }

    public static void setCursorWindowAllocation(CursorWindowAllocation cursorWindowAllocation) {
        allocation = cursorWindowAllocation;
    }

    public static CursorWindowAllocation getCursorWindowAllocation() {
        return allocation;
    }

    public CursorWindow(boolean z) {
        super(z);
        this.mStartPos = 0;
        if (allocation == null) {
            allocation = new DefaultCursorWindowAllocation();
        }
        native_init(z, allocation.getInitialAllocationSize(), allocation.getGrowthPaddingSize(), allocation.getMaxAllocationSize());
    }

    public int getStartPosition() {
        return this.mStartPos;
    }

    public void setStartPosition(int i) {
        this.mStartPos = i;
    }

    public int getRequiredPosition() {
        return this.mRequiredPos;
    }

    public void setRequiredPosition(int i) {
        this.mRequiredPos = i;
    }

    public int getNumRows() {
        acquireReference();
        try {
            int numRows_native = getNumRows_native();
            return numRows_native;
        } finally {
            releaseReference();
        }
    }

    public boolean setNumColumns(int i) {
        acquireReference();
        try {
            i = setNumColumns_native(i);
            return i;
        } finally {
            releaseReference();
        }
    }

    public boolean allocRow() {
        acquireReference();
        try {
            boolean allocRow_native = allocRow_native();
            return allocRow_native;
        } finally {
            releaseReference();
        }
    }

    public void freeLastRow() {
        acquireReference();
        try {
            freeLastRow_native();
        } finally {
            releaseReference();
        }
    }

    public boolean putBlob(byte[] bArr, int i, int i2) {
        acquireReference();
        try {
            bArr = putBlob_native(bArr, i - this.mStartPos, i2);
            return bArr;
        } finally {
            releaseReference();
        }
    }

    public boolean putString(String str, int i, int i2) {
        acquireReference();
        try {
            str = putString_native(str, i - this.mStartPos, i2);
            return str;
        } finally {
            releaseReference();
        }
    }

    public boolean putLong(long j, int i, int i2) {
        acquireReference();
        try {
            j = putLong_native(j, i - this.mStartPos, i2);
            return j;
        } finally {
            releaseReference();
        }
    }

    public boolean putDouble(double d, int i, int i2) {
        acquireReference();
        try {
            d = putDouble_native(d, i - this.mStartPos, i2);
            return d;
        } finally {
            releaseReference();
        }
    }

    public boolean putNull(int i, int i2) {
        acquireReference();
        try {
            i = putNull_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public boolean isNull(int i, int i2) {
        acquireReference();
        try {
            i = isNull_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public byte[] getBlob(int i, int i2) {
        acquireReference();
        try {
            i = getBlob_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public int getType(int i, int i2) {
        acquireReference();
        try {
            i = getType_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public boolean isBlob(int i, int i2) {
        acquireReference();
        try {
            i = isBlob_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public boolean isLong(int i, int i2) {
        acquireReference();
        try {
            i = isInteger_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public boolean isFloat(int i, int i2) {
        acquireReference();
        try {
            i = isFloat_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public boolean isString(int i, int i2) {
        acquireReference();
        try {
            i = isString_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public String getString(int i, int i2) {
        acquireReference();
        try {
            i = getString_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public void copyStringToBuffer(int i, int i2, CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer != null) {
            if (charArrayBuffer.data == null) {
                charArrayBuffer.data = new char[64];
            }
            acquireReference();
            try {
                i = copyStringToBuffer_native(i - this.mStartPos, i2, charArrayBuffer.data.length, charArrayBuffer);
                if (i != 0) {
                    charArrayBuffer.data = i;
                }
                releaseReference();
            } catch (Throwable th) {
                releaseReference();
            }
        } else {
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
    }

    public long getLong(int i, int i2) {
        acquireReference();
        try {
            i = getLong_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public double getDouble(int i, int i2) {
        acquireReference();
        try {
            i = getDouble_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public short getShort(int i, int i2) {
        acquireReference();
        try {
            i = (short) ((int) getLong_native(i - this.mStartPos, i2));
            return i;
        } finally {
            releaseReference();
        }
    }

    public int getInt(int i, int i2) {
        acquireReference();
        try {
            i2 = (int) getLong_native(i - this.mStartPos, i2);
            return i2;
        } finally {
            releaseReference();
        }
    }

    public float getFloat(int i, int i2) {
        acquireReference();
        try {
            i = (float) getDouble_native(i - this.mStartPos, i2);
            return i;
        } finally {
            releaseReference();
        }
    }

    public void clear() {
        acquireReference();
        try {
            this.mStartPos = 0;
            native_clear();
        } finally {
            releaseReference();
        }
    }

    public void close() {
        releaseReference();
    }

    protected void finalize() {
        if (this.nWindow != 0) {
            close_native();
        }
    }

    public static CursorWindow newFromParcel(Parcel parcel) {
        return (CursorWindow) CREATOR.createFromParcel(parcel);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(native_getBinder());
        parcel.writeInt(this.mStartPos);
    }

    public CursorWindow(Parcel parcel, int i) {
        super(1);
        i = parcel.readStrongBinder();
        this.mStartPos = parcel.readInt();
        native_init(i);
    }

    protected void onAllReferencesReleased() {
        close_native();
        super.onAllReferencesReleased();
    }
}
