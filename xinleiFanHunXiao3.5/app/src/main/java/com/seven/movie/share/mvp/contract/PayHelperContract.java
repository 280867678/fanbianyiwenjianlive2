package com.seven.movie.share.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/share/mvp/contract/PayHelperContract;", "", ExifInterface.TAG_MODEL, "View", "module_share_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public interface PayHelperContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/share/mvp/contract/PayHelperContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_share_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/share/mvp/contract/PayHelperContract$View;", "Lcom/jess/arms/mvp/IView;", "setText", "", "url", "", C1065j.f695d, "title", "setUrls", "urls", "", "showDownLine", "module_share_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public interface View extends IView {
        void setText(@NotNull String str);

        void setTitle(@NotNull String str);

        void setUrls(@NotNull List<String> list);

        void showDownLine();
    }
}
