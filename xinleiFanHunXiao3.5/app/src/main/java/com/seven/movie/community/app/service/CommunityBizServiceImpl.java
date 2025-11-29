package com.seven.movie.community.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.community.service.CommunityBizService;
import kotlin.Metadata;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_BIZ_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/community/app/service/CommunityBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/community/service/CommunityBizService;", "()V", "cleanSession", "", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityBizServiceImpl extends HBizService implements CommunityBizService {
    @Override // com.seven.movie.commonservice.community.service.CommunityBizService
    public void cleanSession() {
        PostsSessionSingleton.INSTANCE.cleanSession();
    }
}
