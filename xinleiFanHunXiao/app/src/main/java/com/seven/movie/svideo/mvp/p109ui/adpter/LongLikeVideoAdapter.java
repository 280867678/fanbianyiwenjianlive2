package com.seven.movie.svideo.mvp.p109ui.adpter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.LongVideoListView;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.svideo.C5609R;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.svideo.mvp.ui.adpter.LongLikeVideoAdapter */
/* loaded from: classes5.dex */
public class LongLikeVideoAdapter extends HLWBaseAdapter<HEditBean<VideoDataBean>, HLWBaseViewHolder> {
    private HEditHelper hEditHelper;

    public LongLikeVideoAdapter() {
        super(C5609R.C5616layout.item_long_like);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final HLWBaseViewHolder hLWBaseViewHolder, final HEditBean<VideoDataBean> hEditBean) {
        LongVideoListView longVideoListView = (LongVideoListView) hLWBaseViewHolder.getView(C5609R.C5614id.lvlv);
        longVideoListView.setData(hEditBean.getData(), false);
        hLWBaseViewHolder.setGone(C5609R.C5614id.img_edit, this.hEditHelper.isEdit());
        hLWBaseViewHolder.getView(C5609R.C5614id.ll_layout).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.svideo.mvp.ui.adpter.-$$Lambda$LongLikeVideoAdapter$_U7JaRdlgv_fLdvLaIv4J2KyKHI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LongLikeVideoAdapter.this.lambda$convert$0$LongLikeVideoAdapter(hEditBean, hLWBaseViewHolder, view);
            }
        });
        bindEditHelper(hLWBaseViewHolder, hEditBean);
        longVideoListView.setOnItemClick(new TagView.OnLabelClickListener() { // from class: com.seven.movie.svideo.mvp.ui.adpter.LongLikeVideoAdapter.1
            @Override // com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener
            public void onLabelClick(TextView textView, Object obj, int i) {
                LongLikeVideoAdapter.this.onClick((VideoDataBean) hEditBean.getData(), i);
            }
        });
    }

    public /* synthetic */ void lambda$convert$0$LongLikeVideoAdapter(HEditBean hEditBean, HLWBaseViewHolder hLWBaseViewHolder, View view) {
        if (!this.hEditHelper.isEdit()) {
            EventBus.getDefault().post(Integer.valueOf(((VideoDataBean) hEditBean.getData()).getId()), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
        } else {
            this.hEditHelper.onEditOnClick(hLWBaseViewHolder.getView(C5609R.C5614id.img_edit), hEditBean);
        }
    }

    public void sethEditHelper(HEditHelper hEditHelper) {
        this.hEditHelper = hEditHelper;
    }

    public void bindEditHelper(HLWBaseViewHolder hLWBaseViewHolder, HEditBean<VideoDataBean> hEditBean) {
        HEditHelper hEditHelper = this.hEditHelper;
        if (hEditHelper != null && hEditHelper.isEdit()) {
            this.hEditHelper.bindItemView((ImageView) hLWBaseViewHolder.getView(C5609R.C5614id.img_edit), hEditBean);
        }
    }

    public void onClick(VideoDataBean videoDataBean, int i) {
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.SEARCH_TAG, videoDataBean.getTypeNameList().get(i));
        bundle.putString(EventBusHub.SEARCH_TITLE, videoDataBean.getTypeNameList().get(i));
        bundle.putBoolean(EventBusHub.SEARCH_AS_ACTIVITY, true);
        PagerData pagerData = new PagerData(RouterHub.SEARCH_RESULT, bundle);
        if (videoDataBean != null) {
            SessionManager.getDefault().putCommonCache("key", videoDataBean.getType());
        } else {
            SessionManager.getDefault().putCommonCache("key", 0);
        }
        EventBus.getDefault().post(pagerData, EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }
}
