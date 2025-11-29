package com.one.cucumber.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes4.dex */
public class AvatarImageView extends RelativeLayout {

    /* renamed from: a */
    private CircleImageView f36946a;

    public AvatarImageView(Context context) {
        super(context);
    }

    public AvatarImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m35604a();
    }

    /* renamed from: a */
    private void m35604a() {
        this.f36946a = new CircleImageView(getContext());
        this.f36946a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
    }
}
