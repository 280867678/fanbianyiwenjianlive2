package com.seven.movie.dialog.view;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.util.StringUtils;
import com.hjq.xtoast.XToast;
import com.seven.movie.commonservice.p071im.bean.NoticeInfo;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class NoticeToastView {
    private Activity context;
    private ImageView ivIcon;
    private int lastX;
    private int lastY;
    private LinearLayout mLinearLayout;
    private XToast.OnTouchListener mOnTouchListener;
    private NoticeInfo noticeInfo;
    private View.OnClickListener onClickListener;
    private TextView textView;
    private TextView tvContent;
    private XToast xToast;

    public NoticeToastView(Activity activity, NoticeInfo noticeInfo) {
        this.context = activity;
        this.noticeInfo = noticeInfo;
        View inflate = LayoutInflater.from(activity).inflate(C4417R.C4424layout.m_notice_view, (ViewGroup) null);
        this.textView = (TextView) inflate.findViewById(C4417R.C4422id.tv_name);
        this.tvContent = (TextView) inflate.findViewById(C4417R.C4422id.tv_content);
        this.mLinearLayout = (LinearLayout) inflate.findViewById(C4417R.C4422id.ll_layout);
        this.ivIcon = (ImageView) inflate.findViewById(C4417R.C4422id.iv_icon);
        this.textView.setText(StringUtils.emptyString(noticeInfo.getName()));
        this.tvContent.setText(StringUtils.emptyString(noticeInfo.getContent()));
        this.ivIcon.setImageResource(noticeInfo.getIcon());
        initLisetener();
        this.xToast = new XToast(activity).setDuration(6000).setView(inflate).setAnimStyle(C4417R.C4425style.notice_animation).setGravity(48).setOnClickListener(new XToast.OnClickListener<View>() { // from class: com.seven.movie.dialog.view.NoticeToastView.1
            @Override // com.hjq.xtoast.XToast.OnClickListener
            public void onClick(XToast<?> xToast, View view) {
                if (NoticeToastView.this.onClickListener != null) {
                    NoticeToastView.this.onClickListener.onClick(view);
                }
                NoticeToastView.this.hiddenToast();
            }
        }).setOnTouchListener(this.mOnTouchListener);
    }

    public void show() {
        this.xToast.show();
    }

    public void hiddenToast() {
        this.xToast.cancel();
    }

    public void initLisetener() {
        this.mOnTouchListener = new XToast.OnTouchListener() { // from class: com.seven.movie.dialog.view.NoticeToastView.2
            @Override // com.hjq.xtoast.XToast.OnTouchListener
            public boolean onTouch(XToast xToast, View view, MotionEvent motionEvent) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                int action = motionEvent.getAction();
                if (action == 0) {
                    NoticeToastView.this.lastX = x;
                    NoticeToastView.this.lastY = y;
                } else if (action == 2) {
                    int unused = NoticeToastView.this.lastX;
                    if (Math.abs(y - NoticeToastView.this.lastY) > 50) {
                        NoticeToastView.this.lastX = 0;
                        NoticeToastView.this.lastY = 0;
                        NoticeToastView.this.xToast.cancel();
                    }
                }
                return false;
            }
        };
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
}
