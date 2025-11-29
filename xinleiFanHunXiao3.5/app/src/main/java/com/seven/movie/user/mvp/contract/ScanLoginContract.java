package com.seven.movie.user.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/ScanLoginContract;", "", ExifInterface.TAG_MODEL, "View", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public interface ScanLoginContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/ScanLoginContract$Model;", "Lcom/jess/arms/mvp/IModel;", "upVideoLoginTokenBind", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "token", "", "action", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<Object>> upVideoLoginTokenBind(@NotNull String str, int i);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\bH&¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/user/mvp/contract/ScanLoginContract$View;", "Lcom/jess/arms/mvp/IView;", "clearAndRest", "", "decodeFinish", "brand", "", "token", "", "finish", "loginSuccess", "isLogin", "", "startWithWeb", "url", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public interface View extends IView {
        void clearAndRest();

        void decodeFinish(int i, @NotNull String str);

        void finish();

        void loginSuccess(boolean z);

        void startWithWeb(@NotNull String str);
    }
}
