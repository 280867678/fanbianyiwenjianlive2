package com.seven.movie.svideo.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.svideo.service.SubscribeUsersService;
import java.util.ArrayList;
import java.util.List;

@Route(name = "短片关注者数据", path = RouterHub.SVideoComponent.SUBSCRIBE_USER_SERVICE)
/* loaded from: classes4.dex */
public class SubscribeUserServiceImpl extends HBizService implements SubscribeUsersService {
    static List<ShortAuthorRep> attentionList = new ArrayList();

    @Override // com.seven.movie.commonservice.svideo.service.SubscribeUsersService
    public List<ShortAuthorRep> getAttentionList() {
        return attentionList;
    }

    @Override // com.seven.movie.commonservice.svideo.service.SubscribeUsersService
    public void setAttentionList(List<ShortAuthorRep> list) {
        attentionList = list;
    }

    @Override // com.seven.movie.commonservice.svideo.service.SubscribeUsersService
    public ShortAuthorRep getAttentionBean(int i) {
        for (int i2 = 0; i2 < attentionList.size(); i2++) {
            if (attentionList.get(i2).getUpId() == i) {
                return attentionList.get(i2);
            }
        }
        return null;
    }

    @Override // com.seven.movie.commonservice.svideo.service.SubscribeUsersService
    public void deleteAttention(int i) {
        for (int i2 = 0; i2 < attentionList.size(); i2++) {
            if (attentionList.get(i2).getUpId() == i) {
                attentionList.remove(i2);
                return;
            }
        }
    }

    @Override // com.seven.movie.commonservice.svideo.service.SubscribeUsersService
    public void addAttention(ShortAuthorRep shortAuthorRep) {
        attentionList.add(0, shortAuthorRep);
    }
}
