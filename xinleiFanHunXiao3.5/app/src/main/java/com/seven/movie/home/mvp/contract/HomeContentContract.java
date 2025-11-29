package com.seven.movie.home.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import java.util.LinkedList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/home/mvp/contract/HomeContentContract;", "", ExifInterface.TAG_MODEL, "View", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public interface HomeContentContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/home/mvp/contract/HomeContentContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;", "Lcom/jess/arms/mvp/IView;", "setContentData", "", "contentTypeItemLinkedList", "Ljava/util/LinkedList;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
    public interface View extends IView {
        void setContentData(@NotNull LinkedList<MultiTypeItem> linkedList);
    }
}
