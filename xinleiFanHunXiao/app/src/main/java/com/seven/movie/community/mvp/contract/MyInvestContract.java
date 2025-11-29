package com.seven.movie.community.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/community/mvp/contract/MyInvestContract;", "", ExifInterface.TAG_MODEL, "View", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface MyInvestContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/community/mvp/contract/MyInvestContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H&¨\u0006\t"}, d2 = {"Lcom/seven/movie/community/mvp/contract/MyInvestContract$View;", "Lcom/jess/arms/mvp/IView;", "initViewPager", "", "fragments", "", "Landroidx/fragment/app/Fragment;", "titles", "", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public interface View extends IView {
        void initViewPager(@NotNull List<? extends Fragment> list, @NotNull List<String> list2);
    }
}
