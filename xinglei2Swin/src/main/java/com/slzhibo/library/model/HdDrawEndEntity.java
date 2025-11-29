package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.List;

public class HdDrawEndEntity {
    public String giftCount;
    public String partFlag;
    public String userCount;
    public List<WinningNamesEntity> winningUserList;

    public static class WinningNamesEntity {
        public String userGrade;
        public String userId;
        public String userName;
        public String winningRecordId;
    }

    public HdDrawEndEntity() {
        String str = "0";
        this.userCount = str;
        this.giftCount = str;
        this.partFlag = str;
    }

    public boolean isOneselfWinning() {
        List list = this.winningUserList;
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return false;
        }
        WinningNamesEntity winningNamesEntity = (WinningNamesEntity) this.winningUserList.get(0);
        if (winningNamesEntity == null || !TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId())) {
            return false;
        }
        return true;
    }

    public String getWinningRecordId() {
        List list = this.winningUserList;
        String str = "";
        if (list == null) {
            return str;
        }
        if (list.isEmpty()) {
            return str;
        }
        WinningNamesEntity winningNamesEntity = (WinningNamesEntity) this.winningUserList.get(0);
        return (winningNamesEntity == null || !TextUtils.equals(winningNamesEntity.userId, UserInfoManager.getInstance().getUserId())) ? str : winningNamesEntity.winningRecordId;
    }

    public boolean isPartFlag() {
        return TextUtils.equals("1", this.partFlag);
    }

    public String getWinningUserNum() {
        List list = this.winningUserList;
        if (list != null) {
            if (!list.isEmpty()) {
                return String.valueOf(this.winningUserList.size());
            }
        }
        return "0";
    }
}
