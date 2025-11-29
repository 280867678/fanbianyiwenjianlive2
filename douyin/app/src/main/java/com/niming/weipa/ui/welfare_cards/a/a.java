package com.niming.weipa.ui.welfare_cards.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.AvatarModel;
import com.niming.weipa.ui.welfare_cards.widget.ChooseAvaterItemView;

/* compiled from: ChooseAvatarAdapter.java */
/* loaded from: classes2.dex */
public class a extends com.niming.baseadapter.a<AvatarModel> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChooseAvatarAdapter.java */
    /* renamed from: com.niming.weipa.ui.welfare_cards.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC0348a implements View.OnClickListener {
        final /* synthetic */ int o0;

        View$OnClickListenerC0348a(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.niming.baseadapter.a) a.this).listener.a(this.o0, 0, 0);
        }
    }

    public a(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new ChooseAvaterItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, AvatarModel avatarModel) {
        if (view instanceof ChooseAvaterItemView) {
            ((ChooseAvaterItemView) view).setData(avatarModel);
            view.setOnClickListener(new View$OnClickListenerC0348a(i));
        }
    }
}
