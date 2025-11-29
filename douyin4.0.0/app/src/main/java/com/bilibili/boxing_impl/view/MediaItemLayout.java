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
import com.bilibili.boxing.BoxingMediaLoader;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.bilibili.boxing_impl.BoxingResHelper;
import com.bilibili.boxing_impl.C1824R;
import com.bilibili.boxing_impl.WindowManagerHelper;

/* loaded from: classes.dex */
public class MediaItemLayout extends FrameLayout {

    /* renamed from: a */
    private static final int f12205a = 5242880;

    /* renamed from: b */
    private ImageView f12206b;

    /* renamed from: c */
    private View f12207c;

    /* renamed from: d */
    private View f12208d;

    /* renamed from: e */
    private ImageView f12209e;

    /* renamed from: f */
    private EnumC1856a f12210f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bilibili.boxing_impl.view.MediaItemLayout$a */
    /* loaded from: classes.dex */
    public enum EnumC1856a {
        SMALL(100),
        NORMAL(180),
        LARGE(320);
        
        int value;

        EnumC1856a(int i) {
            this.value = i;
        }

        /* renamed from: a */
        public int m31584a() {
            return this.value;
        }
    }

    public MediaItemLayout(Context context) {
        this(context, null, 0);
    }

    public MediaItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MediaItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(C1824R.C1827layout.layout_boxing_media_item, (ViewGroup) this, true);
        this.f12209e = (ImageView) inflate.findViewById(C1824R.C1826id.media_item);
        this.f12206b = (ImageView) inflate.findViewById(C1824R.C1826id.media_item_check);
        this.f12207c = inflate.findViewById(C1824R.C1826id.video_layout);
        this.f12208d = inflate.findViewById(C1824R.C1826id.media_font_layout);
        this.f12210f = m31585a(context);
        setImageRect(context);
    }

    private void setImageRect(Context context) {
        int a = WindowManagerHelper.m31681a(context);
        int b = WindowManagerHelper.m31680b(context);
        int dimensionPixelOffset = (a == 0 || b == 0) ? 100 : (b - (getResources().getDimensionPixelOffset(C1824R.dimen.boxing_media_margin) * 4)) / 3;
        this.f12209e.getLayoutParams().width = dimensionPixelOffset;
        this.f12209e.getLayoutParams().height = dimensionPixelOffset;
        this.f12208d.getLayoutParams().width = dimensionPixelOffset;
        this.f12208d.getLayoutParams().height = dimensionPixelOffset;
    }

    /* renamed from: a */
    private EnumC1856a m31585a(Context context) {
        switch (context.getResources().getConfiguration().screenLayout & 15) {
            case 1:
                return EnumC1856a.SMALL;
            case 2:
                return EnumC1856a.NORMAL;
            case 3:
                return EnumC1856a.LARGE;
            default:
                return EnumC1856a.NORMAL;
        }
    }

    public void setImageRes(@DrawableRes int i) {
        ImageView imageView = this.f12209e;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setMedia(BaseMedia baseMedia) {
        if (baseMedia instanceof ImageMedia) {
            this.f12207c.setVisibility(8);
            setCover(((ImageMedia) baseMedia).getThumbnailPath());
        } else if (baseMedia instanceof VideoMedia) {
            this.f12207c.setVisibility(0);
            VideoMedia videoMedia = (VideoMedia) baseMedia;
            TextView textView = (TextView) this.f12207c.findViewById(C1824R.C1826id.video_duration_txt);
            textView.setText(videoMedia.getDuration());
            textView.setCompoundDrawablesWithIntrinsicBounds(BoxingManager.m31870a().m31866b().m31818o(), 0, 0, 0);
            ((TextView) this.f12207c.findViewById(C1824R.C1826id.video_size_txt)).setText(videoMedia.getSizeByUnit());
            setCover(videoMedia.getPath());
        }
    }

    private void setCover(@NonNull String str) {
        if (this.f12209e != null && !TextUtils.isEmpty(str)) {
            this.f12209e.setTag(C1824R.string.boxing_app_name, str);
            BoxingMediaLoader.m31879a().m31878a(this.f12209e, str, this.f12210f.m31584a(), this.f12210f.m31584a());
        }
    }

    public void setChecked(boolean z) {
        if (z) {
            this.f12208d.setVisibility(0);
            this.f12206b.setImageDrawable(getResources().getDrawable(BoxingResHelper.m31700a()));
            return;
        }
        this.f12208d.setVisibility(8);
        this.f12206b.setImageDrawable(getResources().getDrawable(BoxingResHelper.m31699b()));
    }
}
