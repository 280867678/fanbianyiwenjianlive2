package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.IdRes;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.utils.ReflectUtils;
import org.jetbrains.annotations.NotNull;

public class HLWBaseViewHolder extends BaseViewHolder {
    protected Context mContext;
    public HImageConfig mHImageConfig = new HImageConfig(this.mContext);

    public void configPlaceholder() {
    }

    public HLWBaseViewHolder(View view) {
        super(view);
        this.mContext = view.getContext();
        configPlaceholder();
    }

    public HLWBaseViewHolder setImageUrlUseDefaultPlaceholder(@IdRes int i, @NotNull String str) {
        this.mHImageConfig.loadImg((ImageView) getView(i), str);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(@IdRes int i, @NotNull String str) {
        setImageUrl(i, str, false);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(ImageView imageView, @NotNull String str) {
        this.mHImageConfig.loadImg(imageView, str, false);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(View view, @NotNull String str) {
        this.mHImageConfig.loadImg(view, str, false);
        return this;
    }

    public HLWBaseViewHolder setImageLocalPath(@IdRes int i, @NotNull String str) {
        this.mHImageConfig.loadLocalImg((ImageView) getView(i), str);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(@IdRes int i, @NotNull String str, boolean z) {
        this.mHImageConfig.loadSelfPlaceholderImg((ImageView) getView(i), str, z);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(@IdRes int i, @NotNull String str, int i2, boolean z) {
        this.mHImageConfig.loadImg((ImageView) getView(i), str, i2, z);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(ImageView imageView, @NotNull String str, boolean z) {
        this.mHImageConfig.loadImg(imageView, str, z);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(ImageView imageView, @NotNull String str, int i) {
        this.mHImageConfig.loadRounderImage(imageView, str, i);
        return this;
    }

    public HLWBaseViewHolder setImageUrl(@IdRes int i, int i2) {
        ((ImageView) getView(i)).setImageResource(i2);
        return this;
    }

    public HImageConfig getmHImageConfig() {
        return this.mHImageConfig;
    }

    public BaseViewHolder addOnClickListener(@IdRes int... iArr) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            getChildClickViewIds().add(Integer.valueOf(iArr[i]));
            View view = getView(i2);
            if (view != null) {
                if (!view.isClickable()) {
                    view.setClickable(true);
                }
                view.setOnClickListener(new HOnClickListener(1000) {
                    public void onMultiClick(View view) {
                        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) ReflectUtils.reflect(HLWBaseViewHolder.this).field("adapter").get();
                        if (baseQuickAdapter != null) {
                            int intValue = ((Integer) ReflectUtils.reflect(HLWBaseViewHolder.this).method("getClickPosition").get()).intValue();
                            if (baseQuickAdapter.getOnItemChildClickListener() != null) {
                                baseQuickAdapter.getOnItemChildClickListener().onItemChildClick((BaseQuickAdapter) HLWBaseViewHolder.this.getBindingAdapter(), view, intValue);
                            } else {
                                Log.e("BaseViewHolder", "itemChildClick is null");
                            }
                        }
                    }
                });
            }
        }
        return this;
    }
}
