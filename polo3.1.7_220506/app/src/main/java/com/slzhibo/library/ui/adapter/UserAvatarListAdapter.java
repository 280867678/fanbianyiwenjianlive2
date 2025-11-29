package com.slzhibo.library.ui.adapter;

import android.support.annotation.DrawableRes;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import io1.reactivex.Observer;

/* renamed from: com.slzhibo.library.ui.adapter.UserAvatarListAdapter */
/* loaded from: classes2.dex */
public class UserAvatarListAdapter extends BaseQuickAdapter<UserEntity, BaseViewHolder> {

    /* renamed from: a */
    public AbstractC2250b f5705a;

    /* renamed from: com.slzhibo.library.ui.adapter.UserAvatarListAdapter$a */
    /* loaded from: classes2.dex */
    public class C2249a extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ UserEntity f5706b;

        public C2249a(UserEntity userEntity) {
            this.f5706b = userEntity;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (UserAvatarListAdapter.this.f5705a != null) {
                UserAvatarListAdapter.this.f5705a.mo3518a(this.f5706b);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.adapter.UserAvatarListAdapter$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2250b {
        /* renamed from: a */
        void mo3518a(UserEntity userEntity);
    }

    public UserAvatarListAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, UserEntity userEntity) {
        RxView.m2838a(baseViewHolder.itemView).m486c(500L, TimeUnit.MILLISECONDS).mo118a((Observer<? super Object>) new C2249a(userEntity));
        if (userEntity != null) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_user_avatar), userEntity.getAvatar());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.fq_year_guard_icon);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_badge);
            int i = 0;
            imageView.setVisibility(userEntity.getGuardType() > NumberUtils.string2int("0") ? 0 : 4);
            imageView.setImageResource(userEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard);
            if (!AppUtils.isNobilityUser(userEntity.getNobilityType())) {
                i = 4;
            }
            imageView2.setVisibility(i);
            imageView2.setImageResource(m16889a(userEntity.getNobilityType()));
        }
    }

    @DrawableRes
    /* renamed from: a */
    public final int m16889a(int i) {
        switch (i) {
            case 1:
                return R$drawable.fq_ic_nobility_avatar_label_1;
            case 2:
                return R$drawable.fq_ic_nobility_avatar_label_2;
            case 3:
                return R$drawable.fq_ic_nobility_avatar_label_3;
            case 4:
                return R$drawable.fq_ic_nobility_avatar_label_4;
            case 5:
                return R$drawable.fq_ic_nobility_avatar_label_5;
            case 6:
                return R$drawable.fq_ic_nobility_avatar_label_6;
            case 7:
                return R$drawable.fq_ic_nobility_avatar_label_7;
            default:
                return R$drawable.fq_ic_nobility_avatar_label_1;
        }
    }

    /* renamed from: a */
    public void m16888a(AbstractC2250b bVar) {
        this.f5705a = bVar;
    }
}
