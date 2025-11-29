package com.niming.weipa.share;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class ShareItemView extends RelativeLayout implements View.OnClickListener {
    private Context context;
    private SHARE_MEDIA data;
    private int icon;
    private ImageView ivIcon;
    ShareItemViewListener shareItemViewListener;
    private TextView tvName;

    /* loaded from: classes2.dex */
    public interface ShareItemViewListener {
        void clickCell(View view, SHARE_MEDIA share_media);
    }

    public ShareItemView(Context context) {
        this(context, null);
    }

    public ShareItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShareItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
        initView();
    }

    private void initView() {
        LayoutInflater.from(this.context).inflate(R.layout.view_item_share, this);
        this.ivIcon = (ImageView) findViewById(R.id.iv_icon);
        this.tvName = (TextView) findViewById(R.id.tv_name);
        setOnClickListener(this);
    }

    public void setData(SHARE_MEDIA share_media) {
        this.data = share_media;
        update();
    }

    private void update() {
        switch (this.data) {
            case QQ:
                this.icon = R.drawable.share_qq;
                this.tvName.setText("QQ");
                break;
            case QZONE:
                this.icon = R.drawable.umeng_socialize_qzone;
                this.tvName.setText("QQZone");
                break;
            case WEIXIN:
                this.icon = R.drawable.share_weixin;
                this.tvName.setText("微信");
                break;
            case WEIXIN_CIRCLE:
                this.icon = R.drawable.share_weicin_circle;
                this.tvName.setText("朋友圈");
                break;
            case SINA:
                this.icon = R.drawable.share_sina;
                this.tvName.setText("微博");
                break;
            case OTHER:
                this.icon = R.drawable.share_other;
                this.tvName.setText("更多");
                break;
        }
        ImageLoaderUtils.m11508b(this.context, this.icon, this.ivIcon);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ShareItemViewListener shareItemViewListener = this.shareItemViewListener;
        if (shareItemViewListener != null) {
            shareItemViewListener.clickCell(view, this.data);
        }
    }

    public void setShareItemViewListener(ShareItemViewListener shareItemViewListener) {
        this.shareItemViewListener = shareItemViewListener;
    }
}
