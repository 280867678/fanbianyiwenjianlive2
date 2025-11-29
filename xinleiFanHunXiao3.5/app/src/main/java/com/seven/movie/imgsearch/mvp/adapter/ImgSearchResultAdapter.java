package com.seven.movie.imgsearch.mvp.adapter;

import android.os.Bundle;
import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.imgsearch.C4651R;
import com.seven.movie.imgsearch.mvp.model.entity.ImgInfo;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/imgsearch/mvp/adapter/ImgSearchResultAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "openActorWebView", "url", "", "module_img_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class ImgSearchResultAdapter extends HLWBaseAdapter<ImgInfo, HLWBaseViewHolder> {
    public ImgSearchResultAdapter() {
        super(C4651R.C4658layout.item_img_search_result);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final ImgInfo imgInfo) {
        StringBuilder sb = new StringBuilder();
        Integer num = null;
        sb.append(imgInfo != null ? imgInfo.getAvatar_url() : null);
        sb.append("#SearchImg");
        String sb2 = sb.toString();
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageUrlUseDefaultPlaceholder(C4651R.C4656id.iv_img_search_poster, sb2);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4651R.C4656id.tv_img_search_name, imgInfo != null ? imgInfo.getName() : null);
        }
        String other_name = imgInfo != null ? imgInfo.getOther_name() : null;
        if (!(other_name == null || other_name.length() == 0)) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4651R.C4656id.tv_img_search_other_name, true);
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("别名：");
            sb3.append(imgInfo != null ? imgInfo.getOther_name() : null);
            String sb4 = sb3.toString();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C4651R.C4656id.tv_img_search_other_name, sb4);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4651R.C4656id.tv_img_search_other_name, false);
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("相似度：");
        if (imgInfo != null) {
            num = Integer.valueOf(imgInfo.getPercentage());
        }
        sb5.append(num);
        sb5.append('%');
        String sb6 = sb5.toString();
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4651R.C4656id.tv_img_search_percent, sb6);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(C4651R.C4656id.rfl_img_search, new HOnClickListener() { // from class: com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter$convert$2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    EventBus eventBus = EventBus.getDefault();
                    ImgInfo imgInfo2 = ImgInfo.this;
                    eventBus.post(imgInfo2 != null ? imgInfo2.getName() : null, EventBusHub.SEARCH_RESULT_BY_NAME);
                }
            });
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(C4651R.C4656id.rfl_img_search_show_info, new HOnClickListener() { // from class: com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter$convert$3
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    ImgSearchResultAdapter imgSearchResultAdapter = ImgSearchResultAdapter.this;
                    ImgInfo imgInfo2 = imgInfo;
                    imgSearchResultAdapter.openActorWebView(imgInfo2 != null ? imgInfo2.getUrl() : null);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x000f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void openActorWebView(@Nullable String str) {
        boolean z;
        boolean isBlank;
        if (str != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(str);
            if (!isBlank) {
                z = false;
                if (z) {
                    Bundle bundle = new Bundle();
                    bundle.putString(ApiConstant.WEB_URL, str);
                    bundle.putBoolean(ApiConstant.WEB_HAS_RIGHT_ICON, true);
                    StartActivityUtils.normalWebviewActivity(bundle);
                    return;
                }
                return;
            }
        }
        z = true;
        if (z) {
        }
    }
}
