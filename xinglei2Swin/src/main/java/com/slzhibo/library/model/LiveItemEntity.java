package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LiveItemEntity {
    public String anchorContribution;
    public String anchorGuardCount;
    public String backgroundUrl;
    public String banPostAllStatus;
    public String banPostStatus;
    public String banPostTimeLeft;
    public String bluetoothStatus;
    public String drawStatus;
    public String drawType;
    public String gameId;
    public String giftImg;
    public String giftMarkId;
    public String giftName;
    public String giftPrice;
    public String joinNum;
    public String lianmaiStatus;
    public String lianmaiTargetAnchorAvatar;
    public String lianmaiTargetAnchorId;
    public String lianmaiTargetAnchorName;
    public String lianmaiTargetLiveId;
    public String liveCount;
    public String liveDrawRecordId;
    public String liveDrawScope = "";
    public String liveDrawTimeRemain;
    public String liveType;
    public String onlineUserCount;
    public String pkPunishTime;
    public String pkTimeRemain;
    public String postIntervalTimes;
    public String prizeName;
    public String prizeNum;
    public String pullStreamUrl;
    public String pullStreamUrlH265;
    public String shelfId;
    public String speakLevel;
    public String ticketPrice;
    public String topic;
    public String vipCount;
    public String warnStatus;
    public String wsAddress;

    public LiveItemEntity() {
        String str = "0";
        this.ticketPrice = str;
        this.lianmaiStatus = str;
        this.prizeNum = str;
    }

    public boolean isEnableHdLottery() {
        if (!TextUtils.equals("1", this.drawStatus)) {
            if (!TextUtils.equals("2", this.drawStatus)) {
                if (!TextUtils.equals("3", this.drawStatus)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isHdLotterySuccessToast(String str) {
        return (!isEnableHdLottery() || TextUtils.equals(this.giftMarkId, str) == null) ? null : true;
    }

    public boolean isBanAll() {
        return TextUtils.equals(this.banPostAllStatus, "1");
    }

    public String getDefPullStreamUrlStr() {
        return getDefPullStreamUrlStr(getPullStreamUrlList());
    }

    public String getDefPullStreamUrlStr(List<String> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                for (String str : list) {
                    if (str.startsWith("rtmp://")) {
                        return str;
                    }
                }
                return (String) list.get(0);
            }
        }
        return "";
    }

    public List<String> getPullStreamUrlList() {
        String str = SysConfigInfoManager.getInstance().isPlayH265Video() ? this.pullStreamUrlH265 : this.pullStreamUrl;
        if (TextUtils.isEmpty(this.pullStreamUrlH265)) {
            str = this.pullStreamUrl;
        }
        return splitPullStreamUrlList(str);
    }

    public List<String> getPullStreamUrlListByH264() {
        return splitPullStreamUrlList(this.pullStreamUrl);
    }

    public List<String> getPullStreamUrlListByH265() {
        if (TextUtils.isEmpty(this.pullStreamUrlH265)) {
            return getPullStreamUrlListByH264();
        }
        return splitPullStreamUrlList(this.pullStreamUrlH265);
    }

    private List<String> splitPullStreamUrlList(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Arrays.asList(str.split(","));
    }

    public boolean isBanStatus() {
        return TextUtils.equals(this.banPostStatus, "1");
    }

    public boolean isPKLiveRoom() {
        if (!TextUtils.equals(this.lianmaiStatus, "1")) {
            if (!TextUtils.equals(this.lianmaiStatus, "2")) {
                return false;
            }
        }
        return true;
    }

    public boolean isPKStart() {
        return TextUtils.equals(this.lianmaiStatus, "2");
    }

    public boolean isPKEnd() {
        return isPKStart() && NumberUtils.string2long(this.pkTimeRemain) <= 0;
    }

    public boolean isVoiceRoomType() {
        return TextUtils.equals(this.liveType, String.valueOf(2));
    }

    public boolean isBluetoothDeviceStatus() {
        return TextUtils.equals(this.bluetoothStatus, "1");
    }

    public void setBluetoothDeviceStatus(boolean z) {
        this.bluetoothStatus = z ? "1" : "0";
    }
}
