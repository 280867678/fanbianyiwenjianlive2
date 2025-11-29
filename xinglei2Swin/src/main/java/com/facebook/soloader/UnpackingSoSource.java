package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode.ThreadPolicy;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

public abstract class UnpackingSoSource extends DirectorySoSource {
    private static final String DEPS_FILE_NAME = "dso_deps";
    private static final String LOCK_FILE_NAME = "dso_lock";
    private static final String MANIFEST_FILE_NAME = "dso_manifest";
    private static final byte MANIFEST_VERSION = (byte) 1;
    private static final byte STATE_CLEAN = (byte) 1;
    private static final byte STATE_DIRTY = (byte) 0;
    private static final String STATE_FILE_NAME = "dso_state";
    private static final String TAG = "fb-UnpackingSoSource";
    @Nullable
    private String[] mAbis;
    protected final Context mContext;
    @Nullable
    protected String mCorruptedLib;
    private final Map<String, Object> mLibsBeingLoaded = new HashMap();

    protected abstract UnpackingSoSource$Unpacker makeUnpacker() throws IOException;

    protected UnpackingSoSource(Context context, String str) {
        super(getSoStorePath(context, str), 1);
        this.mContext = context;
    }

    protected UnpackingSoSource(Context context, File file) {
        super(file, 1);
        this.mContext = context;
    }

    public static File getSoStorePath(Context context, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getApplicationInfo().dataDir);
        stringBuilder.append("/");
        stringBuilder.append(str);
        return new File(stringBuilder.toString());
    }

    public String[] getSoSourceAbis() {
        String[] strArr = this.mAbis;
        return strArr == null ? super.getSoSourceAbis() : strArr;
    }

    public void setSoSourceAbis(String[] strArr) {
        this.mAbis = strArr;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void writeState(java.io.File r3, byte r4) throws java.io.IOException {
        /*
        r0 = new java.io.RandomAccessFile;
        r1 = "rw";
        r0.<init>(r3, r1);
        r1 = 0;
        r0.seek(r1);	 Catch:{ all -> 0x0021 }
        r0.write(r4);	 Catch:{ all -> 0x0021 }
        r3 = r0.getFilePointer();	 Catch:{ all -> 0x0021 }
        r0.setLength(r3);	 Catch:{ all -> 0x0021 }
        r3 = r0.getFD();	 Catch:{ all -> 0x0021 }
        r3.sync();	 Catch:{ all -> 0x0021 }
        r0.close();
        return;
    L_0x0021:
        r3 = move-exception;
        throw r3;	 Catch:{ all -> 0x0023 }
    L_0x0023:
        r4 = move-exception;
        r0.close();	 Catch:{ all -> 0x0028 }
        goto L_0x002c;
    L_0x0028:
        r0 = move-exception;
        r3.addSuppressed(r0);
    L_0x002c:
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.writeState(java.io.File, byte):void");
    }

    private void deleteUnmentionedFiles(UnpackingSoSource$Dso[] unpackingSoSource$DsoArr) throws IOException {
        String[] list = this.soDirectory.list();
        if (list != null) {
            for (String str : list) {
                if (!(str.equals(STATE_FILE_NAME) || str.equals(LOCK_FILE_NAME) || str.equals(DEPS_FILE_NAME))) {
                    if (!str.equals(MANIFEST_FILE_NAME)) {
                        Object obj = null;
                        int i = 0;
                        while (obj == null && i < unpackingSoSource$DsoArr.length) {
                            if (unpackingSoSource$DsoArr[i].name.equals(str)) {
                                obj = 1;
                            }
                            i++;
                        }
                        if (obj == null) {
                            File file = new File(this.soDirectory, str);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("deleting unaccounted-for file ");
                            stringBuilder.append(file);
                            Log.v(TAG, stringBuilder.toString());
                            SysUtil.dumbDeleteRecursive(file);
                        }
                    }
                }
            }
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("unable to list directory ");
        stringBuilder2.append(this.soDirectory);
        throw new IOException(stringBuilder2.toString());
    }

    private void extractDso(UnpackingSoSource$InputDso unpackingSoSource$InputDso, byte[] bArr) throws IOException {
        String str = "rw";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("extracting DSO ");
        stringBuilder.append(unpackingSoSource$InputDso.dso.name);
        String stringBuilder2 = stringBuilder.toString();
        String str2 = TAG;
        Log.i(str2, stringBuilder2);
        if (this.soDirectory.setWritable(true, true)) {
            RandomAccessFile randomAccessFile;
            File file = new File(this.soDirectory, unpackingSoSource$InputDso.dso.name);
            try {
                randomAccessFile = new RandomAccessFile(file, str);
            } catch (Throwable e) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("error overwriting ");
                stringBuilder3.append(file);
                stringBuilder3.append(" trying to delete and start over");
                Log.w(str2, stringBuilder3.toString(), e);
                SysUtil.dumbDeleteRecursive(file);
                randomAccessFile = new RandomAccessFile(file, str);
            }
            try {
                int available = unpackingSoSource$InputDso.content.available();
                if (available > 1) {
                    SysUtil.fallocateIfSupported(randomAccessFile.getFD(), (long) available);
                }
                SysUtil.copyBytes(randomAccessFile, unpackingSoSource$InputDso.content, Integer.MAX_VALUE, bArr);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (file.setExecutable(true, null) != null) {
                    randomAccessFile.close();
                    return;
                }
                bArr = new StringBuilder();
                bArr.append("cannot make file executable: ");
                bArr.append(file);
                throw new IOException(bArr.toString());
            } catch (UnpackingSoSource$InputDso unpackingSoSource$InputDso2) {
                SysUtil.dumbDeleteRecursive(file);
                throw unpackingSoSource$InputDso2;
            } catch (Throwable th) {
                randomAccessFile.close();
            }
        } else {
            bArr = new StringBuilder();
            bArr.append("cannot make directory writable for us: ");
            bArr.append(this.soDirectory);
            throw new IOException(bArr.toString());
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void regenerate(byte r10, com.facebook.soloader.UnpackingSoSource$DsoManifest r11, com.facebook.soloader.UnpackingSoSource$InputDsoIterator r12) throws java.io.IOException {
        /*
        r9 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "regenerating DSO store ";
        r0.append(r1);
        r1 = r9.getClass();
        r1 = r1.getName();
        r0.append(r1);
        r0 = r0.toString();
        r1 = "fb-UnpackingSoSource";
        android.util.Log.v(r1, r0);
        r0 = new java.io.File;
        r2 = r9.soDirectory;
        r3 = "dso_manifest";
        r0.<init>(r2, r3);
        r2 = new java.io.RandomAccessFile;
        r3 = "rw";
        r2.<init>(r0, r3);
        r0 = 0;
        r3 = 1;
        if (r10 != r3) goto L_0x0040;
    L_0x0032:
        r0 = com.facebook.soloader.UnpackingSoSource$DsoManifest.read(r2);	 Catch:{ Exception -> 0x003a }
        goto L_0x0040;
    L_0x0037:
        r10 = move-exception;
        goto L_0x00c6;
    L_0x003a:
        r10 = move-exception;
        r4 = "error reading existing DSO manifest";
        android.util.Log.i(r1, r4, r10);	 Catch:{ all -> 0x0037 }
    L_0x0040:
        r10 = 0;
        if (r0 != 0) goto L_0x004a;
    L_0x0043:
        r0 = new com.facebook.soloader.UnpackingSoSource$DsoManifest;	 Catch:{ all -> 0x0037 }
        r4 = new com.facebook.soloader.UnpackingSoSource$Dso[r10];	 Catch:{ all -> 0x0037 }
        r0.<init>(r4);	 Catch:{ all -> 0x0037 }
    L_0x004a:
        r11 = r11.dsos;	 Catch:{ all -> 0x0037 }
        r9.deleteUnmentionedFiles(r11);	 Catch:{ all -> 0x0037 }
        r11 = 32768; // 0x8000 float:4.5918E-41 double:1.61895E-319;
        r11 = new byte[r11];	 Catch:{ all -> 0x0037 }
    L_0x0054:
        r4 = r12.hasNext();	 Catch:{ all -> 0x0037 }
        if (r4 == 0) goto L_0x00a6;
    L_0x005a:
        r4 = r12.next();	 Catch:{ all -> 0x0037 }
        r5 = 1;
        r6 = 0;
    L_0x0060:
        if (r5 == 0) goto L_0x008d;
    L_0x0062:
        r7 = r0.dsos;	 Catch:{ all -> 0x008b }
        r7 = r7.length;	 Catch:{ all -> 0x008b }
        if (r6 >= r7) goto L_0x008d;
    L_0x0067:
        r7 = r0.dsos;	 Catch:{ all -> 0x008b }
        r7 = r7[r6];	 Catch:{ all -> 0x008b }
        r7 = r7.name;	 Catch:{ all -> 0x008b }
        r8 = r4.dso;	 Catch:{ all -> 0x008b }
        r8 = r8.name;	 Catch:{ all -> 0x008b }
        r7 = r7.equals(r8);	 Catch:{ all -> 0x008b }
        if (r7 == 0) goto L_0x0088;
    L_0x0077:
        r7 = r0.dsos;	 Catch:{ all -> 0x008b }
        r7 = r7[r6];	 Catch:{ all -> 0x008b }
        r7 = r7.hash;	 Catch:{ all -> 0x008b }
        r8 = r4.dso;	 Catch:{ all -> 0x008b }
        r8 = r8.hash;	 Catch:{ all -> 0x008b }
        r7 = r7.equals(r8);	 Catch:{ all -> 0x008b }
        if (r7 == 0) goto L_0x0088;
    L_0x0087:
        r5 = 0;
    L_0x0088:
        r6 = r6 + 1;
        goto L_0x0060;
    L_0x008b:
        r10 = move-exception;
        goto L_0x0093;
    L_0x008d:
        if (r5 == 0) goto L_0x00a0;
    L_0x008f:
        r9.extractDso(r4, r11);	 Catch:{ all -> 0x008b }
        goto L_0x00a0;
    L_0x0093:
        throw r10;	 Catch:{ all -> 0x0094 }
    L_0x0094:
        r11 = move-exception;
        if (r4 == 0) goto L_0x009f;
    L_0x0097:
        r4.close();	 Catch:{ all -> 0x009b }
        goto L_0x009f;
    L_0x009b:
        r12 = move-exception;
        r10.addSuppressed(r12);	 Catch:{ all -> 0x0037 }
    L_0x009f:
        throw r11;	 Catch:{ all -> 0x0037 }
    L_0x00a0:
        if (r4 == 0) goto L_0x0054;
    L_0x00a2:
        r4.close();	 Catch:{ all -> 0x0037 }
        goto L_0x0054;
    L_0x00a6:
        r2.close();
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r11 = "Finished regenerating DSO store ";
        r10.append(r11);
        r11 = r9.getClass();
        r11 = r11.getName();
        r10.append(r11);
        r10 = r10.toString();
        android.util.Log.v(r1, r10);
        return;
    L_0x00c6:
        throw r10;	 Catch:{ all -> 0x00c7 }
    L_0x00c7:
        r11 = move-exception;
        r2.close();	 Catch:{ all -> 0x00cc }
        goto L_0x00d0;
    L_0x00cc:
        r12 = move-exception;
        r10.addSuppressed(r12);
    L_0x00d0:
        goto L_0x00d2;
    L_0x00d1:
        throw r11;
    L_0x00d2:
        goto L_0x00d1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.regenerate(byte, com.facebook.soloader.UnpackingSoSource$DsoManifest, com.facebook.soloader.UnpackingSoSource$InputDsoIterator):void");
    }

    private boolean refreshLocked(com.facebook.soloader.FileLocker r12, int r13, byte[] r14) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = "fb-UnpackingSoSource";
        r6 = new java.io.File;
        r1 = r11.soDirectory;
        r2 = "dso_state";
        r6.<init>(r1, r2);
        r1 = new java.io.RandomAccessFile;
        r2 = "rw";
        r1.<init>(r6, r2);
        r8 = 1;
        r3 = 0;
        r4 = r1.readByte();	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        if (r4 == r8) goto L_0x0043;	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
    L_0x001a:
        r4 = new java.lang.StringBuilder;	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r4.<init>();	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r5 = "dso store ";	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r4.append(r5);	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r5 = r11.soDirectory;	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r4.append(r5);	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r5 = " regeneration interrupted: wiping clean";	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r4.append(r5);	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        r4 = r4.toString();	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
        android.util.Log.v(r0, r4);	 Catch:{ EOFException -> 0x0035, all -> 0x0037 }
    L_0x0035:
        r4 = 0;
        goto L_0x0043;
    L_0x0037:
        r12 = move-exception;
        throw r12;	 Catch:{ all -> 0x0039 }
    L_0x0039:
        r13 = move-exception;
        r1.close();	 Catch:{ all -> 0x003e }
        goto L_0x0042;
    L_0x003e:
        r14 = move-exception;
        r12.addSuppressed(r14);
    L_0x0042:
        throw r13;
    L_0x0043:
        r1.close();
        r5 = new java.io.File;
        r1 = r11.soDirectory;
        r7 = "dso_deps";
        r5.<init>(r1, r7);
        r1 = 0;
        r7 = new java.io.RandomAccessFile;
        r7.<init>(r5, r2);
        r9 = r7.length();	 Catch:{ all -> 0x00f5 }
        r2 = (int) r9;	 Catch:{ all -> 0x00f5 }
        r2 = new byte[r2];	 Catch:{ all -> 0x00f5 }
        r9 = r7.read(r2);	 Catch:{ all -> 0x00f5 }
        r10 = r2.length;	 Catch:{ all -> 0x00f5 }
        if (r9 == r10) goto L_0x0069;	 Catch:{ all -> 0x00f5 }
    L_0x0063:
        r4 = "short read of so store deps file: marking unclean";	 Catch:{ all -> 0x00f5 }
        android.util.Log.v(r0, r4);	 Catch:{ all -> 0x00f5 }
        r4 = 0;	 Catch:{ all -> 0x00f5 }
    L_0x0069:
        r2 = java.util.Arrays.equals(r2, r14);	 Catch:{ all -> 0x00f5 }
        if (r2 != 0) goto L_0x0075;	 Catch:{ all -> 0x00f5 }
    L_0x006f:
        r2 = "deps mismatch on deps store: regenerating";	 Catch:{ all -> 0x00f5 }
        android.util.Log.v(r0, r2);	 Catch:{ all -> 0x00f5 }
        r4 = 0;	 Catch:{ all -> 0x00f5 }
    L_0x0075:
        if (r4 == 0) goto L_0x007e;	 Catch:{ all -> 0x00f5 }
    L_0x0077:
        r2 = r13 & 2;	 Catch:{ all -> 0x00f5 }
        if (r2 == 0) goto L_0x007c;	 Catch:{ all -> 0x00f5 }
    L_0x007b:
        goto L_0x007e;	 Catch:{ all -> 0x00f5 }
    L_0x007c:
        r0 = r1;	 Catch:{ all -> 0x00f5 }
        goto L_0x00a0;	 Catch:{ all -> 0x00f5 }
    L_0x007e:
        r1 = "so store dirty: regenerating";	 Catch:{ all -> 0x00f5 }
        android.util.Log.v(r0, r1);	 Catch:{ all -> 0x00f5 }
        writeState(r6, r3);	 Catch:{ all -> 0x00f5 }
        r0 = r11.makeUnpacker();	 Catch:{ all -> 0x00f5 }
        r1 = r0.getDsoManifest();	 Catch:{ all -> 0x00e7 }
        r2 = r0.openDsoIterator();	 Catch:{ all -> 0x00e7 }
        r11.regenerate(r4, r1, r2);	 Catch:{ all -> 0x00d9 }
        if (r2 == 0) goto L_0x009a;
    L_0x0097:
        r2.close();	 Catch:{ all -> 0x00e7 }
    L_0x009a:
        if (r0 == 0) goto L_0x007c;
    L_0x009c:
        r0.close();	 Catch:{ all -> 0x00f5 }
        goto L_0x007c;
    L_0x00a0:
        r7.close();
        if (r0 != 0) goto L_0x00a6;
    L_0x00a5:
        return r3;
    L_0x00a6:
        r9 = new com.facebook.soloader.UnpackingSoSource$1;
        r1 = r9;
        r2 = r11;
        r3 = r5;
        r4 = r14;
        r5 = r0;
        r7 = r12;
        r1.<init>(r2, r3, r4, r5, r6, r7);
        r12 = r13 & 1;
        if (r12 == 0) goto L_0x00d5;
    L_0x00b5:
        r12 = new java.lang.Thread;
        r13 = new java.lang.StringBuilder;
        r13.<init>();
        r14 = "SoSync:";
        r13.append(r14);
        r14 = r11.soDirectory;
        r14 = r14.getName();
        r13.append(r14);
        r13 = r13.toString();
        r12.<init>(r9, r13);
        r12.start();
        goto L_0x00d8;
    L_0x00d5:
        r9.run();
    L_0x00d8:
        return r8;
    L_0x00d9:
        r12 = move-exception;
        throw r12;	 Catch:{ all -> 0x00db }
    L_0x00db:
        r13 = move-exception;
        if (r2 == 0) goto L_0x00e6;
    L_0x00de:
        r2.close();	 Catch:{ all -> 0x00e2 }
        goto L_0x00e6;
    L_0x00e2:
        r14 = move-exception;
        r12.addSuppressed(r14);	 Catch:{ all -> 0x00e7 }
    L_0x00e6:
        throw r13;	 Catch:{ all -> 0x00e7 }
    L_0x00e7:
        r12 = move-exception;
        throw r12;	 Catch:{ all -> 0x00e9 }
    L_0x00e9:
        r13 = move-exception;
        if (r0 == 0) goto L_0x00f4;
    L_0x00ec:
        r0.close();	 Catch:{ all -> 0x00f0 }
        goto L_0x00f4;
    L_0x00f0:
        r14 = move-exception;
        r12.addSuppressed(r14);	 Catch:{ all -> 0x00f5 }
    L_0x00f4:
        throw r13;	 Catch:{ all -> 0x00f5 }
    L_0x00f5:
        r12 = move-exception;
        throw r12;	 Catch:{ all -> 0x00f7 }
    L_0x00f7:
        r13 = move-exception;
        r7.close();	 Catch:{ all -> 0x00fc }
        goto L_0x0100;
    L_0x00fc:
        r14 = move-exception;
        r12.addSuppressed(r14);
    L_0x0100:
        goto L_0x0102;
    L_0x0101:
        throw r13;
    L_0x0102:
        goto L_0x0101;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.refreshLocked(com.facebook.soloader.FileLocker, int, byte[]):boolean");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected byte[] getDepsBlock() throws java.io.IOException {
        /*
        r5 = this;
        r0 = android.os.Parcel.obtain();
        r1 = r5.makeUnpacker();
        r2 = r1.getDsoManifest();	 Catch:{ all -> 0x0038 }
        r2 = r2.dsos;	 Catch:{ all -> 0x0038 }
        r3 = 1;
        r0.writeByte(r3);	 Catch:{ all -> 0x0038 }
        r3 = r2.length;	 Catch:{ all -> 0x0038 }
        r0.writeInt(r3);	 Catch:{ all -> 0x0038 }
        r3 = 0;
    L_0x0017:
        r4 = r2.length;	 Catch:{ all -> 0x0038 }
        if (r3 >= r4) goto L_0x002b;
    L_0x001a:
        r4 = r2[r3];	 Catch:{ all -> 0x0038 }
        r4 = r4.name;	 Catch:{ all -> 0x0038 }
        r0.writeString(r4);	 Catch:{ all -> 0x0038 }
        r4 = r2[r3];	 Catch:{ all -> 0x0038 }
        r4 = r4.hash;	 Catch:{ all -> 0x0038 }
        r0.writeString(r4);	 Catch:{ all -> 0x0038 }
        r3 = r3 + 1;
        goto L_0x0017;
    L_0x002b:
        if (r1 == 0) goto L_0x0030;
    L_0x002d:
        r1.close();
    L_0x0030:
        r1 = r0.marshall();
        r0.recycle();
        return r1;
    L_0x0038:
        r0 = move-exception;
        throw r0;	 Catch:{ all -> 0x003a }
    L_0x003a:
        r2 = move-exception;
        if (r1 == 0) goto L_0x0045;
    L_0x003d:
        r1.close();	 Catch:{ all -> 0x0041 }
        goto L_0x0045;
    L_0x0041:
        r1 = move-exception;
        r0.addSuppressed(r1);
    L_0x0045:
        goto L_0x0047;
    L_0x0046:
        throw r2;
    L_0x0047:
        goto L_0x0046;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.getDepsBlock():byte[]");
    }

    protected void prepare(int i) throws IOException {
        String str = "releasing dso store lock for ";
        String str2 = " (syncer thread started)";
        String str3 = "not releasing dso store lock for ";
        String str4 = TAG;
        SysUtil.mkdirOrThrow(this.soDirectory);
        FileLocker lock = FileLocker.lock(new File(this.soDirectory, LOCK_FILE_NAME));
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("locked dso store ");
            stringBuilder.append(this.soDirectory);
            Log.v(str4, stringBuilder.toString());
            if (refreshLocked(lock, i, getDepsBlock()) != 0) {
                lock = null;
            } else {
                i = new StringBuilder();
                i.append("dso store is up-to-date: ");
                i.append(this.soDirectory);
                Log.i(str4, i.toString());
            }
            if (lock != null) {
                i = new StringBuilder();
                i.append(str);
                i.append(this.soDirectory);
                Log.v(str4, i.toString());
                lock.close();
                return;
            }
            i = new StringBuilder();
            i.append(str3);
            i.append(this.soDirectory);
            i.append(str2);
            Log.v(str4, i.toString());
        } catch (Throwable th) {
            if (lock != null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(this.soDirectory);
                Log.v(str4, stringBuilder2.toString());
                lock.close();
            } else {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(this.soDirectory);
                stringBuilder3.append(str2);
                Log.v(str4, stringBuilder3.toString());
            }
        }
    }

    private Object getLibraryLock(String str) {
        Object obj;
        synchronized (this.mLibsBeingLoaded) {
            obj = this.mLibsBeingLoaded.get(str);
            if (obj == null) {
                obj = new Object();
                this.mLibsBeingLoaded.put(str, obj);
            }
        }
        return obj;
    }

    protected synchronized void prepare(String str) throws IOException {
        synchronized (getLibraryLock(str)) {
            this.mCorruptedLib = str;
            prepare(2);
        }
    }

    public int loadLibrary(String str, int i, ThreadPolicy threadPolicy) throws IOException {
        synchronized (getLibraryLock(str)) {
            str = loadLibraryFrom(str, i, this.soDirectory, threadPolicy);
        }
        return str;
    }
}
