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
import com.bilibili.boxing_impl.C1612R;
import com.bilibili.boxing_impl.WindowManagerHelper;

/* loaded from: classes.dex */
public class MediaItemLayout extends FrameLayout {

    /* renamed from: a */
    private static final int f10687a = 5242880;

    /* renamed from: b */
    private ImageView f10688b;

    /* renamed from: c */
    private View f10689c;

    /* renamed from: d */
    private View f10690d;

    /* renamed from: e */
    private ImageView f10691e;

    /* renamed from: f */
    private EnumC1644a f10692f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bilibili.boxing_impl.view.MediaItemLayout$a */
    /* loaded from: classes.dex */
    public enum EnumC1644a {
        SMALL(100),
        NORMAL(180),
        LARGE(320);
        
        int value;

        EnumC1644a(int i) {
            this.value = i;
        }

        /* renamed from: a */
        public int m27705a() {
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
        View inflate = LayoutInflater.from(context).inflate(C1612R.C1615layout.layout_boxing_media_item, (ViewGroup) this, true);
        this.f10691e = (ImageView) inflate.findViewById(C1612R.C1614id.media_item);
        this.f10688b = (ImageView) inflate.findViewById(C1612R.C1614id.media_item_check);
        this.f10689c = inflate.findViewById(C1612R.C1614id.video_layout);
        this.f10690d = inflate.findViewById(C1612R.C1614id.media_font_layout);
        this.f10692f = m27706a(context);
        setImageRect(context);
    }

    private void setImageRect(Context context) {
        int a = WindowManagerHelper.m27802a(context);
        int b = WindowManagerHelper.m27801b(context);
        int dimensionPixelOffset = (a == 0 || b == 0) ? 100 : (b - (getResources().getDimensionPixelOffset(C1612R.dimen.boxing_media_margin) * 4)) / 3;
        this.f10691e.getLayoutParams().width = dimensionPixelOffset;
        this.f10691e.getLayoutParams().height = dimensionPixelOffset;
        this.f10690d.getLayoutParams().width = dimensionPixelOffset;
        this.f10690d.getLayoutParams().height = dimensionPixelOffset;
    }

    /* renamed from: a */
    private EnumC1644a m27706a(Context context) {
        switch (context.getResources().getConfiguration().screenLayout & 15) {
            case 1:
                return EnumC1644a.SMALL;
            case 2:
                return EnumC1644a.NORMAL;
            case 3:
                return EnumC1644a.LARGE;
            default:
                return EnumC1644a.NORMAL;
        }
    }

    public void setImageRes(@DrawableRes int i) {
        ImageView imageView = this.f10691e;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setMedia(BaseMedia baseMedia) {
        if (baseMedia instanceof ImageMedia) {
            this.f10689c.setVisibility(8);
            setCover(((ImageMedia) baseMedia).m27923n());
        } else if (baseMedia instanceof VideoMedia) {
            this.f10689c.setVisibility(0);
            VideoMedia videoMedia = (VideoMedia) baseMedia;
            TextView textView = (TextView) this.f10689c.findViewById(C1612R.C1614id.video_duration_txt);
            textView.setText(videoMedia.m27902e());
            textView.setCompoundDrawablesWithIntrinsicBounds(BoxingManager.m28020a().m28016b().m27972m(), 0, 0, 0);
            ((TextView) this.f10689c.findViewById(C1612R.C1614id.video_size_txt)).setText(videoMedia.m27899g());
            setCover(videoMedia.m27944d());
        }
    }

    private void setCover(@NonNull String str) {
        if (this.f10691e != null && !TextUtils.isEmpty(str)) {
            this.f10691e.setTag(C1612R.string.boxing_app_name, str);
            BoxingMediaLoader.m28029a().m28028a(this.f10691e, str, this.f10692f.m27705a(), this.f10692f.m27705a());
        }
    }

    public void setChecked(boolean z) {
        if (z) {
            this.f10690d.setVisibility(0);
            this.f10688b.setImageDrawable(getResources().getDrawable(BoxingResHelper.m27821a()));
            return;
        }
        this.f10690d.setVisibility(8);
        this.f10688b.setImageDrawable(getResources().getDrawable(BoxingResHelper.m27820b()));
    }
}
