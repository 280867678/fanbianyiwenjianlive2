package com.lody.virtual.helper;

import android.os.Parcel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class PersistenceLayer {
    public File mPersistenceFile;

    public PersistenceLayer(File file) {
        this.mPersistenceFile = file;
    }

    public abstract int getCurrentVersion();

    public final File getPersistenceFile() {
        return this.mPersistenceFile;
    }

    public void onPersistenceFileDamage() {
    }

    public boolean onVersionConflict(int i, int i2) {
        return false;
    }

    public void read() {
        byte[] bArr;
        int read;
        File file = this.mPersistenceFile;
        Parcel obtain = Parcel.obtain();
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                bArr = new byte[(int) file.length()];
                read = fileInputStream.read(bArr);
                fileInputStream.close();
            } catch (Exception e) {
                if (!(e instanceof FileNotFoundException)) {
                    e.printStackTrace();
                }
            }
            if (read == bArr.length) {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                if (verifyMagic(obtain)) {
                    int readInt = obtain.readInt();
                    int currentVersion = getCurrentVersion();
                    if (readInt != getCurrentVersion() && !onVersionConflict(readInt, currentVersion)) {
                        throw new IOException("Unable to process the bad version persistence file.");
                    }
                    readPersistenceData(obtain);
                    return;
                }
                onPersistenceFileDamage();
                throw new IOException("Invalid persistence file.");
            }
            throw new IOException("Unable to read Persistence file.");
        } finally {
            obtain.recycle();
        }
    }

    public abstract void readPersistenceData(Parcel parcel);

    public void save() {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                writeMagic(obtain);
                obtain.writeInt(getCurrentVersion());
                writePersistenceData(obtain);
                FileOutputStream fileOutputStream = new FileOutputStream(this.mPersistenceFile);
                fileOutputStream.write(obtain.marshall());
                fileOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            obtain.recycle();
        }
    }

    public boolean verifyMagic(Parcel parcel) {
        return true;
    }

    public void writeMagic(Parcel parcel) {
    }

    public abstract void writePersistenceData(Parcel parcel);
}
