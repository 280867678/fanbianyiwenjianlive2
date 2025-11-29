package com.seven.movie.imgsearch.mvp.adapter;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.imgsearch.R;
import com.seven.movie.imgsearch.mvp.model.entity.ImgInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/seven/movie/imgsearch/mvp/adapter/ImgSearchResultAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/imgsearch/mvp/model/entity/ImgInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "openActorWebView", "url", "", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class ImgSearchResultAdapter extends HLWBaseAdapter<ImgInfo, HLWBaseViewHolder> {
    public ImgSearchResultAdapter() {
        super(R.layout.item_img_search_result);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final ImgInfo imgInfo) {
        StringBuilder sb = new StringBuilder();
        Integer num = null;
        sb.append(imgInfo != null ? imgInfo.getAvatar_url() : null);
        sb.append("#SearchImg");
        String sb2 = sb.toString();
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setImageUrlUseDefaultPlaceholder(R.id.iv_img_search_poster, sb2);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_img_search_name, imgInfo != null ? imgInfo.getName() : null);
        }
        String other_name = imgInfo != null ? imgInfo.getOther_name() : null;
        if (!(other_name == null || other_name.length() == 0)) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(R.id.tv_img_search_other_name, true);
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("别名：");
            sb3.append(imgInfo != null ? imgInfo.getOther_name() : null);
            String sb4 = sb3.toString();
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(R.id.tv_img_search_other_name, sb4);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(R.id.tv_img_search_other_name, false);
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
            hLWBaseViewHolder.setText(R.id.tv_img_search_percent, sb6);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(R.id.rfl_img_search, new HOnClickListener() { // from class: com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter$convert$2
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    EventBus eventBus = EventBus.getDefault();
                    ImgInfo imgInfo2 = ImgInfo.this;
                    eventBus.post(imgInfo2 != null ? imgInfo2.getName() : null, EventBusHub.SEARCH_RESULT_BY_NAME);
                }
            });
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setOnClickListener(R.id.rfl_img_search_show_info, new HOnClickListener() { // from class: com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter$convert$3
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void openActorWebView(@org.jetbrains.annotations.Nullable java.lang.String r4) {
        /*
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L_0x000c
            boolean r1 = kotlin.text.StringsKt.isBlank(r4)
            if (r1 == 0) goto L_0x000a
            goto L_0x000c
        L_0x000a:
            r1 = 0
            goto L_0x000d
        L_0x000c:
            r1 = 1
        L_0x000d:
            if (r1 == 0) goto L_0x0010
            return
        L_0x0010:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "web_url"
            r1.putString(r2, r4)
            java.lang.String r4 = "web_has_right_icon"
            r1.putBoolean(r4, r0)
            com.seven.movie.common.utils.StartActivityUtils.normalWebviewActivity(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.imgsearch.mvp.adapter.ImgSearchResultAdapter.openActorWebView(java.lang.String):void");
    }
}
