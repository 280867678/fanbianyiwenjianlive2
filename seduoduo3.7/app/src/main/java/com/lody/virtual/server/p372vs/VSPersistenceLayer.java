package com.lody.virtual.server.p372vs;

import android.os.Parcel;
import android.util.SparseArray;
import com.lody.virtual.helper.PersistenceLayer;
import com.lody.virtual.p369os.VEnvironment;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: com.lody.virtual.server.vs.VSPersistenceLayer */
/* loaded from: classes2.dex */
public class VSPersistenceLayer extends PersistenceLayer {
    public static final int CURRENT_VERSION = 1;
    public static final char[] MAGIC = {'V', 'S', 'K'};
    public final VirtualStorageService mService;

    public VSPersistenceLayer(VirtualStorageService virtualStorageService) {
        super(VEnvironment.getVSConfigFile());
        this.mService = virtualStorageService;
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public int getCurrentVersion() {
        return 1;
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public void onPersistenceFileDamage() {
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public boolean onVersionConflict(int i, int i2) {
        return false;
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public void readPersistenceData(Parcel parcel) {
        SparseArray<HashMap<String, VSConfig>> configs = this.mService.getConfigs();
        int readInt = parcel.readInt();
        while (true) {
            readInt--;
            if (readInt > 0) {
                configs.put(parcel.readInt(), parcel.readHashMap(VSConfig.class.getClassLoader()));
            } else {
                return;
            }
        }
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public boolean verifyMagic(Parcel parcel) {
        return Arrays.equals(parcel.createCharArray(), MAGIC);
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public void writeMagic(Parcel parcel) {
        parcel.writeCharArray(MAGIC);
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public void writePersistenceData(Parcel parcel) {
        SparseArray<HashMap<String, VSConfig>> configs = this.mService.getConfigs();
        int size = configs.size();
        parcel.writeInt(size);
        while (true) {
            int i = size - 1;
            if (size > 0) {
                parcel.writeInt(configs.keyAt(i));
                parcel.writeMap(configs.valueAt(i));
                size = i;
            } else {
                return;
            }
        }
    }
}
