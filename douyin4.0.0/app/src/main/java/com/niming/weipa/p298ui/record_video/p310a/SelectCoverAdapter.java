package com.niming.weipa.p298ui.record_video.p310a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.SelectedCoverModel;
import com.niming.weipa.p298ui.record_video.widget.ImageCoverItemView;

/* renamed from: com.niming.weipa.ui.record_video.a.c */
/* loaded from: classes2.dex */
public class SelectCoverAdapter extends BaseAdapter<SelectedCoverModel> {

    /* renamed from: a */
    int f31830a = 0;

    /* renamed from: b */
    AbstractC6256a f31831b;

    /* compiled from: SelectCoverAdapter.java */
    /* renamed from: com.niming.weipa.ui.record_video.a.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6256a {
        /* renamed from: a */
        void mo7548a(String str);
    }

    public SelectCoverAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        ImageCoverItemView imageCoverItemView = new ImageCoverItemView(context);
        imageCoverItemView.addAdapterReference(this);
        return imageCoverItemView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, SelectedCoverModel selectedCoverModel) {
        if (view instanceof ImageCoverItemView) {
            ImageCoverItemView imageCoverItemView = (ImageCoverItemView) view;
            imageCoverItemView.setListener(new ImageCoverItemView.AbstractC6277a() { // from class: com.niming.weipa.ui.record_video.a.c.1
                @Override // com.niming.weipa.p298ui.record_video.widget.ImageCoverItemView.AbstractC6277a
                /* renamed from: a */
                public void mo7484a(SelectedCoverModel selectedCoverModel2) {
                    SelectCoverAdapter.this.f31831b.mo7548a(selectedCoverModel2.getPath());
                    SelectCoverAdapter.this.notifyItemChanged(i);
                    SelectCoverAdapter cVar = SelectCoverAdapter.this;
                    cVar.notifyItemChanged(cVar.f31830a);
                    SelectCoverAdapter.this.f31830a = i;
                }
            });
            imageCoverItemView.setData(selectedCoverModel);
        }
    }

    /* renamed from: a */
    public void add(int i, SelectedCoverModel selectedCoverModel) {
        super.add(i, selectedCoverModel, false);
        if (i == 0) {
            this.f31831b.mo7548a(selectedCoverModel.getPath());
        }
    }

    /* renamed from: a */
    public void m7549a(AbstractC6256a aVar) {
        this.f31831b = aVar;
    }
}
