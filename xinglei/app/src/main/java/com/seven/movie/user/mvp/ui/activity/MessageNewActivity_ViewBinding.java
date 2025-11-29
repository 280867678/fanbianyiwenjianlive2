package com.seven.movie.user.mvp.ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.user.R;

/* loaded from: classes6.dex */
public class MessageNewActivity_ViewBinding implements Unbinder {
    private MessageNewActivity target;

    @UiThread
    public MessageNewActivity_ViewBinding(MessageNewActivity messageNewActivity) {
        this(messageNewActivity, messageNewActivity.getWindow().getDecorView());
    }

    @UiThread
    public MessageNewActivity_ViewBinding(MessageNewActivity messageNewActivity, View view) {
        this.target = messageNewActivity;
        messageNewActivity.viewpagertab = (SmartTabLayout) Utils.findRequiredViewAsType(view, R.id.viewpagertab, "field 'viewpagertab'", SmartTabLayout.class);
        messageNewActivity.viewpagerCollection = (ViewPager) Utils.findRequiredViewAsType(view, R.id.viewpager_collection, "field 'viewpagerCollection'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MessageNewActivity messageNewActivity = this.target;
        if (messageNewActivity != null) {
            this.target = null;
            messageNewActivity.viewpagertab = null;
            messageNewActivity.viewpagerCollection = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
