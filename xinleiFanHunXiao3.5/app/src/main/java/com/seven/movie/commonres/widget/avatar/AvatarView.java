package com.seven.movie.commonres.widget.avatar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001 B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\bJ\u0010\u0010\u001e\u001a\u00020\u00192\b\b\u0001\u0010\u001f\u001a\u00020\bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006!"}, m104d2 = {"Lcom/seven/movie/commonres/widget/avatar/AvatarView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "avatarWidth", "", "getAvatarWidth", "()I", "setAvatarWidth", "(I)V", "ivUp", "Landroid/widget/ImageView;", "ivUpVip", "rlUpHeader", "Landroid/widget/RelativeLayout;", "topPadding", "", "getTopPadding", "()Z", "setTopPadding", "(Z)V", "setAvatarUrl", "", "url", "", "setOfficialAvatarUrl", "resId", "setUserType", "userType", "TypeCheck", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class AvatarView extends LinearLayout {
    private HashMap _$_findViewCache;
    private int avatarWidth;
    private ImageView ivUp;
    private ImageView ivUpVip;
    private RelativeLayout rlUpHeader;
    private boolean topPadding;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/commonres/widget/avatar/AvatarView$TypeCheck;", "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes.dex */
    public @interface TypeCheck {
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.avatarWidth = 1;
        this.topPadding = true;
        int dip2px = ArmsUtils.dip2px(context, 52.0f);
        this.avatarWidth = dip2px;
        int dip2px2 = ArmsUtils.dip2px(context, 52.0f);
        int dip2px3 = ArmsUtils.dip2px(context, 28.0f);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.AvatarView);
            this.avatarWidth = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.AvatarView_avatar_width, this.avatarWidth);
            this.topPadding = obtainStyledAttributes.getBoolean(C4053R.styleable.AvatarView_avatar_top_padding, true);
            obtainStyledAttributes.recycle();
        }
        float f = this.avatarWidth / dip2px;
        int i = (int) (dip2px2 * f);
        int i2 = (int) (dip2px3 * f);
        if (this.topPadding) {
            setPadding(getPaddingLeft(), getPaddingTop() + (i2 / 3), getPaddingRight(), getPaddingBottom());
        }
        this.rlUpHeader = new RelativeLayout(context);
        this.rlUpHeader.setId(View.generateViewId());
        int i3 = this.avatarWidth;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, (i2 / 3) + i3);
        layoutParams.addRule(15);
        addView(this.rlUpHeader, layoutParams);
        this.ivUp = new ImageView(context);
        this.ivUp.setId(View.generateViewId());
        int i4 = this.avatarWidth;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i4, i4);
        this.ivUp.setImageResource(C4053R.C4057drawable.bg_avtar);
        this.rlUpHeader.addView(this.ivUp, layoutParams2);
        this.ivUpVip = new ImageView(context);
        this.ivUpVip.setId(View.generateViewId());
        this.ivUpVip.setImageResource(C4053R.mipmap.common_tag_svip);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i, i2);
        layoutParams3.addRule(12, -1);
        layoutParams3.addRule(14);
        this.rlUpHeader.addView(this.ivUpVip, layoutParams3);
    }

    public /* synthetic */ AvatarView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final int getAvatarWidth() {
        return this.avatarWidth;
    }

    public final void setAvatarWidth(int i) {
        this.avatarWidth = i;
    }

    public final boolean getTopPadding() {
        return this.topPadding;
    }

    public final void setTopPadding(boolean z) {
        this.topPadding = z;
    }

    public final void setUserType(@TypeCheck int i) {
        ImageView imageView = this.ivUpVip;
        if (imageView == null) {
            return;
        }
        if (i == 0) {
            imageView.setVisibility(4);
        } else if (i == 1) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(C4053R.mipmap.common_tag_vip);
        } else if (i == 2) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(C4053R.mipmap.common_tag_svip);
        } else if (i == 3) {
            imageView.setVisibility(0);
            this.ivUpVip.setImageResource(C4053R.mipmap.common_tag_ssvip);
        }
    }

    public final void setAvatarUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HImageConfig hImageConfig = new HImageConfig(getContext());
        ImageView imageView = this.ivUp;
        if (imageView != null) {
            hImageConfig.loadImg(imageView, url, C4053R.C4057drawable.bg_avtar, true);
        }
    }

    public final void setOfficialAvatarUrl(int i) {
        ImageView imageView = this.ivUp;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }
}
