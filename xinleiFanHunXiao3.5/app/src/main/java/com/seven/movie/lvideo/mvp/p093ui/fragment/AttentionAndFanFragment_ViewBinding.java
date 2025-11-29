package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.C4717R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.AttentionAndFanFragment_ViewBinding */
/* loaded from: classes14.dex */
public class AttentionAndFanFragment_ViewBinding implements Unbinder {
    private AttentionAndFanFragment target;

    @UiThread
    public AttentionAndFanFragment_ViewBinding(AttentionAndFanFragment attentionAndFanFragment, View view) {
        this.target = attentionAndFanFragment;
        attentionAndFanFragment.stAttentionFan = (SmartTabLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.st_attention_fan, "field 'stAttentionFan'", SmartTabLayout.class);
        attentionAndFanFragment.vpUserList = (ViewPager) Utils.findRequiredViewAsType(view, C4717R.C4722id.vp_user_list, "field 'vpUserList'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        AttentionAndFanFragment attentionAndFanFragment = this.target;
        if (attentionAndFanFragment != null) {
            this.target = null;
            attentionAndFanFragment.stAttentionFan = null;
            attentionAndFanFragment.vpUserList = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
