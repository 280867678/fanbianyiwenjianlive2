package com.seven.movie.commonservice.wallet.listener;

import com.seven.movie.commonservice.wallet.bean.Customerp;
import java.util.List;

public interface OnChatListener {
    void getChatDatas(List<Customerp> list);

    void onError();
}
