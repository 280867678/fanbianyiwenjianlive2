package com.niming.weipa.p298ui.welfare_cards.p314a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.p298ui.welfare_cards.widget.ChooseAvaterItemView;

/* renamed from: com.niming.weipa.ui.welfare_cards.a.a */
/* loaded from: classes2.dex */
public class ChooseAvatarAdapter extends BaseAdapter<AvatarModel> {
    public ChooseAvatarAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new ChooseAvaterItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, AvatarModel avatarModel) {
        if (view instanceof ChooseAvaterItemView) {
            ((ChooseAvaterItemView) view).setData(avatarModel);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.welfare_cards.a.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ChooseAvatarAdapter.this.listener.mo6818a(i, 0, 0);
                }
            });
        }
    }
}
