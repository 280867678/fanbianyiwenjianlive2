package com.bilibili.boxing_impl.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.bilibili.boxing.d;
import com.bilibili.boxing.g.b;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.bilibili.boxing_impl.R;
import com.bilibili.boxing_impl.c;

/* loaded from: classes.dex */
public class MediaItemLayout extends FrameLayout {
    private static final int t0 = 5242880;
    private ImageView o0;
    private View p0;
    private View q0;
    private ImageView r0;
    private a s0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum a {
        SMALL(100),
        NORMAL(180),
        LARGE(320);
        
        int value;

        a(int i) {
            this.value = i;
        }

        public int a() {
            return this.value;
        }
    }

    public MediaItemLayout(Context context) {
        this(context, null, 0);
    }

    private a a(Context context) {
        int i = context.getResources().getConfiguration().screenLayout & 15;
        if (i == 1) {
            return a.SMALL;
        }
        if (i == 2) {
            return a.NORMAL;
        }
        if (i != 3) {
            return a.NORMAL;
        }
        return a.LARGE;
    }

    private void setCover(@NonNull String str) {
        if (this.r0 != null && !TextUtils.isEmpty(str)) {
            this.r0.setTag(R.string.boxing_app_name, str);
            d.c().a(this.r0, str, this.s0.a(), this.s0.a());
        }
    }

    private void setImageRect(Context context) {
        int c2 = c.c(context);
        int d2 = c.d(context);
        int dimensionPixelOffset = (c2 == 0 || d2 == 0) ? 100 : (d2 - (getResources().getDimensionPixelOffset(R.dimen.boxing_media_margin) * 4)) / 3;
        this.r0.getLayoutParams().width = dimensionPixelOffset;
        this.r0.getLayoutParams().height = dimensionPixelOffset;
        this.q0.getLayoutParams().width = dimensionPixelOffset;
        this.q0.getLayoutParams().height = dimensionPixelOffset;
    }

    public void setChecked(boolean z) {
        if (z) {
            this.q0.setVisibility(0);
            this.o0.setImageDrawable(getResources().getDrawable(com.bilibili.boxing_impl.a.b()));
            return;
        }
        this.q0.setVisibility(8);
        this.o0.setImageDrawable(getResources().getDrawable(com.bilibili.boxing_impl.a.c()));
    }

    public void setImageRes(@DrawableRes int i) {
        ImageView imageView = this.r0;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setMedia(BaseMedia baseMedia) {
        if (baseMedia instanceof ImageMedia) {
            this.p0.setVisibility(8);
            setCover(((ImageMedia) baseMedia).getThumbnailPath());
        } else if (baseMedia instanceof VideoMedia) {
            this.p0.setVisibility(0);
            VideoMedia videoMedia = (VideoMedia) baseMedia;
            TextView textView = (TextView) this.p0.findViewById(R.id.video_duration_txt);
            textView.setText(videoMedia.getDuration());
            textView.setCompoundDrawablesWithIntrinsicBounds(b.b().a().i(), 0, 0, 0);
            ((TextView) this.p0.findViewById(R.id.video_size_txt)).setText(videoMedia.getSizeByUnit());
            setCover(videoMedia.getPath());
        }
    }

    public MediaItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MediaItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_boxing_media_item, (ViewGroup) this, true);
        this.r0 = (ImageView) inflate.findViewById(R.id.media_item);
        this.o0 = (ImageView) inflate.findViewById(R.id.media_item_check);
        this.p0 = inflate.findViewById(R.id.video_layout);
        this.q0 = inflate.findViewById(R.id.media_font_layout);
        this.s0 = a(context);
        setImageRect(context);
    }
}
