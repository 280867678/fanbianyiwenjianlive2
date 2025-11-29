package com.tencent.qcloud.tim.uikit.component.face;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.qcloud.tim.uikit.C4267R;

/* loaded from: classes.dex */
public class FaceGroupIcon extends RelativeLayout {
    private ImageView faceTabIcon;

    public FaceGroupIcon(Context context) {
        super(context);
        init();
    }

    public FaceGroupIcon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public FaceGroupIcon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(C4267R.C4270layout.face_group_icon, this);
        this.faceTabIcon = (ImageView) findViewById(C4267R.C4269id.face_group_tab_icon);
    }

    public void setFaceTabIcon(Bitmap bitmap) {
        this.faceTabIcon.setImageBitmap(bitmap);
    }
}
