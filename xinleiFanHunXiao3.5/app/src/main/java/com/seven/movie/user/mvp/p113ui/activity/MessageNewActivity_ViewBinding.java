package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MessageNewActivity_ViewBinding */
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
        messageNewActivity.viewpagertab = (SmartTabLayout) Utils.findRequiredViewAsType(view, C5753R.C5758id.viewpagertab, "field 'viewpagertab'", SmartTabLayout.class);
        messageNewActivity.viewpagerCollection = (ViewPager) Utils.findRequiredViewAsType(view, C5753R.C5758id.viewpager_collection, "field 'viewpagerCollection'", ViewPager.class);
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
