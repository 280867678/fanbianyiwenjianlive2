package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.view.widget.MicVoiceView;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.view.custom.YYLinkSmallWindow */
/* loaded from: classes5.dex */
public class YYLinkSmallWindow extends RelativeLayout {
    private ImageView ivAvatar;
    private ImageView ivMicIcon;
    private MicVoiceView micVoiceView;
    private TextView tvName;

    public YYLinkSmallWindow(Context context) {
        this(context, null);
    }

    public YYLinkSmallWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YYLinkSmallWindow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        inflate(getContext(), C14375R.C14379layout.fq_layout_yy_link_small_window, this);
        setBackground(ContextCompat.getDrawable(getContext(), C14375R.C14377drawable.fq_yy_shape_small_window_bg));
        this.micVoiceView = (MicVoiceView) findViewById(C14375R.C14378id.mic_view);
        this.ivAvatar = (ImageView) findViewById(C14375R.C14378id.iv_avatar);
        this.ivMicIcon = (ImageView) findViewById(C14375R.C14378id.iv_mic_icon);
        this.tvName = (TextView) findViewById(C14375R.C14378id.tv_nick_name);
    }

    public void show(String str, String str2) {
        GlideUtils.loadAvatar(getContext(), this.ivAvatar, str, C14375R.C14377drawable.fq_ic_placeholder_avatar_white);
        this.tvName.setText(StringUtils.formatStrLen(str2, 5));
    }

    public void startMicAnim() {
        this.micVoiceView.start();
    }

    public void stopMicAnim() {
        this.micVoiceView.stop();
    }

    public void muteMic(boolean z) {
        GlideUtils.loadImage(getContext(), this.ivMicIcon, z ? C14375R.C14377drawable.fq_ic_yy_link_mute : C14375R.C14377drawable.fq_ic_yy_link_mute_cancel);
    }
}
