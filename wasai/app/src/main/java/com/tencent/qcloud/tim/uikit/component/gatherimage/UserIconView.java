package com.tencent.qcloud.tim.uikit.component.gatherimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import java.util.List;

/* loaded from: classes.dex */
public class UserIconView extends RelativeLayout {
    private int mDefaultImageResId;
    private DynamicChatUserIconView mDynamicView;
    private int mIconRadius;
    private SynthesizedImageView mIconView;

    public UserIconView(Context context) {
        super(context);
        init(null);
    }

    public UserIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public UserIconView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet);
    }

    public void setDynamicChatIconView(DynamicChatUserIconView dynamicChatUserIconView) {
        this.mDynamicView = dynamicChatUserIconView;
        this.mDynamicView.setLayout(this);
        this.mDynamicView.setMainViewId(C4267R.C4269id.profile_icon_group);
        if (this.mDynamicView.getIconRadius() >= 0) {
            this.mIconView.setRadius(this.mDynamicView.getIconRadius());
        }
    }

    public void invokeInformation(MessageInfo messageInfo) {
        this.mIconView.load();
        DynamicChatUserIconView dynamicChatUserIconView = this.mDynamicView;
        if (dynamicChatUserIconView != null) {
            dynamicChatUserIconView.parseInformation(messageInfo);
        }
    }

    private void init(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes;
        inflate(getContext(), C4267R.C4270layout.profile_icon_view, this);
        if (!(attributeSet == null || (obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4267R.styleable.UserIconView)) == null)) {
            this.mDefaultImageResId = obtainStyledAttributes.getResourceId(C4267R.styleable.UserIconView_default_image, this.mDefaultImageResId);
            this.mIconRadius = obtainStyledAttributes.getDimensionPixelSize(C4267R.styleable.UserIconView_image_radius, this.mIconRadius);
            obtainStyledAttributes.recycle();
        }
        this.mIconView = (SynthesizedImageView) findViewById(C4267R.C4269id.profile_icon);
        this.mIconView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int i = this.mDefaultImageResId;
        if (i > 0) {
            this.mIconView.defaultImage(i);
        }
        int i2 = this.mIconRadius;
        if (i2 > 0) {
            this.mIconView.setRadius(i2);
        }
    }

    public void setDefaultImageResId(int i) {
        this.mDefaultImageResId = i;
        this.mIconView.defaultImage(i);
    }

    public void setRadius(int i) {
        this.mIconRadius = i;
        this.mIconView.setRadius(this.mIconRadius);
    }

    public void setIconUrls(List<Object> list) {
        this.mIconView.displayImage(list).load();
    }
}
