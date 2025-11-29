package com.niming.weipa.ui.profile.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.b;
import com.niming.baseadapter.c;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.profile.widget.PrivatePhotoItemView;
import com.niming.weipa.utils.u;

/* compiled from: PrivatePhotoAdapter.java */
/* loaded from: classes2.dex */
public class i extends b<PhotosListModel> {
    long q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotoAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        final /* synthetic */ int o0;

        a(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            long currentTimeMillis = System.currentTimeMillis();
            i iVar = i.this;
            if (currentTimeMillis - iVar.q0 > 600) {
                ((com.niming.baseadapter.a) iVar).listener.a(this.o0, 0, view.getId());
                i.this.q0 = currentTimeMillis;
            }
        }
    }

    public i(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new PrivatePhotoItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, PhotosListModel photosListModel) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof PrivatePhotoItemView) {
            PrivatePhotoItemView privatePhotoItemView = (PrivatePhotoItemView) view;
            privatePhotoItemView.setOnClickListener(new a(i));
            privatePhotoItemView.setData(photosListModel);
        }
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull c cVar) {
        super.onViewRecycled(cVar);
        View view = cVar.itemView;
        if (view instanceof PrivatePhotoItemView) {
            PrivatePhotoItemView privatePhotoItemView = (PrivatePhotoItemView) view;
            if (privatePhotoItemView.q0 != null) {
                u.a("onViewRecycled", "onViewRecycled");
                Activity activity = (Activity) getContext();
                if (!com.niming.weipa.c.a.a(activity)) {
                    LogUtils.b("wulawula", "释放喜欢私图图片内存");
                    com.niming.framework.image.a.a(activity).a((View) privatePhotoItemView.q0);
                    com.niming.framework.image.a.a(activity).a((View) privatePhotoItemView.p0);
                }
            }
        }
    }
}
