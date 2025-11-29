package com.seven.movie.imgsearch.mvp.adapter;

import android.os.Bundle;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.imgsearch.R;
import com.seven.movie.imgsearch.mvp.model.entity.ImgInfo;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/imgsearch/mvp/adapter/ImgSearchResultAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "openActorWebView", "url", "", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImgSearchResultAdapter extends HLWBaseAdapter<ImgInfo, HLWBaseViewHolder> {
    public ImgSearchResultAdapter() {
        super(R.layout.item_img_search_result);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable ImgInfo imgInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        Object obj2 = null;
        stringBuilder.append(imgInfo != null ? imgInfo.getAvatar_url() : null);
        stringBuilder.append("#SearchImg");
        String stringBuilder2 = stringBuilder.toString();
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageUrlUseDefaultPlaceholder(R.id.iv_img_search_poster, stringBuilder2);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_img_search_name, imgInfo != null ? imgInfo.getName() : null);
        }
        CharSequence other_name = imgInfo != null ? imgInfo.getOther_name() : null;
        if (other_name != null) {
            if (other_name.length() != 0) {
                obj = null;
                if (obj != null) {
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setGone(R.id.tv_img_search_other_name, true);
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("别名：");
                    stringBuilder.append(imgInfo == null ? imgInfo.getOther_name() : null);
                    other_name = stringBuilder.toString();
                    if (hLWBaseViewHolder != null) {
                        hLWBaseViewHolder.setText(R.id.tv_img_search_other_name, other_name);
                    }
                } else if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(R.id.tv_img_search_other_name, false);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("相似度：");
                if (imgInfo != null) {
                    obj2 = Integer.valueOf(imgInfo.getPercentage());
                }
                stringBuilder.append(obj2);
                stringBuilder.append('%');
                other_name = stringBuilder.toString();
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setText(R.id.tv_img_search_percent, other_name);
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setOnClickListener(R.id.rfl_img_search, new ImgSearchResultAdapter$convert$2(imgInfo));
                }
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setOnClickListener(R.id.rfl_img_search_show_info, new ImgSearchResultAdapter$convert$3(this, imgInfo));
                }
            }
        }
        obj = 1;
        if (obj != null) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.tv_img_search_other_name, true);
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("别名：");
            if (imgInfo == null) {
            }
            stringBuilder.append(imgInfo == null ? imgInfo.getOther_name() : null);
            other_name = stringBuilder.toString();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(R.id.tv_img_search_other_name, other_name);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_img_search_other_name, false);
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("相似度：");
        if (imgInfo != null) {
            obj2 = Integer.valueOf(imgInfo.getPercentage());
        }
        stringBuilder.append(obj2);
        stringBuilder.append('%');
        other_name = stringBuilder.toString();
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_img_search_percent, other_name);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(R.id.rfl_img_search, new ImgSearchResultAdapter$convert$2(imgInfo));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(R.id.rfl_img_search_show_info, new ImgSearchResultAdapter$convert$3(this, imgInfo));
        }
    }

    public final void openActorWebView(@Nullable String str) {
        Object obj;
        if (str != null) {
            if (!StringsKt.isBlank(str)) {
                obj = null;
                if (obj != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ApiConstant.WEB_URL, str);
                    bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                    StartActivityUtils.normalWebviewActivity(bundle);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(ApiConstant.WEB_URL, str);
            bundle2.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
            StartActivityUtils.normalWebviewActivity(bundle2);
        }
    }
}
