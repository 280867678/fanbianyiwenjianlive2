package com.seven.movie.search.mvp.contract;

import android.widget.EditText;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.common.util.UriUtil;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract;", "", ExifInterface.TAG_MODEL, "View", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public interface ApplyMovieSearchContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H&J\u0018\u0010\u000f\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0011H&J\u0012\u0010\u0012\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\tH&J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0003H&¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;", "Lcom/jess/arms/mvp/IView;", "getCurrentIndex", "", "getEditText", "Landroid/widget/EditText;", "getSearchText", "", "isShowContentView", "", "replaceFragment", "", "text", "setContentData", UriUtil.LOCAL_CONTENT_SCHEME, "setDatas", "list", "Ljava/util/ArrayList;", "setSearchText", "setSelectNum", "num", "showCancelText", "show", "showContentView", "status", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface View extends IView {
        int getCurrentIndex();

        @NotNull
        EditText getEditText();

        @Nullable
        String getSearchText();

        boolean isShowContentView();

        void replaceFragment(@Nullable String str);

        void setContentData(@Nullable String str);

        void setDatas(@Nullable ArrayList<String> arrayList);

        void setSearchText(@Nullable String str);

        void setSelectNum(int i);

        void showCancelText(boolean z);

        void showContentView(int i);
    }
}
