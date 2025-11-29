package com.niming.weipa.p298ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.profile.widget.LongVideoItemView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.adapter.g */
/* loaded from: classes2.dex */
public class LongVideoAdapter extends BaseEmptyAdapter<VideoInfo2> {
    public LongVideoAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new LongVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof LongVideoItemView) {
            LongVideoItemView longVideoItemView = (LongVideoItemView) view;
            longVideoItemView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.adapter.g.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    LongVideoAdapter.this.listener.mo6818a(i, 0, view2.getId());
                }
            });
            longVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.itemView instanceof LongVideoItemView) {
            LongVideoItemView longVideoItemView = (LongVideoItemView) cVar.itemView;
            ImageView imageView = (ImageView) longVideoItemView.findViewById(R.id.iv_cover);
            ImageView imageView2 = (ImageView) longVideoItemView.findViewById(R.id.ivAvatar);
            if (imageView != null) {
                LogUtils.m31413b("wulawula", "释放长视频图片内存");
                if (!ImageLoaderUtils.m11524a(getContext())) {
                    GlideApp.m12024c(getContext()).m28480a((View) imageView);
                    GlideApp.m12024c(getContext()).m28480a((View) imageView2);
                }
            }
        }
    }
}
