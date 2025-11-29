package com.wasai.apk.gift;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.wasai.apk.R;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.wasai.apk.gift.a */
/* loaded from: classes2.dex */
public class LPAnimationManager {

    /* renamed from: a */
    private static Animation f22979a;

    /* renamed from: b */
    private static Context f22980b;

    /* renamed from: c */
    private static Timer f22981c;

    /* renamed from: d */
    private static ArrayList<AnimMessage> f22982d = new ArrayList<>();

    /* renamed from: e */
    private static LinearLayout f22983e;

    /* renamed from: a */
    public static void m3996a(Context context) {
        f22980b = context;
        f22979a = AnimationUtils.loadAnimation(context, R.anim.lp_gift_out);
    }

    /* renamed from: a */
    public static void m3995a(LinearLayout linearLayout) {
        if (linearLayout != null && linearLayout.getOrientation() != 0) {
            f22983e = linearLayout;
        }
    }

    /* renamed from: a */
    public static void m3994a(AnimMessage animMessage) {
        if (animMessage != null) {
            f22982d.add(animMessage);
            if (f22981c == null && f22983e != null && f22980b != null) {
                m3982g();
            }
        }
    }

    /* renamed from: c */
    private static View m3988c(AnimMessage animMessage) {
        return new LPGiftView(f22980b, animMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m3991b(final int i) {
        if (i < f22983e.getChildCount()) {
            final View childAt = f22983e.getChildAt(i);
            f22979a.setAnimationListener(new Animation.AnimationListener() { // from class: com.wasai.apk.gift.a.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    new Handler().post(new Runnable() { // from class: com.wasai.apk.gift.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            LPAnimationManager.f22983e.removeViewAt(i);
                        }
                    });
                    if (LPAnimationManager.f22982d.size() == 0 && LPAnimationManager.f22983e.getChildCount() == 0 && LPAnimationManager.f22981c != null) {
                        LPAnimationManager.f22981c.cancel();
                        Timer unused = LPAnimationManager.f22981c = null;
                    }
                }
            });
            ((Activity) f22980b).runOnUiThread(new Runnable() { // from class: com.wasai.apk.gift.a.2
                @Override // java.lang.Runnable
                public void run() {
                    childAt.startAnimation(LPAnimationManager.f22979a);
                }
            });
        }
    }

    /* renamed from: g */
    private static void m3982g() {
        f22981c = new Timer();
        f22981c.schedule(new TimerTask() { // from class: com.wasai.apk.gift.a.3
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int childCount = LPAnimationManager.f22983e.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (System.currentTimeMillis() - ((AnimMessage) LPAnimationManager.f22983e.getChildAt(i).getTag()).updateTime >= 3000) {
                        LPAnimationManager.m3991b(i);
                        return;
                    }
                }
                if (childCount < 3 && LPAnimationManager.f22982d.size() > 0) {
                    ((Activity) LPAnimationManager.f22980b).runOnUiThread(new Runnable() { // from class: com.wasai.apk.gift.a.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            LPAnimationManager.m3984e((AnimMessage) LPAnimationManager.f22982d.get(0));
                            LPAnimationManager.f22982d.remove(0);
                        }
                    });
                }
            }
        }, 0L, 1500L);
    }

    /* renamed from: d */
    private static View m3986d(AnimMessage animMessage) {
        for (int i = 0; i < f22983e.getChildCount(); i++) {
            AnimMessage animMessage2 = (AnimMessage) f22983e.getChildAt(i).getTag();
            if (animMessage2 != null && animMessage2.userName.equals(animMessage.userName) && animMessage2.giftName.equals(animMessage.giftName)) {
                return f22983e.getChildAt(i);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m3984e(AnimMessage animMessage) {
        View d = m3986d(animMessage);
        if (d == null) {
            f22983e.addView(m3988c(animMessage));
            f22983e.invalidate();
            return;
        }
        AnimMessage animMessage2 = (AnimMessage) d.getTag();
        animMessage2.giftNum += animMessage.giftNum;
        d.setTag(animMessage2);
        if (animMessage2.isComboAnimationOver) {
            MagicTextView magicTextView = (MagicTextView) d.findViewById(R.id.giftNum);
            magicTextView.setText(f22980b.getString(R.string.multi) + magicTextView.getTag());
            ((LPGiftView) d).m3980a(magicTextView);
        }
    }

    /* renamed from: a */
    public static void m3998a() {
        Timer timer = f22981c;
        if (timer != null) {
            timer.cancel();
            f22981c = null;
        }
        f22982d.clear();
        f22983e.removeAllViews();
        f22979a = null;
        f22980b = null;
    }
}
