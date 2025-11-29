package com.wasai.apk.p436j;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.p416ut.device.AidConstants;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.socket.domain.ReceiveFloatingBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.j.i */
/* loaded from: classes2.dex */
public class FloatingManagerOne {

    /* renamed from: a */
    private static List<ReceiveFloatingBean> f23065a = new ArrayList();

    /* renamed from: b */
    private static boolean f23066b = false;

    /* renamed from: a */
    public static void m3858a() {
        f23065a.clear();
    }

    /* renamed from: a */
    public static void m3857a(Activity activity, ReceiveFloatingBean receiveFloatingBean) {
        if (activity != null) {
            f23065a.add(receiveFloatingBean);
            if (!f23066b) {
                m3853c(activity, receiveFloatingBean);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m3853c(final Activity activity, final ReceiveFloatingBean receiveFloatingBean) {
        final ViewGroup viewGroup;
        if (activity != null && (viewGroup = (ViewGroup) activity.findViewById(R.id.float_gift_fl)) != null) {
            if (!TextUtils.isEmpty(receiveFloatingBean.t_id)) {
                try {
                    if (Integer.parseInt(receiveFloatingBean.t_id) > 0) {
                        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.j.i.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                ActorUserInfoActivity.start(activity, Integer.parseInt(receiveFloatingBean.t_id));
                            }
                        });
                    }
                } catch (Exception unused) {
                }
            }
            viewGroup.setVisibility(0);
            f23066b = true;
            View childAt = viewGroup.getChildAt(0);
            View findViewById = viewGroup.findViewById(R.id.gift_bg_view);
            TextView textView = (TextView) viewGroup.findViewById(R.id.receiver_tv);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.center_tv);
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.right_iv);
            imageView.setVisibility(4);
            ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.gift_head_iv);
            ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.gift_iv);
            ImageLoadHelper.m4391b(imageView2.getContext(), receiveFloatingBean.t_handImg, imageView2, 60, 60);
            ((TextView) viewGroup.findViewById(R.id.user_tv)).setText(receiveFloatingBean.t_nickName);
            switch (receiveFloatingBean.sendType) {
                case 1:
                    findViewById.setBackgroundResource(R.drawable.floating_vip_bg);
                    imageView.setImageResource(R.drawable.floating_vip);
                    imageView.setVisibility(0);
                    textView.setText(R.string.floating_vip);
                    textView2.setText("|");
                    textView2.setTextColor(-1);
                    imageView3.setVisibility(8);
                    break;
                case 2:
                    findViewById.setBackgroundResource(R.drawable.floating_charge_bg);
                    imageView.setImageResource(R.drawable.floating_gold);
                    imageView.setVisibility(0);
                    String string = textView.getContext().getString(R.string.floating_charge);
                    textView.setText(String.format(string, receiveFloatingBean.recharge + ""));
                    textView2.setText("|");
                    textView2.setTextColor(-1);
                    imageView3.setVisibility(8);
                    break;
                case 3:
                    findViewById.setBackgroundResource(R.drawable.floating_gift_bg);
                    textView2.setText(R.string.floating_send);
                    textView2.setTextColor(textView2.getResources().getColor(R.color.yellow_f9fb44));
                    textView.setText(receiveFloatingBean.t_cover_nickName);
                    imageView3.setVisibility(0);
                    ImageLoadHelper.m4395a(imageView3.getContext(), receiveFloatingBean.t_gift_still_url, imageView3, 100, 100);
                    break;
                case 4:
                    findViewById.setBackgroundResource(R.drawable.floating_notice_bg);
                    textView2.setText(receiveFloatingBean.content);
                    textView2.setTextColor(textView2.getResources().getColor(R.color.white));
                    imageView3.setVisibility(8);
                    ImageLoadHelper.m4398a(imageView3.getContext(), (int) R.drawable.icon_navigation_home_selected, imageView2);
                    break;
            }
            int b = ScreenUtils.m10269b(AppManager.m4489h());
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationX", b, 0.0f);
            ofFloat.setDuration(500L);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, "translationX", 0.0f, 0.0f);
            if (receiveFloatingBean.sendType != 4 || receiveFloatingBean == null || TextUtils.isEmpty(receiveFloatingBean.duration)) {
                ofFloat2.setDuration(2000L);
            } else {
                ofFloat2.setDuration(Integer.parseInt(receiveFloatingBean.duration) * AidConstants.EVENT_REQUEST_STARTED);
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt, "translationX", 0.0f, -b);
            ofFloat3.setDuration(500L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(ofFloat, ofFloat2, ofFloat3);
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.wasai.apk.j.i.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewGroup.setVisibility(8);
                    FloatingManagerOne.f23065a.remove(receiveFloatingBean);
                    boolean unused2 = FloatingManagerOne.f23066b = false;
                    if (FloatingManagerOne.f23065a.size() > 0) {
                        FloatingManagerOne.m3853c(activity, (ReceiveFloatingBean) FloatingManagerOne.f23065a.get(0));
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    boolean unused2 = FloatingManagerOne.f23066b = false;
                }
            });
            animatorSet.start();
        }
    }
}
