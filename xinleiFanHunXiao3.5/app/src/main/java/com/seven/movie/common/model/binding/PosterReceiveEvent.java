package com.seven.movie.common.model.binding;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.content.event.CollectEvent;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class PosterReceiveEvent<T> {
    private IConvertData iConvertData;
    private BaseQuickAdapter mAdapter;
    private CollectEvent mCollectEvent;

    /* loaded from: classes10.dex */
    public interface IConvertData<T> {
        PVideoPage convertVideoPage(T t);
    }

    public PosterReceiveEvent(CollectEvent collectEvent, BaseQuickAdapter baseQuickAdapter) {
        this.mCollectEvent = collectEvent;
        this.mAdapter = baseQuickAdapter;
    }

    public void notifyItemChanged() {
        if (this.mCollectEvent != null) {
            Timber.Tree tag = Timber.tag("TTT");
            tag.mo18i("notifyCollectData:" + this.mCollectEvent.toString(), new Object[0]);
            Likeq likeq = this.mCollectEvent.getLikeq();
            if (likeq != null) {
                if (this.mCollectEvent.getPosition() <= this.mAdapter.getData().size() - 1) {
                    T t = this.mAdapter.getData().get(this.mCollectEvent.getPosition());
                    PVideoPage pVideoPage = null;
                    if (t instanceof PVideoPage) {
                        pVideoPage = (PVideoPage) t;
                    } else {
                        IConvertData iConvertData = this.iConvertData;
                        if (iConvertData != null) {
                            pVideoPage = iConvertData.convertVideoPage(t);
                        }
                    }
                    if (pVideoPage.getId() == likeq.getId().intValue()) {
                        pVideoPage.setIsLike(!pVideoPage.isIsLike());
                        this.mAdapter.notifyItemChanged(this.mCollectEvent.getPosition() + this.mAdapter.getHeaderLayoutCount());
                    }
                }
            }
        }
    }

    public void setiConvertData(IConvertData iConvertData) {
        this.iConvertData = iConvertData;
    }
}
