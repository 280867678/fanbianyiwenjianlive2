package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0001H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0001X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$PlayerModelProxyImpl;", "Lcom/seven/movie/player/mvp/ui/widget/player/IPlayerModelProxy;", "(Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;)V", "columnModel", "detailModel", "changeUiToError", "", "getProxy", "initNormalState", "onFullScreen", "setViewShowState", "view", "Landroid/view/View;", "visibility", "", "syncState", "updateStartImage", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpPlayerVideoView$PlayerModelProxyImpl implements IPlayerModelProxy {
    private IPlayerModelProxy columnModel;
    private IPlayerModelProxy detailModel;
    final /* synthetic */ UpPlayerVideoView this$0;

    public UpPlayerVideoView$PlayerModelProxyImpl(UpPlayerVideoView upPlayerVideoView) {
        this.this$0 = upPlayerVideoView;
        this.detailModel = new UpPlayerVideoView$DetailModelProxyImpl(upPlayerVideoView);
        this.columnModel = new UpPlayerVideoView$ColumnModelProxyImpl(upPlayerVideoView);
    }

    private final IPlayerModelProxy getProxy() {
        int access$getPlayerModel$p = UpPlayerVideoView.access$getPlayerModel$p(this.this$0);
        if (access$getPlayerModel$p == 1) {
            return this.detailModel;
        }
        if (access$getPlayerModel$p != 2) {
            return this.columnModel;
        }
        return this.columnModel;
    }

    public void initNormalState() {
        getProxy().initNormalState();
    }

    public void onFullScreen() {
        getProxy().onFullScreen();
    }

    public void setViewShowState(@NotNull View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        getProxy().setViewShowState(view, i);
    }

    public void changeUiToError() {
        getProxy().changeUiToError();
    }

    public void updateStartImage() {
        getProxy().updateStartImage();
    }

    public void syncState() {
        getProxy().syncState();
    }
}
