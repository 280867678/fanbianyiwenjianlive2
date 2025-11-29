package com.seven.movie.user.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.widget.j;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract;", "", ExifInterface.TAG_MODEL, "View", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes5.dex */
public interface ScanIdentifyCardContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$View;", "Lcom/jess/arms/mvp/IView;", j.d, "", "title", "", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface View extends IView {
        void setTitle(@NotNull String str);
    }
}
