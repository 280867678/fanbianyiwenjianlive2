package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.widget.MyPromotionView;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.MyNewFragment_ViewBinding */
/* loaded from: classes6.dex */
public class MyNewFragment_ViewBinding implements Unbinder {
    private MyNewFragment target;

    @UiThread
    public MyNewFragment_ViewBinding(MyNewFragment myNewFragment, View view) {
        this.target = myNewFragment;
        myNewFragment.rlSet = (RelativeLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.rl_set, "field 'rlSet'", RelativeLayout.class);
        myNewFragment.itvUserMessage = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.itv_user_message, "field 'itvUserMessage'", ImageView.class);
        myNewFragment.ivRedPoint = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.iv_red_point, "field 'ivRedPoint'", ImageView.class);
        myNewFragment.ivUserChat = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.iv_user_chat, "field 'ivUserChat'", ImageView.class);
        myNewFragment.vLine = Utils.findRequiredView(view, C5749R.C5754id.v_line, "field 'vLine'");
        myNewFragment.stRefresh = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.st_refresh, "field 'stRefresh'", SmartRefreshLayout.class);
        myNewFragment.tvTitle = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_title, "field 'tvTitle'", TextView.class);
        myNewFragment.ivScan = (ImageView) Utils.findRequiredViewAsType(view, C5749R.C5754id.iv_scan, "field 'ivScan'", ImageView.class);
        myNewFragment.rlTitle = (RelativeLayout) Utils.findRequiredViewAsType(view, C5749R.C5754id.rl_title, "field 'rlTitle'", RelativeLayout.class);
        myNewFragment.tvChatRedPoint = (TextView) Utils.findRequiredViewAsType(view, C5749R.C5754id.tv_chat_red_point, "field 'tvChatRedPoint'", TextView.class);
        myNewFragment.mPromotion = (MyPromotionView) Utils.findRequiredViewAsType(view, C5749R.C5754id.mp_promotion, "field 'mPromotion'", MyPromotionView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MyNewFragment myNewFragment = this.target;
        if (myNewFragment != null) {
            this.target = null;
            myNewFragment.rlSet = null;
            myNewFragment.itvUserMessage = null;
            myNewFragment.ivRedPoint = null;
            myNewFragment.ivUserChat = null;
            myNewFragment.vLine = null;
            myNewFragment.stRefresh = null;
            myNewFragment.tvTitle = null;
            myNewFragment.ivScan = null;
            myNewFragment.rlTitle = null;
            myNewFragment.tvChatRedPoint = null;
            myNewFragment.mPromotion = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
