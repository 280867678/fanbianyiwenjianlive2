package com.aliyun.player;

import android.content.Context;
import android.os.Build;
import com.aliyun.player.IPlayer;
import com.aliyun.player.externalplayer.MediaPlayer;
import com.aliyun.player.nativeclass.NativeExternalPlayer;
import com.aliyun.player.nativeclass.NativePlayerBase;
import com.aliyun.utils.DeviceInfoUtils;
import com.cicada.player.utils.ContentDataSource;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class AliPlayerFactory {
    public static List<DeviceInfo> sInnerBlackList = new ArrayList();

    /* loaded from: classes3.dex */
    public enum BlackType {
        HW_Decode_H264,
        HW_Decode_HEVC
    }

    /* loaded from: classes3.dex */
    public static class DeviceInfo {
        public String model;
    }

    static {
        initInnerBlackList();
        addBlackList(BlackType.HW_Decode_H264, sInnerBlackList);
        ApasaraExternalPlayer.registerExternalPlayer(new MediaPlayer());
    }

    public static void addBlackDevice(BlackType blackType, DeviceInfo deviceInfo) {
        if (deviceInfo != null && blackType != null) {
            int i = Build.VERSION.SDK_INT;
            String str = Build.MODEL;
            if (blackType != BlackType.HW_Decode_H264 && blackType != BlackType.HW_Decode_HEVC) {
                return;
            }
            if (i < 18) {
                NativePlayerBase.setBlackType(blackType.ordinal());
            } else if (str.equals(deviceInfo.model)) {
                NativePlayerBase.setBlackType(blackType.ordinal());
            }
        }
    }

    public static void addBlackList(BlackType blackType, List<DeviceInfo> list) {
        if (list != null) {
            for (DeviceInfo deviceInfo : list) {
                addBlackDevice(blackType, deviceInfo);
            }
        }
    }

    public static AliListPlayer createAliListPlayer(Context context) {
        return createAliListPlayer(context, null);
    }

    public static AliLiveShiftPlayer createAliLiveShiftPlayer(Context context) {
        return createAliLiveShiftPlayer(context, null);
    }

    public static AliPlayer createAliPlayer(Context context) {
        return createAliPlayer(context, null);
    }

    public static String getDeviceUUID() {
        return DeviceInfoUtils.getDeviceUUID();
    }

    public static String getSdkVersion() {
        return NativePlayerBase.getSdkVersion();
    }

    public static void initInnerBlackList() {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.model = "Lenovo K320t";
        sInnerBlackList.add(deviceInfo);
    }

    public static void setConvertURLCallback(IPlayer.ConvertURLCallback convertURLCallback) {
        NativePlayerBase.setConvertURLCb(convertURLCallback);
    }

    public static AliListPlayer createAliListPlayer(Context context, String str) {
        NativeExternalPlayer.setContext(context);
        ContentDataSource.setContext(context);
        return new ApsaraVideoListPlayer(context, str);
    }

    public static AliLiveShiftPlayer createAliLiveShiftPlayer(Context context, String str) {
        NativeExternalPlayer.setContext(context);
        ContentDataSource.setContext(context);
        return new ApsaraLiveShiftPlayer(context, str);
    }

    public static AliPlayer createAliPlayer(Context context, String str) {
        NativeExternalPlayer.setContext(context);
        ContentDataSource.setContext(context);
        return new ApsaraVideoPlayer(context, str);
    }
}
