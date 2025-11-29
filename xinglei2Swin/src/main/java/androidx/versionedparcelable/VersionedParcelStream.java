package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.collection.ArrayMap;
import androidx.versionedparcelable.VersionedParcel.ParcelException;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Set;

@RestrictTo({Scope.LIBRARY})
class VersionedParcelStream extends VersionedParcel {
    private static final int TYPE_BOOLEAN = 5;
    private static final int TYPE_BOOLEAN_ARRAY = 6;
    private static final int TYPE_DOUBLE = 7;
    private static final int TYPE_DOUBLE_ARRAY = 8;
    private static final int TYPE_FLOAT = 13;
    private static final int TYPE_FLOAT_ARRAY = 14;
    private static final int TYPE_INT = 9;
    private static final int TYPE_INT_ARRAY = 10;
    private static final int TYPE_LONG = 11;
    private static final int TYPE_LONG_ARRAY = 12;
    private static final int TYPE_NULL = 0;
    private static final int TYPE_STRING = 3;
    private static final int TYPE_STRING_ARRAY = 4;
    private static final int TYPE_SUB_BUNDLE = 1;
    private static final int TYPE_SUB_PERSISTABLE_BUNDLE = 2;
    private static final Charset UTF_16 = Charset.forName("UTF-16");
    int mCount;
    private DataInputStream mCurrentInput;
    private DataOutputStream mCurrentOutput;
    private FieldBuffer mFieldBuffer;
    private int mFieldId;
    int mFieldSize;
    private boolean mIgnoreParcelables;
    private final DataInputStream mMasterInput;
    private final DataOutputStream mMasterOutput;

    private static class FieldBuffer {
        final DataOutputStream mDataStream = new DataOutputStream(this.mOutput);
        private final int mFieldId;
        final ByteArrayOutputStream mOutput = new ByteArrayOutputStream();
        private final DataOutputStream mTarget;

        FieldBuffer(int i, DataOutputStream dataOutputStream) {
            this.mFieldId = i;
            this.mTarget = dataOutputStream;
        }

        void flushField() throws IOException {
            this.mDataStream.flush();
            int size = this.mOutput.size();
            this.mTarget.writeInt((this.mFieldId << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.mTarget.writeInt(size);
            }
            this.mOutput.writeTo(this.mTarget);
        }
    }

    public boolean isStream() {
        return true;
    }

    protected CharSequence readCharSequence() {
        return null;
    }

    public <T extends Parcelable> T readParcelable() {
        return null;
    }

    public IBinder readStrongBinder() {
        return null;
    }

    public VersionedParcelStream(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelStream(InputStream inputStream, OutputStream outputStream, ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.mCount = null;
        this.mFieldId = -1;
        this.mFieldSize = -1;
        arrayMap = null;
        this.mMasterInput = inputStream != null ? new DataInputStream(new FilterInputStream(inputStream) {
            public int read() throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i = versionedParcelStream.mFieldSize;
                if (i != -1) {
                    if (versionedParcelStream.mCount >= i) {
                        throw new IOException();
                    }
                }
                int read = super.read();
                VersionedParcelStream versionedParcelStream2 = VersionedParcelStream.this;
                versionedParcelStream2.mCount++;
                return read;
            }

            public int read(byte[] bArr, int i, int i2) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i3 = versionedParcelStream.mFieldSize;
                if (i3 != -1) {
                    if (versionedParcelStream.mCount >= i3) {
                        throw new IOException();
                    }
                }
                bArr = super.read(bArr, i, i2);
                if (bArr > null) {
                    i = VersionedParcelStream.this;
                    i.mCount += bArr;
                }
                return bArr;
            }

            public long skip(long j) throws IOException {
                VersionedParcelStream versionedParcelStream = VersionedParcelStream.this;
                int i = versionedParcelStream.mFieldSize;
                if (i != -1) {
                    if (versionedParcelStream.mCount >= i) {
                        throw new IOException();
                    }
                }
                j = super.skip(j);
                if (j > 0) {
                    versionedParcelStream = VersionedParcelStream.this;
                    versionedParcelStream.mCount += (int) j;
                }
                return j;
            }
        }) : null;
        if (outputStream != null) {
            arrayMap = new DataOutputStream(outputStream);
        }
        this.mMasterOutput = arrayMap;
        this.mCurrentInput = this.mMasterInput;
        this.mCurrentOutput = this.mMasterOutput;
    }

    public void setSerializationFlags(boolean z, boolean z2) {
        if (z) {
            this.mIgnoreParcelables = z2;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    public void closeField() {
        FieldBuffer fieldBuffer = this.mFieldBuffer;
        if (fieldBuffer != null) {
            try {
                if (fieldBuffer.mOutput.size() != 0) {
                    this.mFieldBuffer.flushField();
                }
                this.mFieldBuffer = null;
            } catch (Throwable e) {
                throw new ParcelException(e);
            }
        }
    }

    protected VersionedParcel createSubParcel() {
        return new VersionedParcelStream(this.mCurrentInput, this.mCurrentOutput, this.mReadCache, this.mWriteCache, this.mParcelizerCache);
    }

    public boolean readField(int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
    L_0x0000:
        r0 = 0;
        r1 = r4.mFieldId;	 Catch:{ IOException -> 0x0049 }
        if (r1 != r5) goto L_0x0007;	 Catch:{ IOException -> 0x0049 }
    L_0x0005:
        r5 = 1;	 Catch:{ IOException -> 0x0049 }
        return r5;	 Catch:{ IOException -> 0x0049 }
    L_0x0007:
        r1 = r4.mFieldId;	 Catch:{ IOException -> 0x0049 }
        r1 = java.lang.String.valueOf(r1);	 Catch:{ IOException -> 0x0049 }
        r2 = java.lang.String.valueOf(r5);	 Catch:{ IOException -> 0x0049 }
        r1 = r1.compareTo(r2);	 Catch:{ IOException -> 0x0049 }
        if (r1 <= 0) goto L_0x0018;	 Catch:{ IOException -> 0x0049 }
    L_0x0017:
        return r0;	 Catch:{ IOException -> 0x0049 }
    L_0x0018:
        r1 = r4.mCount;	 Catch:{ IOException -> 0x0049 }
        r2 = r4.mFieldSize;	 Catch:{ IOException -> 0x0049 }
        if (r1 >= r2) goto L_0x0029;	 Catch:{ IOException -> 0x0049 }
    L_0x001e:
        r1 = r4.mMasterInput;	 Catch:{ IOException -> 0x0049 }
        r2 = r4.mFieldSize;	 Catch:{ IOException -> 0x0049 }
        r3 = r4.mCount;	 Catch:{ IOException -> 0x0049 }
        r2 = r2 - r3;	 Catch:{ IOException -> 0x0049 }
        r2 = (long) r2;	 Catch:{ IOException -> 0x0049 }
        r1.skip(r2);	 Catch:{ IOException -> 0x0049 }
    L_0x0029:
        r1 = -1;	 Catch:{ IOException -> 0x0049 }
        r4.mFieldSize = r1;	 Catch:{ IOException -> 0x0049 }
        r1 = r4.mMasterInput;	 Catch:{ IOException -> 0x0049 }
        r1 = r1.readInt();	 Catch:{ IOException -> 0x0049 }
        r4.mCount = r0;	 Catch:{ IOException -> 0x0049 }
        r2 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;	 Catch:{ IOException -> 0x0049 }
        r3 = r1 & r2;	 Catch:{ IOException -> 0x0049 }
        if (r3 != r2) goto L_0x0041;	 Catch:{ IOException -> 0x0049 }
    L_0x003b:
        r3 = r4.mMasterInput;	 Catch:{ IOException -> 0x0049 }
        r3 = r3.readInt();	 Catch:{ IOException -> 0x0049 }
    L_0x0041:
        r1 = r1 >> 16;	 Catch:{ IOException -> 0x0049 }
        r1 = r1 & r2;	 Catch:{ IOException -> 0x0049 }
        r4.mFieldId = r1;	 Catch:{ IOException -> 0x0049 }
        r4.mFieldSize = r3;	 Catch:{ IOException -> 0x0049 }
        goto L_0x0000;
    L_0x0049:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.versionedparcelable.VersionedParcelStream.readField(int):boolean");
    }

    public void setOutputField(int i) {
        closeField();
        this.mFieldBuffer = new FieldBuffer(i, this.mMasterOutput);
        this.mCurrentOutput = this.mFieldBuffer.mDataStream;
    }

    public void writeByteArray(byte[] bArr) {
        if (bArr != null) {
            try {
                this.mCurrentOutput.writeInt(bArr.length);
                this.mCurrentOutput.write(bArr);
                return;
            } catch (byte[] bArr2) {
                throw new ParcelException(bArr2);
            }
        }
        this.mCurrentOutput.writeInt(-1);
    }

    public void writeByteArray(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            try {
                this.mCurrentOutput.writeInt(i2);
                this.mCurrentOutput.write(bArr, i, i2);
                return;
            } catch (byte[] bArr2) {
                throw new ParcelException(bArr2);
            }
        }
        this.mCurrentOutput.writeInt(-1);
    }

    protected void writeCharSequence(CharSequence charSequence) {
        if (this.mIgnoreParcelables == null) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    public void writeInt(int i) {
        try {
            this.mCurrentOutput.writeInt(i);
        } catch (int i2) {
            throw new ParcelException(i2);
        }
    }

    public void writeLong(long j) {
        try {
            this.mCurrentOutput.writeLong(j);
        } catch (long j2) {
            throw new ParcelException(j2);
        }
    }

    public void writeFloat(float f) {
        try {
            this.mCurrentOutput.writeFloat(f);
        } catch (float f2) {
            throw new ParcelException(f2);
        }
    }

    public void writeDouble(double d) {
        try {
            this.mCurrentOutput.writeDouble(d);
        } catch (double d2) {
            throw new ParcelException(d2);
        }
    }

    public void writeString(String str) {
        if (str != null) {
            try {
                str = str.getBytes(UTF_16);
                this.mCurrentOutput.writeInt(str.length);
                this.mCurrentOutput.write(str);
                return;
            } catch (String str2) {
                throw new ParcelException(str2);
            }
        }
        this.mCurrentOutput.writeInt(-1);
    }

    public void writeBoolean(boolean z) {
        try {
            this.mCurrentOutput.writeBoolean(z);
        } catch (boolean z2) {
            throw new ParcelException(z2);
        }
    }

    public void writeStrongBinder(IBinder iBinder) {
        if (this.mIgnoreParcelables == null) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    public void writeParcelable(Parcelable parcelable) {
        if (this.mIgnoreParcelables == null) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    public void writeStrongInterface(IInterface iInterface) {
        if (this.mIgnoreParcelables == null) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    public int readInt() {
        try {
            return this.mCurrentInput.readInt();
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public long readLong() {
        try {
            return this.mCurrentInput.readLong();
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public float readFloat() {
        try {
            return this.mCurrentInput.readFloat();
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public double readDouble() {
        try {
            return this.mCurrentInput.readDouble();
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public String readString() {
        try {
            int readInt = this.mCurrentInput.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.mCurrentInput.readFully(bArr);
            return new String(bArr, UTF_16);
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public byte[] readByteArray() {
        try {
            int readInt = this.mCurrentInput.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.mCurrentInput.readFully(bArr);
            return bArr;
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public boolean readBoolean() {
        try {
            return this.mCurrentInput.readBoolean();
        } catch (Throwable e) {
            throw new ParcelException(e);
        }
    }

    public void writeBundle(Bundle bundle) {
        if (bundle != null) {
            try {
                Set<String> keySet = bundle.keySet();
                this.mCurrentOutput.writeInt(keySet.size());
                for (String str : keySet) {
                    writeString(str);
                    writeObject(bundle.get(str));
                }
                return;
            } catch (Bundle bundle2) {
                throw new ParcelException(bundle2);
            }
        }
        this.mCurrentOutput.writeInt(-1);
    }

    public Bundle readBundle() {
        int readInt = readInt();
        if (readInt < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < readInt; i++) {
            readObject(readInt(), readString(), bundle);
        }
        return bundle;
    }

    private void writeObject(Object obj) {
        if (obj == null) {
            writeInt(null);
        } else if (obj instanceof Bundle) {
            writeInt(1);
            writeBundle((Bundle) obj);
        } else if (obj instanceof String) {
            writeInt(3);
            writeString((String) obj);
        } else if (obj instanceof String[]) {
            writeInt(4);
            writeArray((String[]) obj);
        } else if (obj instanceof Boolean) {
            writeInt(5);
            writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof boolean[]) {
            writeInt(6);
            writeBooleanArray((boolean[]) obj);
        } else if (obj instanceof Double) {
            writeInt(7);
            writeDouble(((Double) obj).doubleValue());
        } else if (obj instanceof double[]) {
            writeInt(8);
            writeDoubleArray((double[]) obj);
        } else if (obj instanceof Integer) {
            writeInt(9);
            writeInt(((Integer) obj).intValue());
        } else if (obj instanceof int[]) {
            writeInt(10);
            writeIntArray((int[]) obj);
        } else if (obj instanceof Long) {
            writeInt(11);
            writeLong(((Long) obj).longValue());
        } else if (obj instanceof long[]) {
            writeInt(12);
            writeLongArray((long[]) obj);
        } else if (obj instanceof Float) {
            writeInt(13);
            writeFloat(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            writeInt(14);
            writeFloatArray((float[]) obj);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported type ");
            stringBuilder.append(obj.getClass());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    private void readObject(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, 0);
                return;
            case 1:
                bundle.putBundle(str, readBundle());
                return;
            case 2:
                bundle.putBundle(str, readBundle());
                return;
            case 3:
                bundle.putString(str, readString());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) readArray(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, readBoolean());
                return;
            case 6:
                bundle.putBooleanArray(str, readBooleanArray());
                return;
            case 7:
                bundle.putDouble(str, readDouble());
                return;
            case 8:
                bundle.putDoubleArray(str, readDoubleArray());
                return;
            case 9:
                bundle.putInt(str, readInt());
                return;
            case 10:
                bundle.putIntArray(str, readIntArray());
                return;
            case 11:
                bundle.putLong(str, readLong());
                return;
            case 12:
                bundle.putLongArray(str, readLongArray());
                return;
            case 13:
                bundle.putFloat(str, readFloat());
                return;
            case 14:
                bundle.putFloatArray(str, readFloatArray());
                return;
            default:
                bundle = new StringBuilder();
                bundle.append("Unknown type ");
                bundle.append(i);
                throw new RuntimeException(bundle.toString());
        }
    }
}
