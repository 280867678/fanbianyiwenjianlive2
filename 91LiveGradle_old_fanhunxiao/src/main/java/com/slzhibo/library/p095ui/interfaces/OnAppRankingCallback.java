package com.slzhibo.library.p095ui.interfaces;

import java.util.List;

/* renamed from: com.slzhibo.library.ui.interfaces.OnAppRankingCallback */
public interface OnAppRankingCallback {
    void onAppRankingFail();

    void onAppRankingSuccess(List<String> list, List<String> list2);
}
