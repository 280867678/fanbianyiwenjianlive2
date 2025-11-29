package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.KeyEvent;
import android.widget.TextView;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.one.tomato.R$id;
import com.one.tomato.thirdpart.emotion.PostKeyboard;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initKeyboard$3 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$initKeyboard$3 implements TextView.OnEditorActionListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$initKeyboard$3(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        CinemaDetailCommentFragment cinemaDetailCommentFragment = this.this$0.cinemaDetailCommentFragment;
        if (cinemaDetailCommentFragment != null) {
            cinemaDetailCommentFragment.sendComment(this.this$0.getEt_input(), (PostKeyboard) this.this$0._$_findCachedViewById(R$id.post_keyboard));
        }
        PreviewViewPager previewViewPager = (PreviewViewPager) this.this$0._$_findCachedViewById(R$id.viewpager);
        if (previewViewPager != null) {
            previewViewPager.setCurrentItem(1);
        }
        return true;
    }
}
