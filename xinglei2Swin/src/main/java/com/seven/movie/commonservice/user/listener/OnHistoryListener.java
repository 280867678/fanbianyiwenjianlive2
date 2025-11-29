package com.seven.movie.commonservice.user.listener;

import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.List;

public interface OnHistoryListener {
    void showHistoryDatas(List<PVideoPage> list, int i);
}
