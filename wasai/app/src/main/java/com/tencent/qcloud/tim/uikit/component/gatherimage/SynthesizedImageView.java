package com.tencent.qcloud.tim.uikit.component.gatherimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import com.tencent.qcloud.tim.uikit.C4267R;
import java.util.List;

/* loaded from: classes.dex */
public class SynthesizedImageView extends ShadeImageView {
    TeamHeadSynthesizer teamHeadSynthesizer;
    int imageSize = 100;
    int synthesizedBg = Color.parseColor("#cfd3d8");
    int defaultImageResId = 0;
    int imageGap = 6;

    public SynthesizedImageView(Context context) {
        super(context);
        init(context);
    }

    public SynthesizedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initAttrs(attributeSet);
        init(context);
    }

    public SynthesizedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initAttrs(attributeSet);
        init(context);
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4267R.styleable.SynthesizedImageView);
        if (obtainStyledAttributes != null) {
            this.synthesizedBg = obtainStyledAttributes.getColor(C4267R.styleable.SynthesizedImageView_synthesized_image_bg, this.synthesizedBg);
            this.defaultImageResId = obtainStyledAttributes.getResourceId(C4267R.styleable.SynthesizedImageView_synthesized_default_image, this.defaultImageResId);
            this.imageSize = obtainStyledAttributes.getDimensionPixelSize(C4267R.styleable.SynthesizedImageView_synthesized_image_size, this.imageSize);
            this.imageGap = obtainStyledAttributes.getDimensionPixelSize(C4267R.styleable.SynthesizedImageView_synthesized_image_gap, this.imageGap);
            obtainStyledAttributes.recycle();
        }
    }

    private void init(Context context) {
        this.teamHeadSynthesizer = new TeamHeadSynthesizer(context, this);
        TeamHeadSynthesizer teamHeadSynthesizer = this.teamHeadSynthesizer;
        int i = this.imageSize;
        teamHeadSynthesizer.setMaxWidthHeight(i, i);
        this.teamHeadSynthesizer.setDefaultImage(this.defaultImageResId);
        this.teamHeadSynthesizer.setBgColor(this.synthesizedBg);
        this.teamHeadSynthesizer.setGap(this.imageGap);
    }

    public SynthesizedImageView displayImage(List<Object> list) {
        this.teamHeadSynthesizer.getMultiImageData().setImageUrls(list);
        return this;
    }

    public SynthesizedImageView defaultImage(int i) {
        this.teamHeadSynthesizer.setDefaultImage(i);
        return this;
    }

    public SynthesizedImageView synthesizedWidthHeight(int i, int i2) {
        this.teamHeadSynthesizer.setMaxWidthHeight(i, i2);
        return this;
    }

    public void setImageId(String str) {
        this.teamHeadSynthesizer.setImageId(str);
    }

    public void load() {
        this.teamHeadSynthesizer.load();
    }
}
