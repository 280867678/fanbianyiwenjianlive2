package com.seven.movie.p084im.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/im/mvp/contract/ChatListContract;", "", ExifInterface.TAG_MODEL, "View", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.contract.ChatListContract */
/* loaded from: classes13.dex */
public interface ChatListContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/im/mvp/contract/ChatListContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.contract.ChatListContract$Model */
    /* loaded from: classes13.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/im/mvp/contract/ChatListContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "setEditOperation", "", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "showDeleteSuccess", "showSelectView", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.contract.ChatListContract$View */
    /* loaded from: classes13.dex */
    public interface View extends IPageView {
        void setEditOperation(@NotNull HEditHelper<ChatInfo> hEditHelper);

        void showDeleteSuccess();

        void showSelectView();
    }
}
