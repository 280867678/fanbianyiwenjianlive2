package com.seven.movie.commonservice.wallet.listener;

import com.seven.movie.commonservice.wallet.bean.Customerp;
import java.util.List;

/* loaded from: classes.dex */
public interface OnChatListener {
    void getChatDatas(List<Customerp> list);

    void onError();
}
