package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;

public class LiveInitInfoEntity {
    public AnchorEntity anchorDto;
    public GuardItemEntity guardDto;
    public String k;
    public LiveEndEntity lastLiveData;
    public LiveItemEntity liveDto;
    public String liveStatus;
    public UserEntity myUserDto;
    public EnterMessageEntity myselfEnterMessageDto;

    public boolean isLiving() {
        return TextUtils.equals(this.liveStatus, "1");
    }

    public SocketMessageEvent formatMyselfEnterMessageEvent() {
        SocketMessageEvent socketMessageEvent = new SocketMessageEvent();
        socketMessageEvent.code = "1";
        socketMessageEvent.messageType = ConnectSocketParams.MESSAGE_ENTER_TYPE;
        ResultData resultData = new ResultData();
        resultData.userId = UserInfoManager.getInstance().getUserId();
        resultData.userName = UserInfoManager.getInstance().getUserNickname();
        resultData.avatar = UserInfoManager.getInstance().getAvatar();
        resultData.sex = UserInfoManager.getInstance().getUserSex();
        resultData.appId = UserInfoManager.getInstance().getAppId();
        resultData.openId = UserInfoManager.getInstance().getAppOpenId();
        resultData.isEnterHide = UserInfoManager.getInstance().isEnterHide();
        BaseUserEntity baseUserEntity = this.myUserDto;
        if (baseUserEntity != null) {
            resultData.expGrade = baseUserEntity.expGrade;
            resultData.role = baseUserEntity.role;
            resultData.markUrls = baseUserEntity.getMarkUrls();
        }
        GuardItemEntity guardItemEntity = this.guardDto;
        if (guardItemEntity != null) {
            resultData.guardType = guardItemEntity.userGuardType;
        }
        EnterMessageEntity enterMessageEntity = this.myselfEnterMessageDto;
        if (enterMessageEntity != null) {
            resultData.userRole = enterMessageEntity.userRole;
            resultData.nobilityType = NumberUtils.string2int(enterMessageEntity.nobilityType);
            enterMessageEntity = this.myselfEnterMessageDto;
            resultData.isPlayNobilityEnterAnimation = enterMessageEntity.isPlayNobilityEnterAnimation;
            if (AppUtils.hasCar(enterMessageEntity.carId)) {
                enterMessageEntity = this.myselfEnterMessageDto;
                resultData.carId = enterMessageEntity.carId;
                resultData.carName = enterMessageEntity.carName;
                resultData.carOnlineUrl = enterMessageEntity.carOnlineUrl;
                resultData.carIcon = enterMessageEntity.carIcon;
                resultData.isPlayCarAnim = enterMessageEntity.isPlayCarAnim;
            }
        }
        if (!(AppUtils.isEnableJoinLevel(resultData.expGrade) || AppUtils.isChatEnterMsg(resultData.role, resultData.guardType, resultData.carId, resultData.nobilityType))) {
            resultData.userId = "";
        }
        socketMessageEvent.resultData = resultData;
        return socketMessageEvent;
    }
}
