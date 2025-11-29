package com.seven.movie.search.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/search/mvp/contract/SearchCommitQContract;", "", ExifInterface.TAG_MODEL, "View", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public interface SearchCommitQContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/search/mvp/contract/SearchCommitQContract$View;", "Lcom/jess/arms/mvp/IView;", "getLongVideoIds", "", "", "getSVideoIds", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface View extends IView {
        @NotNull
        List<Integer> getLongVideoIds();

        @NotNull
        List<Integer> getSVideoIds();
    }
}
