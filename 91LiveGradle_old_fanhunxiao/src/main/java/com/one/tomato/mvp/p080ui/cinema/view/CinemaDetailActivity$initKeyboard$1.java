package com.one.tomato.mvp.p080ui.cinema.view;

import android.text.Editable;
import android.text.TextUtils;
import com.one.tomato.R$id;
import com.one.tomato.thirdpart.emotion.EmotionEditText;
import com.one.tomato.thirdpart.emotion.EmotionUtil;
import com.one.tomato.thirdpart.emotion.PostKeyboard;
import com.p093sj.emoji.EmojiBean;
import p123sj.keyboard.data.EmoticonEntity;
import p123sj.keyboard.interfaces.EmoticonClickListener;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$initKeyboard$1 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$initKeyboard$1 implements EmoticonClickListener<Object> {
    final /* synthetic */ CinemaDetailActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaDetailActivity$initKeyboard$1(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    @Override // p123sj.keyboard.interfaces.EmoticonClickListener
    public void onEmoticonClick(Object obj, int i, boolean z) {
        String str;
        Editable editable = null;
        EmotionEditText emotionEditText = null;
        if (z) {
            PostKeyboard postKeyboard = (PostKeyboard) this.this$0._$_findCachedViewById(R$id.post_keyboard);
            if (postKeyboard != null) {
                emotionEditText = postKeyboard.getEtChat();
            }
            EmotionUtil.delClick(emotionEditText);
        } else if (obj != null) {
            if (obj instanceof EmojiBean) {
                str = ((EmojiBean) obj).emoji;
            } else {
                str = obj instanceof EmoticonEntity ? ((EmoticonEntity) obj).getContent() : null;
            }
            if (!TextUtils.isEmpty(str)) {
                EmotionEditText et_input = this.this$0.getEt_input();
                int selectionStart = et_input != null ? et_input.getSelectionStart() : 0;
                EmotionEditText et_input2 = this.this$0.getEt_input();
                if (et_input2 != null) {
                    editable = et_input2.getText();
                }
                if (editable != null) {
                    editable.insert(selectionStart, str);
                }
            }
        }
    }
}
