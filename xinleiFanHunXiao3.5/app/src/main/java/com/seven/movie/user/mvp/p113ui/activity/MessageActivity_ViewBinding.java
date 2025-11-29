package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.user.C5753R;

/* renamed from: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding */
/* loaded from: classes6.dex */
public class MessageActivity_ViewBinding implements Unbinder {
    private MessageActivity target;
    private View view7f0b02cb;
    private View view7f0b02cd;
    private View view7f0b02d1;
    private View view7f0b02d4;
    private View view7f0b02db;
    private View view7f0b02e3;
    private View view7f0b02e5;

    @UiThread
    public MessageActivity_ViewBinding(MessageActivity messageActivity) {
        this(messageActivity, messageActivity.getWindow().getDecorView());
    }

    @UiThread
    public MessageActivity_ViewBinding(final MessageActivity messageActivity, View view) {
        this.target = messageActivity;
        messageActivity.vSysPoint = Utils.findRequiredView(view, C5753R.C5758id.v_sys_point, "field 'vSysPoint'");
        messageActivity.tvUserSys = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_sys, "field 'tvUserSys'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C5753R.C5758id.ll_user_sys, "field 'llUserSys' and method 'onViewClicked'");
        messageActivity.llUserSys = (LinearLayout) Utils.castView(findRequiredView, C5753R.C5758id.ll_user_sys, "field 'llUserSys'", LinearLayout.class);
        this.view7f0b02e5 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
        messageActivity.vFansPoint = Utils.findRequiredView(view, C5753R.C5758id.v_fans_point, "field 'vFansPoint'");
        messageActivity.tvUserFans = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_fans, "field 'tvUserFans'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_fans, "field 'llUserFans' and method 'onViewClicked'");
        messageActivity.llUserFans = (LinearLayout) Utils.castView(findRequiredView2, C5753R.C5758id.ll_user_fans, "field 'llUserFans'", LinearLayout.class);
        this.view7f0b02d4 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
        messageActivity.vLikePoint = Utils.findRequiredView(view, C5753R.C5758id.v_like_point, "field 'vLikePoint'");
        messageActivity.tvUserLike = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_like, "field 'tvUserLike'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_like, "field 'llUserLike' and method 'onViewClicked'");
        messageActivity.llUserLike = (LinearLayout) Utils.castView(findRequiredView3, C5753R.C5758id.ll_user_like, "field 'llUserLike'", LinearLayout.class);
        this.view7f0b02db = findRequiredView3;
        findRequiredView3.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.3
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
        messageActivity.tvCommentPoint = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_comment_point, "field 'tvCommentPoint'", TextView.class);
        messageActivity.tvUserComment = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_comment, "field 'tvUserComment'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_comment, "field 'llUserComment' and method 'onViewClicked'");
        messageActivity.llUserComment = (LinearLayout) Utils.castView(findRequiredView4, C5753R.C5758id.ll_user_comment, "field 'llUserComment'", LinearLayout.class);
        this.view7f0b02d1 = findRequiredView4;
        findRequiredView4.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.4
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
        messageActivity.vUserPoint = Utils.findRequiredView(view, C5753R.C5758id.v_user_point, "field 'vUserPoint'");
        messageActivity.tvUser = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user, "field 'tvUser'", TextView.class);
        View findRequiredView5 = Utils.findRequiredView(view, C5753R.C5758id.ll_user, "field 'llUser' and method 'onViewClicked'");
        messageActivity.llUser = (LinearLayout) Utils.castView(findRequiredView5, C5753R.C5758id.ll_user, "field 'llUser'", LinearLayout.class);
        this.view7f0b02cb = findRequiredView5;
        findRequiredView5.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.5
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
        messageActivity.vUserPointReward = Utils.findRequiredView(view, C5753R.C5758id.v_user_point_reward, "field 'vUserPointReward'");
        messageActivity.tvAmovie = (TextView) Utils.findRequiredViewAsType(view, C5753R.C5758id.tv_user_apply_movie, "field 'tvAmovie'", TextView.class);
        View findRequiredView6 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_apply_movie, "field 'llUserAmovie' and method 'onViewClicked'");
        messageActivity.llUserAmovie = (LinearLayout) Utils.castView(findRequiredView6, C5753R.C5758id.ll_user_apply_movie, "field 'llUserAmovie'", LinearLayout.class);
        this.view7f0b02cd = findRequiredView6;
        findRequiredView6.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.6
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
        messageActivity.vUserPointAmoive = Utils.findRequiredView(view, C5753R.C5758id.v_user_point_apply_movie, "field 'vUserPointAmoive'");
        View findRequiredView7 = Utils.findRequiredView(view, C5753R.C5758id.ll_user_reward, "method 'onViewClicked'");
        this.view7f0b02e3 = findRequiredView7;
        findRequiredView7.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageActivity_ViewBinding.7
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                messageActivity.onViewClicked(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MessageActivity messageActivity = this.target;
        if (messageActivity != null) {
            this.target = null;
            messageActivity.vSysPoint = null;
            messageActivity.tvUserSys = null;
            messageActivity.llUserSys = null;
            messageActivity.vFansPoint = null;
            messageActivity.tvUserFans = null;
            messageActivity.llUserFans = null;
            messageActivity.vLikePoint = null;
            messageActivity.tvUserLike = null;
            messageActivity.llUserLike = null;
            messageActivity.tvCommentPoint = null;
            messageActivity.tvUserComment = null;
            messageActivity.llUserComment = null;
            messageActivity.vUserPoint = null;
            messageActivity.tvUser = null;
            messageActivity.llUser = null;
            messageActivity.vUserPointReward = null;
            messageActivity.tvAmovie = null;
            messageActivity.llUserAmovie = null;
            messageActivity.vUserPointAmoive = null;
            this.view7f0b02e5.setOnClickListener(null);
            this.view7f0b02e5 = null;
            this.view7f0b02d4.setOnClickListener(null);
            this.view7f0b02d4 = null;
            this.view7f0b02db.setOnClickListener(null);
            this.view7f0b02db = null;
            this.view7f0b02d1.setOnClickListener(null);
            this.view7f0b02d1 = null;
            this.view7f0b02cb.setOnClickListener(null);
            this.view7f0b02cb = null;
            this.view7f0b02cd.setOnClickListener(null);
            this.view7f0b02cd = null;
            this.view7f0b02e3.setOnClickListener(null);
            this.view7f0b02e3 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
