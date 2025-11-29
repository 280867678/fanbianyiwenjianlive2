package com.slzhibo.library.p115ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.p115ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.YYLinkSmallWindow */
/* loaded from: classes11.dex */
public class YYLinkSmallWindow extends RelativeLayout {
    private ImageView ivAvatar;
    private ImageView ivMicIcon;
    private MicVoiceView micVoiceView;
    private TextView tvLinkStatus;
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
        RelativeLayout.inflate(getContext(), C6128R.C6135layout.fq_layout_yy_link_small_window, this);
        setBackground(ContextCompat.getDrawable(getContext(), C6128R.C6132drawable.fq_yy_shape_small_window_bg));
        this.micVoiceView = (MicVoiceView) findViewById(C6128R.C6133id.mic_view);
        this.ivAvatar = (ImageView) findViewById(C6128R.C6133id.iv_avatar);
        this.ivMicIcon = (ImageView) findViewById(C6128R.C6133id.iv_mic_icon);
        this.tvName = (TextView) findViewById(C6128R.C6133id.tv_nick_name);
        this.tvLinkStatus = (TextView) findViewById(C6128R.C6133id.tv_link_status);
    }

    public void show(String str, String str2, String str3) {
        GlideUtils.loadAvatar(getContext(), this.ivAvatar, str, C6128R.C6132drawable.fq_ic_placeholder_avatar_white);
        this.tvName.setText(StringUtils.formatStrLen(str2, 5));
        if (!TextUtils.isEmpty(str3)) {
            this.tvLinkStatus.setText(str3);
        }
    }

    public void startMicAnim() {
        this.micVoiceView.start();
    }

    public void stopMicAnim() {
        this.micVoiceView.stop();
    }

    public void muteMic(boolean z) {
        GlideUtils.loadImage(getContext(), this.ivMicIcon, z ? C6128R.C6132drawable.fq_ic_yy_link_mute : C6128R.C6132drawable.fq_ic_yy_link_mute_cancel);
    }
}
