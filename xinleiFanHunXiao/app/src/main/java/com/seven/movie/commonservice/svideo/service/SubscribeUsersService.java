package com.seven.movie.commonservice.svideo.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import java.util.List;

/* loaded from: classes10.dex */
public interface SubscribeUsersService extends BizService {
    void addAttention(ShortAuthorRep shortAuthorRep);

    void deleteAttention(int i);

    ShortAuthorRep getAttentionBean(int i);

    List<ShortAuthorRep> getAttentionList();

    void setAttentionList(List<ShortAuthorRep> list);
}
