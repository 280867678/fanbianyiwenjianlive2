package com.lody.virtual.server.p371pm;

import android.os.Parcel;
import com.lody.virtual.helper.PersistenceLayer;
import com.lody.virtual.p369os.VEnvironment;
import com.lody.virtual.server.p371pm.parser.VPackage;
import java.util.Arrays;

/* renamed from: com.lody.virtual.server.pm.PackagePersistenceLayer */
/* loaded from: classes2.dex */
public class PackagePersistenceLayer extends PersistenceLayer {
    public static final int CURRENT_VERSION = 3;
    public static final char[] MAGIC = {'v', 'p', 'k', 'g'};
    public VAppManagerService mService;

    public PackagePersistenceLayer(VAppManagerService vAppManagerService) {
        super(VEnvironment.getPackageListFile());
        this.mService = vAppManagerService;
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public int getCurrentVersion() {
        return 3;
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public void onPersistenceFileDamage() {
        getPersistenceFile().delete();
        VAppManagerService.get().restoreFactoryState();
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public boolean onVersionConflict(int i, int i2) {
        return false;
    }

    @Override // com.lody.virtual.helper.PersistenceLayer
    public void readPersistenceData(Parcel parcel) {
        int readInt = parcel.readInt();
        while (true) {
            readInt--;
            if (readInt > 0) {
                this.mService.loadPackage(new PackageSetting(parcel));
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
        synchronized (PackageCacheManager.PACKAGE_CACHE) {
            parcel.writeInt(PackageCacheManager.PACKAGE_CACHE.size());
            for (VPackage vPackage : PackageCacheManager.PACKAGE_CACHE.values()) {
                ((PackageSetting) vPackage.mExtras).writeToParcel(parcel, 0);
            }
        }
    }
}
