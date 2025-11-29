package com.seven.movie.user.mvp.model.listener;

import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/listener/CheckListener;", "", "checkData", "", "position", "", "qaCfTypeList", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "orderInfo", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface CheckListener {
    void checkData(int i, @NotNull QaCfTypeList qaCfTypeList);

    void orderInfo();
}
