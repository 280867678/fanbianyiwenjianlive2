package com.niming.weipa.p298ui.profile.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.profile.widget.PrivatePhotoItemView;
import com.niming.weipa.utils.L;

/* renamed from: com.niming.weipa.ui.profile.adapter.i */
/* loaded from: classes2.dex */
public class PrivatePhotoAdapter extends BaseEmptyAdapter<PhotosListModel> {

    /* renamed from: c */
    long f31331c;

    public PrivatePhotoAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new PrivatePhotoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, PhotosListModel photosListModel) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof PrivatePhotoItemView) {
            PrivatePhotoItemView privatePhotoItemView = (PrivatePhotoItemView) view;
            privatePhotoItemView.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.adapter.i.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - PrivatePhotoAdapter.this.f31331c > 600) {
                        PrivatePhotoAdapter.this.listener.mo6818a(i, 0, view2.getId());
                        PrivatePhotoAdapter.this.f31331c = currentTimeMillis;
                    }
                }
            });
            privatePhotoItemView.setData(photosListModel);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.itemView instanceof PrivatePhotoItemView) {
            PrivatePhotoItemView privatePhotoItemView = (PrivatePhotoItemView) cVar.itemView;
            if (privatePhotoItemView.f31572c != null) {
                L.m6439a("onViewRecycled", "onViewRecycled");
                Activity activity = (Activity) getContext();
                if (!ImageLoaderUtils.m11524a(activity)) {
                    LogUtils.m31413b("wulawula", "释放喜欢私图图片内存");
                    GlideApp.m12034a(activity).m28480a((View) privatePhotoItemView.f31572c);
                    GlideApp.m12034a(activity).m28480a((View) privatePhotoItemView.f31571b);
                }
            }
        }
    }
}
