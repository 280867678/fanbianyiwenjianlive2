package com.seven.movie.dialog.view;

import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnKeyListener;
import androidx.core.app.NotificationCompat;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.widget.KeyBoardView;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/dialog/view/RecyclingView$BackPressNewListener;", "Landroid/view/View$OnKeyListener;", "(Lcom/seven/movie/dialog/view/RecyclingView;)V", "onKey", "", "v", "Landroid/view/View;", "keyCode", "", "event", "Landroid/view/KeyEvent;", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RecyclingView$BackPressNewListener implements OnKeyListener {
    final /* synthetic */ RecyclingView this$0;

    public RecyclingView$BackPressNewListener(RecyclingView recyclingView) {
        this.this$0 = recyclingView;
    }

    public boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (i != 4 || keyEvent.getAction() != 1) {
            return null;
        }
        view = this.this$0.popupInfo.isDismissOnBackPressed;
        Intrinsics.checkNotNullExpressionValue(view, "popupInfo.isDismissOnBackPressed");
        if (view.booleanValue() != null) {
            view = this.this$0.popupInfo.xPopupCallback;
            if (view == null || view.onBackPressed() == null) {
                KeyBoardView keyBoardView = (KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView);
                keyEvent = "kvView";
                Intrinsics.checkNotNullExpressionValue(keyBoardView, keyEvent);
                if (keyBoardView.getVisibility() == null) {
                    AnimationUtil.startBottomToGone((KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView));
                    keyBoardView = (KeyBoardView) this.this$0._$_findCachedViewById(R.id.kvView);
                    Intrinsics.checkNotNullExpressionValue(keyBoardView, keyEvent);
                    keyBoardView.setVisibility(8);
                } else {
                    RecyclingView.access$dismissOrHideSoftInput(this.this$0);
                }
            }
        }
        return true;
    }
}
