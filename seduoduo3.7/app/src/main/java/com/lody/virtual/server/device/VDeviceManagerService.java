package com.lody.virtual.server.device;

import android.annotation.SuppressLint;
import android.os.Build;
import com.lody.virtual.helper.collection.SparseArray;
import com.lody.virtual.remote.VDeviceInfo;
import com.lody.virtual.server.interfaces.IDeviceInfoManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* loaded from: classes2.dex */
public class VDeviceManagerService implements IDeviceInfoManager {
    public static VDeviceManagerService sInstance = new VDeviceManagerService();
    public final SparseArray<VDeviceInfo> mDeviceInfos = new SparseArray<>();
    public DeviceInfoPersistenceLayer mPersistenceLayer = new DeviceInfoPersistenceLayer(this);
    public UsedDeviceInfoPool mPool = new UsedDeviceInfoPool();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class UsedDeviceInfoPool {
        public List<String> androidIds;
        public List<String> bluetoothMacs;
        public List<String> deviceIds;
        public List<String> iccIds;
        public List<String> wifiMacs;

        public UsedDeviceInfoPool() {
            this.deviceIds = new ArrayList();
            this.androidIds = new ArrayList();
            this.wifiMacs = new ArrayList();
            this.bluetoothMacs = new ArrayList();
            this.iccIds = new ArrayList();
        }
    }

    public VDeviceManagerService() {
        this.mPersistenceLayer.read();
        for (int i = 0; i < this.mDeviceInfos.size(); i++) {
            addDeviceInfoToPool(this.mDeviceInfos.valueAt(i));
        }
    }

    private void addDeviceInfoToPool(VDeviceInfo vDeviceInfo) {
        this.mPool.deviceIds.add(vDeviceInfo.deviceId);
        this.mPool.androidIds.add(vDeviceInfo.androidId);
        this.mPool.wifiMacs.add(vDeviceInfo.wifiMac);
        this.mPool.bluetoothMacs.add(vDeviceInfo.bluetoothMac);
        this.mPool.iccIds.add(vDeviceInfo.iccId);
    }

    public static String generate10(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    public static String generate16(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt = random.nextInt(16);
            if (nextInt < 10) {
                sb.append(nextInt);
            } else {
                sb.append((char) (nextInt + 87));
            }
        }
        return sb.toString();
    }

    public static String generateMac() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (int i2 = 0; i2 < 12; i2++) {
            int nextInt = random.nextInt(16);
            if (nextInt < 10) {
                sb.append(nextInt);
            } else {
                sb.append((char) (nextInt + 87));
            }
            if (i2 == i && i2 != 11) {
                sb.append(":");
                i += 2;
            }
        }
        return sb.toString();
    }

    private VDeviceInfo generateRandomDeviceInfo() {
        String generate10;
        String generate16;
        String generateMac;
        String generateMac2;
        String generate102;
        VDeviceInfo vDeviceInfo = new VDeviceInfo();
        do {
            generate10 = generate10(15);
            vDeviceInfo.deviceId = generate10;
        } while (this.mPool.deviceIds.contains(generate10));
        do {
            generate16 = generate16(16);
            vDeviceInfo.androidId = generate16;
        } while (this.mPool.androidIds.contains(generate16));
        do {
            generateMac = generateMac();
            vDeviceInfo.wifiMac = generateMac;
        } while (this.mPool.wifiMacs.contains(generateMac));
        do {
            generateMac2 = generateMac();
            vDeviceInfo.bluetoothMac = generateMac2;
        } while (this.mPool.bluetoothMacs.contains(generateMac2));
        do {
            generate102 = generate10(20);
            vDeviceInfo.iccId = generate102;
        } while (this.mPool.iccIds.contains(generate102));
        vDeviceInfo.serial = generateSerial();
        addDeviceInfoToPool(vDeviceInfo);
        return vDeviceInfo;
    }

    @SuppressLint({"HardwareIds"})
    public static String generateSerial() {
        String str = Build.SERIAL;
        String str2 = (str == null || str.length() <= 0) ? "0123456789ABCDEF" : Build.SERIAL;
        ArrayList<Character> arrayList = new ArrayList();
        for (char c : str2.toCharArray()) {
            arrayList.add(Character.valueOf(c));
        }
        Collections.shuffle(arrayList);
        StringBuilder sb = new StringBuilder();
        for (Character ch : arrayList) {
            sb.append(ch.charValue());
        }
        return sb.toString();
    }

    public static VDeviceManagerService get() {
        return sInstance;
    }

    @Override // com.lody.virtual.server.interfaces.IDeviceInfoManager
    public VDeviceInfo getDeviceInfo(int i) {
        VDeviceInfo vDeviceInfo;
        synchronized (this.mDeviceInfos) {
            vDeviceInfo = this.mDeviceInfos.get(i);
            if (vDeviceInfo == null) {
                vDeviceInfo = generateRandomDeviceInfo();
                this.mDeviceInfos.put(i, vDeviceInfo);
                this.mPersistenceLayer.save();
            }
        }
        return vDeviceInfo;
    }

    public SparseArray<VDeviceInfo> getDeviceInfos() {
        return this.mDeviceInfos;
    }

    @Override // com.lody.virtual.server.interfaces.IDeviceInfoManager
    public void updateDeviceInfo(int i, VDeviceInfo vDeviceInfo) {
        synchronized (this.mDeviceInfos) {
            if (vDeviceInfo != null) {
                this.mDeviceInfos.put(i, vDeviceInfo);
                this.mPersistenceLayer.save();
            }
        }
    }
}
