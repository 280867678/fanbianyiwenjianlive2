package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.support.p002v4.app.NotificationCompat;
import android.view.MotionEvent;
import android.view.View;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.thirdpart.emotion.EmotionEditText;
import com.one.tomato.utils.DBUtil;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initKeyboard$2 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$initKeyboard$2 implements View.OnTouchListener {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$initKeyboard$2(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.checkExpressionValueIsNotNull(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 0) {
            LoginInfo loginInfo = DBUtil.getLoginInfo();
            Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
            if (!loginInfo.isLogin()) {
                LoginActivity.Companion companion = LoginActivity.Companion;
                Context context = this.this$0.getMContext();
                if (context != null) {
                    companion.startActivity(context);
                    return true;
                }
                Intrinsics.throwNpe();
                throw null;
            }
        }
        EmotionEditText et_input = this.this$0.getEt_input();
        if (et_input != null) {
            et_input.setFocusable(true);
        }
        EmotionEditText et_input2 = this.this$0.getEt_input();
        if (et_input2 == null) {
            return false;
        }
        et_input2.setFocusableInTouchMode(true);
        return false;
    }
}
