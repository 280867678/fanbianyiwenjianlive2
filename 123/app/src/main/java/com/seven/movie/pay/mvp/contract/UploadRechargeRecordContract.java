package com.seven.movie.pay.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract;", "", ExifInterface.TAG_MODEL, "View", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public interface UploadRechargeRecordContract {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface Model extends IModel {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/seven/movie/pay/mvp/contract/UploadRechargeRecordContract$View;", "Lcom/jess/arms/mvp/IView;", "hiddenNewDialog", "", "showNewDialog", "showPic", "path", "", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface View extends IView {
        void hiddenNewDialog();

        void showNewDialog();

        void showPic(@NotNull String str);
    }
}
