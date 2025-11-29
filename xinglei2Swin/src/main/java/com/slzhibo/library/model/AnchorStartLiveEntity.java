package com.slzhibo.library.model;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.websocket.nvwebsocket.ConnectSocketParams;
import java.util.List;

public class AnchorStartLiveEntity extends LiveEntity {
    public List<String> markUrls;
    public EnterMessageEntity myselfEnterMessageDto;

    public SocketMessageEvent formatMyselfEnterMessageEvent() {
        SocketMessageEvent socketMessageEvent = new SocketMessageEvent();
        String str = "1";
        socketMessageEvent.code = str;
        socketMessageEvent.messageType = ConnectSocketParams.MESSAGE_ENTER_TYPE;
        ResultData resultData = new ResultData();
        resultData.userId = UserInfoManager.getInstance().getUserId();
        resultData.userName = UserInfoManager.getInstance().getUserNickname();
        resultData.avatar = UserInfoManager.getInstance().getAvatar();
        resultData.sex = UserInfoManager.getInstance().getUserSex();
        resultData.appId = UserInfoManager.getInstance().getAppId();
        resultData.openId = UserInfoManager.getInstance().getAppOpenId();
        resultData.isEnterHide = UserInfoManager.getInstance().isEnterHide();
        resultData.role = str;
        resultData.expGrade = this.expGrade;
        resultData.markUrls = this.markUrls;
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
        socketMessageEvent.resultData = resultData;
        return socketMessageEvent;
    }
}
