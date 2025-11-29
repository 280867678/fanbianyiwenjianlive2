package com.seven.movie.dialog.view;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.hjq.xtoast.XToast;
import com.hjq.xtoast.XToast.OnTouchListener;
import com.seven.movie.commonservice.im.bean.NoticeInfo;
import com.seven.movie.dialog.R;

public class NoticeToastView {
    private Activity context;
    private ImageView ivIcon;
    private int lastX;
    private int lastY;
    private LinearLayout mLinearLayout;
    private OnTouchListener mOnTouchListener;
    private NoticeInfo noticeInfo;
    private OnClickListener onClickListener;
    private TextView textView;
    private TextView tvContent;
    private XToast xToast;

    public NoticeToastView(Activity activity, NoticeInfo noticeInfo) {
        this.context = activity;
        this.noticeInfo = noticeInfo;
        View inflate = LayoutInflater.from(activity).inflate(R.layout.m_notice_view, null);
        this.textView = (TextView) inflate.findViewById(R.id.tv_name);
        this.tvContent = (TextView) inflate.findViewById(R.id.tv_content);
        this.mLinearLayout = (LinearLayout) inflate.findViewById(R.id.ll_layout);
        this.ivIcon = (ImageView) inflate.findViewById(R.id.iv_icon);
        this.textView.setText(StringUtils.emptyString(noticeInfo.getName()));
        this.tvContent.setText(StringUtils.emptyString(noticeInfo.getContent()));
        this.ivIcon.setImageResource(noticeInfo.getIcon());
        initLisetener();
        this.xToast = new XToast(activity).setDuration(6000).setView(inflate).setAnimStyle(R.style.notice_animation).setGravity(48).setOnClickListener(new NoticeToastView$1(this)).setOnTouchListener(this.mOnTouchListener);
    }

    public void show() {
        this.xToast.show();
    }

    public void hiddenToast() {
        this.xToast.cancel();
    }

    public void initLisetener() {
        this.mOnTouchListener = new NoticeToastView$2(this);
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
}
